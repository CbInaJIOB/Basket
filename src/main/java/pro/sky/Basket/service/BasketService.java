package pro.sky.Basket.service;

import java.util.List;

public interface BasketService {
    void addItems(List<Integer> item);

    List<Integer> getItems();
}
