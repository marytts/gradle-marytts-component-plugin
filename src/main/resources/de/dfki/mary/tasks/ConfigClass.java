package ${project.marytts.component.packageName.get()};

import marytts.config.${project.marytts.component.configBaseClass.get()};
import marytts.exceptions.MaryConfigurationException;

public class ${project.marytts.component.name.get()}Config extends ${project.marytts.component.configBaseClass.get()} {

    public ${project.marytts.component.name.get()}Config() throws MaryConfigurationException {
        super(${project.marytts.component.name.get()}Config.class.getResourceAsStream("${project.marytts.component.name.get().toLowerCase()}.config"));
    }
}
