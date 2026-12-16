package io.github.thomasaqx.flow;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class ModularityTests {

    // reads the packages starting from the main class and discovers the modules
    ApplicationModules modules = ApplicationModules.of(FlowApplication.class);

    @Test
    void verifiesModuleBoundaries() {
        // fails if a module uses the internal parts of another
        modules.verify();
    }

    @Test
    void printsModules() {
        // displays in the console the modules that Modulith has found
        modules.forEach(System.out::println);
    }
}