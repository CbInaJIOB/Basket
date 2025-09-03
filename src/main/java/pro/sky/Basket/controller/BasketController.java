package pro.sky.Basket.controller;

import org.springframework.web.bind.annotation.*;
import pro.sky.Basket.service.BasketService;

import java.util.List;

@RestController
@RequestMapping(path = "/store/order", method = {RequestMethod.GET, RequestMethod.POST})
public class BasketController {
    private final BasketService basketService;

    public BasketController(BasketService basketService) {
        this.basketService = basketService;
    }

    @PostMapping("/add")
    public String addItems(@RequestParam List<Integer> item) {
        basketService.addItems(item);
        return "Товар с индексом " + item.toString() + "добавлен";
    }

    @GetMapping("/get")
    public List<Integer> getItems() {
        return basketService.getItems();
    }
}
