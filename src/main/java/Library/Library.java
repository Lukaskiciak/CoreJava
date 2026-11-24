package Library;

class Borrowable {
    interface isAvailable {
        boolean available();
    }

    interface borrow {
        void checkOut();
    }

    interface giveBack {
        void returnBook();
    }
}

abstract class LibraryItem implements Borrowable.isAvailable, Borrowable.borrow, Borrowable.giveBack {
    private int id;
    private String title;

    public LibraryItem(int id, String title) {
        this.id = id;
        this.title = title;
    }

    abstract int loanDays();

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
}

class Book extends LibraryItem {
    private final String author;
    boolean available;
    int days;

    public Book(int id, String title, String author) {
        super(id, title);
        this.author = author;
        available = true;
        days = 21;
    }

    public String getAuthor() {
        return author;
    }

    public int loanDays() {
        return days;
    }


    @Override
    public void checkOut() {
        available = false;
    }

    @Override
    public void returnBook() {
        available = true;
    }

    @Override
    public boolean available() {
        return available;
    }
}

class Dvd extends LibraryItem {
    private final String author;
    boolean available;
    int days;

    public Dvd(int id, String title, String author) {
        super(id, title);
        this.author = author;
        available = true;
        days = 7;
    }

    public String getAuthor() {
        return author;
    }

    public int loanDays() {
        return days;
    }

    @Override
    public void checkOut() {
        available = false;
    }

    @Override
    public void returnBook() {
        available = true;
    }

    @Override
    public boolean available() {
        return available;
    }
}

class Member {
    private final int memberId;
    private final String name;

    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }
}

class Main {
    public static void main(String[] args) {
        Book a = new Book(4526587, "Godfather", "Mario Puzo");
        Dvd b = new Dvd(4523569, "The Shawshank Redemption", "Frank Darabont");

        LibraryItem[] items = {a, b};
        b.checkOut();

        for(int i=0;i< items.length;i++) {
            System.out.println(items[i].getId());
            System.out.println(items[i].getTitle());
            if(items[i].available()) {
                System.out.println("Item is available");
            } else {
                System.out.println("Item not available");
                System.out.println("Days of loan: " + items[i].loanDays());
            }
            System.out.println();
        }
    }
}
