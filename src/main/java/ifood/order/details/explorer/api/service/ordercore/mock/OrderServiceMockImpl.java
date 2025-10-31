package ifood.order.details.explorer.api.service.ordercore.mock;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ifood.order.v4.model.Event;
import com.ifood.order.v4.model.Order;
import com.ifood.order.v4.model.Status;
import ifood.order.details.explorer.api.service.ordercore.OrderService;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceMockImpl implements OrderService {

    private final ObjectMapper objectMapper;

    @Override
    public Order getOrder(@NonNull String id, String requesterToken) {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("order-mock.json")) {
            if (is == null) {
                throw new IllegalArgumentException("Mock JSON file not found");
            }
            return objectMapper.readValue(is, Order.class);
        } catch (IOException e) {
            log.error("Failed to load mocked order", e);
            throw new RuntimeException("Failed to load mocked order", e);
        }
    }

    @Override
    public List<Event> getOrderEvents(@NonNull String orderId, String requesterToken) {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("events-mock.json")) {
            if (is == null) {
                throw new IllegalArgumentException("Mock JSON file not found");
            }
            Event[] events = objectMapper.readValue(is, Event[].class);
            return List.of(events);
        } catch (IOException e) {
            log.error("Failed to load mocked order events", e);
            throw new RuntimeException("Failed to load mocked order events", e);
        }
    }

    @Override
    public List<Status> getOrderStatus(@NonNull String orderId, String requesterToken) {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("status-mock.json")) {
            if (is == null) {
                throw new IllegalArgumentException("Mock JSON file not found");
            }
            Status[] status = objectMapper.readValue(is, Status[].class);
            return List.of(status);
        } catch (IOException e) {
            log.error("Failed to load mocked order statuses", e);
            throw new RuntimeException("Failed to load mocked order statuses", e);
        }
    }

}
