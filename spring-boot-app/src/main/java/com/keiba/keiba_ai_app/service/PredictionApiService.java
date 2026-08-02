package com.keiba.keiba_ai_app.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import com.keiba.keiba_ai_app.dto.HorseFeatureResponse;
import com.keiba.keiba_ai_app.dto.PredictionResponse;

//FastAPIの競馬予測APIを呼び出すService
@Service
public class PredictionApiService {

    //FastAPIへHTTP通信するためのクライアント
    private final RestClient restClient;

    //コンストラクタ。
    public PredictionApiService(@Value("${prediction.api.url}")String predictionApiUrl) {
        //FastAPIのURLを基準にRestClientを作成する
        this.restClient = RestClient.builder()
            .baseUrl(predictionApiUrl)
            .build();
    }

    //馬ごとの特徴量をFastAPIへ送り、予測結果を受け取る。
    public List<PredictionResponse> predict(List<HorseFeatureResponse> features) {
        //特徴量が空なら予測しない
        if (features == null || features.isEmpty()) {
            throw new IllegalArgumentException("予測対象の馬が入力されていません");
        }

        try {
            //FastAPIへPOSTして予測結果を受け取る
            PredictionResponse[] response = restClient.post()
                            .body(features)
                            .retrieve()
                            .body(PredictionResponse[].class);

            //レスポンスが空ならエラーにする
            if (response == null) {
                throw new IllegalStateException("FastAPIから予測結果を取得できませんでした");
            }

            //配列をListへ変換する
            return Arrays.asList(response);

        } catch (RestClientException exception) {

            //通信失敗時に分かりやすいエラーへ変換する
            throw new IllegalStateException(
                "FastAPIとの通信に失敗しました。" + "FastAPIが起動しているか確認してください。", exception);
        }
    }
}
