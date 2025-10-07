package com.example.autogv;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CarController {

    private final CarRepository carRepository;

    public CarController(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    // Página inicial -> Catálogo
    @GetMapping("/")
    public String catalogo(Model model) {
        model.addAttribute("carros", carRepository.findAll());
        return "index";
    }

    // Formulário para adicionar carro
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("car", new Car());
        return "add";
    }

    // Salvar carro novo
    @PostMapping("/add")
    public String addCar(@ModelAttribute Car car) {
        carRepository.save(car);
        return "redirect:/";
    }

    // Excluir carro por ID
    @GetMapping("/delete/{id}")
    public String deleteCar(@PathVariable Long id) {
        carRepository.deleteById(id);
        return "redirect:/";
    }
}
