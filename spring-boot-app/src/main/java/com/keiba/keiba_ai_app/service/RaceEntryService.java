package com.keiba.keiba_ai_app.service;

import java.util.List;
import java.util.OptionalDouble;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.keiba.keiba_ai_app.dto.HorseRaceHistoryResponse;
import com.keiba.keiba_ai_app.entity.RaceEntry;
import com.keiba.keiba_ai_app.repository.RaceEntryRepository;

//レース出走履歴を扱うService。
@Service
public class RaceEntryService {

    //出走履歴を取得するRepository
    private final RaceEntryRepository raceEntryRepository;

    //コンストラクタインジェクション
    public RaceEntryService(RaceEntryRepository raceEntryRepository) {
        this.raceEntryRepository = raceEntryRepository;
    }

    //指定した馬の直近5レースを取得する。
    public List<HorseRaceHistoryResponse> findLatestFiveRaces(String horseName) {
            // 指定した馬の履歴を新しい順で最大5件取得する
            List<RaceEntry> entries = raceEntryRepository
                .findByHorse_HorseNameOrderByRace_RaceDateDesc(horseName,PageRequest.of(0, 5));

            //Entityを画面表示・API返却用DTOへ変換する
            return entries.stream()
                .map(entry -> new HorseRaceHistoryResponse(
                    entry.getRace().getRaceDate(),
                    entry.getRace().getPlaceName(),
                    entry.getRace().getRaceNumber(),
                    entry.getRace().getDistance(),
                    entry.getPopularRank(),
                    entry.getResultRank()))
                .toList();
    }

    //指定馬の直近5走における平均人気順位を計算する
    public Double calculateRecentFiveAveragePopularRank(String horseName) {
        //開催日の新しい順で、最大5件取得する
        List<RaceEntry> entries = raceEntryRepository
                        .findByHorse_HorseNameOrderByRace_RaceDateDesc(horseName,
                            PageRequest.of(0, 5));
        //人気順位が存在するレースだけで平均を計算する
        OptionalDouble average = entries.stream()
                .map(RaceEntry::getPopularRank)
                .filter(rank -> rank != null)
                .mapToInt(Integer::intValue)
                .average();
        // 履歴がない場合は不自然な0.0ではなくnullを返す
        return average.isPresent()
                ? average.getAsDouble()
                : null;
    }

    //指定馬の、今回と同じ距離における過去平均着順を計算する。
    public Double calculateDistanceAverageRank(String horseName,Integer distance) {
        // 指定馬が同じ距離を走った過去データを取得する
        List<RaceEntry> entries = raceEntryRepository
                        .findByHorse_HorseNameAndRace_Distance(horseName,distance);
        //確定着順が存在するレースだけで平均を計算する
        OptionalDouble average = entries.stream()
                .map(RaceEntry::getResultRank)
                .filter(rank -> rank != null)
                .mapToInt(Integer::intValue)
                .average();
        //同距離経験がない場合はnullを返す
        return average.isPresent()
                ? average.getAsDouble()
                : null;
    }
}
