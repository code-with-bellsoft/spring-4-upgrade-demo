package dev.cyberjar.migrationdemo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class DataFragmentService {

    private final DataFragmentRepository repository;

    public DataFragmentService(DataFragmentRepository repository) {
        this.repository = repository;
    }

    public List<DataFragment> findAll() {
        return repository.findAll();
    }

    public Optional<DataFragment> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public DataFragment create(
            String label,
            String sourceNode,
            BigDecimal accessFee,
            LocalDate capturedAt) {

        BigDecimal normalizedFee =
                accessFee.setScale(2, RoundingMode.HALF_UP);

        DataFragment fragment = new DataFragment(
                label,
                sourceNode,
                normalizedFee,
                capturedAt
        );

        return repository.save(fragment);
    }
}