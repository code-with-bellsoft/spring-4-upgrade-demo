package dev.cyberjar.migrationdemo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DataFragmentRepository
        extends JpaRepository<DataFragment, Long> {
}
