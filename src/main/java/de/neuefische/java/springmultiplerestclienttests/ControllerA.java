package de.neuefische.java.springmultiplerestclienttests;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/a")
@RequiredArgsConstructor
public class ControllerA {
    private final ServiceA serviceA;

    @GetMapping
    public String getA() {
        return serviceA.getData();
    }
}
