
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest3 {

  public static boolean debug = false;

  @Test
  public void test001() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test001"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    booking17.setPrice((float)1);
    invoice8.setBooking(booking17);
    invoice8.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test002() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test002"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.canceled;
    StayStatus stayStatus14 = StayStatus.checked_out;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    booking16.setPrice((float)1);
    invoice8.setBooking(booking16);
    invoice8.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.canceled + "'", bookingStatus13.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_out + "'", stayStatus14.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);

  }

  @Test
  public void test003() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test003"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.canceled;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    booking17.setPrice((float)1);
    invoice8.setBooking(booking17);
    invoice8.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.canceled + "'", bookingStatus14.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);

  }

  @Test
  public void test004() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test004"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test005() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test005"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test006() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test006"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test007() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test007"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test008() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test008"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test009() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test009"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test010() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test010"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test011() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test011"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test012() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test012"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test013() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test013"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setId(1);
    invoice15.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test014() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test014"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setId(1);
    invoice15.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test015() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test015"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setId(1);
    invoice15.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test016() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test016"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setId(1);
    invoice15.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test017() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test017"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setId(1);
    invoice15.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test018() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test018"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setId(1);
    invoice15.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test019() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test019"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setId(1);
    invoice15.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test020() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test020"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setId(1);
    invoice15.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test021() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test021"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setId(1);
    invoice15.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test022() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test022"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setId(1);
    invoice10.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test023() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test023"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setId(1);
    invoice10.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test024() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test024"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setId(1);
    invoice10.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test025() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test025"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setId(1);
    invoice10.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test026() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test026"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setId(1);
    invoice10.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test027() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test027"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setId(1);
    invoice10.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test028() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test028"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setId(1);
    invoice10.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test029() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test029"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setId(1);
    invoice10.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test030() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test030"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setId(1);
    invoice10.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test031() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test031"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test032() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test032"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test033() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test033"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test034() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test034"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test035() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test035"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test036() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test036"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);

  }

  @Test
  public void test037() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test037"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test038() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test038"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test039() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test039"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test040() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test040"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test041() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test041"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test042() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test042"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test043() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test043"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setPaid(true);
    invoice15.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test044() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test044"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setPaid(true);
    invoice15.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test045() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test045"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setPaid(true);
    invoice15.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test046() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test046"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setPaid(true);
    invoice15.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test047() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test047"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setPaid(true);
    invoice15.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test048() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test048"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setPaid(true);
    invoice15.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test049() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test049"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setPaid(true);
    invoice10.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test050() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test050"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setPaid(true);
    invoice10.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test051() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test051"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setPaid(true);
    invoice10.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test052() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test052"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setPaid(true);
    invoice10.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test053() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test053"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setPaid(true);
    invoice10.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test054() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test054"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setPaid(true);
    invoice10.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test055() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test055"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));

  }

  @Test
  public void test056() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test056"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));

  }

  @Test
  public void test057() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test057"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));

  }

  @Test
  public void test058() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test058"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));

  }

  @Test
  public void test059() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test059"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));

  }

  @Test
  public void test060() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test060"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));

  }

  @Test
  public void test061() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test061"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));

  }

  @Test
  public void test062() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test062"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));

  }

  @Test
  public void test063() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test063"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));

  }

  @Test
  public void test064() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test064"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));

  }

  @Test
  public void test065() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test065"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));

  }

  @Test
  public void test066() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test066"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));

  }

  @Test
  public void test067() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test067"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    float f19 = booking18.calculate_price();
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f19 == 0.0f);

  }

  @Test
  public void test068() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test068"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    float f19 = booking18.calculate_price();
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f19 == 0.0f);

  }

  @Test
  public void test069() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test069"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    float f19 = booking18.calculate_price();
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f19 == 0.0f);

  }

  @Test
  public void test070() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test070"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    float f19 = booking18.calculate_price();
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f19 == 0.0f);

  }

  @Test
  public void test071() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test071"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    float f19 = booking18.calculate_price();
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f19 == 0.0f);

  }

  @Test
  public void test072() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test072"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    float f19 = booking18.calculate_price();
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f19 == 0.0f);

  }

  @Test
  public void test073() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test073"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test074() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test074"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test075() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test075"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test076() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test076"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test077() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test077"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test078() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test078"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test079() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test079"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));

  }

  @Test
  public void test080() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test080"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));

  }

  @Test
  public void test081() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test081"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));

  }

  @Test
  public void test082() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test082"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));

  }

  @Test
  public void test083() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test083"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));

  }

  @Test
  public void test084() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test084"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));

  }

  @Test
  public void test085() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test085"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice23);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));

  }

  @Test
  public void test086() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test086"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice23);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));

  }

  @Test
  public void test087() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test087"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice23);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));

  }

  @Test
  public void test088() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test088"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice23);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));

  }

  @Test
  public void test089() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test089"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice23);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));

  }

  @Test
  public void test090() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test090"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice23);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));

  }

  @Test
  public void test091() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test091"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    float f19 = booking18.calculate_price();
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room24);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f19 == 0.0f);

  }

  @Test
  public void test092() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test092"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    float f19 = booking18.calculate_price();
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room24);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f19 == 0.0f);

  }

  @Test
  public void test093() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test093"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    float f19 = booking18.calculate_price();
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room24);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f19 == 0.0f);

  }

  @Test
  public void test094() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test094"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    float f19 = booking18.calculate_price();
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room24);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f19 == 0.0f);

  }

  @Test
  public void test095() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test095"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    float f19 = booking18.calculate_price();
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room24);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f19 == 0.0f);

  }

  @Test
  public void test096() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test096"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    float f19 = booking18.calculate_price();
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room24);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f19 == 0.0f);

  }

  @Test
  public void test097() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test097"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room24);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test098() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test098"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room24);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test099() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test099"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room24);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test100() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test100"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room24);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test101() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test101"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room24);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test102() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test102"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room24);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test103() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test103"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice23);
    float f25 = booking18.calculate_price();
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f25 == 0.0f);

  }

  @Test
  public void test104() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test104"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice23);
    float f25 = booking18.calculate_price();
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f25 == 0.0f);

  }

  @Test
  public void test105() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test105"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice23);
    float f25 = booking18.calculate_price();
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f25 == 0.0f);

  }

  @Test
  public void test106() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test106"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice23);
    float f25 = booking18.calculate_price();
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f25 == 0.0f);

  }

  @Test
  public void test107() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test107"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice23);
    float f25 = booking18.calculate_price();
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f25 == 0.0f);

  }

  @Test
  public void test108() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test108"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    Invoice invoice23 = new Invoice(1, 1, (float)1, true);
    booking18.setInvoice(invoice23);
    float f25 = booking18.calculate_price();
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(f25 == 0.0f);

  }

  @Test
  public void test109() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test109"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    booking18.setPrice((float)1);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test110() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test110"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    booking18.setPrice((float)1);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test111() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test111"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    booking18.setPrice((float)1);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test112() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test112"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    booking18.setPrice((float)1);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test113() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test113"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    booking18.setPrice((float)1);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test114() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test114"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    booking18.setPrice((float)1);
    invoice8.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test115() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test115"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    invoice4.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking15);

  }

  @Test
  public void test116() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test116"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    boolean b18 = invoice17.pay_invoice();
    Booking booking19 = invoice17.getBooking();
    invoice8.setBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test117() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test117"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.pending_payment;
    StayStatus stayStatus14 = StayStatus.not_arrived;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    boolean b19 = invoice18.pay_invoice();
    Booking booking20 = invoice18.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus13.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.not_arrived + "'", stayStatus14.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test118() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test118"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    boolean b20 = invoice19.pay_invoice();
    Booking booking21 = invoice19.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test119() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test119"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    boolean b20 = invoice19.pay_invoice();
    Booking booking21 = invoice19.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test120() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test120"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    boolean b21 = invoice20.pay_invoice();
    Booking booking22 = invoice20.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b21 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test121() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test121"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    boolean b21 = invoice20.pay_invoice();
    Booking booking22 = invoice20.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b21 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test122() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test122"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.pending_payment;
    StayStatus stayStatus17 = StayStatus.not_arrived;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    boolean b22 = invoice21.pay_invoice();
    Booking booking23 = invoice21.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus16.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.not_arrived + "'", stayStatus17.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b22 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test123() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test123"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    invoice4.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking15);

  }

  @Test
  public void test124() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test124"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    boolean b18 = invoice17.pay_invoice();
    Booking booking19 = invoice17.getBooking();
    invoice8.setBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test125() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test125"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.pending_payment;
    StayStatus stayStatus14 = StayStatus.checked_in;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    boolean b19 = invoice18.pay_invoice();
    Booking booking20 = invoice18.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus13.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_in + "'", stayStatus14.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test126() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test126"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    boolean b20 = invoice19.pay_invoice();
    Booking booking21 = invoice19.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test127() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test127"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    boolean b20 = invoice19.pay_invoice();
    Booking booking21 = invoice19.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test128() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test128"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    boolean b21 = invoice20.pay_invoice();
    Booking booking22 = invoice20.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b21 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test129() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test129"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    boolean b21 = invoice20.pay_invoice();
    Booking booking22 = invoice20.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b21 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test130() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test130"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.pending_payment;
    StayStatus stayStatus17 = StayStatus.checked_in;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    boolean b22 = invoice21.pay_invoice();
    Booking booking23 = invoice21.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus16.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.checked_in + "'", stayStatus17.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b22 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test131() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test131"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    invoice4.setBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking15);

  }

  @Test
  public void test132() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test132"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    boolean b18 = invoice17.pay_invoice();
    Booking booking19 = invoice17.getBooking();
    invoice8.setBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test133() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test133"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.pending_payment;
    StayStatus stayStatus14 = StayStatus.checked_out;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    boolean b19 = invoice18.pay_invoice();
    Booking booking20 = invoice18.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus13.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_out + "'", stayStatus14.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test134() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test134"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    boolean b20 = invoice19.pay_invoice();
    Booking booking21 = invoice19.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test135() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test135"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    boolean b20 = invoice19.pay_invoice();
    Booking booking21 = invoice19.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test136() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test136"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    boolean b21 = invoice20.pay_invoice();
    Booking booking22 = invoice20.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b21 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test137() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test137"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    boolean b21 = invoice20.pay_invoice();
    Booking booking22 = invoice20.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b21 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test138() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test138"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.pending_payment;
    StayStatus stayStatus17 = StayStatus.checked_out;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    boolean b22 = invoice21.pay_invoice();
    Booking booking23 = invoice21.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus16.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.checked_out + "'", stayStatus17.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b22 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test139() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test139"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test140() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test140"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setAmount((float)1);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test141() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test141"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.pending_payment;
    StayStatus stayStatus14 = StayStatus.not_arrived;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setAmount((float)1);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus13.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.not_arrived + "'", stayStatus14.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test142() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test142"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setAmount((float)1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test143() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test143"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setAmount((float)1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test144() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test144"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setAmount((float)1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test145() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test145"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setAmount((float)1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test146() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test146"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.pending_payment;
    StayStatus stayStatus17 = StayStatus.not_arrived;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setAmount((float)1);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus16.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.not_arrived + "'", stayStatus17.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test147() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test147"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test148() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test148"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setAmount((float)1);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test149() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test149"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.confirmed;
    StayStatus stayStatus14 = StayStatus.not_arrived;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setAmount((float)1);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.confirmed + "'", bookingStatus13.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.not_arrived + "'", stayStatus14.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test150() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test150"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setAmount((float)1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test151() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test151"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setAmount((float)1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test152() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test152"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setAmount((float)1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test153() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test153"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setAmount((float)1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test154() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test154"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.confirmed;
    StayStatus stayStatus17 = StayStatus.not_arrived;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setAmount((float)1);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.confirmed + "'", bookingStatus16.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.not_arrived + "'", stayStatus17.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test155() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test155"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test156() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test156"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setAmount((float)1);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test157() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test157"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.canceled;
    StayStatus stayStatus14 = StayStatus.not_arrived;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setAmount((float)1);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.canceled + "'", bookingStatus13.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.not_arrived + "'", stayStatus14.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test158() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test158"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.canceled;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setAmount((float)1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.canceled + "'", bookingStatus14.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test159() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test159"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.canceled;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setAmount((float)1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.canceled + "'", bookingStatus14.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test160() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test160"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setAmount((float)1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test161() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test161"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setAmount((float)1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test162() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test162"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.canceled;
    StayStatus stayStatus17 = StayStatus.not_arrived;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setAmount((float)1);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.canceled + "'", bookingStatus16.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.not_arrived + "'", stayStatus17.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test163() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test163"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test164() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test164"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setAmount((float)1);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test165() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test165"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.pending_payment;
    StayStatus stayStatus14 = StayStatus.checked_in;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setAmount((float)1);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus13.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_in + "'", stayStatus14.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test166() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test166"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setAmount((float)1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test167() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test167"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setAmount((float)1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test168() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test168"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setAmount((float)1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test169() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test169"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setAmount((float)1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test170() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test170"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.pending_payment;
    StayStatus stayStatus17 = StayStatus.checked_in;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setAmount((float)1);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus16.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.checked_in + "'", stayStatus17.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test171() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test171"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test172() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test172"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setAmount((float)1);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test173() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test173"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.confirmed;
    StayStatus stayStatus14 = StayStatus.checked_in;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setAmount((float)1);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.confirmed + "'", bookingStatus13.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_in + "'", stayStatus14.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test174() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test174"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setAmount((float)1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test175() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test175"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setAmount((float)1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test176() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test176"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setAmount((float)1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test177() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test177"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setAmount((float)1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test178() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test178"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.confirmed;
    StayStatus stayStatus17 = StayStatus.checked_in;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setAmount((float)1);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.confirmed + "'", bookingStatus16.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.checked_in + "'", stayStatus17.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test179() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test179"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test180() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test180"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setAmount((float)1);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test181() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test181"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.canceled;
    StayStatus stayStatus14 = StayStatus.checked_in;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setAmount((float)1);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.canceled + "'", bookingStatus13.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_in + "'", stayStatus14.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test182() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test182"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.canceled;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setAmount((float)1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.canceled + "'", bookingStatus14.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test183() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test183"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.canceled;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setAmount((float)1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.canceled + "'", bookingStatus14.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test184() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test184"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setAmount((float)1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test185() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test185"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setAmount((float)1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test186() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test186"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.canceled;
    StayStatus stayStatus17 = StayStatus.checked_in;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setAmount((float)1);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.canceled + "'", bookingStatus16.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.checked_in + "'", stayStatus17.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test187() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test187"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test188() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test188"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setAmount((float)1);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test189() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test189"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.pending_payment;
    StayStatus stayStatus14 = StayStatus.checked_out;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setAmount((float)1);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus13.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_out + "'", stayStatus14.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test190() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test190"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setAmount((float)1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test191() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test191"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setAmount((float)1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test192() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test192"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setAmount((float)1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test193() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test193"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setAmount((float)1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test194() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test194"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.pending_payment;
    StayStatus stayStatus17 = StayStatus.checked_out;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setAmount((float)1);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus16.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.checked_out + "'", stayStatus17.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test195() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test195"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test196() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test196"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setAmount((float)1);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test197() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test197"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.confirmed;
    StayStatus stayStatus14 = StayStatus.checked_out;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setAmount((float)1);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.confirmed + "'", bookingStatus13.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_out + "'", stayStatus14.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test198() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test198"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setAmount((float)1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test199() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test199"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setAmount((float)1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test200() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test200"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setAmount((float)1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test201() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test201"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setAmount((float)1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test202() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test202"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.confirmed;
    StayStatus stayStatus17 = StayStatus.checked_out;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setAmount((float)1);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.confirmed + "'", bookingStatus16.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.checked_out + "'", stayStatus17.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test203() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test203"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test204() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test204"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setAmount((float)1);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test205() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test205"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.canceled;
    StayStatus stayStatus14 = StayStatus.checked_out;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setAmount((float)1);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.canceled + "'", bookingStatus13.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_out + "'", stayStatus14.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test206() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test206"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.canceled;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setAmount((float)1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.canceled + "'", bookingStatus14.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test207() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test207"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.canceled;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setAmount((float)1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.canceled + "'", bookingStatus14.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test208() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test208"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setAmount((float)1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test209() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test209"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setAmount((float)1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test210() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test210"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.canceled;
    StayStatus stayStatus17 = StayStatus.checked_out;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setAmount((float)1);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.canceled + "'", bookingStatus16.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.checked_out + "'", stayStatus17.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test211() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test211"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test212() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test212"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setId(1);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test213() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test213"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.pending_payment;
    StayStatus stayStatus14 = StayStatus.not_arrived;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setId(1);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus13.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.not_arrived + "'", stayStatus14.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test214() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test214"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setId(1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test215() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test215"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setId(1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test216() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test216"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setId(1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test217() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test217"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setId(1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test218() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test218"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.pending_payment;
    StayStatus stayStatus17 = StayStatus.not_arrived;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setId(1);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus16.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.not_arrived + "'", stayStatus17.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test219() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test219"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test220() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test220"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setId(1);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test221() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test221"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.confirmed;
    StayStatus stayStatus14 = StayStatus.not_arrived;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setId(1);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.confirmed + "'", bookingStatus13.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.not_arrived + "'", stayStatus14.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test222() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test222"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setId(1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test223() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test223"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setId(1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test224() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test224"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setId(1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test225() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test225"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setId(1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test226() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test226"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.confirmed;
    StayStatus stayStatus17 = StayStatus.not_arrived;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setId(1);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.confirmed + "'", bookingStatus16.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.not_arrived + "'", stayStatus17.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test227() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test227"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test228() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test228"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setId(1);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test229() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test229"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.canceled;
    StayStatus stayStatus14 = StayStatus.not_arrived;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setId(1);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.canceled + "'", bookingStatus13.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.not_arrived + "'", stayStatus14.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test230() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test230"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.canceled;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setId(1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.canceled + "'", bookingStatus14.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test231() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test231"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.canceled;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setId(1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.canceled + "'", bookingStatus14.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test232() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test232"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setId(1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test233() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test233"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setId(1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test234() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test234"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.canceled;
    StayStatus stayStatus17 = StayStatus.not_arrived;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setId(1);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.canceled + "'", bookingStatus16.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.not_arrived + "'", stayStatus17.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test235() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test235"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test236() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test236"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setId(1);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test237() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test237"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.pending_payment;
    StayStatus stayStatus14 = StayStatus.checked_in;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setId(1);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus13.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_in + "'", stayStatus14.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test238() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test238"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setId(1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test239() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test239"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setId(1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test240() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test240"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setId(1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test241() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test241"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setId(1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test242() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test242"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.pending_payment;
    StayStatus stayStatus17 = StayStatus.checked_in;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setId(1);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus16.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.checked_in + "'", stayStatus17.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test243() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test243"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test244() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test244"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setId(1);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test245() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test245"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.confirmed;
    StayStatus stayStatus14 = StayStatus.checked_in;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setId(1);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.confirmed + "'", bookingStatus13.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_in + "'", stayStatus14.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test246() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test246"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setId(1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test247() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test247"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setId(1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test248() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test248"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setId(1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test249() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test249"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setId(1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test250() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test250"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.confirmed;
    StayStatus stayStatus17 = StayStatus.checked_in;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setId(1);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.confirmed + "'", bookingStatus16.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.checked_in + "'", stayStatus17.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test251() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test251"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test252() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test252"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setId(1);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test253() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test253"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.canceled;
    StayStatus stayStatus14 = StayStatus.checked_in;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setId(1);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.canceled + "'", bookingStatus13.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_in + "'", stayStatus14.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test254() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test254"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.canceled;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setId(1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.canceled + "'", bookingStatus14.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test255() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test255"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.canceled;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setId(1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.canceled + "'", bookingStatus14.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test256() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test256"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setId(1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test257() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test257"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setId(1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test258() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test258"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.canceled;
    StayStatus stayStatus17 = StayStatus.checked_in;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setId(1);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.canceled + "'", bookingStatus16.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.checked_in + "'", stayStatus17.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test259() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test259"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test260() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test260"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setId(1);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test261() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test261"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.pending_payment;
    StayStatus stayStatus14 = StayStatus.checked_out;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setId(1);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus13.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_out + "'", stayStatus14.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test262() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test262"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setId(1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test263() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test263"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setId(1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test264() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test264"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setId(1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test265() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test265"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setId(1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test266() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test266"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.pending_payment;
    StayStatus stayStatus17 = StayStatus.checked_out;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setId(1);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus16.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.checked_out + "'", stayStatus17.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test267() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test267"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test268() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test268"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.confirmed;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setId(1);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.confirmed + "'", bookingStatus12.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test269() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test269"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.confirmed;
    StayStatus stayStatus14 = StayStatus.checked_out;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setId(1);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.confirmed + "'", bookingStatus13.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_out + "'", stayStatus14.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test270() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test270"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setId(1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test271() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test271"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.confirmed;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setId(1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.confirmed + "'", bookingStatus14.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test272() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test272"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setId(1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test273() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test273"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.confirmed;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setId(1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.confirmed + "'", bookingStatus15.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test274() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test274"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.confirmed;
    StayStatus stayStatus17 = StayStatus.checked_out;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setId(1);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.confirmed + "'", bookingStatus16.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.checked_out + "'", stayStatus17.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test275() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test275"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test276() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test276"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setId(1);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test277() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test277"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.canceled;
    StayStatus stayStatus14 = StayStatus.checked_out;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setId(1);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.canceled + "'", bookingStatus13.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_out + "'", stayStatus14.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test278() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test278"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.canceled;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setId(1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.canceled + "'", bookingStatus14.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test279() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test279"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.canceled;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setId(1);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.canceled + "'", bookingStatus14.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test280() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test280"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setId(1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test281() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test281"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setId(1);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test282() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test282"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.canceled;
    StayStatus stayStatus17 = StayStatus.checked_out;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setId(1);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.canceled + "'", bookingStatus16.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.checked_out + "'", stayStatus17.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test283() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test283"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test284() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test284"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setPaid(true);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test285() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test285"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.pending_payment;
    StayStatus stayStatus14 = StayStatus.not_arrived;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setPaid(true);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus13.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.not_arrived + "'", stayStatus14.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test286() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test286"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setPaid(true);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test287() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test287"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setPaid(true);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test288() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test288"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setPaid(true);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test289() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test289"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setPaid(true);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test290() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test290"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.pending_payment;
    StayStatus stayStatus17 = StayStatus.not_arrived;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setPaid(true);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus16.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.not_arrived + "'", stayStatus17.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test291() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test291"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test292() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test292"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.not_arrived;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setPaid(true);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.not_arrived + "'", stayStatus13.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test293() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test293"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.canceled;
    StayStatus stayStatus14 = StayStatus.not_arrived;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setPaid(true);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.canceled + "'", bookingStatus13.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.not_arrived + "'", stayStatus14.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test294() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test294"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.canceled;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setPaid(true);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.canceled + "'", bookingStatus14.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test295() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test295"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.canceled;
    StayStatus stayStatus15 = StayStatus.not_arrived;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setPaid(true);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.canceled + "'", bookingStatus14.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.not_arrived + "'", stayStatus15.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test296() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test296"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setPaid(true);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test297() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test297"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.not_arrived;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setPaid(true);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.not_arrived + "'", stayStatus16.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test298() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test298"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.canceled;
    StayStatus stayStatus17 = StayStatus.not_arrived;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setPaid(true);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.canceled + "'", bookingStatus16.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.not_arrived + "'", stayStatus17.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test299() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test299"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test300() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test300"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setPaid(true);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test301() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test301"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.pending_payment;
    StayStatus stayStatus14 = StayStatus.checked_in;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setPaid(true);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus13.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_in + "'", stayStatus14.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test302() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test302"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setPaid(true);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test303() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test303"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setPaid(true);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test304() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test304"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setPaid(true);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test305() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test305"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setPaid(true);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test306() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test306"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.pending_payment;
    StayStatus stayStatus17 = StayStatus.checked_in;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setPaid(true);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus16.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.checked_in + "'", stayStatus17.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test307() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test307"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test308() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test308"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_in;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setPaid(true);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test309() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test309"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.canceled;
    StayStatus stayStatus14 = StayStatus.checked_in;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setPaid(true);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.canceled + "'", bookingStatus13.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_in + "'", stayStatus14.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test310() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test310"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.canceled;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setPaid(true);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.canceled + "'", bookingStatus14.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test311() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test311"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.canceled;
    StayStatus stayStatus15 = StayStatus.checked_in;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setPaid(true);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.canceled + "'", bookingStatus14.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test312() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test312"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setPaid(true);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test313() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test313"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_in;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setPaid(true);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test314() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test314"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.canceled;
    StayStatus stayStatus17 = StayStatus.checked_in;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setPaid(true);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.canceled + "'", bookingStatus16.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.checked_in + "'", stayStatus17.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test315() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test315"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test316() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test316"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.pending_payment;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setPaid(true);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus12.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test317() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test317"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.pending_payment;
    StayStatus stayStatus14 = StayStatus.checked_out;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setPaid(true);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus13.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_out + "'", stayStatus14.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test318() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test318"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setPaid(true);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test319() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test319"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.pending_payment;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setPaid(true);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus14.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test320() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test320"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setPaid(true);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test321() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test321"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.pending_payment;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setPaid(true);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus15.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test322() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test322"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.pending_payment;
    StayStatus stayStatus17 = StayStatus.checked_out;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setPaid(true);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus16.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.checked_out + "'", stayStatus17.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test323() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test323"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    invoice4.setBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test324() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test324"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    BookingStatus bookingStatus12 = BookingStatus.canceled;
    StayStatus stayStatus13 = StayStatus.checked_out;
    Booking booking15 = new Booking(1, 1, 1, bookingStatus12, stayStatus13, (float)1);
    boolean b16 = booking15.generate_invoice();
    Invoice invoice17 = booking15.getInvoice();
    invoice17.setPaid(true);
    Booking booking20 = invoice17.getBooking();
    invoice8.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus12 + "' != '" + BookingStatus.canceled + "'", bookingStatus12.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test325() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test325"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    BookingStatus bookingStatus13 = BookingStatus.canceled;
    StayStatus stayStatus14 = StayStatus.checked_out;
    Booking booking16 = new Booking(1, 1, 1, bookingStatus13, stayStatus14, (float)1);
    boolean b17 = booking16.generate_invoice();
    Invoice invoice18 = booking16.getInvoice();
    invoice18.setPaid(true);
    Booking booking21 = invoice18.getBooking();
    invoice8.setBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus13 + "' != '" + BookingStatus.canceled + "'", bookingStatus13.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_out + "'", stayStatus14.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test326() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test326"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus14 = BookingStatus.canceled;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setPaid(true);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.canceled + "'", bookingStatus14.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test327() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test327"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    BookingStatus bookingStatus14 = BookingStatus.canceled;
    StayStatus stayStatus15 = StayStatus.checked_out;
    Booking booking17 = new Booking(1, 1, 1, bookingStatus14, stayStatus15, (float)1);
    boolean b18 = booking17.generate_invoice();
    Invoice invoice19 = booking17.getInvoice();
    invoice19.setPaid(true);
    Booking booking22 = invoice19.getBooking();
    invoice8.setBooking(booking22);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus14 + "' != '" + BookingStatus.canceled + "'", bookingStatus14.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test328() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test328"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setPaid(true);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test329() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test329"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    BookingStatus bookingStatus15 = BookingStatus.canceled;
    StayStatus stayStatus16 = StayStatus.checked_out;
    Booking booking18 = new Booking(1, 1, 1, bookingStatus15, stayStatus16, (float)1);
    boolean b19 = booking18.generate_invoice();
    Invoice invoice20 = booking18.getInvoice();
    invoice20.setPaid(true);
    Booking booking23 = invoice20.getBooking();
    invoice8.setBooking(booking23);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    org.junit.Assert.assertTrue("'" + bookingStatus15 + "' != '" + BookingStatus.canceled + "'", bookingStatus15.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test330() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test330"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    BookingStatus bookingStatus16 = BookingStatus.canceled;
    StayStatus stayStatus17 = StayStatus.checked_out;
    Booking booking19 = new Booking(1, 1, 1, bookingStatus16, stayStatus17, (float)1);
    boolean b20 = booking19.generate_invoice();
    Invoice invoice21 = booking19.getInvoice();
    invoice21.setPaid(true);
    Booking booking24 = invoice21.getBooking();
    invoice8.setBooking(booking24);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    org.junit.Assert.assertTrue("'" + bookingStatus16 + "' != '" + BookingStatus.canceled + "'", bookingStatus16.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus17 + "' != '" + StayStatus.checked_out + "'", stayStatus17.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice21);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test331() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test331"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test332() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test332"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test333() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test333"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test334() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test334"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test335() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test335"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test336() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test336"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test337() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test337"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test338() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test338"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test339() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test339"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test340() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test340"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test341() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test341"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test342() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test342"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test343() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test343"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test344() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test344"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test345() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test345"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test346() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test346"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test347() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test347"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test348() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test348"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test349() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test349"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test350() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test350"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test351() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test351"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test352() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test352"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test353() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test353"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test354() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test354"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);

  }

  @Test
  public void test355() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test355"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setPaid(true);
    invoice15.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test356() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test356"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setPaid(true);
    invoice15.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test357() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test357"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setPaid(true);
    invoice15.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test358() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test358"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setPaid(true);
    invoice15.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test359() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test359"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setPaid(true);
    invoice15.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test360() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test360"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setPaid(true);
    invoice15.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);

  }

  @Test
  public void test361() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test361"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setPaid(true);
    invoice10.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test362() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test362"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setPaid(true);
    invoice10.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test363() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test363"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setPaid(true);
    invoice10.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test364() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test364"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setPaid(true);
    invoice10.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test365() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test365"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setPaid(true);
    invoice10.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test366() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test366"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setPaid(true);
    invoice10.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);

  }

  @Test
  public void test367() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test367"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test368() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test368"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test369() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test369"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test370() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test370"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test371() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test371"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test372() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test372"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test373() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test373"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test374() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test374"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test375() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test375"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test376() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test376"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test377() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test377"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test378() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test378"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test379() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test379"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    boolean b15 = invoice14.pay_invoice();
    Booking booking16 = invoice14.getBooking();
    person5.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b15 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test380() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test380"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    boolean b15 = invoice14.pay_invoice();
    Booking booking16 = invoice14.getBooking();
    person5.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b15 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test381() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test381"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    boolean b15 = invoice14.pay_invoice();
    Booking booking16 = invoice14.getBooking();
    person5.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b15 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test382() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test382"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test383() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test383"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test384() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test384"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test385() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test385"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test386() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test386"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test387() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test387"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test388() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test388"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test389() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test389"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test390() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test390"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test391() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test391"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test392() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test392"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test393() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test393"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test394() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test394"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test395() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test395"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test396() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test396"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test397() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test397"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test398() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test398"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test399() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test399"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test400() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test400"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test401() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test401"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test402() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test402"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test403() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test403"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test404() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test404"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test405() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test405"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test406() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test406"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    room4.addBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking15);

  }

  @Test
  public void test407() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test407"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    room4.addBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking15);

  }

  @Test
  public void test408() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test408"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    room4.addBooking(booking15);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking15);

  }

  @Test
  public void test409() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test409"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test410() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test410"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test411() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test411"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test412() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test412"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test413() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test413"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test414() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test414"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test415() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test415"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test416() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test416"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test417() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test417"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test418() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test418"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test419() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test419"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test420() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test420"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test421() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test421"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test422() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test422"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test423() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test423"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test424() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test424"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test425() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test425"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test426() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test426"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test427() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test427"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test428() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test428"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test429() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test429"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test430() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test430"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test431() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test431"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test432() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test432"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    room4.addBooking(booking16);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking16);

  }

  @Test
  public void test433() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test433"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    Booking booking10 = invoice8.getBooking();
    booking10.setPrice((float)1);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking10.addRoom(room17);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking10);

  }

  @Test
  public void test434() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test434"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    Booking booking10 = invoice8.getBooking();
    booking10.setPrice((float)1);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking10.addRoom(room17);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking10);

  }

  @Test
  public void test435() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test435"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    Booking booking10 = invoice8.getBooking();
    booking10.setPrice((float)1);
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking10.addRoom(room17);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking10);

  }

  @Test
  public void test436() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test436"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test437() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test437"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test438() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test438"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test439() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test439"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test440() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test440"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test441() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test441"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test442() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test442"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test443() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test443"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test444() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test444"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test445() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test445"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test446() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test446"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test447() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test447"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test448() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test448"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test449() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test449"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test450() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test450"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test451() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test451"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test452() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test452"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test453() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test453"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test454() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test454"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test455() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test455"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test456() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test456"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test457() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test457"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test458() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test458"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test459() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test459"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking11.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test460() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test460"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking12);

  }

  @Test
  public void test461() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test461"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking12);

  }

  @Test
  public void test462() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test462"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking12);

  }

  @Test
  public void test463() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test463"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking12);

  }

  @Test
  public void test464() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test464"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking12);

  }

  @Test
  public void test465() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test465"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    Room room17 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room17);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b11 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking12);

  }

  @Test
  public void test466() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test466"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test467() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test467"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test468() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test468"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test469() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test469"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test470() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test470"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test471() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test471"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test472() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test472"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test473() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test473"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test474() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test474"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test475() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test475"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test476() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test476"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test477() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test477"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test478() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test478"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test479() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test479"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test480() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test480"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test481() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test481"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test482() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test482"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test483() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test483"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test484() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test484"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test485() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test485"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test486() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test486"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    Room room18 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking13);

  }

  @Test
  public void test487() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test487"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    Booking booking10 = invoice8.getBooking();
    booking10.setPrice((float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking10.setBooking_contact(person18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking10);

  }

  @Test
  public void test488() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test488"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    Booking booking10 = invoice8.getBooking();
    booking10.setPrice((float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking10.setBooking_contact(person18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking10);

  }

  @Test
  public void test489() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test489"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    boolean b9 = invoice8.pay_invoice();
    Booking booking10 = invoice8.getBooking();
    booking10.setPrice((float)1);
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking10.setBooking_contact(person18);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b9 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking10);

  }

  @Test
  public void test490() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test490"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person19);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test491() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test491"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person19);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test492() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test492"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person19);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test493() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test493"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person19);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test494() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test494"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person19);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test495() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test495"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person19);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test496() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test496"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person19);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test497() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test497"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person19);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test498() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test498"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person19);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test499() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test499"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person19);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

  @Test
  public void test500() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest3.test500"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    Booking booking11 = invoice8.getBooking();
    booking11.setPrice((float)1);
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking11.setBooking_contact(person19);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking11);

  }

}
