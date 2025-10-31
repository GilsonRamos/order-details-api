package ifood.order.details.explorer.api.service.connection;

import com.ifood.order.v4.model.Event;

import java.util.List;

public interface ConnectionService {

    List<Event> getOrderEvents(String orderId, String requesterToken);
}
