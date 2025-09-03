package pro.sky.Basket.service;

import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;
import pro.sky.Basket.model.Basket;

import java.util.List;

@Service
@SessionScope
public class BasketServiceImpl implements BasketService {

    private final Basket basket;

    public BasketServiceImpl() {
        this.basket = new Basket();
    }

    @Override
    public void addItems(List<Integer> item) {
        basket.addItems(item);

    }

    @Override
    public List<Integer> getItems() {
        return basket.getItems();
    }

}
