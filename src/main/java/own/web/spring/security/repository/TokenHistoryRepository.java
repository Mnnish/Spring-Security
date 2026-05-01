package own.web.spring.security.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import own.web.spring.security.entity.TokenHistory;

@Repository
public interface TokenHistoryRepository extends JpaRepository<TokenHistory, Long> {
	TokenHistory findByToken(String token);

	List<TokenHistory> findByCreatedAtBeforeAndIsLogout(LocalDateTime dateTime, boolean status);

}