public class Visitor extends Person {
    private String visitorId;
    private boolean hasSeasonPass;

    // 默认构造方法
    public Visitor() {
        super();
        this.visitorId = "V000";
        this.hasSeasonPass = false;
    }

    // 带参数构造方法
    public Visitor(String name, int age, String gender, String visitorId, boolean hasSeasonPass) {
        super(name, age, gender);
        this.visitorId = visitorId;
        this.hasSeasonPass = hasSeasonPass;
    }

    // Getter 和 Setter 方法
    public String getVisitorId() {
        return visitorId;
    }

    public void setVisitorId(String visitorId) {
        this.visitorId = visitorId;
    }

    public boolean hasSeasonPass() {
        return hasSeasonPass;
    }

    public void setHasSeasonPass(boolean hasSeasonPass) {
        this.hasSeasonPass = hasSeasonPass;
    }

    @Override
    public String toString() {
        return "Visitor{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", gender='" + getGender() + '\'' +
                ", visitorId='" + visitorId + '\'' +
                ", hasSeasonPass=" + hasSeasonPass +
                '}';
    }
}