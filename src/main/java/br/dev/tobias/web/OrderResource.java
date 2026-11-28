package br.dev.tobias.web;

import br.dev.tobias.domain.enumerator.OrderStatus;
import br.dev.tobias.domain.exception.NotConfirmedColdBaseException;
import br.dev.tobias.domain.response.NotConfirmedColdBaseResponse;
import br.dev.tobias.domain.service.OrderService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;

@Path("/rest/v1/orders")
public class OrderResource {
    @Inject
    OrderService orderService;

    @GET
    @Path("/")
    public Response findOrders(
            @QueryParam("orderStatus") OrderStatus orderStatus,
            @QueryParam("confirmed") boolean confirmed) {
        try {
            var orders = orderService.findOrders(orderStatus, confirmed);
            return Response.ok(orders).build();
        } catch (NotConfirmedColdBaseException e) {
            return Response.status(Response.Status.CONFLICT)
                    .entity(new NotConfirmedColdBaseResponse(e.getMessage()))
                    .build();
        }
    }

    @PUT
    @Path("/{id}/close")
    public Response closeOrder(@PathParam("id") Long id) {
        orderService.closeOrder(id);
        return Response.noContent().build();
    }
}
