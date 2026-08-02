import joblib
import pandas as pd

from sklearn.ensemble import RandomForestClassifier

#CSVを読み込む
df = pd.read_csv(
    "result_2025-2015.csv",
    #型が混在する列があるため、low_memory=Falseを指定する
    low_memory=False
)

#学習に必要な列だけ取り出す
df = df[[
    "日付S",
    "場所",
    "レース番号",
    "距離",
    "人気",
    "確定着順",
    "血統登録番号",
    "馬名"
]].copy()

#DB・プログラム用の英語名へ変更する
df = df.rename(columns={
    "日付S": "race_date",
    "場所": "place_name",
    "レース番号": "race_number",
    "距離": "distance",
    "人気": "popular_rank",
    "確定着順": "result_rank",
    "血統登録番号": "blood_registration_number",
    "馬名": "horse_name"
})

#日付をdatetime型へ変換する
df["race_date"] = pd.to_datetime(
    df["race_date"],
    errors="coerce"
)

#計算に使う列を数値型へ変換する
numeric_columns = [
    "race_number",
    "distance",
    "popular_rank",
    "result_rank"
]

for column_name in numeric_columns:
    df[column_name] = pd.to_numeric(
        df[column_name],
        errors="coerce"
    )

#血統登録番号は計算しないIDなので文字列にする
df["blood_registration_number"] = (
    df["blood_registration_number"]
    .astype("string")
    .str.strip()
)

#値がないデータを削除する
df = df.dropna(subset=[
    "race_date",
    "place_name",
    "race_number",
    "distance",
    "popular_rank",
    "result_rank",
    "blood_registration_number"
])

#特徴量を時系列で作るため、日付順に並べる
df = df.sort_values([
    "blood_registration_number",
    "race_date",
    "place_name",
    "race_number"
]).reset_index(drop=True)

#特徴量1：直近5走の平均人気
df["recent_5_avg_popular_rank"] = (
    df.groupby(
        "blood_registration_number",
        group_keys=False
    )["popular_rank"]
    .transform(
        lambda series: (
            series
            .shift(1)
            .rolling(
                window=5,
                min_periods=1
            )
            .mean()
        )
    )
)

#特徴量2：同距離での過去平均着順
df["distance_avg_rank"] = (
    df.groupby(
        [
            "blood_registration_number",
            "distance"
        ],
        group_keys=False
    )["result_rank"]
    .transform(
        lambda series: (
            series
            .shift(1)
            .expanding(min_periods=1)
            .mean()
        )
    )
)

#正解ラベルを作る
#1着なら1、それ以外なら0
df["is_win"] = (
    df["result_rank"] == 1
).astype(int)

#2015～2024年を学習に使用する
train_df = df[
    df["race_date"].dt.year <= 2024
].copy()

#2025年を評価に使用する
test_df = df[
    df["race_date"].dt.year == 2025
].copy()

#使用する特徴量を定義する
feature_columns = [
    "recent_5_avg_popular_rank",
    "distance_avg_rank"
]

#欠損値を埋める値を作る
feature_medians = (
    train_df[feature_columns]
    .median()
    .to_dict()
)

print("欠損値補完に使う中央値:")
print(feature_medians)

#学習データへ中央値を適用する
train_df[feature_columns] = (
    train_df[feature_columns]
    .fillna(feature_medians)
)

#テストデータにも学習データの中央値を適用する
test_df[feature_columns] = (
    test_df[feature_columns]
    .fillna(feature_medians)
)

#学習データを準備する
X_train = train_df[feature_columns]
y_train = train_df["is_win"]

X_test = test_df[feature_columns]

#RandomForestを学習する
model = RandomForestClassifier(
    #決定木の本数
    n_estimators=300,

    #木が深くなりすぎるのを少し抑える
    max_depth=10,

    #葉に最低限必要なデータ数
    min_samples_leaf=5,

    #1着データが少ないため比率を調整する
    class_weight="balanced",

    #毎回同じ条件で再現できるようにする
    random_state=42,

    #使用可能なCPUを利用する
    n_jobs=-1
)

#モデルを学習する
model.fit(
    X_train,
    y_train
)

#各馬が1着になる確率を取得する
test_df["predicted_win_probability"] = (
    model.predict_proba(X_test)[:, 1]
)

#1レースごとに予測確率が最も高い馬を選ぶ
selected_index = (
    test_df.groupby([
        "race_date",
        "place_name",
        "race_number"
    ])["predicted_win_probability"]
    .idxmax()
)

#AIが1位に選んだ馬だけを取得する
selected_horses = test_df.loc[
    selected_index
].copy()

#AIが選んだ馬が実際に1着だった割合
race_hit_rate = (
    selected_horses["result_rank"] == 1
).mean()

print("評価レース数:", len(selected_horses))
print("レース単位の的中率:", race_hit_rate)

# 特徴量重要度を確認する
feature_importance_df = pd.DataFrame({
    "feature": feature_columns,
    "importance": model.feature_importances_
}).sort_values(
    "importance",
    ascending=False
)

print("特徴量重要度:")
print(feature_importance_df)


#モデルと予測設定をまとめて保存する
model_bundle = {
    "model": model,
    "feature_columns": feature_columns,
    "feature_medians": feature_medians
}

#ファイルへ保存する
joblib.dump(
    model_bundle,
    "model_v2.pkl"
)

print("model_v2.pklを保存しました")
