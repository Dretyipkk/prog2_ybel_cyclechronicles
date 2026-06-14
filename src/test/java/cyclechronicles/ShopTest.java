package cyclechronicles;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

class ShopTest {

  private Order order(Type type, String customer) {
    Order order = mock(Order.class);

    when(order.getBicycleType()).thenReturn(type);
    when(order.getCustomer()).thenReturn(customer);

    return order;
  }

  @Test
  void accept_givenRaceBikeAndEmptyQueue_whenAcceptingOrder_thenReturnsTrue() {
    Shop shop = new Shop();
    Order order = order(Type.RACE, "Alice");

    boolean accepted = shop.accept(order);

    assertTrue(accepted);
  }

  @Test
  void accept_givenSingleSpeedBikeAndEmptyQueue_whenAcceptingOrder_thenReturnsTrue() {
    Shop shop = new Shop();
    Order order = order(Type.SINGLE_SPEED, "Bob");

    boolean accepted = shop.accept(order);

    assertTrue(accepted);
  }

  @Test
  void accept_givenFixieBikeAndEmptyQueue_whenAcceptingOrder_thenReturnsTrue() {
    Shop shop = new Shop();
    Order order = order(Type.FIXIE, "Charlie");

    boolean accepted = shop.accept(order);

    assertTrue(accepted);
  }

  @Test
  void accept_givenGravelBike_whenAcceptingOrder_thenReturnsFalse() {
    Shop shop = new Shop();
    Order order = order(Type.GRAVEL, "Alice");

    boolean accepted = shop.accept(order);

    assertFalse(accepted);
  }

  @Test
  void accept_givenEBike_whenAcceptingOrder_thenReturnsFalse() {
    Shop shop = new Shop();
    Order order = order(Type.EBIKE, "Alice");

    boolean accepted = shop.accept(order);

    assertFalse(accepted);
  }

  @Test
  void accept_givenCustomerAlreadyHasPendingOrder_whenAcceptingSecondOrder_thenReturnsFalse() {
    Shop shop = new Shop();

    Order firstOrder = order(Type.RACE, "Alice");
    Order secondOrder = order(Type.FIXIE, "Alice");

    shop.accept(firstOrder);
    boolean accepted = shop.accept(secondOrder);

    assertFalse(accepted);
  }

  @Test
  void accept_givenDifferentCustomerAlreadyHasPendingOrder_whenAcceptingOrder_thenReturnsTrue() {
    Shop shop = new Shop();

    Order firstOrder = order(Type.RACE, "Alice");
    Order secondOrder = order(Type.FIXIE, "Bob");

    shop.accept(firstOrder);
    boolean accepted = shop.accept(secondOrder);

    assertTrue(accepted);
  }

  @Test
  void accept_givenRejectedGravelOrder_whenSameCustomerSubmitsValidOrder_thenReturnsTrue() {
    Shop shop = new Shop();

    Order rejectedOrder = order(Type.GRAVEL, "Alice");
    Order validOrder = order(Type.RACE, "Alice");

    shop.accept(rejectedOrder);
    boolean accepted = shop.accept(validOrder);

    assertTrue(accepted);
  }

  @Test
  void accept_givenFourPendingOrders_whenAcceptingFifthOrder_thenReturnsTrue() {
    Shop shop = new Shop();

    shop.accept(order(Type.RACE, "Customer1"));
    shop.accept(order(Type.RACE, "Customer2"));
    shop.accept(order(Type.RACE, "Customer3"));
    shop.accept(order(Type.RACE, "Customer4"));

    Order fifthOrder = order(Type.FIXIE, "Customer5");
    boolean accepted = shop.accept(fifthOrder);

    assertTrue(accepted);
  }

  @Test
  void accept_givenFivePendingOrders_whenAcceptingSixthOrder_thenReturnsFalse() {
    Shop shop = new Shop();

    shop.accept(order(Type.RACE, "Customer1"));
    shop.accept(order(Type.RACE, "Customer2"));
    shop.accept(order(Type.RACE, "Customer3"));
    shop.accept(order(Type.RACE, "Customer4"));
    shop.accept(order(Type.RACE, "Customer5"));

    Order sixthOrder = order(Type.FIXIE, "Customer6");
    boolean accepted = shop.accept(sixthOrder);

    assertFalse(accepted);
  }
}
