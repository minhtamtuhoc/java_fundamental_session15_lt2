package service;

import model.Subject;

import java.util.ArrayList;
import java.util.List;

public class SubjectManager<T> {

    private List<T> list = new ArrayList<>();

    public void addSubject(T s) {
        list.add(s);
    }

    public List<T> getAll() {
        return list;
    }

    public boolean removeSubject(String code) {

        for (T item : list) {
            Subject s = (Subject) item;
            if (s.getCode().equals(code)) {
                list.remove(item);
                return true;
            }
        }
        return false;
    }

    public T findByName(String name) {
        for (T item : list) {
            Subject s = (Subject) item;
            if (s.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    public void filterByCredits(int min) {
        boolean found = false;

        for (T item : list) {
            Subject s = (Subject) item;
            if (s.getCredits() > min) {
                System.out.println(s);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có môn học phù hợp");
        }
    }
}
