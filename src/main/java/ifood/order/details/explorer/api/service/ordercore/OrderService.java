package ifood.order.details.explorer.api.service.ordercore;

import com.ifood.order.v4.model.Event;
import com.ifood.order.v4.model.Order;
import com.ifood.order.v4.model.Status;

import java.util.List;

public interface OrderService {

    Order getOrder(String id, String requesterToken);
    List<Event> getOrderEvents(String orderId, String requesterToken);
    List<Status> getOrderStatus(String orderId, String requesterToken);
}
