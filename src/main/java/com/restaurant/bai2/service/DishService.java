package com.restaurant.bai2.service;

import com.restaurant.bai2.model.Dish;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;
import java.util.Collections;

@Service
public class DishService {

    public List<Dish> getAllDishes() {
        // Mock data giả lập DB
        return Arrays.asList(
                new Dish(1, "Súp Vi Cá", 150000.0, true),
                new Dish(2, "Cua Hoàng Đế Hấp", 1250000.0, false), // Hết hàng
                new Dish(3, "Bò Wagyu Nướng Đá", 850000.0, true),
                new Dish(4, "Salad Cá Hồi", 120000.0, false)       // Hết hàng
        );

        // ĐỂ TEST BẪY DỮ LIỆU: Hãy comment đoạn return trên và mở comment đoạn dưới
        // return Collections.emptyList();
    }
}