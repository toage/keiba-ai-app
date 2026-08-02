package com.keiba.keiba_ai_app.controller;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.keiba.keiba_ai_app.dto.HorseFeatureResponse;
import com.keiba.keiba_ai_app.dto.HorsePredictionInput;
import com.keiba.keiba_ai_app.dto.PredictionResponse;
import com.keiba.keiba_ai_app.dto.RacePredictionRequest;
import com.keiba.keiba_ai_app.service.PredictionApiService;
import com.keiba.keiba_ai_app.service.PredictionFeatureService;

//競馬AIの入力画面と結果画面を扱うController
@Controller
public class PredictionPageController {

    //DBの過去データから特徴量を作るService
    private final PredictionFeatureService predictionFeatureService;

    //FastAPIへ予測を依頼するService
    private final PredictionApiService predictionApiService;

    //コンストラクタインジェクション
    public PredictionPageController(
            PredictionFeatureService predictionFeatureService,
            PredictionApiService predictionApiService) {

        this.predictionFeatureService = predictionFeatureService;
        this.predictionApiService = predictionApiService;
    }

    //予測入力画面を表示する
    @GetMapping("/prediction")
    public String showPredictionForm(Model model) {

        //画面入力用DTOを作る
        RacePredictionRequest request = new RacePredictionRequest();

        //18頭分の入力欄を用意する
        List<HorsePredictionInput> horses = new ArrayList<>();

        for (int i = 0; i < 18; i++) {
            horses.add(new HorsePredictionInput());
        }

        //DTOへ18頭分のリストを設定する
        request.setHorses(horses);

        //Thymeleafへ入力用DTOを渡す
        model.addAttribute("predictionRequest", request);

        return "prediction";
    }

    //画面から受け取った内容でAI予測を実行する
    @PostMapping("/prediction")
    public String predict(
            @ModelAttribute("predictionRequest")
            RacePredictionRequest request, Model model) {

        try {
            //DBの過去成績から特徴量を作る
            List<HorseFeatureResponse> features = predictionFeatureService.createFeatures(request);

            // 入力された馬が4頭未満なら予測しない
            if (features.size() < 4) {
                throw new IllegalArgumentException("馬名を4頭以上入力してください");
            }

            //FastAPIへ特徴量を送り予測結果を取得する
            List<PredictionResponse> allResults = predictionApiService.predict(features);

            //念のためSpring Boot側でも勝率順に並べ上位3頭だけを取得する
            List<PredictionResponse> topThree =
                    allResults.stream().sorted(Comparator.comparing(PredictionResponse::winProbability,
                                            Comparator.nullsLast(Comparator.reverseOrder())
                                    )
                            )
                            .limit(3)
                            .toList();

            //上位3頭を画面へ渡す
            model.addAttribute("predictionResults", topThree);

        } catch (Exception exception) {

            //エラー内容を画面へ表示する
            model.addAttribute("errorMessage", exception.getMessage()
            );
        }

        return "prediction";
    }
}
