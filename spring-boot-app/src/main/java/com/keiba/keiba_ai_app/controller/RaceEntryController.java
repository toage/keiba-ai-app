package com.keiba.keiba_ai_app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.keiba.keiba_ai_app.dto.HorseRaceHistoryResponse;
import com.keiba.keiba_ai_app.service.RaceEntryService;

//レース出走履歴を取得するController
@RestController
@RequestMapping("/api/race-entries")
public class RaceEntryController {

    //出走履歴を扱うService
    private final RaceEntryService raceEntryService;

    //コンストラクタインジェクション。
    public RaceEntryController(RaceEntryService raceEntryService) {
        this.raceEntryService = raceEntryService;
        }

    //指定した馬の直近5レースを取得する
    @GetMapping("/history")
    public List<HorseRaceHistoryResponse> findHistory(
            @RequestParam("name") String name) {
                return raceEntryService.findLatestFiveRaces(name);
            }
    //指定した馬の、指定距離での平均着順を返す
    @GetMapping("/distance-average")
    public Double calculateDistanceAverageRank(
        @RequestParam("name") String name,
        @RequestParam("distance") Integer distance) {
            return raceEntryService.calculateDistanceAverageRank(
            name,
            distance);
        }
}
