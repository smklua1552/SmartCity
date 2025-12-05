package com.samuel.smartcity.data;

import com.samuel.smartcity.model.Item;

import java.util.ArrayList;

public class ItemRepository {

    private static ItemRepository instance;
    private ArrayList<Item> lista = new ArrayList<>();

    public static ItemRepository getInstance() {
        if (instance == null) instance = new ItemRepository();
        return instance;
    }

    public void add(Item item) {
        lista.add(item);
    }

    public ArrayList<Item> getItens() {
        return lista;
    }
}
