package ifood.order.details.explorer.api.service.ordercore.eventcatalog;

import com.ifood.order.v4.eventmanager.component.model.event.catalog.EventCatalog;
import ifood.order.details.explorer.api.model.ordercore.eventcatalog.EventCatalogByGroup;

import java.util.Map;
import java.util.Set;

public interface EventCatalogService {

    public Map<String, EventCatalog> getEventCatalog();
    public Set<EventCatalogByGroup> getEventCatalogByGroup();
}
