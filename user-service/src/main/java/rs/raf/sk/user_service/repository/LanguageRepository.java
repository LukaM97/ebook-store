package rs.raf.sk.user_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rs.raf.sk.user_service.models.Language;

@Repository
public interface LanguageRepository extends JpaRepository<Language, Long> {
}
