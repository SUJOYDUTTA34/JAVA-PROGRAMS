package lab.protection;

class LocalChild extends P17Base {
    void showChild() {
        System.out.println("Same package subclass: package=" + packageValue
                + ", protected=" + protectedValue + ", public=" + publicValue);
    }
}

public class P17SamePackage {
    public static void demonstrate() {
        P17Base base = new P17Base();
        base.showBase();
        new LocalChild().showChild();

        // Unrelated classes in this package can also access protected members.
        System.out.println("Same package peer: package=" + base.packageValue
                + ", protected=" + base.protectedValue + ", public=" + base.publicValue);
    }
}
