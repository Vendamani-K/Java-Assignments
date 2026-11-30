package MultiThreading.ThreadLocalAssignment;

public class ThreadLocalData {

    private static ThreadLocal<String> threadData =
            new ThreadLocal<>();

    public static void setData(String value) {
        threadData.set(value);
    }

    public static String getData() {
        return threadData.get();
    }

    public static void removeData() {
        threadData.remove();
    }
}