package org.example;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TodoList {
    private final List<String> items = new ArrayList<>();
    public void add(String item) {
        if (item != null) {
            item = item.trim();
            if (!item.isEmpty()) {
                items.add(item);
            }
        }
    }

    public boolean remove(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
            return true;
        }
        return false;
    }

    public List<String> getAll() {
        return new ArrayList<>(items);
    }

    public int size() {
        return items.size();
    }

    public boolean clear(){
        if (!items.isEmpty()){
            items.clear();
            return true;
        }
        return  false;
    }

    public boolean done(int index) {
        if (index < 0 || index >= items.size()) {
            return false;
        }

        String task = items.get(index);

        if (task.startsWith("Completed| ")) {
            return false;
        }

        items.set(index, "Completed| " + task);
        return true;
    }

    public void search(String searchText){
        String regex = "[\\p{L}\\d,. ]+";
        boolean found = false;
        if (searchText.matches(regex)){
            for (int i = 0; i < items.size(); i++) {
                if (items.get(i).toLowerCase().contains(searchText.toLowerCase())){
                    found = true;
                    System.out.println("Task number: " + i + " Task: " + items.get(i));
                }
            }
            if (!found) {System.out.println("No matches found");}
        }
        else {
            System.out.println("Unacceptable symbol");
        }
    }
}