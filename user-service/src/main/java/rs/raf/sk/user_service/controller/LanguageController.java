package rs.raf.sk.user_service.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import rs.raf.sk.user_service.models.Language;
import rs.raf.sk.user_service.service.LanguageService;

import java.util.List;

@RestController
@RequestMapping("/language")
public class LanguageController {
    private final LanguageService languageService;

    public LanguageController(LanguageService languageService){
        this.languageService = languageService;
    }


    @GetMapping
    public ResponseEntity<List<Language>> getAllLanguages(){
        return new ResponseEntity<>(languageService.findAllLanguages(), HttpStatus.OK);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Language> createLanguage(@RequestBody @Valid Language lang){
        return new ResponseEntity<>(languageService.createLanguage(lang), HttpStatus.CREATED);
    }


}
