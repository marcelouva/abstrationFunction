
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest4 {

  public static boolean debug = false;

  @Test
  public void test001() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test001"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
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
  public void test002() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test002"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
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
  public void test003() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test003"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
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
  public void test004() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test004"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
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
  public void test005() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test005"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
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
  public void test006() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test006"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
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
  public void test007() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test007"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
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
  public void test008() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test008"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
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
  public void test009() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test009"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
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
  public void test010() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test010"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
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
  public void test011() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test011"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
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
  public void test012() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test012"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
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
  public void test013() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test013"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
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
  public void test014() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test014"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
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
  public void test015() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test015"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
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
  public void test016() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test016"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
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
  public void test017() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test017"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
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
  public void test018() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test018"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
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
  public void test019() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test019"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    Person person18 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person18);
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
  public void test020() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test020"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test021() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test021"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test022() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test022"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test023() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test023"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test024() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test024"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test025() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test025"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test026() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test026"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test027() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test027"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test028() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test028"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test029() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test029"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test030() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test030"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test031() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test031"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test032() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test032"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test033() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test033"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test034() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test034"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test035() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test035"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test036() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test036"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test037() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test037"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test038() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test038"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test039() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test039"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test040() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test040"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    Person person19 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person19);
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
  public void test041() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test041"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    booking12.setPrice((float)1);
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
  public void test042() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test042"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    booking12.setPrice((float)1);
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
  public void test043() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test043"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    booking12.setPrice((float)1);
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
  public void test044() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test044"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    booking12.setPrice((float)1);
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
  public void test045() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test045"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    booking12.setPrice((float)1);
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
  public void test046() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test046"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    booking12.setPrice((float)1);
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
  public void test047() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test047"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test048() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test048"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test049() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test049"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test050() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test050"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test051() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test051"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test052() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test052"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test053() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test053"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test054() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test054"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test055() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test055"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test056() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test056"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test057() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test057"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test058() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test058"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test059() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test059"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test060() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test060"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test061() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test061"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test062() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test062"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test063() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test063"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test064() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test064"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test065() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test065"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test066() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test066"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test067() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test067"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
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
  public void test068() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test068"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    boolean b15 = invoice14.pay_invoice();
    Booking booking16 = invoice14.getBooking();
    person5.addBooking(booking16);
    java.util.List<Booking> list_booking18 = person5.getBookings();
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
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking18);

  }

  @Test
  public void test069() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test069"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    boolean b15 = invoice14.pay_invoice();
    Booking booking16 = invoice14.getBooking();
    person5.addBooking(booking16);
    java.util.List<Booking> list_booking18 = person5.getBookings();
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
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking18);

  }

  @Test
  public void test070() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test070"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    boolean b15 = invoice14.pay_invoice();
    Booking booking16 = invoice14.getBooking();
    person5.addBooking(booking16);
    java.util.List<Booking> list_booking18 = person5.getBookings();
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
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking18);

  }

  @Test
  public void test071() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test071"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test072() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test072"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test073() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test073"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test074() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test074"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test075() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test075"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test076() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test076"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test077() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test077"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test078() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test078"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test079() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test079"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test080() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test080"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test081() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test081"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test082() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test082"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test083() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test083"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test084() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test084"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test085() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test085"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test086() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test086"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test087() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test087"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test088() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test088"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test089() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test089"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test090() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test090"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test091() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test091"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test092() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test092"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test093() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test093"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test094() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test094"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking19 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking19);

  }

  @Test
  public void test095() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test095"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    boolean b13 = invoice8.pay_invoice();
    Booking booking14 = invoice8.getBooking();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking14);

  }

  @Test
  public void test096() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test096"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    boolean b13 = invoice8.pay_invoice();
    Booking booking14 = invoice8.getBooking();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking14);

  }

  @Test
  public void test097() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test097"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    boolean b13 = invoice8.pay_invoice();
    Booking booking14 = invoice8.getBooking();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking14);

  }

  @Test
  public void test098() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test098"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking15);

  }

  @Test
  public void test099() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test099"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking15);

  }

  @Test
  public void test100() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test100"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking15);

  }

  @Test
  public void test101() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test101"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking15);

  }

  @Test
  public void test102() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test102"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking15);

  }

  @Test
  public void test103() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test103"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice8);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking15);

  }

  @Test
  public void test104() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test104"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setAmount((float)1);
    boolean b19 = invoice16.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test105() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test105"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setAmount((float)1);
    boolean b19 = invoice16.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test106() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test106"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setAmount((float)1);
    boolean b19 = invoice16.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test107() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test107"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setAmount((float)1);
    boolean b20 = invoice17.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test108() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test108"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setAmount((float)1);
    boolean b20 = invoice17.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test109() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test109"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setAmount((float)1);
    boolean b20 = invoice17.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test110() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test110"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    boolean b19 = invoice14.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test111() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test111"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    boolean b19 = invoice14.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test112() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test112"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    boolean b19 = invoice14.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test113() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test113"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setId(1);
    invoice15.setAmount((float)1);
    boolean b20 = invoice15.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test114() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test114"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setId(1);
    invoice15.setAmount((float)1);
    boolean b20 = invoice15.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test115() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test115"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setId(1);
    invoice15.setAmount((float)1);
    boolean b20 = invoice15.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b14 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice15);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test116() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test116"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setId(1);
    invoice10.setAmount((float)1);
    boolean b15 = invoice10.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b15 == true);

  }

  @Test
  public void test117() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test117"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setId(1);
    invoice10.setAmount((float)1);
    boolean b15 = invoice10.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b15 == true);

  }

  @Test
  public void test118() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test118"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setId(1);
    invoice10.setAmount((float)1);
    boolean b15 = invoice10.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b15 == true);

  }

  @Test
  public void test119() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test119"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    boolean b19 = invoice16.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test120() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test120"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    boolean b19 = invoice16.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test121() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test121"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    boolean b19 = invoice16.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);

  }

  @Test
  public void test122() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test122"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    boolean b20 = invoice17.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test123() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test123"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    boolean b20 = invoice17.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test124() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test124"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    boolean b20 = invoice17.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b20 == true);

  }

  @Test
  public void test125() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test125"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    invoice16.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test126() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test126"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    invoice16.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test127() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test127"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    invoice16.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test128() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test128"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    invoice16.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test129() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test129"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    invoice16.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test130() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test130"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    invoice16.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test131() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test131"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    invoice16.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test132() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test132"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    invoice16.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test133() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test133"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setId(1);
    invoice16.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test134() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test134"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    invoice17.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test135() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test135"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    invoice17.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test136() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test136"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    invoice17.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test137() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test137"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    invoice17.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test138() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test138"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    invoice17.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test139() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test139"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    invoice17.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test140() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test140"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    invoice17.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test141() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test141"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    invoice17.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.confirmed + "'", bookingStatus3.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test142() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test142"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setId(1);
    invoice17.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test143() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test143"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setPaid(true);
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
  public void test144() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test144"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setPaid(true);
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
  public void test145() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test145"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setPaid(true);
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
  public void test146() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test146"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setPaid(true);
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
  public void test147() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test147"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setPaid(true);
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
  public void test148() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test148"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Room room12 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room12);
    Invoice invoice14 = booking6.getInvoice();
    invoice14.setPaid(true);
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
  public void test149() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test149"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setPaid(true);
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
  public void test150() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test150"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setPaid(true);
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
  public void test151() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test151"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setPaid(true);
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
  public void test152() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test152"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setPaid(true);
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
  public void test153() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test153"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setPaid(true);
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
  public void test154() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test154"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    Person person12 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person12);
    boolean b14 = booking6.generate_invoice();
    Invoice invoice15 = booking6.getInvoice();
    invoice15.setPaid(true);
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
  public void test155() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test155"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setPaid(true);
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
  public void test156() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test156"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setPaid(true);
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
  public void test157() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test157"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setPaid(true);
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
  public void test158() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test158"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setPaid(true);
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
  public void test159() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test159"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setPaid(true);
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
  public void test160() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test160"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Invoice invoice10 = booking6.getInvoice();
    invoice10.setPaid(true);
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
  public void test161() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test161"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
    invoice16.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test162() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test162"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
    invoice16.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test163() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test163"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
    invoice16.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test164() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test164"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
    invoice16.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test165() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test165"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
    invoice16.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test166() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test166"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
    invoice16.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test167() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test167"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
    invoice17.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test168() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test168"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
    invoice17.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test169() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test169"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
    invoice17.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test170() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test170"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
    invoice17.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test171() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test171"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
    invoice17.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test172() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test172"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
    invoice17.setAmount((float)1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test173() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test173"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room20);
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
  public void test174() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test174"); }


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
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking19.addRoom(room24);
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
  public void test175() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test175"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room20);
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
  public void test176() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test176"); }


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
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking19.addRoom(room24);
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
  public void test177() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test177"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room20);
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
  public void test178() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test178"); }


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
    Room room24 = new Room(1, 1, "Messi", (float)1);
    booking19.addRoom(room24);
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
  public void test179() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test179"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test180() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test180"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test181() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test181"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test182() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test182"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test183() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test183"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test184() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test184"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test185() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test185"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test186() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test186"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test187() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test187"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test188() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test188"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test189() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test189"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test190() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test190"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test191() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test191"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test192() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test192"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test193() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test193"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test194() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test194"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test195() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test195"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test196"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test197() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test197"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test198() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test198"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test199() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test199"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test200() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test200"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test201() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test201"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test202() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test202"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    Room room21 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room21);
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
  public void test203() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test203"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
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
  public void test204() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test204"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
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
  public void test205() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test205"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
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
  public void test206() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test206"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test207() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test207"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test208() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test208"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test209() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test209"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test210() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test210"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test211() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test211"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test212() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test212"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test213() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test213"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test214() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test214"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test215() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test215"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test216() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test216"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test217() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test217"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test218() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test218"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test219() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test219"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test220() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test220"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test221() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test221"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test222() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test222"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test223() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test223"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test224() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test224"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test225() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test225"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test226() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test226"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test227() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test227"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test228() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test228"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test229() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test229"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    Person person22 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person22);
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
  public void test230() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test230"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    booking15.setPrice((float)1);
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
  public void test231() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test231"); }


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
    booking19.setPrice((float)1);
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
  public void test232() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test232"); }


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
    booking20.setPrice((float)1);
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
  public void test233() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test233"); }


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
    booking21.setPrice((float)1);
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
  public void test234() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test234"); }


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
    booking21.setPrice((float)1);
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
  public void test235() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test235"); }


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
    booking22.setPrice((float)1);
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
  public void test236() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test236"); }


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
    booking22.setPrice((float)1);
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
  public void test237() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test237"); }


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
    booking23.setPrice((float)1);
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
  public void test238() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test238"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    booking15.setPrice((float)1);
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
  public void test239() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test239"); }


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
    booking19.setPrice((float)1);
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
  public void test240() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test240"); }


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
    booking20.setPrice((float)1);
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
  public void test241() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test241"); }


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
    booking21.setPrice((float)1);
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
  public void test242() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test242"); }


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
    booking21.setPrice((float)1);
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
  public void test243() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test243"); }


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
    booking22.setPrice((float)1);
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
  public void test244() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test244"); }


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
    booking22.setPrice((float)1);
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
  public void test245() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test245"); }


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
    booking23.setPrice((float)1);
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
  public void test246() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test246"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    booking15.setPrice((float)1);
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
  public void test247() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test247"); }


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
    booking19.setPrice((float)1);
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
  public void test248() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test248"); }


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
    booking20.setPrice((float)1);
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
  public void test249() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test249"); }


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
    booking21.setPrice((float)1);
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
  public void test250() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test250"); }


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
    booking21.setPrice((float)1);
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
  public void test251() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test251"); }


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
    booking22.setPrice((float)1);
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
  public void test252() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test252"); }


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
    booking22.setPrice((float)1);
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
  public void test253() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test253"); }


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
    booking23.setPrice((float)1);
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
  public void test254() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test254"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test255() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test255"); }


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
    booking20.setPrice((float)1);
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
  public void test256() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test256"); }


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
    booking21.setPrice((float)1);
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
  public void test257() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test257"); }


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
    booking22.setPrice((float)1);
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
  public void test258() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test258"); }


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
    booking22.setPrice((float)1);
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
  public void test259() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test259"); }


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
    booking23.setPrice((float)1);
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
  public void test260() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test260"); }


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
    booking23.setPrice((float)1);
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
  public void test261() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test261"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test262() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test262"); }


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
    booking20.setPrice((float)1);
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
  public void test263() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test263"); }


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
    booking21.setPrice((float)1);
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
  public void test264() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test264"); }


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
    booking22.setPrice((float)1);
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
  public void test265() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test265"); }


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
    booking22.setPrice((float)1);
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
  public void test266() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test266"); }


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
    booking23.setPrice((float)1);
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
  public void test267() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test267"); }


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
    booking23.setPrice((float)1);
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
  public void test268() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test268"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test269() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test269"); }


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
    booking20.setPrice((float)1);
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
  public void test270() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test270"); }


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
    booking21.setPrice((float)1);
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
  public void test271() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test271"); }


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
    booking22.setPrice((float)1);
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
  public void test272() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test272"); }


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
    booking22.setPrice((float)1);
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
  public void test273() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test273"); }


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
    booking23.setPrice((float)1);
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
  public void test274() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test274"); }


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
    booking23.setPrice((float)1);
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
  public void test275() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test275"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test276() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test276"); }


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
    booking20.setPrice((float)1);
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
  public void test277() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test277"); }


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
    booking21.setPrice((float)1);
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
  public void test278() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test278"); }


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
    booking22.setPrice((float)1);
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
  public void test279() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test279"); }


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
    booking22.setPrice((float)1);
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
  public void test280() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test280"); }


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
    booking23.setPrice((float)1);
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
  public void test281() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test281"); }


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
    booking23.setPrice((float)1);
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
  public void test282() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test282"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test283() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test283"); }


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
    booking20.setPrice((float)1);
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
  public void test284() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test284"); }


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
    booking21.setPrice((float)1);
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
  public void test285() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test285"); }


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
    booking22.setPrice((float)1);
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
  public void test286() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test286"); }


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
    booking22.setPrice((float)1);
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
  public void test287() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test287"); }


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
    booking23.setPrice((float)1);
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
  public void test288() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test288"); }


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
    booking23.setPrice((float)1);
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
  public void test289() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test289"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test290() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test290"); }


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
    booking20.setPrice((float)1);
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
  public void test291() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test291"); }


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
    booking21.setPrice((float)1);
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
  public void test292() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test292"); }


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
    booking22.setPrice((float)1);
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
  public void test293() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test293"); }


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
    booking22.setPrice((float)1);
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
  public void test294() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test294"); }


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
    booking23.setPrice((float)1);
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
  public void test295() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test295"); }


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
    booking23.setPrice((float)1);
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
  public void test296() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test296"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test297() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test297"); }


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
    booking20.setPrice((float)1);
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
  public void test298() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test298"); }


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
    booking21.setPrice((float)1);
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
  public void test299() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test299"); }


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
    booking22.setPrice((float)1);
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
  public void test300() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test300"); }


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
    booking22.setPrice((float)1);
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
  public void test301() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test301"); }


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
    booking23.setPrice((float)1);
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
  public void test302() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test302"); }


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
    booking23.setPrice((float)1);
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
  public void test303() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test303"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test304() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test304"); }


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
    booking20.setPrice((float)1);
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
  public void test305() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test305"); }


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
    booking21.setPrice((float)1);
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
  public void test306() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test306"); }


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
    booking22.setPrice((float)1);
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
  public void test307() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test307"); }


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
    booking22.setPrice((float)1);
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
  public void test308() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test308"); }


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
    booking23.setPrice((float)1);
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
  public void test309() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test309"); }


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
    booking23.setPrice((float)1);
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
  public void test310() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test310"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test311() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test311"); }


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
    booking20.setPrice((float)1);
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
  public void test312() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test312"); }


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
    booking21.setPrice((float)1);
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
  public void test313() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test313"); }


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
    booking22.setPrice((float)1);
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
  public void test314() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test314"); }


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
    booking22.setPrice((float)1);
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
  public void test315() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test315"); }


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
    booking23.setPrice((float)1);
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
  public void test316() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test316"); }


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
    booking23.setPrice((float)1);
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
  public void test317() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test317"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test318() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test318"); }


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
    booking20.setPrice((float)1);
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
  public void test319() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test319"); }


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
    booking21.setPrice((float)1);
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
  public void test320() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test320"); }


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
    booking22.setPrice((float)1);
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
  public void test321() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test321"); }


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
    booking22.setPrice((float)1);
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
  public void test322() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test322"); }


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
    booking23.setPrice((float)1);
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
  public void test323() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test323"); }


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
    booking23.setPrice((float)1);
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
  public void test324() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test324"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test325() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test325"); }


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
    booking20.setPrice((float)1);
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
  public void test326() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test326"); }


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
    booking21.setPrice((float)1);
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
  public void test327() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test327"); }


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
    booking22.setPrice((float)1);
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
  public void test328() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test328"); }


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
    booking22.setPrice((float)1);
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
  public void test329() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test329"); }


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
    booking23.setPrice((float)1);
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
  public void test330() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test330"); }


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
    booking23.setPrice((float)1);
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
  public void test331() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test331"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test332() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test332"); }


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
    booking20.setPrice((float)1);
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
  public void test333() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test333"); }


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
    booking21.setPrice((float)1);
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
  public void test334() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test334"); }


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
    booking22.setPrice((float)1);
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
  public void test335() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test335"); }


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
    booking22.setPrice((float)1);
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
  public void test336() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test336"); }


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
    booking23.setPrice((float)1);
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
  public void test337() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test337"); }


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
    booking23.setPrice((float)1);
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
  public void test338() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test338"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test339() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test339"); }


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
    booking20.setPrice((float)1);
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
  public void test340() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test340"); }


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
    booking21.setPrice((float)1);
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
  public void test341() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test341"); }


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
    booking22.setPrice((float)1);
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
  public void test342() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test342"); }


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
    booking22.setPrice((float)1);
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
  public void test343() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test343"); }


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
    booking23.setPrice((float)1);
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
  public void test344() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test344"); }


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
    booking23.setPrice((float)1);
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
  public void test345() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test345"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test346() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test346"); }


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
    booking20.setPrice((float)1);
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
  public void test347() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test347"); }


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
    booking21.setPrice((float)1);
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
  public void test348() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test348"); }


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
    booking22.setPrice((float)1);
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
  public void test349() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test349"); }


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
    booking22.setPrice((float)1);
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
  public void test350() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test350"); }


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
    booking23.setPrice((float)1);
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
  public void test351() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test351"); }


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
    booking23.setPrice((float)1);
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
  public void test352() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test352"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test353() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test353"); }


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
    booking20.setPrice((float)1);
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
  public void test354() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test354"); }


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
    booking21.setPrice((float)1);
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
  public void test355() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test355"); }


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
    booking22.setPrice((float)1);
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
  public void test356() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test356"); }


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
    booking22.setPrice((float)1);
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
  public void test357() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test357"); }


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
    booking23.setPrice((float)1);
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
  public void test358() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test358"); }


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
    booking23.setPrice((float)1);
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
  public void test359() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test359"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test360() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test360"); }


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
    booking20.setPrice((float)1);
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
  public void test361() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test361"); }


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
    booking21.setPrice((float)1);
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
  public void test362() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test362"); }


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
    booking22.setPrice((float)1);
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
  public void test363() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test363"); }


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
    booking22.setPrice((float)1);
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
  public void test364() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test364"); }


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
    booking23.setPrice((float)1);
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
  public void test365() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test365"); }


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
    booking23.setPrice((float)1);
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
  public void test366() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test366"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test367() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test367"); }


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
    booking20.setPrice((float)1);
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
  public void test368() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test368"); }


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
    booking21.setPrice((float)1);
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
  public void test369() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test369"); }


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
    booking22.setPrice((float)1);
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
  public void test370() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test370"); }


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
    booking22.setPrice((float)1);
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
  public void test371() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test371"); }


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
    booking23.setPrice((float)1);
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
  public void test372() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test372"); }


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
    booking23.setPrice((float)1);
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
  public void test373() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test373"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test374() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test374"); }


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
    booking20.setPrice((float)1);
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
  public void test375() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test375"); }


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
    booking21.setPrice((float)1);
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
  public void test376() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test376"); }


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
    booking22.setPrice((float)1);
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
  public void test377() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test377"); }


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
    booking22.setPrice((float)1);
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
  public void test378() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test378"); }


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
    booking23.setPrice((float)1);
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
  public void test379() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test379"); }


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
    booking23.setPrice((float)1);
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
  public void test380() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test380"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test381() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test381"); }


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
    booking20.setPrice((float)1);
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
  public void test382() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test382"); }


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
    booking21.setPrice((float)1);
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
  public void test383() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test383"); }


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
    booking22.setPrice((float)1);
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
  public void test384() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test384"); }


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
    booking22.setPrice((float)1);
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
  public void test385() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test385"); }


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
    booking23.setPrice((float)1);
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
  public void test386() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test386"); }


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
    booking23.setPrice((float)1);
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
  public void test387() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test387"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test388() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test388"); }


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
    booking20.setPrice((float)1);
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
  public void test389() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test389"); }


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
    booking21.setPrice((float)1);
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
  public void test390() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test390"); }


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
    booking22.setPrice((float)1);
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
  public void test391() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test391"); }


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
    booking22.setPrice((float)1);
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
  public void test392() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test392"); }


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
    booking23.setPrice((float)1);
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
  public void test393() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test393"); }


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
    booking23.setPrice((float)1);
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
  public void test394() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test394"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test395() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test395"); }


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
    booking20.setPrice((float)1);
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
  public void test396() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test396"); }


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
    booking21.setPrice((float)1);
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
  public void test397() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test397"); }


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
    booking22.setPrice((float)1);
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
  public void test398() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test398"); }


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
    booking22.setPrice((float)1);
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
  public void test399() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test399"); }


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
    booking23.setPrice((float)1);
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
  public void test400() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test400"); }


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
    booking23.setPrice((float)1);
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
  public void test401() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test401"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test402() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test402"); }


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
    booking20.setPrice((float)1);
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
  public void test403() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test403"); }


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
    booking21.setPrice((float)1);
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
  public void test404() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test404"); }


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
    booking22.setPrice((float)1);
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
  public void test405() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test405"); }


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
    booking22.setPrice((float)1);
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
  public void test406() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test406"); }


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
    booking23.setPrice((float)1);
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
  public void test407() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test407"); }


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
    booking23.setPrice((float)1);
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
  public void test408() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test408"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test409() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test409"); }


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
    booking20.setPrice((float)1);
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
  public void test410() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test410"); }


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
    booking21.setPrice((float)1);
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
  public void test411() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test411"); }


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
    booking22.setPrice((float)1);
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
  public void test412() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test412"); }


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
    booking22.setPrice((float)1);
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
  public void test413() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test413"); }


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
    booking23.setPrice((float)1);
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
  public void test414() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test414"); }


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
    booking23.setPrice((float)1);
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
  public void test415() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test415"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test416() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test416"); }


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
    booking20.setPrice((float)1);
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
  public void test417() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test417"); }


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
    booking21.setPrice((float)1);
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
  public void test418() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test418"); }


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
    booking22.setPrice((float)1);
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
  public void test419() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test419"); }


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
    booking22.setPrice((float)1);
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
  public void test420() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test420"); }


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
    booking23.setPrice((float)1);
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
  public void test421() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test421"); }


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
    booking23.setPrice((float)1);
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
  public void test422() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test422"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    invoice4.setBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test423() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test423"); }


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
    boolean b20 = invoice17.pay_invoice();
    Booking booking21 = invoice17.getBooking();
    invoice8.setBooking(booking21);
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
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test424() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test424"); }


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
    boolean b21 = invoice18.pay_invoice();
    Booking booking22 = invoice18.getBooking();
    invoice8.setBooking(booking22);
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
    org.junit.Assert.assertTrue(b21 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test425() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test425"); }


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
    boolean b22 = invoice19.pay_invoice();
    Booking booking23 = invoice19.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertTrue(b22 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test426() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test426"); }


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
    boolean b22 = invoice19.pay_invoice();
    Booking booking23 = invoice19.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertTrue(b22 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test427() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test427"); }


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
    boolean b23 = invoice20.pay_invoice();
    Booking booking24 = invoice20.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertTrue(b23 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test428() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test428"); }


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
    boolean b23 = invoice20.pay_invoice();
    Booking booking24 = invoice20.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertTrue(b23 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test429() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test429"); }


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
    boolean b24 = invoice21.pay_invoice();
    Booking booking25 = invoice21.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertTrue(b24 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test430() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test430"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    invoice4.setBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test431() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test431"); }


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
    boolean b20 = invoice17.pay_invoice();
    Booking booking21 = invoice17.getBooking();
    invoice8.setBooking(booking21);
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
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test432() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test432"); }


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
    boolean b21 = invoice18.pay_invoice();
    Booking booking22 = invoice18.getBooking();
    invoice8.setBooking(booking22);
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
    org.junit.Assert.assertTrue(b21 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test433() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test433"); }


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
    boolean b22 = invoice19.pay_invoice();
    Booking booking23 = invoice19.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertTrue(b22 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test434() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test434"); }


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
    boolean b22 = invoice19.pay_invoice();
    Booking booking23 = invoice19.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertTrue(b22 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test435() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test435"); }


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
    boolean b23 = invoice20.pay_invoice();
    Booking booking24 = invoice20.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertTrue(b23 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test436() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test436"); }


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
    boolean b23 = invoice20.pay_invoice();
    Booking booking24 = invoice20.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertTrue(b23 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test437() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test437"); }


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
    boolean b24 = invoice21.pay_invoice();
    Booking booking25 = invoice21.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertTrue(b24 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test438() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test438"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    invoice4.setBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test439() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test439"); }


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
    boolean b20 = invoice17.pay_invoice();
    Booking booking21 = invoice17.getBooking();
    invoice8.setBooking(booking21);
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
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test440() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test440"); }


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
    boolean b21 = invoice18.pay_invoice();
    Booking booking22 = invoice18.getBooking();
    invoice8.setBooking(booking22);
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
    org.junit.Assert.assertTrue(b21 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test441() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test441"); }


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
    boolean b22 = invoice19.pay_invoice();
    Booking booking23 = invoice19.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertTrue(b22 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test442() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test442"); }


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
    boolean b22 = invoice19.pay_invoice();
    Booking booking23 = invoice19.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertTrue(b22 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test443() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test443"); }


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
    boolean b23 = invoice20.pay_invoice();
    Booking booking24 = invoice20.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertTrue(b23 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test444() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test444"); }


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
    boolean b23 = invoice20.pay_invoice();
    Booking booking24 = invoice20.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertTrue(b23 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test445() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test445"); }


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
    boolean b24 = invoice21.pay_invoice();
    Booking booking25 = invoice21.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertTrue(b24 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test446() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test446"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    invoice4.setBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test447() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test447"); }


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
    boolean b20 = invoice17.pay_invoice();
    Booking booking21 = invoice17.getBooking();
    invoice8.setBooking(booking21);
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
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test448() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test448"); }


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
    boolean b21 = invoice18.pay_invoice();
    Booking booking22 = invoice18.getBooking();
    invoice8.setBooking(booking22);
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
    org.junit.Assert.assertTrue(b21 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test449() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test449"); }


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
    boolean b22 = invoice19.pay_invoice();
    Booking booking23 = invoice19.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertTrue(b22 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test450() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test450"); }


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
    boolean b22 = invoice19.pay_invoice();
    Booking booking23 = invoice19.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertTrue(b22 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test451() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test451"); }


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
    boolean b23 = invoice20.pay_invoice();
    Booking booking24 = invoice20.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertTrue(b23 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test452() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test452"); }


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
    boolean b23 = invoice20.pay_invoice();
    Booking booking24 = invoice20.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertTrue(b23 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test453() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test453"); }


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
    boolean b24 = invoice21.pay_invoice();
    Booking booking25 = invoice21.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertTrue(b24 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test454() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test454"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    invoice4.setBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test455() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test455"); }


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
    boolean b20 = invoice17.pay_invoice();
    Booking booking21 = invoice17.getBooking();
    invoice8.setBooking(booking21);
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
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test456() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test456"); }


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
    boolean b21 = invoice18.pay_invoice();
    Booking booking22 = invoice18.getBooking();
    invoice8.setBooking(booking22);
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
    org.junit.Assert.assertTrue(b21 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test457() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test457"); }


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
    boolean b22 = invoice19.pay_invoice();
    Booking booking23 = invoice19.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertTrue(b22 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test458() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test458"); }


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
    boolean b22 = invoice19.pay_invoice();
    Booking booking23 = invoice19.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertTrue(b22 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test459() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test459"); }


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
    boolean b23 = invoice20.pay_invoice();
    Booking booking24 = invoice20.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertTrue(b23 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test460() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test460"); }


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
    boolean b23 = invoice20.pay_invoice();
    Booking booking24 = invoice20.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertTrue(b23 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test461() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test461"); }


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
    boolean b24 = invoice21.pay_invoice();
    Booking booking25 = invoice21.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertTrue(b24 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test462() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test462"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    invoice4.setBooking(booking17);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);

  }

  @Test
  public void test463() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test463"); }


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
    boolean b20 = invoice17.pay_invoice();
    Booking booking21 = invoice17.getBooking();
    invoice8.setBooking(booking21);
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
    org.junit.Assert.assertTrue(b20 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test464() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test464"); }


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
    boolean b21 = invoice18.pay_invoice();
    Booking booking22 = invoice18.getBooking();
    invoice8.setBooking(booking22);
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
    org.junit.Assert.assertTrue(b21 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test465() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test465"); }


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
    boolean b22 = invoice19.pay_invoice();
    Booking booking23 = invoice19.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertTrue(b22 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test466() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test466"); }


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
    boolean b22 = invoice19.pay_invoice();
    Booking booking23 = invoice19.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertTrue(b22 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test467() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test467"); }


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
    boolean b23 = invoice20.pay_invoice();
    Booking booking24 = invoice20.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertTrue(b23 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test468() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test468"); }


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
    boolean b23 = invoice20.pay_invoice();
    Booking booking24 = invoice20.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertTrue(b23 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test469() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test469"); }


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
    boolean b24 = invoice21.pay_invoice();
    Booking booking25 = invoice21.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertTrue(b24 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test470() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test470"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test471() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test471"); }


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
    invoice17.setAmount((float)1);
    Booking booking22 = invoice17.getBooking();
    invoice8.setBooking(booking22);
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
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test472() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test472"); }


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
    invoice18.setAmount((float)1);
    Booking booking23 = invoice18.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test473() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test473"); }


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
    invoice19.setAmount((float)1);
    Booking booking24 = invoice19.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test474() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test474"); }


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
    invoice19.setAmount((float)1);
    Booking booking24 = invoice19.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test475() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test475"); }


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
    invoice20.setAmount((float)1);
    Booking booking25 = invoice20.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test476() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test476"); }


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
    invoice20.setAmount((float)1);
    Booking booking25 = invoice20.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test477() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test477"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test478() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test478"); }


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
    invoice17.setAmount((float)1);
    Booking booking22 = invoice17.getBooking();
    invoice8.setBooking(booking22);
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
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test479() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test479"); }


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
    invoice18.setAmount((float)1);
    Booking booking23 = invoice18.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test480() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test480"); }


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
    invoice19.setAmount((float)1);
    Booking booking24 = invoice19.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test481() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test481"); }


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
    invoice19.setAmount((float)1);
    Booking booking24 = invoice19.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test482() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test482"); }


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
    invoice20.setAmount((float)1);
    Booking booking25 = invoice20.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test483() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test483"); }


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
    invoice20.setAmount((float)1);
    Booking booking25 = invoice20.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test484() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test484"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test485() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test485"); }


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
    invoice17.setAmount((float)1);
    Booking booking22 = invoice17.getBooking();
    invoice8.setBooking(booking22);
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
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test486() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test486"); }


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
    invoice18.setAmount((float)1);
    Booking booking23 = invoice18.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test487() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test487"); }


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
    invoice19.setAmount((float)1);
    Booking booking24 = invoice19.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test488() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test488"); }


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
    invoice19.setAmount((float)1);
    Booking booking24 = invoice19.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test489() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test489"); }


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
    invoice20.setAmount((float)1);
    Booking booking25 = invoice20.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test490() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test490"); }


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
    invoice20.setAmount((float)1);
    Booking booking25 = invoice20.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test491() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test491"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test492() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test492"); }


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
    invoice17.setAmount((float)1);
    Booking booking22 = invoice17.getBooking();
    invoice8.setBooking(booking22);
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
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test493() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test493"); }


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
    invoice18.setAmount((float)1);
    Booking booking23 = invoice18.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test494() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test494"); }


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
    invoice19.setAmount((float)1);
    Booking booking24 = invoice19.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test495() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test495"); }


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
    invoice19.setAmount((float)1);
    Booking booking24 = invoice19.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test496() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test496"); }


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
    invoice20.setAmount((float)1);
    Booking booking25 = invoice20.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test497() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test497"); }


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
    invoice20.setAmount((float)1);
    Booking booking25 = invoice20.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test498() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test498"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test499() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test499"); }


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
    invoice17.setAmount((float)1);
    Booking booking22 = invoice17.getBooking();
    invoice8.setBooking(booking22);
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
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test500() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest4.test500"); }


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
    invoice18.setAmount((float)1);
    Booking booking23 = invoice18.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertNotNull(booking23);

  }

}
