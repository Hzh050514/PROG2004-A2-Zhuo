import java.io.*;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Iterator;
import java.util.Collections;
import java.util.Comparator;

public class Ride implements RideInterface {
    private String rideName;
    private String rideType;
    private Employee operator;
    private int maxRider;
    private int numOfCycles;

    // 队列和骑行历史集合
    private Queue<Visitor> waitingLine;
    private LinkedList<Visitor> rideHistory;

    // 默认构造方法
    public Ride() {
        this.rideName = "Unknown Ride";
        this.rideType = "Unknown Type";
        this.operator = null;
        this.maxRider = 2;
        this.numOfCycles = 0;
        this.waitingLine = new LinkedList<>();
        this.rideHistory = new LinkedList<>();
    }

    // 带参数构造方法
    public Ride(String rideName, String rideType, Employee operator, int maxRider) {
        this.rideName = rideName;
        this.rideType = rideType;
        this.operator = operator;
        this.maxRider = maxRider;
        this.numOfCycles = 0;
        this.waitingLine = new LinkedList<>();
        this.rideHistory = new LinkedList<>();
    }

    // Getter 和 Setter 方法
    public String getRideName() {
        return rideName;
    }

    public void setRideName(String rideName) {
        this.rideName = rideName;
    }

    public String getRideType() {
        return rideType;
    }

    public void setRideType(String rideType) {
        this.rideType = rideType;
    }

    public Employee getOperator() {
        return operator;
    }

    public void setOperator(Employee operator) {
        this.operator = operator;
    }

    public int getMaxRider() {
        return maxRider;
    }

    public void setMaxRider(int maxRider) {
        this.maxRider = maxRider;
    }

    public int getNumOfCycles() {
        return numOfCycles;
    }

    public Queue<Visitor> getWaitingLine() {
        return waitingLine;
    }

    public LinkedList<Visitor> getRideHistory() {
        return rideHistory;
    }

    // ========== 队列管理方法实现 (Part 3) ==========

    @Override
    public void addVisitorToQueue(Visitor visitor) {
        if (visitor == null) {
            System.out.println("❌ 错误：无法添加空游客到队列");
            return;
        }

        boolean added = waitingLine.offer(visitor);
        if (added) {
            System.out.println("✅ 游客 " + visitor.getName() + " 已加入 " + rideName + " 的等待队列");
        } else {
            System.out.println("❌ 错误：无法将游客 " + visitor.getName() + " 添加到队列");
        }
    }

    @Override
    public void removeVisitorFromQueue() {
        if (waitingLine.isEmpty()) {
            System.out.println("❌ 错误：等待队列为空，无法移除游客");
            return;
        }

        Visitor removedVisitor = waitingLine.poll();
        if (removedVisitor != null) {
            System.out.println("✅ 游客 " + removedVisitor.getName() + " 已从 " + rideName + " 的等待队列中移除");
        }
    }

    @Override
    public void printQueue() {
        if (waitingLine.isEmpty()) {
            System.out.println("📋 " + rideName + " 的等待队列当前为空");
            return;
        }

        System.out.println("📋 " + rideName + " 的等待队列 (" + waitingLine.size() + " 人):");
        System.out.println("┌────────────────────────────────────────────────────┐");

        int position = 1;
        for (Visitor visitor : waitingLine) {
            System.out.printf("│ %2d. %-20s (ID: %s, 季票: %s) │\n",
                    position++,
                    visitor.getName(),
                    visitor.getVisitorId(),
                    visitor.hasSeasonPass() ? "是" : "否");
        }

        System.out.println("└────────────────────────────────────────────────────┘");
    }

    // ========== 骑行历史方法实现 (Part 4) ==========

    @Override
    public void addVisitorToHistory(Visitor visitor) {
        if (visitor == null) {
            System.out.println("❌ 错误：无法添加空游客到历史记录");
            return;
        }

        if (rideHistory.contains(visitor)) {
            System.out.println("⚠️  游客 " + visitor.getName() + " 已在 " + rideName + " 的历史记录中");
            return;
        }

        boolean added = rideHistory.add(visitor);
        if (added) {
            System.out.println("✅ 游客 " + visitor.getName() + " 已添加到 " + rideName + " 的骑行历史");
        } else {
            System.out.println("❌ 错误：无法将游客 " + visitor.getName() + " 添加到历史记录");
        }
    }

    @Override
    public boolean checkVisitorFromHistory(Visitor visitor) {
        if (visitor == null) {
            System.out.println("❌ 错误：无法检查空游客");
            return false;
        }

        boolean found = rideHistory.contains(visitor);
        if (found) {
            System.out.println("✅ 游客 " + visitor.getName() + " 在 " + rideName + " 的骑行历史中");
        } else {
            System.out.println("❌ 游客 " + visitor.getName() + " 不在 " + rideName + " 的骑行历史中");
        }
        return found;
    }

    @Override
    public int numberOfVisitors() {
        int count = rideHistory.size();
        System.out.println("📊 " + rideName + " 的骑行历史共有 " + count + " 名游客");
        return count;
    }

