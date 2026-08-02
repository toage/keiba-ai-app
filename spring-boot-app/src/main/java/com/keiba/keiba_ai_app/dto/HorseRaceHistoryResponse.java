package com.keiba.keiba_ai_app.dto;

import java.time.LocalDate;

//馬の過去レース成績を画面やAPIへ返すためのDTO
public class HorseRaceHistoryResponse {

    //レース開催日
    private LocalDate raceDate;

    //開催場所
    private String placeName;

    //レース番号
    private Integer raceNumber;

    //レース距離
    private Integer distance;

    //人気順位
    private Integer popularRank;

    //確定着順
    private Integer resultRank;

    //DTOを作成するコンストラクタ
    public HorseRaceHistoryResponse(
            LocalDate raceDate,
            String placeName,
            Integer raceNumber,
            Integer distance,
            Integer popularRank,
            Integer resultRank) {

        this.raceDate = raceDate;
        this.placeName = placeName;
        this.raceNumber = raceNumber;
        this.distance = distance;
        this.popularRank = popularRank;
        this.resultRank = resultRank;
    }

    public LocalDate getRaceDate() {
        return raceDate;
    }

    public String getPlaceName() {
        return placeName;
    }

    public Integer getRaceNumber() {
        return raceNumber;
    }

    public Integer getDistance() {
        return distance;
    }

    public Integer getPopularRank() {
        return popularRank;
    }

    public Integer getResultRank() {
        return resultRank;
    }
}
