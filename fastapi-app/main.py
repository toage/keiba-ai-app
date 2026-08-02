from pathlib import Path

import joblib
import pandas as pd

from fastapi import FastAPI, HTTPException
from pydantic import BaseModel

#FastAPIアプリを作成する
app = FastAPI(
    title="競馬AI予測API",
    description="過去成績から作った特徴量を使って勝率を予測するAPI",
    version="2.0"
)

#model_v2.pklを読み込む
base_dir = Path(__file__).resolve().parent

#model_v2.pklの完全なパスを作る
model_path = base_dir / "model_v2.pkl"

#モデルファイルが存在しない場合は、分かりやすくエラーにする
if not model_path.exists():
    raise FileNotFoundError(f"モデルファイルが見つかりません: {model_path}")

#モデルと予測設定をまとめて読み込む
model_bundle = joblib.load(model_path)

#学習済みRandomForest
model = model_bundle["model"]

#学習時に使った特徴量の順番
feature_columns = model_bundle["feature_columns"]

#欠損値を補完するための中央値
feature_medians = model_bundle["feature_medians"]

#Spring Bootから受け取る1頭分の特徴量
class HorseFeatureRequest(BaseModel):

    #予測結果と馬名を対応させるために受け取る
    horse_name: str

    #直近5走の平均人気 過去データがなければnull
    recent_5_avg_popular_rank: float | None = None

    #同距離での過去平均着順 同距離経験がなければnull
    distance_avg_rank: float | None = None

#1頭分の予測結果
class HorsePredictionResponse(BaseModel):

    #馬名
    horse_name: str

    #1着になる予測確率
    win_probability: float

#動作確認用エンドポイント
@app.get("/")
def health_check():

    #FastAPIが起動していることを確認する
    return {
        "message": "競馬AI予測APIは正常に起動しています",
        "model": "model_v2.pkl",
        "features": feature_columns
    }

#勝率予測エンドポイント
@app.post("/predict",response_model=list[HorsePredictionResponse])
def predict(horses: list[HorseFeatureRequest]):

    #入力された馬が0頭なら予測できない
    if not horses:
        raise HTTPException(status_code=400,detail="予測対象の馬が入力されていません")

    #DataFrameへ変換するためのリスト
    prediction_rows = []

    #馬名だけを別に保存する
    horse_names = []

    #1頭ずつAI用データへ変換する
    for horse in horses:
        horse_names.append(horse.horse_name)
        prediction_rows.append({
            "recent_5_avg_popular_rank":
                horse.recent_5_avg_popular_rank,
            "distance_avg_rank":
                horse.distance_avg_rank
        })

    #リストをDataFrameへ変換する
    feature_df = pd.DataFrame(prediction_rows)

    #学習時と同じ特徴量の順番へ並べる
    feature_df = feature_df[feature_columns]

    #nullになっている特徴量を学習データの中央値で補完する
    feature_df = feature_df.fillna(feature_medians)

    #1着クラスになる確率を取得する
    win_probabilities = (model.predict_proba(feature_df)[:, 1])

    #馬名と勝率を組み合わせる
    prediction_results = []

    for horse_name, probability in zip(horse_names,win_probabilities):
        prediction_results.append(
            HorsePredictionResponse(
                horse_name=horse_name,
                win_probability=float(probability)
            )
        )

    #勝率が高い順に並べる
    prediction_results.sort(key=lambda result: result.win_probability,reverse=True)

    return prediction_results