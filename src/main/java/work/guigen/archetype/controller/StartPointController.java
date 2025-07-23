package work.guigen.archetype.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.Map;

@RestController
public class StartPointController {

    @GetMapping("/api/sp")
    public Object sp() {
        return "Start Point";
    }

    @GetMapping("/api/sp2")
    public Object sp2() {
        return Map.of(
                "message", "Start Point"
        );
    }

    @GetMapping("/api/sp3")
    public Object sp3() {
        return new Date();
    }

}
