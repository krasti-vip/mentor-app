package ru.mentor.app;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ContextConfiguration;

@SpringBootTest
@ActiveProfiles("test")
@ContextConfiguration(classes = MentorAppApplicationTests.class)
class MentorAppApplicationTests {

	@Test
	void contextLoads() {
	}
}
