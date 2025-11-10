import java.util.*;
import java.util.stream.*;
class Product {
    String name;
    double price;
    String category;
    Product(String name,double price,String category){
        this.name=name;
        this.price=price;
        this.category=category;
    }

    public static void main(String[] args){
        List<Product> list=Arrays.asList(
                new Product("Laptop",55000,"Electronics"),
                new Product("Phone",30000,"Electronics"),
                new Product("Shirt",1200,"Clothing"),
                new Product("Jeans",2000,"Clothing"),
                new Product("Watch",5000,"Accessories")
        );

        Map<String,List<Product>> group=list.stream().collect(Collectors.groupingBy(p->p.category));
        System.out.println(group);

        Map<String,Optional<Product>> max=list.stream().collect(Collectors.groupingBy(p->p.category,Collectors.maxBy(Comparator.comparingDouble(p->p.price))));
        System.out.println(max);

        double avg=list.stream().collect(Collectors.averagingDouble(p->p.price));
        System.out.println("Average Price="+avg);
    }
}
