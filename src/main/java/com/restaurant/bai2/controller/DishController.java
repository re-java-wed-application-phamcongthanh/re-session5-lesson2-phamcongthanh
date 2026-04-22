package com.restaurant.bai2.controller;

import com.restaurant.bai2.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
// Khai báo đường dẫn gốc cho toàn bộ Controller theo đúng yêu cầu
@RequestMapping("/bai2")
public class DishController {

    @Autowired
    private DishService dishService;

    @GetMapping("/dishes")
    public String listDishes(Model model) {
        // Đẩy dữ liệu sang View
        model.addAttribute("dishes", dishService.getAllDishes());

        // Trả về view trong thư mục templates/bai2/dish-list.html
        return "bai2/dish-list";
    }
}