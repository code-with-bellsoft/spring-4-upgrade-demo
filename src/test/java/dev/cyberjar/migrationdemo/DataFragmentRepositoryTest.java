package dev.cyberjar.migrationdemo;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class DataFragmentRepositoryTest {

    @Autowired
    private DataFragmentRepository repository;

    @Test
    void loadsFragmentsInsertedByFlyway() {

        var fragments = repository.findAll();

        assertThat(fragments)
                .extracting(DataFragment::getLabel)
                .contains(
                        "Transit Grid Snapshot",
                        "Atmospheric Sensor Log",
                        "Encrypted Broadcast Fragment"
                );
    }
}
