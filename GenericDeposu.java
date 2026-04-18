package repository;

import model.TemelVarlik;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Generic Sınıf Tanımı <T>
public class GenericDeposu<T extends TemelVarlik> {

    private List<T> items;
    private Map<Integer, T> itemMap;

    public T getById(int id) {
        return itemMap.get(id);
    }


    public GenericDeposu() {
        this.items = new ArrayList<>();
        this.itemMap = new HashMap<>();
    }

    // Generic Metot: Ekleme
    public void add(T item) {
        items.add(item);
        itemMap.put(item.getId(), item);
    }

    // Generic Metot: Silme
    public boolean remove(int id) {
        if (itemMap.containsKey(id)) {
            T item = itemMap.get(id);
            items.remove(item);
            itemMap.remove(id);
            return true;
        }
        return false;
    }

    public T findById(int id) {
        return itemMap.get(id);
    }

    public List<T> getAll() {
        return items;
    }

    // Wildcard kullanımı
    public void printInfo(List<? extends TemelVarlik> list) {
        for (TemelVarlik entity : list) {
            System.out.println(entity.getDetails());
        }
    }
}