package challenges_datamanpulations.phase3;

record Customer(Long id,
                String name,
                String email) {
}

record Order(Long id,
             Long customerId,
             String status,
             double amount) {
}

record CustomerSalesReport(Long customerId,
                           String customerName,
                           String email,
                           double totalSpent,
                           long totalOrders,
                           double averageOrderValue) {
}

record CustomerSaleReport(
        double totalSpent,
        long totalOrders,
        double averageOrderValue) {
}