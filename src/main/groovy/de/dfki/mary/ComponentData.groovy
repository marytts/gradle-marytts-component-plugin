package de.dfki.mary

import org.gradle.api.InvalidUserDataException
import org.gradle.api.file.ProjectLayout
import org.gradle.api.model.ObjectFactory
import org.gradle.api.provider.MapProperty
import org.gradle.api.provider.Property
import org.gradle.api.provider.Provider
import org.yaml.snakeyaml.Yaml

import javax.inject.Inject

abstract class ComponentData {

    @Inject
    abstract ObjectFactory getObjects()

    @Inject
    abstract ProjectLayout getLayout()

    final Property<String> name = objects.property(String)
            .convention('MyComponent')

    final Property<String> packageName = objects.property(String)
            .convention('mypackage')

    final Provider<String> packagePath = packageName.map { it.replaceAll('\\.', '/') }

    final MapProperty<String, Object> config = objects.mapProperty(String, Object)

    final Property<String> configBaseClass = objects.property(String)
            .convention('MaryConfig')

    void config(args) {
        switch (args.getClass()) {
            case Map:
                def configObject = new ConfigObject()
                def configFile
                try {
                    configFile = layout.files(args.from).singleFile
                } catch (ex) {
                    throw new InvalidUserDataException("Must supply a 'from:' argument with a readable YAML file", ex)
                }
                configObject << new Yaml().load(configFile.newReader('UTF-8'))
                config.set configObject.flatten()
                break
            default:
                throw new InvalidUserDataException("Could not load component configurations from marytts.component.config")
                break
        }
    }
}
