package com.keiba.keiba_ai_app.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.keiba.keiba_ai_app.entity.Horse;

import java.util.List;
import java.util.Optional;

//馬マスタを操作するRepository
public interface HorseRepository
        extends JpaRepository<Horse, String> {

    //馬名が完全一致する馬を1頭取得する
    Optional<Horse> findFirstByHorseNameOrderByBirthDateDesc(String horseName);

    //入力された文字を含む馬を検索する。
    List<Horse> findByHorseNameContainingIgnoreCase(String horseName);
}
