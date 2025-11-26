package pl.kacper.people.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pl.kacper.people.model.Person;
import pl.kacper.people.service.PersonService;

@Controller
public class PersonController {

    private final PersonService service;

    public PersonController(PersonService service) {
        this.service = service;
    }

    // przekierowanie z "/" na listę osób
    @GetMapping("/")
    public String home() {
        return "redirect:/people";
    }

    // lista osób
    @GetMapping("/people")
    public String list(Model model) {
        model.addAttribute("people", service.getPeople());
        return "people-list";
    }

    // pojedyncza osoba po indeksie
    @GetMapping("/people/{index}")
    public String one(@PathVariable int index, Model model) {
        model.addAttribute("person", service.getPerson(index));
        model.addAttribute("index", index);
        return "person-details";
    }

    // formularz dodawania
    @GetMapping("/people/new")
    public String newPersonForm(Model model) {
        model.addAttribute("person", new Person());
        return "person-form";
    }

    // obsługa POST z formularza
    @PostMapping("/people")
    public String create(@ModelAttribute Person person) {
        service.addPerson(person);
        return "redirect:/people";
    }
}
