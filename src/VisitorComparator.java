import java.util.Comparator;

/**
 * VisitorComparator - 用于对游客进行排序的比较器
 * 实现按姓名和年龄排序
 */
public class VisitorComparator implements Comparator<Visitor> {

    @Override
    public int compare(Visitor v1, Visitor v2) {
        // 首先按姓名排序
        int nameComparison = v1.getName().compareToIgnoreCase(v2.getName());
        if (nameComparison != 0) {
            return nameComparison;
        }

        // 如果姓名相同，按年龄排序
        return Integer.compare(v1.getAge(), v2.getAge());
    }

    @Override
    public String toString() {
        return "VisitorComparator{按姓名和年龄排序}";
    }
}
