package rs.raf.sk.user_service.service.implementation;

import org.springframework.stereotype.Service;
import rs.raf.sk.user_service.models.Language;
import rs.raf.sk.user_service.repository.LanguageRepository;
import rs.raf.sk.user_service.service.LanguageService;

import java.util.List;

@Service
public class LanguageServiceImplementation implements LanguageService {
    private final LanguageRepository languageRepository;

    public LanguageServiceImplementation(LanguageRepository languageRepository){
        this.languageRepository = languageRepository;
    }

    @Override
    public List<Language> findAllLanguages() {
        return languageRepository.findAll();
    }

    @Override
    public Language createLanguage(Language lang) {
        return languageRepository.save(lang);
    }
}
