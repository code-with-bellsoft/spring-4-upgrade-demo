package dev.cyberjar.migrationdemo;

import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ser.std.StdSerializer;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CreditSerializer extends StdSerializer<BigDecimal> {

    public CreditSerializer() {
        super(BigDecimal.class);
    }

    @Override
    public void serialize(
            BigDecimal value,
            JsonGenerator generator,
            SerializationContext context) {

        String formatted =
                value.setScale(2, RoundingMode.HALF_UP)
                        .toPlainString();

        generator.writeString(formatted + " cr");
    }
}