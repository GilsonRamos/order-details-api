package ifood.order.details.explorer.api.service.ordercore.eventcatalog.mock;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ifood.order.v4.eventmanager.component.model.event.catalog.EventCatalog;
import ifood.order.details.explorer.api.model.ordercore.eventcatalog.EventCatalogByGroup;
import ifood.order.details.explorer.api.service.ordercore.eventcatalog.EventCatalogService;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
public class EventCatalogServiceMockImpl implements EventCatalogService {

    private final Map<String, EventCatalog> catalogMap;

    public EventCatalogServiceMockImpl(ObjectMapper objectMapper) {
        try (var inputStream = getClass().getClassLoader().getResourceAsStream("event-catalog-mock.json")) {
            List<EventCatalog> eventCatalogList;
            if (inputStream != null) {
                var typeRef = new TypeReference<List<EventCatalog>>() {};
                eventCatalogList = objectMapper.readValue(inputStream, typeRef);
            } else {
                eventCatalogList = List.of();
            }
            catalogMap = eventCatalogList.stream()
                    .collect(java.util.stream.Collectors.toMap(EventCatalog::getValue, ec -> ec));
        } catch (Exception e) {
            throw new RuntimeException("Failed to load event-catalog-mock.json", e);
        }
    }

    @Override
    public Map<String, EventCatalog> getEventCatalog() {
        return catalogMap;
    }

    @Override
    public Set<EventCatalogByGroup> getEventCatalogByGroup() {
        Map<String, EventCatalogByGroup> groupedCatalog = new java.util.HashMap<>();

        catalogMap.forEach((s, eventCatalog) -> {
            String group = eventCatalog.getGroup();

            groupedCatalog.computeIfAbsent(group, g -> EventCatalogByGroup.builder()
                    .group(g)
                    .events(new HashSet<>())
                    .build())

                .getEvents().add(eventCatalog.getValue());
        });

        return new HashSet<>(groupedCatalog.values());
    }
}
