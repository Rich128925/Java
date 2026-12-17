package class2;

public class Phone {

  String brand;
  String model;
  int storageGB;
  int batteryLevel;
  boolean isOn;

  void call(String contact) {
    System.out.println("Calling " + contact + "..."); // behavour
  }

  void charge(int amount) {
    batteryLevel = batteryLevel + amount;
  }

  void displayInfo() {
    System.out.println("Brand: " + brand);
    System.out.println("Model: " + model);
    System.out.println("Storage: " + storageGB + "GB");
    System.out.println("Battery: " + batteryLevel + "%");
    System.out.println("Is on: " + isOn);
  }

  public static void main(String[] args) {
    Phone myPhone = new Phone();

    myPhone.brand = "Iphone";
    myPhone.model = "15Promax";
    myPhone.storageGB = 128;
    myPhone.batteryLevel = 70;
    myPhone.isOn = true;

    myPhone.displayInfo();
    myPhone.call("Mum");
    myPhone.charge(30);
    myPhone.displayInfo();
  }
}