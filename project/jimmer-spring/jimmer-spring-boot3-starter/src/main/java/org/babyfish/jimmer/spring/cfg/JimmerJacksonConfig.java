package org.babyfish.jimmer.spring.cfg;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.babyfish.jimmer.jackson.v2.ImmutableModuleV2;
import org.babyfish.jimmer.jackson.v2.JsonCodecV2;
import org.babyfish.jimmer.json.JsonCodec;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@ConditionalOnClass({ObjectMapper.class, ImmutableModuleV2.class})
public class JimmerJacksonConfig {

    @Bean
    @ConditionalOnMissingBean(ImmutableModuleV2.class)
    public ImmutableModuleV2 immutableModuleV2() {
        return new ImmutableModuleV2();
    }

    @Bean
    @ConditionalOnMissingBean(JsonCodec.class)
    public JsonCodec jsonCodec(ObjectProvider<ObjectMapper> mapperProvider) {
        ObjectMapper mapper = mapperProvider.getIfAvailable();
        if (mapper == null) {
            return new JsonCodecV2();
        }
        if (!mapper.getRegisteredModuleIds().contains(ImmutableModuleV2.MODULE_ID)) {
            mapper = mapper.copy().registerModule(new ImmutableModuleV2());
        }
        return new JsonCodecV2(mapper);
    }
}
