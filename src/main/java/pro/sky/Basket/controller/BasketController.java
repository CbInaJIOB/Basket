package pro.sky.Basket.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pro.sky.Basket.service.BasketService;

import java.util.List;

@RestController
@RequestMapping("/store/order")
public class BasketController {
    private final BasketService basketService;

    public BasketController(BasketService basketService) {
        this.basketService = basketService;
    }

    @GetMapping("/add")
    public String addItems(@RequestParam List<Integer> item) {
        basketService.addItems(item);
        return "Товар с индексом " + item.toString() + "добавлен";
    }

    @GetMapping("/get")
    public List<Integer> getItems() {
        return basketService.getItems();
    }
}