    @Override
    public void printRideHistory() {
        if (rideHistory.isEmpty()) {
            System.out.println("📋 " + rideName + " 的骑行历史当前为空");
            return;
        }

        System.out.println("📋 " + rideName + " 的骑行历史 (" + rideHistory.size() + " 人) - 使用Iterator遍历:");
        System.out.println("┌────────────────────────────────────────────────────────────┐");

        Iterator<Visitor> iterator = rideHistory.iterator();
        int position = 1;
        while (iterator.hasNext()) {
            Visitor visitor = iterator.next();
            System.out.printf("│ %2d. %-20s (ID: %s, 年龄: %d, 季票: %s) │\n",
                    position++,
                    visitor.getName(),
                    visitor.getVisitorId(),
                    visitor.getAge(),
                    visitor.hasSeasonPass() ? "是" : "否");
        }

        System.out.println("└────────────────────────────────────────────────────────────┘");
    }

    // ========== 排序方法 (Part 4B) ==========

    public void sortRideHistory(Comparator<Visitor> comparator) {
        if (rideHistory.isEmpty()) {
            System.out.println("⚠️  骑行历史为空，无需排序");
            return;
        }

        Collections.sort(rideHistory, comparator);
        System.out.println("✅ " + rideName + " 的骑行历史已排序");
    }

    // ========== 骑行操作方法 (Part 5) ==========
    @Override
    public void runOneCycle() {
        // 1. 检查是否有操作员
        if (operator == null) {
            System.out.println("❌ 错误：无法运行 " + rideName + " - 没有分配操作员");
            return;
        }

        // 2. 检查等待队列是否为空
        if (waitingLine.isEmpty()) {
            System.out.println("❌ 错误：无法运行 " + rideName + " - 等待队列为空");
            return;
        }

        // 3. 计算本次可以乘坐的游客数量
        int ridersToTake = Math.min(maxRider, waitingLine.size());
        System.out.println("🎢 开始运行 " + rideName + " - 本次可乘坐 " + ridersToTake + " 名游客");

        // 4. 从队列中移除游客并添加到历史记录
        for (int i = 0; i < ridersToTake; i++) {
            Visitor rider = waitingLine.poll();
            if (rider != null) {
                rideHistory.add(rider);
                System.out.println("✅ 游客 " + rider.getName() + " 已完成骑行并添加到历史记录");
            }
        }

        // 5. 增加骑行周期计数
        numOfCycles++;
        System.out.println("✅ " + rideName + " 第 " + numOfCycles + " 次运行完成");
        System.out.println("📊 当前状态 - 等待游客: " + waitingLine.size() + ", 历史游客: " + rideHistory.size());
    }

    // ========== 文件输出方法 (Part 6) ==========

    public void exportRideHistory(String filename) {
        if (rideHistory.isEmpty()) {
            System.out.println("⚠️  骑行历史为空，无需导出");
            return;
        }

        try (FileWriter writer = new FileWriter(filename)) {
            int count = 0;
            for (Visitor visitor : rideHistory) {
                String line = String.format("%s,%d,%s,%s,%b",
                        visitor.getName(),
                        visitor.getAge(),
                        visitor.getGender(),
                        visitor.getVisitorId(),
                        visitor.hasSeasonPass());
                writer.write(line + "\n");
                count++;
            }
            System.out.println("✅ 成功导出 " + count + " 名游客数据到文件: " + filename);

        } catch (IOException e) {
            System.out.println("❌ 导出文件时发生错误: " + e.getMessage());
        }
    }

    // ========== 文件输入方法 (Part 7) ==========

    public void importRideHistory(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int count = 0;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length == 5) {
                    String name = parts[0];
                    int age = Integer.parseInt(parts[1]);
                    String gender = parts[2];
                    String visitorId = parts[3];
                    boolean hasSeasonPass = Boolean.parseBoolean(parts[4]);

                    Visitor visitor = new Visitor(name, age, gender, visitorId, hasSeasonPass);
                    if (!rideHistory.contains(visitor)) {
                        rideHistory.add(visitor);
                        count++;
                    }
                }
            }

            System.out.println("✅ 成功从文件导入 " + count + " 名游客数据: " + filename);

        } catch (FileNotFoundException e) {
            System.out.println("❌ 文件未找到: " + filename);
        } catch (IOException e) {
            System.out.println("❌ 读取文件时发生错误: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("❌ 文件格式错误: 年龄必须是数字");
        } catch (Exception e) {
            System.out.println("❌ 导入文件时发生未知错误: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        String operatorInfo = (operator != null) ? operator.getName() : "无操作员";
        return "游乐设施{" +
                "名称='" + rideName + '\'' +
                ", 类型='" + rideType + '\'' +
                ", 操作员=" + operatorInfo +
                ", 最大承载=" + maxRider +
                ", 运行周期=" + numOfCycles +
                ", 等待游客=" + waitingLine.size() +
                ", 历史游客=" + rideHistory.size() +
                '}';
    }
}