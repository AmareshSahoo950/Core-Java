public class TryCatch {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        try {
            int num = 60 / 0;
            System.out.println(num);
//            int[] a = new int[5];
//            System.out.println(a[6]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index Exception." + e.getStackTrace());
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Last Exception");
        } catch (Throwable e) {
            System.out.println("General Exception It is the Dead end.");
        }
        finally {
            System.out.println("I am the final block.");

        }
    }
}