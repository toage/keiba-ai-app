package com.keiba.keiba_ai_app.dto;

import java.util.ArrayList;
import java.util.List;

//1レース分の予測入力を受け取るDTO。
public class RacePredictionRequest {

    //今回予測するレースの距離
    private Integer distance;

    //今回出走する馬の一覧
    private List<HorsePredictionInput> horses = new ArrayList<>();

    //引数なしコンストラクタ。
    public RacePredictionRequest() {
    }

    //今回の距離を取得する。
    public Integer getDistance() {
        return distance;
    }

    //今回の距離を設定する。
    public void setDistance(Integer distance) {
        this.distance = distance;
    }

    //出走馬一覧を取得する。
    public List<HorsePredictionInput> getHorses() {
        return horses;
    }

    //出走馬一覧を設定する。
    public void setHorses(List<HorsePredictionInput> horses) {
        this.horses = horses;
    }
}
