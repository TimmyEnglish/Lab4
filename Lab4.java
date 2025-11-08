public class Lab4 {

    static class Bus {
        private String driverName;  
        private String busNumber;  
        private int routeNumber;    
        private String brand;     
        private int startYear;    
        private double mileage;     

        public Bus(String driverName, String busNumber, int routeNumber, String brand, int startYear, double mileage) {
            setDriverName(driverName);
            setBusNumber(busNumber);
            setRouteNumber(routeNumber);
            setBrand(brand);
            setStartYear(startYear);
            setMileage(mileage);
        }


        public void setDriverName(String driverName) {
            if (driverName == null || driverName.isEmpty()) {
                throw new IllegalArgumentException("iм’я водiя не може бути порожнiм");
            }
            this.driverName = driverName;
        }

        public String getDriverName() {
            return driverName;
        }

        public void setBusNumber(String busNumber) {
            if (busNumber == null || busNumber.isEmpty()) {
                throw new IllegalArgumentException("Номер автобуса не може бути порожнiм");
            }
            this.busNumber = busNumber;
        }

        public String getBusNumber() {
            return busNumber;
        }

        public void setRouteNumber(int routeNumber) {
            if (routeNumber <= 0) {
                throw new IllegalArgumentException("Номер маршруту повинен бути додатнiм");
            }
            this.routeNumber = routeNumber;
        }

        public int getRouteNumber() {
            return routeNumber;
        }

        public void setBrand(String brand) {
            if (brand == null || brand.isEmpty()) {
                throw new IllegalArgumentException("Марка не може бути порожньою");
            }
            this.brand = brand;
        }

        public String getBrand() {
            return brand;
        }

        public void setStartYear(int startYear) {
            int currentYear = java.time.Year.now().getValue();
            if (startYear < 1980 || startYear > currentYear) {
                throw new IllegalArgumentException("Некоректний рiк початку експлуатацiї");
            }
            this.startYear = startYear;
        }

        public int getStartYear() {
            return startYear;
        }

        public void setMileage(double mileage) {
            if (mileage < 0) {
                throw new IllegalArgumentException("Пробiг не може бути вiд’ємним");
            }
            this.mileage = mileage;
        }

        public double getMileage() {
            return mileage;
        }

        @Override
        public String toString() {
            return String.format(
                "Водiй: %-20s | № автобуса: %-8s | Маршрут: %-3d | Марка: %-10s | Рiк: %-4d | Пробiг: %.1f км",
                driverName, busNumber, routeNumber, brand, startYear, mileage
            );
        }
    }

    public static Bus[] createBusArray() {
        return new Bus[] {
            new Bus("iваненко i.i.", "AB1234CD", 12, "Mercedes", 2015, 230_000),
            new Bus("Петренко П.П.", "BC5678DE", 25, "MAN", 2017, 190_000),
            new Bus("Сидоренко С.С.", "CE9012FG", 12, "Volvo", 2018, 160_000),
            new Bus("Коваленко К.К.", "AA1111AA", 7, "Ikarus", 2010, 350_000)
        };
    }

    public static void main(String[] args) {
        Bus[] buses = createBusArray();

        System.out.println("Список автобусiв:\n");
        for (Bus bus : buses) {
            System.out.println(bus);
        }
    }
}
