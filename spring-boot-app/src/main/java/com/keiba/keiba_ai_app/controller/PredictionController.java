package com.keiba.keiba_ai_app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.keiba.keiba_ai_app.dto.HorseFeatureResponse;
import com.keiba.keiba_ai_app.dto.PredictionResponse;
import com.keiba.keiba_ai_app.dto.RacePredictionRequest;
import com.keiba.keiba_ai_app.service.PredictionApiService;
import com.keiba.keiba_ai_app.service.PredictionFeatureService;

//競馬AI予測を実行するController
@RestController
@RequestMapping("/api/predictions")
public class PredictionController {

    //DBの過去データから特徴量を作るService
    private final PredictionFeatureService predictionFeatureService;

    //FastAPIへ特徴量を送るService
    private final PredictionApiService predictionApiService;

    //コンストラクタインジェクション
    public PredictionController(
            PredictionFeatureService predictionFeatureService,
            PredictionApiService predictionApiService) {

        this.predictionFeatureService = predictionFeatureService;
        this.predictionApiService = predictionApiService;
    }

    //競馬AI予測を実行する
    @PostMapping
    public List<PredictionResponse> predict(@RequestBody RacePredictionRequest request) {
        //DBの過去データから全馬分の特徴量を作る
        List<HorseFeatureResponse> features = predictionFeatureService.createFeatures(request);
        //作成した特徴量をFastAPIへ送り予測結果を受け取る
        return predictionApiService.predict(features);
    }
}
