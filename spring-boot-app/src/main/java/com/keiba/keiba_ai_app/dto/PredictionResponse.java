package com.keiba.keiba_ai_app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

//FastAPIから返ってくる予測結果。
public record PredictionResponse(

        //馬名
        @JsonProperty("horse_name")
        String horseName,

        //1着になる予測確率
        @JsonProperty("win_probability")
        Double winProbability

) {
}