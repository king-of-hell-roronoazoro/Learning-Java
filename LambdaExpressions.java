/* Add a quick action trigger to your smart home hub that runs a custom one-off action using a functional interface (single abstract method), an anonymous class, and a lambda expression.

Define a functional interface: Create a small interface like DeviceAction with one method, such as void run(hub device);.
Call it twice in main:
Pass an anonymous class implementing DeviceAction to run a custom check or action on one of your devices.
Pass a lambda expression implementing the same DeviceAction to trigger another action cleanly without boilerplate. */

@FunctionalInterface
interface DeviceAction{
    void run(String Device);
}

public class LambdaExpressions{
    public static void main(String args[]){
        DeviceAction obj = new DeviceAction() {
            public void run(String Device){
                System.out.println(Device);
            }
        };
        obj.run("IDK");
        DeviceAction obj1 = Device -> System.out.println(Device);
        obj1.run("idk either");
    }
}