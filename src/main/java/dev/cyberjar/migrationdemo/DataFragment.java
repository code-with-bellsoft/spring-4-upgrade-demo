package dev.cyberjar.migrationdemo;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "data_fragments")
public class DataFragment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String label;

    @Column(name = "source_node", nullable = false)
    private String sourceNode;

    @Column(name = "access_fee", nullable = false, precision = 10, scale = 2)
    private BigDecimal accessFee;

    @Column(name = "captured_at", nullable = false)
    private LocalDate capturedAt;

    protected DataFragment() {
    }

    public DataFragment(
            String label,
            String sourceNode,
            BigDecimal accessFee,
            LocalDate capturedAt) {

        this.label = label;
        this.sourceNode = sourceNode;
        this.accessFee = accessFee;
        this.capturedAt = capturedAt;
    }

    public DataFragment(
            Long id,
            String label,
            String sourceNode,
            BigDecimal accessFee,
            LocalDate capturedAt) {

        this.id = id;
        this.label = label;
        this.sourceNode = sourceNode;
        this.accessFee = accessFee;
        this.capturedAt = capturedAt;
    }

    public Long getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public String getSourceNode() {
        return sourceNode;
    }

    public BigDecimal getAccessFee() {
        return accessFee;
    }

    public LocalDate getCapturedAt() {
        return capturedAt;
    }
}
