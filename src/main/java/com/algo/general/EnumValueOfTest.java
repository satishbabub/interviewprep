package main.java.com.algo.general;

public class EnumValueOfTest {
    public static void main(String[] args) {
        System.out.println(EventType.valueOf("CREATE"));
    }
}

enum EventType {
    CREATED("CREATE"),
    UPDATED("UPDATE"),
    DELETED("DELETE");

    private final String type;

    EventType(String type) {
        this.type = type;
    }

    public String getType()
    {
        return this.type;
    }
}
