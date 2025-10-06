package prototype.configurations;

import java.util.HashMap;

public class ConfigurationRegistryImpl implements ConfigurationPrototypeRegistry{
    HashMap<ConfigurationType,Configuration> registry = new HashMap<>();
    @Override
    public void addPrototype(Configuration user) {
        registry.put(user.getType(),user);
    }

    @Override
    public Configuration getPrototype(ConfigurationType type) {
        return registry.get(type);
    }

    @Override
    public Configuration clone(ConfigurationType type) {
        return registry.get(type).cloneObject();
    }
}
