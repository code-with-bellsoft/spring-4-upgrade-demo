package dev.cyberjar.migrationdemo;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;

import java.io.IOException;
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
            SerializerProvider provider)
            throws IOException {

        String formatted =
                value.setScale(2, RoundingMode.HALF_UP)
                        .toPlainString();

        generator.writeString(formatted + " cr");
    }
}