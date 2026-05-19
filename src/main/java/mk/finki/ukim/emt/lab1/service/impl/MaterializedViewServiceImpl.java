package mk.finki.ukim.emt.lab1.service.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import mk.finki.ukim.emt.lab1.service.MaterializedViewService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class MaterializedViewServiceImpl implements MaterializedViewService {

    private static final Logger log = LoggerFactory.getLogger(MaterializedViewServiceImpl.class);

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    @Scheduled(fixedRateString = "${app.materialized-view.refresh-ms:60000}")
    public void refreshStatsView() {
        entityManager
                .createNativeQuery("REFRESH MATERIALIZED VIEW accommodation_stats_mv")
                .executeUpdate();

        log.info("Materialized view accommodation_stats_mv refreshed successfully.");
    }
}