package $componentPackageName;

import marytts.config.$componentConfigBaseClass;
import marytts.exceptions.MaryConfigurationException;

public class ${componentName}Config extends $componentConfigBaseClass {

    public ${componentName}Config() throws MaryConfigurationException {
        super(${componentName}Config.class.getResourceAsStream("${componentName.toLowerCase()}.config"));
    }
}
