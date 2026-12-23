
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest5 {

  public static boolean debug = false;

  @Test
  public void test001() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test001"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test002() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test002"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test003() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test003"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test004() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test004"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test005() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test005"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test006() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test006"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test007() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test007"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_in + "'", stayStatus14.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test008() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test008"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test009() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test009"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test010() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test010"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test011() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test011"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test012() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test012"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test013() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test013"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test014() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test014"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_out + "'", stayStatus14.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test015() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test015"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test016() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test016"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test017() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test017"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test018() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test018"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test019() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test019"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test020() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test020"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test021() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test021"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_out + "'", stayStatus14.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test022() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test022"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test023() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test023"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test024() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test024"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test025() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test025"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test026() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test026"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test027() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test027"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test028() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test028"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_out + "'", stayStatus14.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test029() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test029"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test030() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test030"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test031() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test031"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test032() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test032"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test033() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test033"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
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
  public void test034() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test034"); }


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
  public void test035() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test035"); }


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
  public void test036() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test036"); }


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
  public void test037() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test037"); }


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
  public void test038() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test038"); }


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
  public void test039() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test039"); }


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
  public void test040() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test040"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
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
  public void test041() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test041"); }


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
  public void test042() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test042"); }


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
  public void test043() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test043"); }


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
  public void test044() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test044"); }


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
  public void test045() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test045"); }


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
  public void test046() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test046"); }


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
  public void test047() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test047"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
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
  public void test048() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test048"); }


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
  public void test049() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test049"); }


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
  public void test050() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test050"); }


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
  public void test051() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test051"); }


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
  public void test052() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test052"); }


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
  public void test053() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test053"); }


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
  public void test054() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test054"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test055() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test055"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_in + "'", stayStatus13.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test056() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test056"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_in + "'", stayStatus14.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test057() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test057"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test058() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test058"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_in + "'", stayStatus15.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test059() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test059"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test060() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test060"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test061() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test061"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test062() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test062"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test063() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test063"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_out + "'", stayStatus14.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test064() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test064"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test065() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test065"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test066() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test066"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test067() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test067"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test068() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test068"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test069() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test069"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus13 + "' != '" + StayStatus.checked_out + "'", stayStatus13.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b16 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test070() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test070"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_out + "'", stayStatus14.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test071() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test071"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test072() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test072"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus15 + "' != '" + StayStatus.checked_out + "'", stayStatus15.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test073() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test073"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test074() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test074"); }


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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test075() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test075"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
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
  public void test076() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test076"); }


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
    invoice17.setId(1);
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
  public void test077() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test077"); }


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
    invoice18.setId(1);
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
  public void test078() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test078"); }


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
    invoice19.setId(1);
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
  public void test079() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test079"); }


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
    invoice19.setId(1);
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
  public void test080() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test080"); }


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
    invoice20.setId(1);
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
  public void test081() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test081"); }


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
    invoice20.setId(1);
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
  public void test082() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test082"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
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
  public void test083() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test083"); }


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
    invoice17.setId(1);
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
  public void test084() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test084"); }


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
    invoice18.setId(1);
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
  public void test085() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test085"); }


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
    invoice19.setId(1);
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
  public void test086() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test086"); }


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
    invoice19.setId(1);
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
  public void test087() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test087"); }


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
    invoice20.setId(1);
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
  public void test088() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test088"); }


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
    invoice20.setId(1);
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
  public void test089() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test089"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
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
  public void test090() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test090"); }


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
    invoice17.setId(1);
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
  public void test091() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test091"); }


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
    invoice18.setId(1);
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
  public void test092() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test092"); }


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
    invoice19.setId(1);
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
  public void test093() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test093"); }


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
    invoice19.setId(1);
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
  public void test094() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test094"); }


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
    invoice20.setId(1);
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
  public void test095() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test095"); }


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
    invoice20.setId(1);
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
  public void test096() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test096"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test097() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test097"); }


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
    invoice17.setId(1);
    Booking booking22 = invoice17.getBooking();
    invoice8.setBooking(booking22);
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
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test098() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test098"); }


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
    invoice18.setId(1);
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
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_in + "'", stayStatus14.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test099() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test099"); }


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
    invoice19.setId(1);
    Booking booking24 = invoice19.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test100() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test100"); }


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
    invoice19.setId(1);
    Booking booking24 = invoice19.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test101() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test101"); }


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
    invoice20.setId(1);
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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test102() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test102"); }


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
    invoice20.setId(1);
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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_in + "'", stayStatus16.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test103() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test103"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test104() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test104"); }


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
    invoice17.setId(1);
    Booking booking22 = invoice17.getBooking();
    invoice8.setBooking(booking22);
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
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test105() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test105"); }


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
    invoice18.setId(1);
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
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_out + "'", stayStatus14.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test106() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test106"); }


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
    invoice19.setId(1);
    Booking booking24 = invoice19.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test107() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test107"); }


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
    invoice19.setId(1);
    Booking booking24 = invoice19.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test108() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test108"); }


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
    invoice20.setId(1);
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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test109() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test109"); }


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
    invoice20.setId(1);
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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test110() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test110"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test111() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test111"); }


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
    invoice17.setId(1);
    Booking booking22 = invoice17.getBooking();
    invoice8.setBooking(booking22);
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
    org.junit.Assert.assertNotNull(booking22);

  }

  @Test
  public void test112() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test112"); }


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
    invoice18.setId(1);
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
    org.junit.Assert.assertTrue("'" + stayStatus14 + "' != '" + StayStatus.checked_out + "'", stayStatus14.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test113() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test113"); }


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
    invoice19.setId(1);
    Booking booking24 = invoice19.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test114() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test114"); }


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
    invoice19.setId(1);
    Booking booking24 = invoice19.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test115() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test115"); }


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
    invoice20.setId(1);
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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test116() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test116"); }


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
    invoice20.setId(1);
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
    org.junit.Assert.assertTrue("'" + stayStatus16 + "' != '" + StayStatus.checked_out + "'", stayStatus16.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice20);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test117() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test117"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
    invoice16.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test118() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test118"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
    invoice16.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test119() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test119"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
    invoice16.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test120() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test120"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
    invoice16.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test121() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test121"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
    invoice16.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test122() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test122"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
    invoice16.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);

  }

  @Test
  public void test123() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test123"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
    invoice17.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test124() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test124"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
    invoice17.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test125() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test125"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
    invoice17.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test126() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test126"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
    invoice17.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test127() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test127"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
    invoice17.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test128() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test128"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
    invoice17.setId(1);
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.canceled + "'", bookingStatus3.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);

  }

  @Test
  public void test129() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test129"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    boolean b15 = invoice14.pay_invoice();
    Booking booking16 = invoice14.getBooking();
    booking16.setPrice((float)1);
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
  public void test130() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test130"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    boolean b15 = invoice14.pay_invoice();
    Booking booking16 = invoice14.getBooking();
    booking16.setPrice((float)1);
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
  public void test131() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test131"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    boolean b15 = invoice14.pay_invoice();
    Booking booking16 = invoice14.getBooking();
    booking16.setPrice((float)1);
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
  public void test132() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test132"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test133() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test133"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test134() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test134"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test135() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test135"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test136() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test136"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test137() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test137"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test138() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test138"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test139() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test139"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test140() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test140"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test141() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test141"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test142() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test142"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test143() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test143"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test144() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test144"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test145() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test145"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test146() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test146"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test147() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test147"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test148() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test148"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test149() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test149"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test150() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test150"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test151() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test151"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test152() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test152"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test153() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test153"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test154() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test154"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test155() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test155"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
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
  public void test156() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test156"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    boolean b17 = invoice14.pay_invoice();
    Booking booking18 = invoice14.getBooking();
    person5.addBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test157() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test157"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    boolean b17 = invoice14.pay_invoice();
    Booking booking18 = invoice14.getBooking();
    person5.addBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test158() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test158"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    boolean b17 = invoice14.pay_invoice();
    Booking booking18 = invoice14.getBooking();
    person5.addBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test159() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test159"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    boolean b17 = invoice14.pay_invoice();
    Booking booking18 = invoice14.getBooking();
    person5.addBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test160() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test160"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    boolean b17 = invoice14.pay_invoice();
    Booking booking18 = invoice14.getBooking();
    person5.addBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test161() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test161"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    boolean b17 = invoice14.pay_invoice();
    Booking booking18 = invoice14.getBooking();
    person5.addBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test162() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test162"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test163() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test163"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test164() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test164"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test165() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test165"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test166() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test166"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test167() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test167"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test168() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test168"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test169() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test169"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test170() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test170"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test171() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test171"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test172() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test172"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test173() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test173"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test174() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test174"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test175() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test175"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test176() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test176"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test177() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test177"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test178() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test178"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test179() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test179"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test180() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test180"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test181() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test181"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test182() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test182"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test183() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test183"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    booking15.setPrice((float)1);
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
  public void test184() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test184"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    booking15.setPrice((float)1);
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
  public void test185() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test185"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    booking15.setPrice((float)1);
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
  public void test186() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test186"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test187() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test187"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test188() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test188"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test189() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test189"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test190() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test190"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test191() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test191"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test192() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test192"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test193() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test193"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test194() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test194"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test195() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test195"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test196() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test196"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test197() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test197"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test198() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test198"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test199() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test199"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test200() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test200"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test201() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test201"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test202() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test202"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test203() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test203"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test204() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test204"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test205() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test205"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test206() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test206"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test207() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test207"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test208() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test208"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test209() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test209"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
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
  public void test210() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test210"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    room4.addBooking(booking17);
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
  public void test211() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test211"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    room4.addBooking(booking17);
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
  public void test212() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test212"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    room4.addBooking(booking17);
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
  public void test213() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test213"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    room4.addBooking(booking17);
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
  public void test214() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test214"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    room4.addBooking(booking17);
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
  public void test215() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test215"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    room4.addBooking(booking17);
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
  public void test216() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test216"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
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
  public void test217() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test217"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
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
  public void test218() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test218"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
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
  public void test219() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test219"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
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
  public void test220() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test220"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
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
  public void test221() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test221"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test222() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test222"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test223() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test223"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test224() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test224"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test225() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test225"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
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
  public void test226() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test226"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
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
  public void test227() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test227"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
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
  public void test228() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test228"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test229() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test229"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test230() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test230"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test231() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test231"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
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
  public void test232() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test232"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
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
  public void test233() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test233"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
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
  public void test234() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test234"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test235() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test235"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test236() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test236"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    room4.addBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test237() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test237"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    booking12.setPrice((float)1);
    Room room19 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room19);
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
  public void test238() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test238"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    booking12.setPrice((float)1);
    Room room19 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room19);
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
  public void test239() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test239"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    booking12.setPrice((float)1);
    Room room19 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room19);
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
  public void test240() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test240"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    booking12.setPrice((float)1);
    Room room19 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room19);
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
  public void test241() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test241"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    booking12.setPrice((float)1);
    Room room19 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room19);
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
  public void test242() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test242"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    booking12.setPrice((float)1);
    Room room19 = new Room(1, 1, "Messi", (float)1);
    booking12.addRoom(room19);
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
  public void test243() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test243"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test244() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test244"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test245() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test245"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test246() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test246"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test247() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test247"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test248() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test248"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test249() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test249"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test250() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test250"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test251() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test251"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test252() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test252"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test253() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test253"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test254() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test254"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test255() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test255"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test256() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test256"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test257() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test257"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test258() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test258"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test259() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test259"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test260() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test260"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test261() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test261"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test262() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test262"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test263() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test263"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking13.addRoom(room20);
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
  public void test264() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test264"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    boolean b13 = invoice8.pay_invoice();
    Booking booking14 = invoice8.getBooking();
    Room room19 = new Room(1, 1, "Messi", (float)1);
    booking14.addRoom(room19);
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
  public void test265() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test265"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    boolean b13 = invoice8.pay_invoice();
    Booking booking14 = invoice8.getBooking();
    Room room19 = new Room(1, 1, "Messi", (float)1);
    booking14.addRoom(room19);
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
  public void test266() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test266"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    boolean b13 = invoice8.pay_invoice();
    Booking booking14 = invoice8.getBooking();
    Room room19 = new Room(1, 1, "Messi", (float)1);
    booking14.addRoom(room19);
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
  public void test267() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test267"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room20);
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
  public void test268() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test268"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room20);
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
  public void test269() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test269"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room20);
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
  public void test270() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test270"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room20);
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
  public void test271() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test271"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room20);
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
  public void test272() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test272"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    Room room20 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room20);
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
  public void test273() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test273"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    booking12.setPrice((float)1);
    Person person20 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person20);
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
  public void test274() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test274"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    booking12.setPrice((float)1);
    Person person20 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person20);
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
  public void test275() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test275"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setAmount((float)1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    booking12.setPrice((float)1);
    Person person20 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person20);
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
  public void test276() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test276"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    booking12.setPrice((float)1);
    Person person20 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person20);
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
  public void test277() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test277"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    booking12.setPrice((float)1);
    Person person20 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person20);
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
  public void test278() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test278"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    boolean b11 = invoice8.pay_invoice();
    Booking booking12 = invoice8.getBooking();
    booking12.setPrice((float)1);
    Person person20 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking12.setBooking_contact(person20);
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
  public void test279() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test279"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test280() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test280"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test281() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test281"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test282() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test282"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test283() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test283"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test284() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test284"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test285() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test285"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test286() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test286"); }


    BookingStatus bookingStatus3 = BookingStatus.confirmed;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test287() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test287"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test288() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test288"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test289() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test289"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test290() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test290"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test291() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test291"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test292() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test292"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test293() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test293"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setAmount((float)1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test294() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test294"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test295() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test295"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test296() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test296"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test297() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test297"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test298() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test298"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test299() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test299"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    Booking booking13 = invoice8.getBooking();
    booking13.setPrice((float)1);
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking13.setBooking_contact(person21);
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
  public void test300() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test300"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    boolean b13 = invoice8.pay_invoice();
    Booking booking14 = invoice8.getBooking();
    Person person20 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking14.setBooking_contact(person20);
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
  public void test301() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test301"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    boolean b13 = invoice8.pay_invoice();
    Booking booking14 = invoice8.getBooking();
    Person person20 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking14.setBooking_contact(person20);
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
  public void test302() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test302"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    boolean b13 = invoice8.pay_invoice();
    Booking booking14 = invoice8.getBooking();
    Person person20 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking14.setBooking_contact(person20);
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
  public void test303() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test303"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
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
  public void test304() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test304"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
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
  public void test305() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test305"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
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
  public void test306() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test306"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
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
  public void test307() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test307"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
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
  public void test308() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test308"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    Person person21 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person21);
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
  public void test309() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test309"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    boolean b13 = invoice8.pay_invoice();
    Booking booking14 = invoice8.getBooking();
    booking14.setPrice((float)1);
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
  public void test310() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test310"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    boolean b13 = invoice8.pay_invoice();
    Booking booking14 = invoice8.getBooking();
    booking14.setPrice((float)1);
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
  public void test311() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test311"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    boolean b13 = invoice8.pay_invoice();
    Booking booking14 = invoice8.getBooking();
    booking14.setPrice((float)1);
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
  public void test312() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test312"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    booking15.setPrice((float)1);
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
  public void test313() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test313"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    booking15.setPrice((float)1);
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
  public void test314() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test314"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    booking15.setPrice((float)1);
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
  public void test315() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test315"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    booking15.setPrice((float)1);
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
  public void test316() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test316"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    booking15.setPrice((float)1);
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
  public void test317() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test317"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    Invoice invoice8 = booking6.getInvoice();
    invoice8.setPaid(true);
    invoice8.setId(1);
    invoice8.setAmount((float)1);
    Booking booking15 = invoice8.getBooking();
    booking15.setPrice((float)1);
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
  public void test318() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test318"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    boolean b15 = invoice14.pay_invoice();
    Booking booking16 = invoice14.getBooking();
    booking16.setPrice((float)1);
    person5.addBooking(booking16);
    java.util.List<Booking> list_booking20 = person5.getBookings();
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
    org.junit.Assert.assertNotNull(list_booking20);

  }

  @Test
  public void test319() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test319"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    boolean b15 = invoice14.pay_invoice();
    Booking booking16 = invoice14.getBooking();
    booking16.setPrice((float)1);
    person5.addBooking(booking16);
    java.util.List<Booking> list_booking20 = person5.getBookings();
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
    org.junit.Assert.assertNotNull(list_booking20);

  }

  @Test
  public void test320() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test320"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    boolean b15 = invoice14.pay_invoice();
    Booking booking16 = invoice14.getBooking();
    booking16.setPrice((float)1);
    person5.addBooking(booking16);
    java.util.List<Booking> list_booking20 = person5.getBookings();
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
    org.junit.Assert.assertNotNull(list_booking20);

  }

  @Test
  public void test321() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test321"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test322() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test322"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test323() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test323"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test324() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test324"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test325() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test325"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test326() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test326"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test327() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test327"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test328() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test328"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test329() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test329"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test330() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test330"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test331() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test331"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test332() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test332"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test333() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test333"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test334() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test334"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test335() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test335"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test336() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test336"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test337() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test337"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test338() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test338"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test339() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test339"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test340() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test340"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test341() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test341"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test342() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test342"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test343() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test343"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test344() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test344"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    Booking booking17 = invoice14.getBooking();
    booking17.setPrice((float)1);
    person5.addBooking(booking17);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test345() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test345"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    boolean b17 = invoice14.pay_invoice();
    Booking booking18 = invoice14.getBooking();
    person5.addBooking(booking18);
    java.util.List<Booking> list_booking20 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking20);

  }

  @Test
  public void test346() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test346"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    boolean b17 = invoice14.pay_invoice();
    Booking booking18 = invoice14.getBooking();
    person5.addBooking(booking18);
    java.util.List<Booking> list_booking20 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking20);

  }

  @Test
  public void test347() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test347"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    boolean b17 = invoice14.pay_invoice();
    Booking booking18 = invoice14.getBooking();
    person5.addBooking(booking18);
    java.util.List<Booking> list_booking20 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking20);

  }

  @Test
  public void test348() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test348"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    boolean b17 = invoice14.pay_invoice();
    Booking booking18 = invoice14.getBooking();
    person5.addBooking(booking18);
    java.util.List<Booking> list_booking20 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking20);

  }

  @Test
  public void test349() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test349"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    boolean b17 = invoice14.pay_invoice();
    Booking booking18 = invoice14.getBooking();
    person5.addBooking(booking18);
    java.util.List<Booking> list_booking20 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking20);

  }

  @Test
  public void test350() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test350"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    boolean b17 = invoice14.pay_invoice();
    Booking booking18 = invoice14.getBooking();
    person5.addBooking(booking18);
    java.util.List<Booking> list_booking20 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b17 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking20);

  }

  @Test
  public void test351() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test351"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test352() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test352"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test353() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test353"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test354() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test354"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test355() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test355"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test356() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test356"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test357() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test357"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test358() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test358"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test359() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test359"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test360() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test360"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test361() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test361"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test362() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test362"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test363() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test363"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test364() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test364"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test365() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test365"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test366() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test366"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test367() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test367"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test368() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test368"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test369() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test369"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test370() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test370"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test371() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test371"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    Booking booking19 = invoice14.getBooking();
    person5.addBooking(booking19);
    java.util.List<Booking> list_booking21 = person5.getBookings();
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(list_booking21);

  }

  @Test
  public void test372() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test372"); }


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
    boolean b21 = invoice16.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b21 == true);

  }

  @Test
  public void test373() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test373"); }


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
    boolean b21 = invoice16.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b21 == true);

  }

  @Test
  public void test374() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test374"); }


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
    boolean b21 = invoice16.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice16);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b21 == true);

  }

  @Test
  public void test375() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test375"); }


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
    boolean b22 = invoice17.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.not_arrived + "'", stayStatus4.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b22 == true);

  }

  @Test
  public void test376() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test376"); }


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
    boolean b22 = invoice17.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_in + "'", stayStatus4.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b22 == true);

  }

  @Test
  public void test377() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test377"); }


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
    boolean b22 = invoice17.pay_invoice();
    org.junit.Assert.assertTrue("'" + bookingStatus3 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus3.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus4 + "' != '" + StayStatus.checked_out + "'", stayStatus4.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b7 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice17);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b22 == true);

  }

  @Test
  public void test378() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test378"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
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
  public void test379() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test379"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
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
  public void test380() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test380"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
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
  public void test381() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test381"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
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
  public void test382() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test382"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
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
  public void test383() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test383"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Room room14 = new Room(1, 1, "Messi", (float)1);
    booking6.addRoom(room14);
    Invoice invoice16 = booking6.getInvoice();
    invoice16.setPaid(true);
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
  public void test384() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test384"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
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
  public void test385() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test385"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.not_arrived;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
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
  public void test386() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test386"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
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
  public void test387() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test387"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_in;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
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
  public void test388() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test388"); }


    BookingStatus bookingStatus3 = BookingStatus.pending_payment;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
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
  public void test389() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test389"); }


    BookingStatus bookingStatus3 = BookingStatus.canceled;
    StayStatus stayStatus4 = StayStatus.checked_out;
    Booking booking6 = new Booking(1, 1, 1, bookingStatus3, stayStatus4, (float)1);
    boolean b7 = booking6.generate_invoice();
    booking6.setPrice((float)1);
    Person person15 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking6.setBooking_contact(person15);
    Invoice invoice17 = booking6.getInvoice();
    invoice17.setPaid(true);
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
  public void test390() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test390"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    booking15.setPrice((float)1);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room22);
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
  public void test391() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test391"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    booking15.setPrice((float)1);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room22);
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
  public void test392() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test392"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    booking15.setPrice((float)1);
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking15.addRoom(room22);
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
  public void test393() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test393"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test394() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test394"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test395() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test395"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test396() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test396"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test397() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test397"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test398() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test398"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test399() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test399"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test400() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test400"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test401() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test401"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test402() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test402"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test403() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test403"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test404() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test404"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test405() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test405"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test406() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test406"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test407() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test407"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test408() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test408"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test409"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test410() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test410"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test411() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test411"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test412() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test412"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test413() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test413"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test414() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test414"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test415() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test415"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test416() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test416"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking16.addRoom(room23);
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
  public void test417() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test417"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room22);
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
  public void test418() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test418"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room22);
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
  public void test419() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test419"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room22);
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
  public void test420() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test420"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room22);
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
  public void test421() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test421"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room22);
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
  public void test422() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test422"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    Room room22 = new Room(1, 1, "Messi", (float)1);
    booking17.addRoom(room22);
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
  public void test423() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test423"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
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
  public void test424() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test424"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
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
  public void test425() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test425"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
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
  public void test426() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test426"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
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
  public void test427() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test427"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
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
  public void test428() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test428"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test429() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test429"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test430() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test430"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test431() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test431"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test432() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test432"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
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
  public void test433() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test433"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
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
  public void test434() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test434"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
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
  public void test435() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test435"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test436() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test436"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test437() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test437"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test438() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test438"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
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
  public void test439() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test439"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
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
  public void test440() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test440"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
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
  public void test441() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test441"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test442() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test442"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test443() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test443"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    Room room23 = new Room(1, 1, "Messi", (float)1);
    booking18.addRoom(room23);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test444() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test444"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    booking15.setPrice((float)1);
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person23);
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
  public void test445() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test445"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    booking15.setPrice((float)1);
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person23);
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
  public void test446() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test446"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    boolean b14 = invoice13.pay_invoice();
    Booking booking15 = invoice13.getBooking();
    booking15.setPrice((float)1);
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking15.setBooking_contact(person23);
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
  public void test447() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test447"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test448() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test448"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test449() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test449"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test450() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test450"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test451() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test451"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test452() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test452"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test453() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test453"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test454() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test454"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test455() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test455"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test456() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test456"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test457() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test457"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test458() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test458"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test459() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test459"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test460() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test460"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test461() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test461"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test462() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test462"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test463() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test463"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test464() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test464"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test465() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test465"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test466() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test466"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test467() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test467"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test468() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test468"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test469() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test469"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test470() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test470"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    Booking booking16 = invoice13.getBooking();
    booking16.setPrice((float)1);
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking16.setBooking_contact(person24);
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
  public void test471() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test471"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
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
  public void test472() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test472"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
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
  public void test473() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test473"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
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
  public void test474() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test474"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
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
  public void test475() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test475"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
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
  public void test476() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test476"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    Person person23 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking17.setBooking_contact(person23);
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
  public void test477() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test477"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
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
  public void test478() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test478"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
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
  public void test479() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test479"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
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
  public void test480() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test480"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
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
  public void test481() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test481"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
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
  public void test482() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test482"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test483() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test483"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test484() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test484"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.confirmed + "'", bookingStatus8.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test485() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test485"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test486() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test486"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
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
  public void test487() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test487"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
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
  public void test488() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test488"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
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
  public void test489() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test489"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test490() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test490"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test491() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test491"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test492() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test492"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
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
  public void test493() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test493"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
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
  public void test494() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test494"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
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
  public void test495() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test495"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test496() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test496"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test497() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test497"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    Person person24 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    booking18.setBooking_contact(person24);
    invoice4.setBooking(booking18);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking18);

  }

  @Test
  public void test498() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test498"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    booking17.setPrice((float)1);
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
  public void test499() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test499"); }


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
    booking21.setPrice((float)1);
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
  public void test500() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest5.test500"); }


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
    booking22.setPrice((float)1);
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

}
