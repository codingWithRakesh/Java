public class ObjectClass {
    public static void main(String[] a){
        System.out.println("hello world");
        Object obj = new Object();
        obj.getClass();

        Child c1 = new Child(10);
        Child c2 = new Child(10);

        System.out.println(c1.hashCode());
        System.out.println(c1.toString());
        System.out.println(c1.equals(c2));
        System.out.println(c1.getClass());
    }
}

class Child {
    int id;

    Child(int id) {
        this.id = id;
    }

    @Override
    public int hashCode() {
        return id;
    }

    @Override
    public String toString() {
        return "Child id = " + id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Child)) return false;
        Child c = (Child) obj;
        return this.id == c.id;
    }
}