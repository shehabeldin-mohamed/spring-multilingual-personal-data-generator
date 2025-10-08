package com.spring.tpo06.Controller;

import com.spring.tpo06.Model.DataDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import com.spring.tpo06.Service.DataGeneratorService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class DataGeneratorController {
    private final DataGeneratorService dataGeneratorService;

    public DataGeneratorController(DataGeneratorService dataGeneratorService) {
        this.dataGeneratorService = dataGeneratorService;
    }

    @PostMapping("/MainPage")
    public String generateData(
            @RequestParam(required = false) Integer NumOfEntries,
            @RequestParam(required = false) String Language,
            @RequestParam(required = false) List<String> additionalFields,
            Model model) {

        if (NumOfEntries == null || Language == null || Language.isEmpty()) {
            model.addAttribute("error", "Please provide both number of entries and a valid language.");
            return "MainPage";
        }

        DataDTO data = dataGeneratorService.generate(
                NumOfEntries,
                Language,
                additionalFields != null ? additionalFields : new ArrayList<>()
        );

        model.addAttribute("data", data);

        if (data.getWarningMessage() != null) {
            model.addAttribute("error", data.getWarningMessage());
        }

        return "MainPage";
    }
}
