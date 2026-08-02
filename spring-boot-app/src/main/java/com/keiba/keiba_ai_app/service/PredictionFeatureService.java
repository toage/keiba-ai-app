package com.keiba.keiba_ai_app.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.keiba.keiba_ai_app.dto.HorseFeatureResponse;
import com.keiba.keiba_ai_app.dto.HorsePredictionInput;
import com.keiba.keiba_ai_app.dto.RacePredictionRequest;

//予測対象の各馬についてDBの過去データからAI特徴量を作るService
@Service
public class PredictionFeatureService {

    //出走履歴から平均値を計算するService
    private final RaceEntryService raceEntryService;

    //馬マスタを確認するService
    private final HorseService horseService;

    //コンストラクタインジェクション。
    public PredictionFeatureService(RaceEntryService raceEntryService,HorseService horseService) {
        this.raceEntryService = raceEntryService;
        this.horseService = horseService;
    }

    //入力された全馬についてAI特徴量を作る。
    public List<HorseFeatureResponse> createFeatures(RacePredictionRequest request) {

        //距離が未選択ならエラー
        if (request.getDistance() == null) {
            throw new IllegalArgumentException("レース距離を選択してください");
        }

        //入力済みの馬名だけを取り出す
        List<String> horseNames = request.getHorses()
                .stream()
                .filter(horse -> horse != null)
                .map(HorsePredictionInput::getHorseName)
                .filter(name -> name != null)
                .map(String::trim)
                .filter(name -> !name.isBlank())
                .toList();

        //4頭未満なら予測できない
        if (horseNames.size() < 4) {
            throw new IllegalArgumentException("馬名を4頭以上入力してください");
        }

        //最大18頭まで
        if (horseNames.size() > 18) {
            throw new IllegalArgumentException("馬名は最大18頭までです");
        }

        //重複した馬名があるか確認する
        long distinctCount = horseNames.stream().distinct().count();

        if (distinctCount != horseNames.size()) {
            throw new IllegalArgumentException("同じ馬名が複数入力されています");
        }

        //DBに存在しない馬名を確認する
        for (String horseName : horseNames) {
            if (!horseService.existsByHorseName(horseName)) {
                throw new IllegalArgumentException("DBに存在しない馬名です: " + horseName);
            }
        }

        // 入力された馬だけ特徴量へ変換する
        return horseNames.stream().map(horseName -> createHorseFeature(horseName, request.getDistance())).toList();
    }

    //馬1頭分のAI特徴量を作る。
    private HorseFeatureResponse createHorseFeature(String horseName, Integer distance) {

        //直近5走の平均人気
        Double recent5AvgPopularRank = raceEntryService.calculateRecentFiveAveragePopularRank(horseName);

        //同距離の平均着順
        Double distanceAvgRank = raceEntryService.calculateDistanceAverageRank(horseName, distance);

        return new HorseFeatureResponse(horseName, recent5AvgPopularRank, distanceAvgRank);
    }
}
