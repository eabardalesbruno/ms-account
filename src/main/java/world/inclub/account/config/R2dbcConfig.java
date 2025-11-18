package world.inclub.account.config;

import io.r2dbc.spi.ConnectionFactories;
import io.r2dbc.spi.ConnectionFactory;
import io.r2dbc.spi.ConnectionFactoryOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.r2dbc.config.AbstractR2dbcConfiguration;
import org.springframework.data.r2dbc.convert.R2dbcCustomConversions;
import org.springframework.lang.NonNull;
import org.springframework.r2dbc.connection.init.ConnectionFactoryInitializer;

import java.util.ArrayList;
import java.util.List;

import static io.r2dbc.spi.ConnectionFactoryOptions.*;

@Configuration
public class R2dbcConfig extends AbstractR2dbcConfiguration {

    @Value("${spring.r2dbc.driver}")
    private String dbDriver;

    @Value("${spring.r2dbc.host}")
    private String dbHost;

    @Value("${spring.r2dbc.port}")
    private Integer dbPort;

    @Value("${spring.r2dbc.database}")
    private String dbDatabase;

    @Value("${spring.r2dbc.username}")
    private String dbUsername;

    @Value("${spring.r2dbc.password}")
    private String dbPassword;

    @Override
    @Bean
    @NonNull
    public R2dbcCustomConversions r2dbcCustomConversions() {
        List<Object> converters = new ArrayList<>();
        converters.add(new DateTimeConverter());
        return new R2dbcCustomConversions(getStoreConversions(), converters);
    }

    @Bean
    @Override
    @NonNull
    public ConnectionFactory connectionFactory() {
        return ConnectionFactories.get(ConnectionFactoryOptions.builder()
            .option(DRIVER, dbDriver)
            .option(HOST, dbHost)
            .option(PORT, dbPort)
            .option(DATABASE, dbDatabase)
            .option(USER, dbUsername)
            .option(PASSWORD, dbPassword)
            .build());
    }

    @Bean
    ConnectionFactoryInitializer initializer(ConnectionFactory connectionFactory) {
        ConnectionFactoryInitializer initializer = new ConnectionFactoryInitializer();
        initializer.setConnectionFactory(connectionFactory);
        return initializer;
    }
}
