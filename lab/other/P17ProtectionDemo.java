package lab.other;

import lab.protection.P17Base;
import lab.protection.P17SamePackage;

class RemoteChild extends P17Base {
    void showChild() {
        // A subclass in a different package can use inherited protected members.
        System.out.println("Other package subclass: protected=" + protectedValue
                + ", public=" + publicValue);
    }
}

// From the project folder: javac lab/other/P17ProtectionDemo.java
// Run: java lab.other.P17ProtectionDemo
public class P17ProtectionDemo {
    public static void main(String[] args) {
        P17SamePackage.demonstrate();
        new RemoteChild().showChild();

        P17Base base = new P17Base();
        System.out.println("Other package peer: public=" + base.publicValue);
    }
}
