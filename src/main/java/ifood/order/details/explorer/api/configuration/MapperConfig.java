package ifood.order.details.explorer.api.configuration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ifood.order.core.utils.JsonUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {

    @Bean
    public ObjectMapper objectMapper() {
        return JsonUtils.copyMapper();
    }
}
