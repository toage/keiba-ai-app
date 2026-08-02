package com.keiba.keiba_ai_app.dto;

//予測対象となる馬1頭分の入力情報。
public class HorsePredictionInput {

    //予測対象の馬名
    private String horseName;

    //JSON変換などで使用する引数なしコンストラクタ
    public HorsePredictionInput() {
    }

    //馬名を取得する
    public String getHorseName() {
        return horseName;
    }

    //馬名を設定する
    public void setHorseName(String horseName) {
        this.horseName = horseName;
    }
}
