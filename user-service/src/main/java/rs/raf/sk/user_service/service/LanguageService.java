package rs.raf.sk.user_service.service;

import org.springframework.stereotype.Service;
import rs.raf.sk.user_service.models.Language;

import java.util.List;


public interface LanguageService {
    List<Language> findAllLanguages();
    Language createLanguage(Language lang);

}
