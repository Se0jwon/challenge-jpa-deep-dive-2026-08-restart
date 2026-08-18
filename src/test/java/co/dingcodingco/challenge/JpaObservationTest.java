package co.dingcodingco.challenge;

import static org.assertj.core.api.Assertions.assertThat;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
class JpaObservationTest {
    @Autowired
    private EntityManager entityManager;

    @Autowired
    private EntityManagerFactory entityManagerFactory;

    @Test
    void recordsExecutedSqlAndPreparedStatementCount() {
        JpaObservation observation = new JpaObservation(entityManagerFactory);
        observation.reset();

        entityManager.persist(new Todo("SQL 관측 기준선"));
        entityManager.flush();

        assertThat(observation.preparedStatementCount()).isPositive();
        assertThat(observation.statements())
            .anyMatch(sql -> sql.toLowerCase().startsWith("insert into todo"));
    }
}
