package $componentPackageName

import marytts.config.*
import org.testng.annotations.*

class ${componentName}ConfigTest {

    ${componentName}Config config

    @BeforeMethod
    void setup() {
        config = new ${componentName}Config()
    }

    @Test
    public void isNotMainConfig() {
        assert config.isMainConfig() == false
    }

    @Test
    public void testConfigBaseClass() {
        assert config instanceof $componentConfigBaseClass
    }

    @Test
    public void canGetProperties() {
${componentConfig.collect { key, value ->
    if (value instanceof List)
        "        assert config.properties.'$key" + ".list'.tokenize().containsAll(" + value.inspect() + ")"
    else
        "        assert config.properties.'$key' == '$value'"
}.join('\n')
        }
    }
}
