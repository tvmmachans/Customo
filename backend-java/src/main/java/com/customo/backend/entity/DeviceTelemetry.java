package com.customo.backend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "device_telemetry")
public class DeviceTelemetry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "device_id", nullable = false)
    private Device device;

    @Column(name = "parameter_name", nullable = false)
    private String parameterName;

    @Column(name = "parameter_value", precision = 10, scale = 2)
    private BigDecimal parameterValue;

    @Column(nullable = false)
    private Instant timestamp = Instant.now();

    // Constructors
    public DeviceTelemetry() {}

    public DeviceTelemetry(Device device, String parameterName, BigDecimal parameterValue) {
        this.device = device;
        this.parameterName = parameterName;
        this.parameterValue = parameterValue;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Device getDevice() { return device; }
    public void setDevice(Device device) { this.device = device; }

    public String getParameterName() { return parameterName; }
    public void setParameterName(String parameterName) { this.parameterName = parameterName; }

    public BigDecimal getParameterValue() { return parameterValue; }
    public void setParameterValue(BigDecimal parameterValue) { this.parameterValue = parameterValue; }

    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
