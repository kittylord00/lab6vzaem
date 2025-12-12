package org.example.demo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CollectionAddressBook implements AddressBook {

    private ObservableList<Person> personList = FXCollections.observableArrayList();

    @Override
    public void add(Person person) {
        personList.add(person);
    }

    @Override
    public void update(Person person) {
        int index = personList.indexOf(person);
        if (index >= 0) {
            personList.set(index, person);
        }
    }

    @Override
    public void delete(Person person) {
        personList.remove(person);
    }

    public ObservableList<Person> getPersonList() {
        return personList;
    }

    public void print() {
        System.out.println("Список записів:");
        int number = 0;
        for (Person person : personList) {
            number++;
            System.out.println(number + ") ПІП: " + person.getPip() + "; Телефон: " + person.getPhone());

        }
    }

    public void fillTestData() {
        personList.add(new Person("Rostyslav", "0668665340"));
        personList.add(new Person("Halyna", "0973066179"));
        personList.add(new Person("Oleh", "0997752649"));
    }
}
