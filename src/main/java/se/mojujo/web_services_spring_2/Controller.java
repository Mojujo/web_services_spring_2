package se.mojujo.web_services_spring_2;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class Controller {
    List<Person> personList = new ArrayList<>(Arrays.asList(
            new Person(0, "Benny"),
            new Person(1, "Stefan"),
            new Person(2, "Leffe"),
            new Person(3, "Johan"),
            new Person(4, "Olaf")
    ));

    @GetMapping(value = "/persons")
    public void getPersons() {
        for (Person person : personList) {
            System.out.println(person);
        }
    }

    @GetMapping(value = "/persons/{id}")
    public void getPerson(@PathVariable("id") int id) {
        System.out.println(personList.get(id));

        for (Person person : personList) {
            if (person.id() == id) {
                System.out.println(person);
            }
        }
    }

    @PostMapping(value = "/persons")
    public void createPerson() {
        personList.add(new Person(personList.size(), "Debugging"));
    }

    @DeleteMapping("/persons/delete/{id}")
    public Person deletePerson(@PathVariable("id") int id) {
        for (Person person : personList) {
            if (person.id() == id) {
                return personList.remove(id);
            }
        }
        return null;
    }
}
