# 競馬予想AI WEBアプリ （keiba-ai-app）

## 概要
競馬のレース距離と出走馬を入力すると、過去のレースデータから特徴量を生成し、
AIが各馬の勝率を予測するWebアプリケーションです。
予測結果で1位～3位の勝率を表示し、競馬予想の補助として活用できます。


## 作成目的
このアプリは専門学校時代に完成できなかった競馬予想アプリの予測AIを、一から作り直し完成させることを目的として開発しました。  
また、以下を学習することも目的として作成しました。  
・Spring Bootを用いたWebアプリケーション開発  
・Python・FastAPIを利用したAIとの連携  
・MySQLを利用したデータベース設計  
・REST APIによるシステム連携  
・機械学習モデルをWebアプリへ組み込む方法  


## システム構成
Browser  
    │  
    ▼  
Spring Boot  
    │  
    ├─ 入力チェック  
    ├─ MySQLから過去データ取得  
    ├─ 特徴量作成  
    ├─ REST API（JSON）  
    ▼  
FastAPI  
    │  
    ├─ RandomForestClassifier  
    ├─ 勝率予測  
    ├─ JSONレスポンス  
    ▼  
Spring Boot  
    │  
    ├─結果をThymeleafへ渡す  
    ▼  
Browser  


## ER図
データベース設計です。 
### 主なテーブル
race：レース情報  
horse：競走馬情報  
race_entry：各レースの出走馬・成績  
class_code：レースクラス情報   

![ER Diagram](images/er-diagram.png)


## 使用技術

### フロントエンド
・HTML  
・CSS  
・Thymeleaf  
・JavaScript  

### バックエンド
・Java  
・Spring Boot  
・Spring Data JPA  

### AI
・Python  
・FastAPI  
・scikit-learn  
・RandomForestClassifier  
・pandas  
・joblib  

### データベース
・MySQL


## 主な機能
・レース距離の選択  
・最大18頭までの馬名入力  
・サンプル入力機能  
・入力チェック  
・重複馬名チェック  
・存在しない馬名チェック  
・過去データから特徴量生成  
・AIによる予測  
・予測結果表示  

## AIについて
現在使用している特徴量  
・直近5走の平均人気順位  
・同距離での平均着順  

学習アルゴリズム  
・RandomForestClassifier  

学習済みモデルをFastAPIから読み込み、
SpringBootからREST API経由で予測を実行しています。

## スクリーンショット
### 入力画面
![入力画面１](images/input_top.png)
![入力画面２](images/input_bottom.png)

### サンプル入力
![サンプル入力](images/input_sample.png)

### 予測結果
![予測結果](images/Prediction_result.png)


## 補足
設計から実装、DB設計、AIモデル作成、SpringBoot・FastAPI連携まで、一人で開発を行いました。  
生成AIは、学習や実装のサポートとして活用しましたが、処理内容を理解しながら開発を進めています。


## 今後の改善
・特徴量追加による予測精度の向上  
・UIの改善（4位以降の予測勝率の表示など）  
・予測精度の評価・検証  

## 注意事項
本リポジトリには以下のファイルは含まれていません。  
・学習済みAIモデル（train_model_v2.pkl）  
・学習に使用した競馬データ（CSV）  
・データベース  
・環境ごとの設定情報  

アプリを実行する場合は、ご自身で学習済みモデル・競馬データ・データベースを用意し、  
`application.properties` の接続情報をご自身の環境に合わせて設定してください。  

なお、競馬データはJRAのデータをもとに作成しているため、本リポジトリには含めていません。