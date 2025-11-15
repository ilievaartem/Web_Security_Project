package com.ilievaartem.gamemarket;

import com.ilievaartem.gamemarket.model.Game;
import com.ilievaartem.gamemarket.repository.GameRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class GameMarketplaceApplicationTests {

	@Autowired
	private GameRepository gameRepository;

	@Test
	void contextLoads() {}

	@Test
	void auditingFieldsAreSetOnSave() {
		Game game = new Game("Test Game", "PC", 9.99, "Tester");
		Game saved = gameRepository.save(game);
		assertThat(saved.getCreatedAt()).isNotNull();
		assertThat(saved.getUpdatedAt()).isNotNull();
		// createdBy will be 'system' since test runs without authentication
		assertThat(saved.getCreatedBy()).isEqualTo("system");
		assertThat(saved.getUpdatedBy()).isEqualTo("system");
	}
}
