package com.keiba.keiba_ai_app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

//AIへ渡す馬ごとの特徴量をまとめるDTO
public class HorseFeatureResponse {

    //馬名
    @JsonProperty("horse_name")
    private String horseName;

    //直近5走の平均人気順位
    @JsonProperty("recent_5_avg_popular_rank")
    private Double recent5AvgPopularRank;

    //今回と同じ距離での過去平均着順
    @JsonProperty("distance_avg_rank")
    private Double distanceAvgRank;

    //特徴量DTOを作成する
    public HorseFeatureResponse(
            String horseName,
            Double recent5AvgPopularRank,
            Double distanceAvgRank) {

        this.horseName = horseName;
        this.recent5AvgPopularRank = recent5AvgPopularRank;
        this.distanceAvgRank = distanceAvgRank;
    }

    public String getHorseName() {
        return horseName;
    }

    public Double getRecent5AvgPopularRank() {
        return recent5AvgPopularRank;
    }

    public Double getDistanceAvgRank() {
        return distanceAvgRank;
    }
}
