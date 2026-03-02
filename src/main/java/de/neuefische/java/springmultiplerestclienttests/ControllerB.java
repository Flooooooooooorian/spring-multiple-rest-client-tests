package de.neuefische.java.springmultiplerestclienttests;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/b")
@RequiredArgsConstructor
public class ControllerB {
    private final ServiceB serviceB;

    @GetMapping
    public String getA() {
        return serviceB.getData();
    }
}
