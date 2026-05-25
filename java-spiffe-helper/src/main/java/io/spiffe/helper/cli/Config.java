package io.spiffe.helper.cli;

import io.spiffe.helper.exception.RunnerException;
import io.spiffe.helper.keystore.KeyStoreHelper.KeyStoreOptions;
import io.spiffe.helper.keystore.KeyStoreType;
import org.apache.commons.cli.*;
import org.apache.commons.lang3.StringUtils;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

class Config {

    private static final String DEFAULT_CONFIG_FILENAME = "conf/java-spiffe-helper.properties";

    static final Option CONFIG_FILE_OPTION = Option.builder("c").longOpt("config").hasArg(true).required(false).build();

    private Config() {
    }

    static Properties parseConfigFileProperties(final Path configFilePath) throws RunnerException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String getCliConfigOption(final String... args) throws ParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String getDefaultConfigPath() {
        return Paths.get(System.getProperty("user.dir"), DEFAULT_CONFIG_FILENAME).toString();
    }

    static KeyStoreOptions createKeyStoreOptions(Properties properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String getProperty(Properties properties, String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
