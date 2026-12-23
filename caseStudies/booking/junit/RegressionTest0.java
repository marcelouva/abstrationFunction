
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest0 {

  public static boolean debug = false;

  @Test
  public void test001() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test001"); }


    BookingStatus bookingStatus0 = BookingStatus.pending_payment;
    org.junit.Assert.assertTrue("'" + bookingStatus0 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus0.equals(BookingStatus.pending_payment));

  }

  @Test
  public void test002() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test002"); }


    BookingStatus bookingStatus0 = BookingStatus.confirmed;
    org.junit.Assert.assertTrue("'" + bookingStatus0 + "' != '" + BookingStatus.confirmed + "'", bookingStatus0.equals(BookingStatus.confirmed));

  }

  @Test
  public void test003() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test003"); }


    Employee employee5 = new Employee(1, "Messi", "Messi", "Messi", "Messi");

  }

  @Test
  public void test004() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test004"); }


    Guest guest5 = new Guest(1, "Messi", "Messi", "Messi", "Messi");

  }

  @Test
  public void test005() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test005"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");

  }

  @Test
  public void test006() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test006"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);

  }

  @Test
  public void test007() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test007"); }


    StayStatus stayStatus0 = StayStatus.not_arrived;
    org.junit.Assert.assertTrue("'" + stayStatus0 + "' != '" + StayStatus.not_arrived + "'", stayStatus0.equals(StayStatus.not_arrived));

  }

  @Test
  public void test008() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test008"); }


    StayStatus stayStatus0 = StayStatus.checked_in;
    org.junit.Assert.assertTrue("'" + stayStatus0 + "' != '" + StayStatus.checked_in + "'", stayStatus0.equals(StayStatus.checked_in));

  }

  @Test
  public void test009() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test009"); }


    java.time.LocalDate localDate3 = java.time.LocalDate.of(1, 1, 1);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate3);

  }

  @Test
  public void test010() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test010"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test011() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test011"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test012() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test012"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test013() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test013"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test014() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test014"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test015() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test015"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test016() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test016"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test017() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test017"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test018() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test018"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test019() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test019"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test020() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test020"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test021() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test021"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test022() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test022"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test023() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test023"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test024() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test024"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test025() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test025"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test026() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test026"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test027() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test027"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test028() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test028"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test029() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test029"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test030() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test030"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test031() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test031"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test032() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test032"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test033() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test033"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test034() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test034"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test035() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test035"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test036() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test036"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test037() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test037"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test038() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test038"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test039() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test039"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test040() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test040"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test041() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test041"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test042() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test042"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test043() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test043"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test044() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test044"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test045() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test045"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test046() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test046"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    Guest guest24 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test047() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test047"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    Guest guest24 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test048() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test048"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    Guest guest24 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test049() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test049"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    Guest guest24 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test050() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test050"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Guest guest19 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test051() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test051"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Guest guest19 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test052() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test052"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Guest guest19 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test053() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test053"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Guest guest19 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test054() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test054"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test055() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test055"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test056() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test056"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test057() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test057"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test058() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test058"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test059() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test059"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test060() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test060"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test061() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test061"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test062() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test062"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test063() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test063"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test064() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test064"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test065() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test065"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test066() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test066"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test067() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test067"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test068() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test068"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test069() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test069"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test070() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test070"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room23);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test071() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test071"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room23);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test072() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test072"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room23);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test073() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test073"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room23);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test074() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test074"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test075() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test075"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test076() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test076"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test077() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test077"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test078() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test078"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test079() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test079"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test080() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test080"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test081() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test081"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test082() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test082"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test083() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test083"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test084() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test084"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test085() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test085"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test086() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test086"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test087() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test087"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test088() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test088"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test089() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test089"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test090() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test090"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test091() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test091"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test092() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test092"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test093() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test093"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test094() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test094"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test095() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test095"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test096() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test096"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test097() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test097"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test098() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test098"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test099() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test099"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test100() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test100"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test101() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test101"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test102() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test102"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test103() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test103"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test104() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test104"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test105() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test105"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test106() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test106"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test107() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test107"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test108() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test108"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test109() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test109"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    boolean b20 = booking12.generate_invoice();
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test110() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test110"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Employee employee25 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test111() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test111"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Employee employee25 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test112() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test112"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Employee employee25 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test113() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test113"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Employee employee25 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test114() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test114"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test115() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test115"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test116() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test116"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test117() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test117"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test118() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test118"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Person person25 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test119() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test119"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Person person25 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));

  }

  @Test
  public void test120() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test120"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Person person25 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test121() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test121"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    Person person25 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test122() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test122"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test123() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test123"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test124() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test124"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test125() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test125"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room18);
    Guest guest25 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.addGuest(guest25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test126() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test126"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test127() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test127"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test128() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test128"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test129() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test129"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room18);
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room24);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);

  }

  @Test
  public void test130() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test130"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    boolean b20 = booking12.generate_invoice();
    Room room25 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test131() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test131"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    boolean b20 = booking12.generate_invoice();
    Room room25 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test132() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test132"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    boolean b20 = booking12.generate_invoice();
    Room room25 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test133() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test133"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)employee18);
    boolean b20 = booking12.generate_invoice();
    Room room25 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test134() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test134"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    boolean b20 = booking12.generate_invoice();
    Room room25 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test135() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test135"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    boolean b20 = booking12.generate_invoice();
    Room room25 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test136() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test136"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    boolean b20 = booking12.generate_invoice();
    Room room25 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test137() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test137"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Guest guest18 = new Guest(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact((Person)guest18);
    boolean b20 = booking12.generate_invoice();
    Room room25 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test138() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test138"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    boolean b20 = booking12.generate_invoice();
    Room room25 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test139() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test139"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    boolean b20 = booking12.generate_invoice();
    Room room25 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test140() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test140"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    boolean b20 = booking12.generate_invoice();
    Room room25 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test141() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test141"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
    boolean b20 = booking12.generate_invoice();
    Room room25 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test142() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test142"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    boolean b20 = booking12.generate_invoice();
    Room room25 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test143() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test143"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    boolean b20 = booking12.generate_invoice();
    Room room25 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test144() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test144"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    boolean b20 = booking12.generate_invoice();
    Room room25 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test145() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest0.test145"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 1);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)1);
    Employee employee18 = new Employee(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setManaged_by(employee18);
    boolean b20 = booking12.generate_invoice();
    Room room25 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room25);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

}
