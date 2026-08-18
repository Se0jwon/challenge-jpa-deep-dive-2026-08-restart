package co.dingcodingco.challenge;

import jakarta.persistence.EntityManagerFactory;
import java.util.List;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;

public final class JpaObservation {
    private final Statistics statistics;

    public JpaObservation(EntityManagerFactory entityManagerFactory) {
        this.statistics = entityManagerFactory.unwrap(SessionFactory.class).getStatistics();
    }

    public void reset() {
        statistics.clear();
        SqlCaptureInspector.clear();
    }

    public long preparedStatementCount() {
        return statistics.getPrepareStatementCount();
    }

    public List<String> statements() {
        return SqlCaptureInspector.statements();
    }
}
