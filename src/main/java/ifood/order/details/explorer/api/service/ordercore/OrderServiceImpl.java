package ifood.order.details.explorer.api.service.ordercore;

import com.ifood.order.v4.model.Event;
import com.ifood.order.v4.model.Order;
import com.ifood.order.v4.model.Status;
import ifood.order.details.explorer.api.exception.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final RestClient orderV4ApiRestClient;
    @Override
    public Order getOrder(String id, String requesterToken) {
        try {
            return orderV4ApiRestClient.get()
                    .uri("/orders/{id}", id)
                    .header("x-requester-token", requesterToken)
                    .retrieve()
                    .body(Order.class);
        } catch (HttpClientErrorException.NotFound e) {
            throw new EntityNotFoundException("Order with id " + id + " not found", e);
        }
    }

    @Override
    public List<Event> getOrderEvents(String orderId, String requesterToken) {
        try {
            return orderV4ApiRestClient.get()
                    .uri("/orders/{orderId}/events", orderId)
                    .header("x-requester-token", requesterToken)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
        } catch (HttpClientErrorException.NotFound e) {
            throw new EntityNotFoundException("Events for order with id " + orderId + " not found", e);
        }
    }

    @Override
    public List<Status> getOrderStatus(String orderId, String requesterToken) {
        try {
            return orderV4ApiRestClient.get()
                    .uri("/orders/{orderId}/status", orderId)
                    .header("x-requester-token", requesterToken)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {
                    });
        } catch (HttpClientErrorException e) {
            throw new EntityNotFoundException("Status for order with id " + orderId + " not found", e);
        }
    }
}
