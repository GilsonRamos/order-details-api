package ifood.order.details.explorer.api.controller;

import com.ifood.order.v4.eventmanager.component.model.event.catalog.EventCatalog;
import com.ifood.order.v4.model.Event;
import com.ifood.order.v4.model.Order;
import com.ifood.order.v4.model.Status;
import ifood.order.details.explorer.api.model.ordercore.eventcatalog.EventCatalogByGroup;
import ifood.order.details.explorer.api.service.ordercore.OrderServiceImpl;
import ifood.order.details.explorer.api.service.ordercore.eventcatalog.mock.EventCatalogServiceMockImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Slf4j
@RestController
@CrossOrigin(origins = "http://localhost:8080")
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderApiController {
    public static final String X_IFOOD_REQUESTER_SERVICE =  "x-ifood-requester-service";

    private final OrderServiceImpl orderService;
    private final EventCatalogServiceMockImpl eventCatalogService;

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Order getOrder(@PathVariable("id") UUID id,
                          @RequestHeader(value = X_IFOOD_REQUESTER_SERVICE, required = false) String requesterService,
                          @RequestHeader(value = "x-requester-token", required = false) String requesterToken) {
        return orderService.getOrder(id.toString(), requesterToken);
    }

    @GetMapping(value = "/{orderId}/events", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Event> getEventsByOrderId(@PathVariable("orderId") String orderId,
                                          @RequestHeader(value = X_IFOOD_REQUESTER_SERVICE, required = false) String requesterService,
                                          @RequestHeader(value = "x-requester-token", required = false) String requesterToken) {
        //final String id = uuid != null ? uuid.toString() : "";
        return orderService.getOrderEvents(orderId, requesterToken);
    }

    @GetMapping(value = "/{orderId}/status", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Status> getStatusByOrderId(@PathVariable("orderId") String orderId,
                                           @RequestHeader(value = X_IFOOD_REQUESTER_SERVICE, required = false) String requesterService,
                                           @RequestHeader(value = "x-requester-token", required = false) String requesterToken) {
        //final String id = uuid != null ? uuid.toString() : "";
        return orderService.getOrderStatus(orderId, requesterToken);
    }

    @GetMapping(value = "/events/catalog/bygroup", produces = MediaType.APPLICATION_JSON_VALUE)
    public Set<EventCatalogByGroup> getEventGroups() {
        return eventCatalogService.getEventCatalogByGroup();
    }

    @GetMapping(value = "/events/catalog", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<EventCatalog> getEventCatalog() {
        return eventCatalogService.getEventCatalog().values().stream().toList();
    }

}
