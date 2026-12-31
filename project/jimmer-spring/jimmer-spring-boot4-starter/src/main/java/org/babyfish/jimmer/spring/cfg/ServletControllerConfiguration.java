package org.babyfish.jimmer.spring.cfg;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;

@AutoConfiguration
@ConditionalOnClass(name = "jakarta.servlet.http.HttpServlet")
public class ServletControllerConfiguration extends AbstractServletControllerConfiguration {
}
