public class TestMain {

    public static void main(String[] args) {

        Account acc1 = new Account("1", "Tim", 100);
        Account acc2 = new Account("2", "Alex", 50);

        System.out.println(acc1);
        System.out.println(acc2);

        System.out.println(acc1.getID());
        System.out.println(acc1.getName());
        System.out.println(acc1.getBalance());

        acc1.credit(20);
        System.out.println(acc1);

        acc1.debit(30);
        System.out.println(acc1);

        acc1.transferTo(acc2, 40);
        System.out.println(acc1);
        System.out.println(acc2);
    }
}
