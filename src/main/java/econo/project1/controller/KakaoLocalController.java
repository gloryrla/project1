package econo.project1.controller;

import econo.project1.dto.KakaoLocalResponseDto;
import econo.project1.service.KakaoLocalService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Slf4j
@Controller
@RequiredArgsConstructor
public class KakaoLocalController {

    private final KakaoLocalService kakaoLocalService;

    @GetMapping("/restaurant/list")
    public String list(@RequestParam(required = false) String menu, Model model) {
        log.info("menu = {}",  menu);
        if (menu != null && !menu.isBlank()) {
            KakaoLocalResponseDto restaurantList = kakaoLocalService.getRestaurantList(menu);
            model.addAttribute("restaurantList", restaurantList);
            return "restaurant/list";

        }


        return "restaurant/search";
    }


}
