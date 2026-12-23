
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest6 {

  public static boolean debug = false;

  @Test
  public void test001() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test001"); }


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
    booking23.setPrice((float)1);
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
  public void test002() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test002"); }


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
    booking23.setPrice((float)1);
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
  public void test003() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test003"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    booking17.setPrice((float)1);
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
  public void test004() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test004"); }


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
    booking21.setPrice((float)1);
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
  public void test005() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test005"); }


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
  public void test006() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test006"); }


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
    booking23.setPrice((float)1);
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
  public void test007() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test007"); }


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
    booking23.setPrice((float)1);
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
  public void test008() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test008"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    booking17.setPrice((float)1);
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
  public void test009() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test009"); }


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
    booking21.setPrice((float)1);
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
  public void test010() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test010"); }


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
  public void test011() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test011"); }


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
    booking23.setPrice((float)1);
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
  public void test012() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test012"); }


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
    booking23.setPrice((float)1);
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
  public void test013() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test013"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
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
  public void test014() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test014"); }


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
  public void test015() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test015"); }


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

  @Test
  public void test016() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test016"); }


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
    booking23.setPrice((float)1);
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
  public void test017() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test017"); }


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
    booking23.setPrice((float)1);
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
  public void test018() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test018"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    booking17.setPrice((float)1);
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
  public void test019() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test019"); }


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
    booking21.setPrice((float)1);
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
  public void test020() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test020"); }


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
  public void test021() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test021"); }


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
    booking23.setPrice((float)1);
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
  public void test022() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test022"); }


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
    booking23.setPrice((float)1);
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
  public void test023() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test023"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    booking17.setPrice((float)1);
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
  public void test024() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test024"); }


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
    booking21.setPrice((float)1);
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
  public void test025() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test025"); }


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
  public void test026() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test026"); }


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
    booking23.setPrice((float)1);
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
  public void test027() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test027"); }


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
    booking23.setPrice((float)1);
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
  public void test028() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test028"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test029() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test029"); }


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
    booking22.setPrice((float)1);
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
  public void test030() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test030"); }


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
    booking23.setPrice((float)1);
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
  public void test031() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test031"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test032() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test032"); }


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
    booking22.setPrice((float)1);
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
  public void test033() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test033"); }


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
    booking23.setPrice((float)1);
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
  public void test034() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test034"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test035() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test035"); }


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
    booking22.setPrice((float)1);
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
  public void test036() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test036"); }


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
    booking23.setPrice((float)1);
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
  public void test037() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test037"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test038() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test038"); }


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
    booking22.setPrice((float)1);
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
  public void test039() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test039"); }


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
    booking23.setPrice((float)1);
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
  public void test040() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test040"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test041() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test041"); }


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
    booking22.setPrice((float)1);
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
  public void test042() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test042"); }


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
    booking23.setPrice((float)1);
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

  @Test
  public void test043() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test043"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test044() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test044"); }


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
    booking22.setPrice((float)1);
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
  public void test045() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test045"); }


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
    booking23.setPrice((float)1);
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
  public void test046() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test046"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test047() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test047"); }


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
    booking22.setPrice((float)1);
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
  public void test048() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test048"); }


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
    booking23.setPrice((float)1);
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
  public void test049() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test049"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test050() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test050"); }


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
    booking22.setPrice((float)1);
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
  public void test051() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test051"); }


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
    booking23.setPrice((float)1);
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
  public void test052() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test052"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test053() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test053"); }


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
    booking22.setPrice((float)1);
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
  public void test054() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test054"); }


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
    booking23.setPrice((float)1);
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
  public void test055() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test055"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test056() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test056"); }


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
    booking22.setPrice((float)1);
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
  public void test057() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test057"); }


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
    booking23.setPrice((float)1);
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
  public void test058() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test058"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test059() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test059"); }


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
    booking22.setPrice((float)1);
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
  public void test060() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test060"); }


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
    booking23.setPrice((float)1);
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
  public void test061() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test061"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test062() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test062"); }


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
    booking22.setPrice((float)1);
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
  public void test063() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test063"); }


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
    booking23.setPrice((float)1);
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
  public void test064() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test064"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test065() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test065"); }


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
    booking22.setPrice((float)1);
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
  public void test066() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test066"); }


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
    booking23.setPrice((float)1);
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
  public void test067() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test067"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test068() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test068"); }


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
    booking22.setPrice((float)1);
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
  public void test069() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test069"); }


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
    booking23.setPrice((float)1);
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
  public void test070() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test070"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test071() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test071"); }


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
    booking22.setPrice((float)1);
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
  public void test072() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test072"); }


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
    booking23.setPrice((float)1);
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
  public void test073() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test073"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test074() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test074"); }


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
    booking22.setPrice((float)1);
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
  public void test075() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test075"); }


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
    booking23.setPrice((float)1);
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
  public void test076() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test076"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test077() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test077"); }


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
    booking22.setPrice((float)1);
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
  public void test078() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test078"); }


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
    booking23.setPrice((float)1);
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
  public void test079() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test079"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test080() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test080"); }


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
    booking22.setPrice((float)1);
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
  public void test081() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test081"); }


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
    booking23.setPrice((float)1);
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
  public void test082() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test082"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test083() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test083"); }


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
    booking22.setPrice((float)1);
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
  public void test084() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test084"); }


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
    booking23.setPrice((float)1);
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
  public void test085() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test085"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test086() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test086"); }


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
    booking22.setPrice((float)1);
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
  public void test087() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test087"); }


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
    booking23.setPrice((float)1);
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
  public void test088() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test088"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test089() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test089"); }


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
    booking22.setPrice((float)1);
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
  public void test090() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test090"); }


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
    booking23.setPrice((float)1);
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
  public void test091() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test091"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    boolean b18 = invoice13.pay_invoice();
    Booking booking19 = invoice13.getBooking();
    invoice4.setBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test092() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test092"); }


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
    boolean b22 = invoice17.pay_invoice();
    Booking booking23 = invoice17.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertTrue(b22 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test093() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test093"); }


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
    boolean b23 = invoice18.pay_invoice();
    Booking booking24 = invoice18.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertTrue(b23 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test094() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test094"); }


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
    boolean b24 = invoice19.pay_invoice();
    Booking booking25 = invoice19.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertTrue(b24 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test095() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test095"); }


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
    boolean b24 = invoice19.pay_invoice();
    Booking booking25 = invoice19.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertTrue(b24 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test096() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test096"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    boolean b18 = invoice13.pay_invoice();
    Booking booking19 = invoice13.getBooking();
    invoice4.setBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test097() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test097"); }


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
    boolean b22 = invoice17.pay_invoice();
    Booking booking23 = invoice17.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertTrue(b22 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test098() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test098"); }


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
    boolean b23 = invoice18.pay_invoice();
    Booking booking24 = invoice18.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertTrue(b23 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test099() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test099"); }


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
    boolean b24 = invoice19.pay_invoice();
    Booking booking25 = invoice19.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertTrue(b24 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test100() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test100"); }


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
    boolean b24 = invoice19.pay_invoice();
    Booking booking25 = invoice19.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertTrue(b24 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test101() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test101"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    boolean b18 = invoice13.pay_invoice();
    Booking booking19 = invoice13.getBooking();
    invoice4.setBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test102() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test102"); }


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
    boolean b22 = invoice17.pay_invoice();
    Booking booking23 = invoice17.getBooking();
    invoice8.setBooking(booking23);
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
    org.junit.Assert.assertTrue(b22 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking23);

  }

  @Test
  public void test103() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test103"); }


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
    boolean b23 = invoice18.pay_invoice();
    Booking booking24 = invoice18.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertTrue(b23 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test104() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test104"); }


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
    boolean b24 = invoice19.pay_invoice();
    Booking booking25 = invoice19.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertTrue(b24 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test105() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test105"); }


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
    boolean b24 = invoice19.pay_invoice();
    Booking booking25 = invoice19.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertTrue(b24 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test106() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test106"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking20 = invoice13.getBooking();
    invoice4.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test107() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test107"); }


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
    invoice17.setAmount((float)1);
    Booking booking24 = invoice17.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test108() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test108"); }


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
    invoice18.setAmount((float)1);
    Booking booking25 = invoice18.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test109() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test109"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking20 = invoice13.getBooking();
    invoice4.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test110() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test110"); }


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
    invoice17.setAmount((float)1);
    Booking booking24 = invoice17.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test111() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test111"); }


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
    invoice18.setAmount((float)1);
    Booking booking25 = invoice18.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test112() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test112"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking20 = invoice13.getBooking();
    invoice4.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test113() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test113"); }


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
    invoice17.setAmount((float)1);
    Booking booking24 = invoice17.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test114() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test114"); }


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
    invoice18.setAmount((float)1);
    Booking booking25 = invoice18.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test115() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test115"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking20 = invoice13.getBooking();
    invoice4.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test116() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test116"); }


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
    invoice17.setAmount((float)1);
    Booking booking24 = invoice17.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test117() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test117"); }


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
    invoice18.setAmount((float)1);
    Booking booking25 = invoice18.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test118() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test118"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking20 = invoice13.getBooking();
    invoice4.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test119() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test119"); }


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
    invoice17.setAmount((float)1);
    Booking booking24 = invoice17.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test120() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test120"); }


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
    invoice18.setAmount((float)1);
    Booking booking25 = invoice18.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test121() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test121"); }


    Invoice invoice4 = new Invoice(1, 1, (float)1, true);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking20 = invoice13.getBooking();
    invoice4.setBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test122() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test122"); }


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
    invoice17.setAmount((float)1);
    Booking booking24 = invoice17.getBooking();
    invoice8.setBooking(booking24);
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
    org.junit.Assert.assertNotNull(booking24);

  }

  @Test
  public void test123() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test123"); }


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
    invoice18.setAmount((float)1);
    Booking booking25 = invoice18.getBooking();
    invoice8.setBooking(booking25);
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
    org.junit.Assert.assertNotNull(booking25);

  }

  @Test
  public void test124() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test124"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    boolean b17 = invoice14.pay_invoice();
    Booking booking18 = invoice14.getBooking();
    booking18.setPrice((float)1);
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
  public void test125() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test125"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    boolean b17 = invoice14.pay_invoice();
    Booking booking18 = invoice14.getBooking();
    booking18.setPrice((float)1);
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
  public void test126() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test126"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setAmount((float)1);
    boolean b17 = invoice14.pay_invoice();
    Booking booking18 = invoice14.getBooking();
    booking18.setPrice((float)1);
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
  public void test127() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test127"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    boolean b17 = invoice14.pay_invoice();
    Booking booking18 = invoice14.getBooking();
    booking18.setPrice((float)1);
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
  public void test128() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test128"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    boolean b17 = invoice14.pay_invoice();
    Booking booking18 = invoice14.getBooking();
    booking18.setPrice((float)1);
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
  public void test129() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test129"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    boolean b17 = invoice14.pay_invoice();
    Booking booking18 = invoice14.getBooking();
    booking18.setPrice((float)1);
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
  public void test130() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test130"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test131() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test131"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test132() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test132"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test133() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test133"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test134() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test134"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test135() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test135"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test136() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test136"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test137() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test137"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test138() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test138"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test139() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test139"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test140() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test140"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test141() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test141"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test142() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test142"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test143() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test143"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test144() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test144"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setAmount((float)1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test145() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test145"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test146() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test146"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test147() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test147"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test148() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test148"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test149() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test149"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test150() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test150"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    Booking booking19 = invoice14.getBooking();
    booking19.setPrice((float)1);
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
  public void test151() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test151"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    boolean b19 = invoice14.pay_invoice();
    Booking booking20 = invoice14.getBooking();
    person5.addBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test152() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test152"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    boolean b19 = invoice14.pay_invoice();
    Booking booking20 = invoice14.getBooking();
    person5.addBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test153() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test153"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    boolean b19 = invoice14.pay_invoice();
    Booking booking20 = invoice14.getBooking();
    person5.addBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b19 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test154() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test154"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking21 = invoice14.getBooking();
    person5.addBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test155() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test155"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.not_arrived;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking21 = invoice14.getBooking();
    person5.addBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.not_arrived + "'", stayStatus10.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test156() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test156"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking21 = invoice14.getBooking();
    person5.addBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test157() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test157"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking21 = invoice14.getBooking();
    person5.addBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test158() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test158"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.pending_payment;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking21 = invoice14.getBooking();
    person5.addBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus9.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test159() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test159"); }


    Person person5 = new Person(1, "Messi", "Messi", "Messi", "Messi");
    BookingStatus bookingStatus9 = BookingStatus.canceled;
    StayStatus stayStatus10 = StayStatus.checked_out;
    Booking booking12 = new Booking(1, 1, 1, bookingStatus9, stayStatus10, (float)1);
    boolean b13 = booking12.generate_invoice();
    Invoice invoice14 = booking12.getInvoice();
    invoice14.setPaid(true);
    invoice14.setId(1);
    invoice14.setAmount((float)1);
    Booking booking21 = invoice14.getBooking();
    person5.addBooking(booking21);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.canceled + "'", bookingStatus9.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_out + "'", stayStatus10.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b13 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice14);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking21);

  }

  @Test
  public void test160() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test160"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    booking17.setPrice((float)1);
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
  public void test161() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test161"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    booking17.setPrice((float)1);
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
  public void test162() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test162"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setAmount((float)1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    booking17.setPrice((float)1);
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
  public void test163() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test163"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    booking17.setPrice((float)1);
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
  public void test164() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test164"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    booking17.setPrice((float)1);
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
  public void test165() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test165"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    boolean b16 = invoice13.pay_invoice();
    Booking booking17 = invoice13.getBooking();
    booking17.setPrice((float)1);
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
  public void test166() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test166"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test167() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test167"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test168() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test168"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test169() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test169"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test170() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test170"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test171() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test171"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test172() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test172"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test173() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test173"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.confirmed;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test174() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test174"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test175() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test175"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test176() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test176"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test177() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test177"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test178() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test178"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test179() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test179"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test180() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test180"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setAmount((float)1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test181() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test181"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test182() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test182"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test183() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test183"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test184() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test184"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test185() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test185"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test186() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test186"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    Booking booking18 = invoice13.getBooking();
    booking18.setPrice((float)1);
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
  public void test187() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test187"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    boolean b18 = invoice13.pay_invoice();
    Booking booking19 = invoice13.getBooking();
    room4.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test188() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test188"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    boolean b18 = invoice13.pay_invoice();
    Booking booking19 = invoice13.getBooking();
    room4.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test189() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test189"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    boolean b18 = invoice13.pay_invoice();
    Booking booking19 = invoice13.getBooking();
    room4.addBooking(booking19);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b18 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking19);

  }

  @Test
  public void test190() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test190"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking20 = invoice13.getBooking();
    room4.addBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test191() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test191"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.not_arrived;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking20 = invoice13.getBooking();
    room4.addBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.not_arrived + "'", stayStatus9.equals(StayStatus.not_arrived));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test192() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test192"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking20 = invoice13.getBooking();
    room4.addBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test193() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test193"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_in;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking20 = invoice13.getBooking();
    room4.addBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_in + "'", stayStatus9.equals(StayStatus.checked_in));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test194() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test194"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.pending_payment;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking20 = invoice13.getBooking();
    room4.addBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.pending_payment + "'", bookingStatus8.equals(BookingStatus.pending_payment));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

  @Test
  public void test195() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest6.test195"); }


    Room room4 = new Room(1, 1, "Messi", (float)1);
    BookingStatus bookingStatus8 = BookingStatus.canceled;
    StayStatus stayStatus9 = StayStatus.checked_out;
    Booking booking11 = new Booking(1, 1, 1, bookingStatus8, stayStatus9, (float)1);
    boolean b12 = booking11.generate_invoice();
    Invoice invoice13 = booking11.getInvoice();
    invoice13.setPaid(true);
    invoice13.setId(1);
    invoice13.setAmount((float)1);
    Booking booking20 = invoice13.getBooking();
    room4.addBooking(booking20);
    org.junit.Assert.assertTrue("'" + bookingStatus8 + "' != '" + BookingStatus.canceled + "'", bookingStatus8.equals(BookingStatus.canceled));
    org.junit.Assert.assertTrue("'" + stayStatus9 + "' != '" + StayStatus.checked_out + "'", stayStatus9.equals(StayStatus.checked_out));
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertTrue(b12 == true);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(invoice13);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(booking20);

  }

}
