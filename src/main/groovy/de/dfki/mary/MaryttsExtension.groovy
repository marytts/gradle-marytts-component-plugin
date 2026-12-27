package de.dfki.mary

import org.gradle.api.Action
import org.gradle.api.model.ObjectFactory
import org.gradle.api.provider.Property

import javax.inject.Inject

abstract class MaryttsExtension {

    @Inject
    abstract ObjectFactory getObjects()

    final ComponentData component = objects.newInstance(ComponentData)

    final Property<String> version = objects.property(String)
            .convention('5.2.1')

    void component(Action<? super ComponentData> action) {
        action.execute component
    }
}
