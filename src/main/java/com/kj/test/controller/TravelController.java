package com.kj.test.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.kj.test.domain.Travel;
import com.kj.test.mapper.TravelMapper;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/travel") // 화면 경로는 /travel 로 시작
@RequiredArgsConstructor
public class TravelController {

    private final TravelMapper travelMapper;

    // 목록
    @GetMapping
    public String list(Model model) {
        List<Travel> travels = travelMapper.findAll();
        model.addAttribute("travels", travels);
        return "travel/list";
    }

    // 등록 폼
    @GetMapping("/new")
    public String createForm(Model model) {
        Travel travel = new Travel();
        travel.setTravelerCount(1);
        travel.setSeatClass("ECONOMY");
        model.addAttribute("travel", travel);
        model.addAttribute("mode", "create");
        return "travel/form";
    }

    // 등록 처리 (HTML form → POST)
    @PostMapping
    public String createSubmit(@ModelAttribute Travel travel,
                               @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate departureDate,
                               @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate returnDate) {
        travel.setDepartureDate(departureDate);
        travel.setReturnDate(returnDate);
        if (travel.getTravelerCount() == null) travel.setTravelerCount(1);
        if (travel.getSeatClass() == null) travel.setSeatClass("ECONOMY");
        travelMapper.insert(travel);
        return "redirect:/travel/" + travel.getId();
    }

    // 상세
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("travel", travelMapper.findById(id));
        return "travel/detail";
    }

    // 수정 폼
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("travel", travelMapper.findById(id));
        model.addAttribute("mode", "edit");
        return "travel/form";
    }

    // 수정 처리 (HTML form은 PUT이 안 되므로 POST + HiddenHttpMethodFilter 사용)
    @PostMapping("/{id}")
    public String updateSubmit(@PathVariable Long id,
                               @ModelAttribute Travel travel,
                               @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate departureDate,
                               @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate returnDate) {
        travel.setId(id);
        travel.setDepartureDate(departureDate);
        travel.setReturnDate(returnDate);
        travelMapper.update(travel);
        return "redirect:/travel/" + id;
    }

    // 삭제 (폼에서 POST로 호출)
    @PostMapping("/{id}/delete")
    public String deleteSubmit(@PathVariable Long id) {
        travelMapper.delete(id);
        return "redirect:/travel";
    }

    // (선택) 목록 화면에서 필터 검색
    @GetMapping("/search")
    public String search(@RequestParam(required=false) String departure,
                         @RequestParam(required=false) String arrival,
                         @RequestParam(required=false) String seatClass,
                         @RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate startDate,
                         @RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate endDate,
                         Model model) {
        model.addAttribute("travels", travelMapper.search(departure, arrival, seatClass, startDate, endDate));
        model.addAttribute("qDeparture", departure);
        model.addAttribute("qArrival", arrival);
        model.addAttribute("qSeatClass", seatClass);
        model.addAttribute("qStartDate", startDate);
        model.addAttribute("qEndDate", endDate);
        return "travel/list";
    }
}


