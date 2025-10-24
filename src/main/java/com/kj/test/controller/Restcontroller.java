package com.kj.test.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kj.test.domain.Travel;
import com.kj.test.mapper.TravelMapper;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/travel")
@RequiredArgsConstructor
public class Restcontroller {
	
    private final TravelMapper travelMapper;

    // 목록
    @GetMapping
    public List<Travel> list() {
        return travelMapper.findAll();
    }

    // 단건 조회
    @GetMapping("/{id}")
    public Travel detail(@PathVariable Long id) {
        return travelMapper.findById(id);
    }

    // 조건 검색
    @GetMapping("/search")
    public List<Travel> search(
            @RequestParam(required = false) String departure,
            @RequestParam(required = false) String arrival,
            @RequestParam(required = false) String seatClass,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate
    ) {
        return travelMapper.search(departure, arrival, seatClass, startDate, endDate);
    }

    // 등록
    @PostMapping
    public Travel create(@RequestBody Travel travel) {
        if (travel.getTravelerCount() == null) travel.setTravelerCount(1);
        if (travel.getSeatClass() == null) travel.setSeatClass("ECONOMY");
        travelMapper.insert(travel);           // useGeneratedKeys 로 id 채워짐
        return travelMapper.findById(travel.getId());
    }

    // 수정
    @PutMapping("/{id}")
    public Travel update(@PathVariable Long id, @RequestBody Travel travel) {
        travel.setId(id);
        travelMapper.update(travel);
        return travelMapper.findById(id);
    }

    // 삭제
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        travelMapper.delete(id);
    }
}
