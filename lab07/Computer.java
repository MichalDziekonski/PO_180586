public class Computer {
    private String model;

    public Computer(String model) {
        this.model = model;
    }

    public static class Specyfication {
        private int ramGB;
        private int diskGB;
        private String processor;

        public Specyfication(int ramGB, int diskGB, String processor) {
            this.ramGB = ramGB;
            this.diskGB = diskGB;
            this.processor = processor;
        }

        public void print() {
            System.out.println("RAM: " + this.ramGB + " ,rozmiar dysku: " + this.diskGB + " ,model procesora " + this.processor);
        }
    }
}
