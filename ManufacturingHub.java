import java.util.*;

class Product {
    private int id;
    private String name;
    private int rate;
    private int qty;
    private int count;

    public Product(int id, String name, int rate, int qty, int count) {
        this.id = id;
        this.name = name;
        this.rate = rate;
        this.qty = qty;
        this.count = count;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getRate() {
        return rate;
    }

    public int getQty() {
        return qty;
    }

    public int getCount() {
        return count;
    }

    @Override
    public String toString() {
        return "Product {Id=" + id + ", name=" + name + ", rate=" + rate + ", Qty=" + qty + ", count=" + count + "}";
    }
}

class Machinery {
    private int mid;
    private String mname;
    private String camp;
    private int capacity;
    private Product[] products;

    public Machinery(int mid, String mname, String camp, int capacity) {
        this.mid = mid;
        this.mname = mname;
        this.camp = camp;
        this.capacity = capacity;
    }

    public int getMid() {
        return mid;
    }

    public String getMname() {
        return mname;
    }

    public String getCamp() {
        return camp;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        return "Machinery {id=" + mid + ", name=" + mname + ", camp=" + camp + ", capacity=" + capacity + "}";
    }

    public void setProduct(Product[] p) {
        int totalCount = 0;
        for (Product pro : p) {
            totalCount += pro.getCount();
        }
        if (totalCount > capacity) {
            System.out.println("Cannot set Products: exceeds capacity.");
            return;
        }
        this.products = p;
    }

    public Product[] getProduct() {
        return products;
    }

    public int getTotalProductCount() {
        if (products == null) {
            return 0;
        }
        int total = 0;
        for (Product pro : products) {
            total += pro.getCount();
        }
        return total;
    }

    public Product getProductById(int id) {
        if (products != null) {
            for (Product p : products) {
                if (p.getId() == id) {
                    return p;
                }
            }
        }
        return null;
    }
}

class ProductionHouse {
    private Machinery[] machines;

    public void allocateMachinery(Machinery[] m) {
        this.machines = m;
    }

    public Machinery[] getMachinery() {
        return machines;
    }

    public Product[] getProductByMachineryId(int id) {
        if (machines != null) {
            for (Machinery machine : machines) {
                if (machine.getMid() == id) {
                    return machine.getProduct();
                }
            }
        }
        return null;
    }

    public Machinery[] getAllProductByAllMachine() {
        return machines;
    }
}

public class ManufacturingHub {
    public static void main(String[] args) {
        Product p = new Product(1, "bolt", 10, 100, 50);
        Product p1 = new Product(2, "Nut", 5, 200, 30);
        Product p2 = new Product(3, "screw", 9, 150, 40);

        Machinery m = new Machinery(100, "DrillMachine", "Bosch", 100);
        Machinery m1 = new Machinery(101, "WeldMachine", "Hitachi", 120);

        m1.setProduct(new Product[] { p, p1 });
        m.setProduct(new Product[] { p2 });

        ProductionHouse ph = new ProductionHouse();
        ph.allocateMachinery(new Machinery[] { m1, m });

        System.out.println("All Machinery with Products:");
        for (Machinery mach : ph.getAllProductByAllMachine()) {
            System.out.println(mach);
            Product[] prods = mach.getProduct();
            if (prods != null) {
                for (Product prod : prods) {
                    System.out.println("    " + prod);
                }
            }
        }

        System.out.println("\nProducts by Machinery ID 101:");
        Product[] pr = ph.getProductByMachineryId(101);
        if (pr != null) {
            for (Product pro : pr) {
                System.out.println(pro);
            }
        } else {
            System.out.println("Machinery not found.");
        }
    }
}