package com.example.project28082;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@CrossOrigin(origins = {
        "http:/localhost:5500",
        "http://127.0.0.1:5500"
})
public class BackendController
{
    @GetMapping("/details")
    public String getDetails()
    {
        return "Vanakam da Mapla from -port8082";
    }
}

