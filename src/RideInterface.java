import java.util.LinkedList;

public interface RideInterface {
    // 队列相关方法 (Part 3)
    void addVisitorToQueue(Visitor visitor);
    void removeVisitorFromQueue();
    void printQueue();

    // 骑行历史相关方法 (Part 4)
    void addVisitorToHistory(Visitor visitor);
    boolean checkVisitorFromHistory(Visitor visitor);
    int numberOfVisitors();
    void printRideHistory();

    // 运行骑行周期方法 (Part 5)
    void runOneCycle();
}