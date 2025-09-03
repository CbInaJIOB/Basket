package pro.sky.Basket.model;

import java.util.ArrayList;
import java.util.List;

public class Basket {

    private List<Integer> items;

    public Basket() {
        this.items = new ArrayList<>();
    }

    public void addItems(List<Integer> item) {
        items.addAll(item);
    }

    public List<Integer> getItems() {
        return new ArrayList<>(items);
    }

}



