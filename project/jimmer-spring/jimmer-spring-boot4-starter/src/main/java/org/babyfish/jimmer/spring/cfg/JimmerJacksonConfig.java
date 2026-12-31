package org.babyfish.jimmer.spring.cfg;

import org.babyfish.jimmer.jackson.v3.ImmutableModuleV3;
import org.babyfish.jimmer.jackson.v3.JsonCodecV3;
import org.babyfish.jimmer.json.JsonCodec;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.json.JsonMapper;

@Configuration(proxyBeanMethods = false)
@ConditionalOnClass({JsonMapper.class, ImmutableModuleV3.class})
public class JimmerJacksonConfig {

    @Bean
    @ConditionalOnMissingBean(ImmutableModuleV3.class)
    public ImmutableModuleV3 immutableModuleV3() {
        return new ImmutableModuleV3();
    }

    @Bean
    @ConditionalOnMissingBean(JsonCodec.class)
    public JsonCodec jsonCodec(ObjectProvider<JsonMapper> mapperProvider) {
        JsonMapper mapper = mapperProvider.getIfAvailable();
        if (mapper == null) {
            return new JsonCodecV3();
        }
        if (mapper.registeredModules().stream().noneMatch(module -> module instanceof ImmutableModuleV3)) {
            mapper = mapper.rebuild().addModule(new ImmutableModuleV3()).build();
        }
        return new JsonCodecV3(mapper);
    }
}
