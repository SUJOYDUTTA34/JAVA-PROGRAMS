package lab.protection;

public class P17Base {
    private int privateValue = 10;
    int packageValue = 20;
    protected int protectedValue = 30;
    public int publicValue = 40;

    public void showBase() {
        System.out.println("Base class: private=" + privateValue + ", package=" + packageValue
                + ", protected=" + protectedValue + ", public=" + publicValue);
    }
}
