package ifood.order.details.explorer.api.service.connection.mock;

import com.ifood.order.v4.model.Event;
import ifood.order.details.explorer.api.service.connection.ConnectionService;
import ifood.order.details.explorer.api.service.ordercore.mock.OrderServiceMockImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConnectionServiceMockImpl implements ConnectionService {

    private final OrderServiceMockImpl orderService;


    @Override
    public List<Event> getOrderEvents(String orderId, String requesterToken) {
        return orderService.getOrderEvents(orderId, requesterToken)
                .stream()
                .filter(_ -> Math.random() >= 0.3)
                .peek(event -> event.setValue("CONN_" + event.getValue()))
                .filter(_ -> Math.random() >= 0.3)
                .toList();
    }
}
