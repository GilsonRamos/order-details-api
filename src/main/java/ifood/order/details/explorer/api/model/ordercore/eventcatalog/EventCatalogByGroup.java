package ifood.order.details.explorer.api.model.ordercore.eventcatalog;

import lombok.Builder;
import lombok.Data;

import java.util.Set;

@Data
@Builder
public class EventCatalogByGroup {
    private String group;
    private Set<String> events;
}
