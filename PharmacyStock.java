class PharmacyStock {
    public static void main(String[] args) {
        String medicine = "Paracetamol";
        int currentStock = 50;
        int newDelivery = 100;

        int updatedStock = currentStock + newDelivery;

        System.out.println("Pharmacy Stock Update:");
        System.out.println("Medicine: " + medicine);
        System.out.println("Old Stock: " + currentStock);
        System.out.println("New Delivery: " + newDelivery);
        System.out.println("Updated Stock: " + updatedStock);
    }
}