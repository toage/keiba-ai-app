package com.keiba.keiba_ai_app.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.keiba.keiba_ai_app.entity.RaceEntry;

//レース出走情報を操作するRepository
public interface RaceEntryRepository
        extends JpaRepository<RaceEntry, Long> {

    //指定した馬の出走履歴を開催日の新しい順で直近数件取得する
    List<RaceEntry> findByHorse_HorseNameOrderByRace_RaceDateDesc(
            String horseName,
            Pageable pageable);

    //指定した馬の、指定距離での過去成績を取得する。
    List<RaceEntry> findByHorse_HorseNameAndRace_Distance(
            String horseName,
            Integer distance);
}
