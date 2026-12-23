
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest2 {

  public static boolean debug = false;

  @Test
  public void test01() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test01"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 10, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test02() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test02"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 10, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test03() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test03"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test04() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test04"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test05() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test05"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 1, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test06() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test06"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 1, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test07() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test07"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 10, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test08() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test08"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 10, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test09() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test09"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 10, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test10() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test10"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 10, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test11() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test11"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test12() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test12"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test13() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test13"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test14() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test14"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test15() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test15"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 10, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test16() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test16"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 10, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test17() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test17"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 10, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test18() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test18"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 10, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test19() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test19"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test20() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test20"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test21() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test21"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 1, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test22() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test22"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 1, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test23() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test23"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 10, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test24() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test24"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 10, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test25() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test25"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 10, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test26() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test26"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 10, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 1, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test27() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test27"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test28() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test28"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test29() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test29"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test30() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test30"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test31() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test31"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 10, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test32() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test32"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 10, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test33() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test33"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 10, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test34() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test34"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 10, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test35() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test35"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test36() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test36"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test37() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test37"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 1, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test38() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test38"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 1, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test39() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test39"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 10, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test40() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test40"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 10, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test41() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test41"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 10, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test42() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test42"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 10, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(1, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test43() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test43"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test44() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test44"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test45() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test45"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test46() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test46"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 1, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test47() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test47"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 10, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test48() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test48"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 10, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test49() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test49"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 10, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test50() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test50"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 10, 1);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test51() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test51"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test52() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test52"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 1, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test53() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test53"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 1, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test54() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test54"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 1, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test55() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test55"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 10, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test56() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test56"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(1, 10, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test57() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test57"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 10, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(1, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

  @Test
  public void test58() throws Throwable {

    if (debug) { System.out.format("%n%s%n","RegressionTest2.test58"); }


    java.time.LocalDate localDate4 = java.time.LocalDate.of(10, 10, 10);
    java.time.LocalDate localDate8 = java.time.LocalDate.of(10, 10, 10);
    BookingStatus bookingStatus9 = BookingStatus.confirmed;
    StayStatus stayStatus10 = StayStatus.checked_in;
    Booking booking12 = new Booking(10, localDate4, localDate8, bookingStatus9, stayStatus10, (float)10);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate4);
    
    // Regression assertion (captures the current behavior of the code)
    org.junit.Assert.assertNotNull(localDate8);
    org.junit.Assert.assertTrue("'" + bookingStatus9 + "' != '" + BookingStatus.confirmed + "'", bookingStatus9.equals(BookingStatus.confirmed));
    org.junit.Assert.assertTrue("'" + stayStatus10 + "' != '" + StayStatus.checked_in + "'", stayStatus10.equals(StayStatus.checked_in));

  }

}
