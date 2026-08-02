package com.keiba.keiba_ai_app.controller;

import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.keiba.keiba_ai_app.dto.HorseFeatureResponse;
import com.keiba.keiba_ai_app.dto.RacePredictionRequest;
import com.keiba.keiba_ai_app.service.PredictionFeatureService;

//AI特徴量の作成確認用Controller。
@RestController
@RequestMapping("/api/prediction-features")
public class PredictionFeatureController {

    //特徴量生成Service
    private final PredictionFeatureService predictionFeatureService;

    //コンストラクタインジェクション。
    public PredictionFeatureController(PredictionFeatureService predictionFeatureService) {
        this.predictionFeatureService = predictionFeatureService;
    }

    //入力された馬の過去データから特徴量を作る
    @PostMapping
    public List<HorseFeatureResponse> createFeatures(
            @RequestBody RacePredictionRequest request) {
                return predictionFeatureService.createFeatures(request);
    }
}
