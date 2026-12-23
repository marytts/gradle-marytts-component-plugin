package de.dfki.mary.tasks

import org.gradle.api.DefaultTask
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.provider.MapProperty
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.TaskAction

class GenerateConfig extends DefaultTask {

    @Input
    final MapProperty<String, Object> config = project.objects.mapProperty(String, Object)

    @OutputFile
    final RegularFileProperty destFile = project.objects.fileProperty()

    @TaskAction
    void generate() {
        destFile.get().asFile.withWriter { writer ->
            config.get().each { key, value ->
                if (value instanceof List) {
                    writer.println "${key}.list = \\"
                    writer.println value.collect { "    $it" }.join(' \\\n')
                } else {
                    writer.println "$key = $value"
                }
            }
        }
    }
}
