package io.github.thomasaqx.flow;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class AccountTableTests {

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Test
    void fillsIdAndCreatedAtByDefault() {
        Map<String, Object> row = jdbcTemplate.queryForMap(
                "INSERT INTO account (name) VALUES (?) RETURNING id, created_at",
                "Nubank");

        assertThat(row.get("id")).isInstanceOf(UUID.class);
        assertThat(row.get("created_at")).isNotNull();
    }

    @Test
    void rejectsAccountWithoutName() {
        assertThatThrownBy(() -> jdbcTemplate.update(
                "INSERT INTO account (name) VALUES (?)", (Object) null))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}


