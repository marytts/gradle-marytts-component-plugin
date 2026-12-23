package de.dfki.mary.tasks

import org.gradle.api.DefaultTask
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.TaskAction

class GenerateServiceLoader extends DefaultTask {

    @Input
    final Property<String> componentName = project.objects.property(String)

    @Input
    final Property<String> componentPackageName = project.objects.property(String)

    @OutputFile
    final RegularFileProperty destFile = project.objects.fileProperty()

    @TaskAction
    void generate() {
        destFile.get().asFile.text = "${componentPackageName.get()}.${componentName.get()}Config"
    }
}
