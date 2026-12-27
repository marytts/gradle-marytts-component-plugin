package de.dfki.mary

import org.gradle.testfixtures.ProjectBuilder
import org.testng.annotations.BeforeMethod
import org.testng.annotations.Test

class ComponentDataTest {

    ComponentData componentData

    @BeforeMethod
    void setUp() {
        def project = ProjectBuilder.builder().build()
        this.componentData = project.objects.newInstance(ComponentData)
    }

    @Test
    void 'Given name, When defaults are used, Then value is correct'() {
        def expected = 'MyComponent'
        def actual = componentData.name.get()
        assert expected == actual
    }

    @Test
    void 'Given name, When customized, Then value is correct'() {
        def expected = 'CustomComponent'
        componentData.name = expected
        def actual = componentData.name.get()
        assert expected == actual
    }

    @Test
    void 'Given packageName, When defaults are used, Then value is correct'() {
        def expected = 'mypackage'
        def actual = componentData.packageName.get()
        assert expected == actual
    }

    @Test
    void 'Given packageName, When customized, Then value is correct'() {
        def expected = 'my.custom.package'
        componentData.packageName = expected
        def actual = componentData.packageName.get()
        assert expected == actual
    }

    @Test
    void 'Given packagePath, When defaults are used, Then value is correct'() {
        def expected = 'mypackage'
        def actual = componentData.packagePath.get()
        assert expected == actual
    }

    @Test
    void 'Given packagePath, When custom packageName is set, Then value is correct'() {
        def expected = 'my/custom/package'
        componentData.packageName = 'my.custom.package'
        def actual = componentData.packagePath.get()
        assert expected == actual
    }

    @Test
    void 'Given config, When defaults are used, Then value is correct'() {
        def expected = [:]
        def actual = componentData.config.get()
        assert expected == actual
    }

    @Test
    void 'Given config, When customized, Then value is correct'() {
        def expected = [
                locale     : 'xy',
                'foo.bar'  : 'foo baz',
                'foo.qux'  : ['quux', 'quuux'],
                'foo.fnord': 'jar:/path/to/the/fnord'
        ]
        componentData.config = expected
        def actual = componentData.config.get()
        assert expected == actual
    }

    @Test
    void 'Given configBaseClass, When defaults are used, Then value is correct'() {
        def expected = 'MaryConfig'
        def actual = componentData.configBaseClass.get()
        assert expected == actual
    }

    @Test
    void 'Given configBaseClass, When customized, Then value is correct'() {
        def expected = 'MyCustomConfigClass'
        componentData.configBaseClass = expected
        def actual = componentData.configBaseClass.get()
        assert expected == actual
    }
}
