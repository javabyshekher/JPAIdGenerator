package in.ashokit.app.generator;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;

import java.util.UUID;

public class ProductIDGenerator implements IdentifierGenerator {
    @Override
    public Object generate(SharedSessionContractImplementor sharedSessionContractImplementor, Object o) {
        String randomStringOf5Chars = UUID.randomUUID().toString().substring(0,5);

        return "prd-" + randomStringOf5Chars;
    }
}
