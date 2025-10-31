package ifood.order.details.explorer.api.controller;

import com.ifood.order.v4.model.Event;
import ifood.order.details.explorer.api.service.connection.mock.ConnectionServiceMockImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/conn")
@RequiredArgsConstructor
public class ConnectionApiController {
    public static final String X_IFOOD_REQUESTER_SERVICE =  "x-ifood-requester-service";

    private final ConnectionServiceMockImpl connectionService;

    @GetMapping(value = "/{orderId}/events", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Event> getEventsByOrderId(@PathVariable("orderId") String orderId,
                                          @RequestHeader(value = X_IFOOD_REQUESTER_SERVICE, required = false) String requesterService,
                                          @RequestHeader(value = "x-requester-token", required = false) String requesterToken) {
        //final String id = uuid != null ? uuid.toString() : "";
        return connectionService.getOrderEvents(orderId, requesterToken);
    }

}
