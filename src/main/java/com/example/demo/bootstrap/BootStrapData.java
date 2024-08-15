package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.InhousePartRepository;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;
    private final InhousePartRepository inhousePartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository, InhousePartRepository inhousePartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
        this.inhousePartRepository = inhousePartRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        if (partRepository.count() == 0 && productRepository.count() == 0) {
            OutsourcedPart coffeeBeans = new OutsourcedPart();
            coffeeBeans.setCompanyName("Tanzania Coffee Collective");
            coffeeBeans.setName("Finely Ground Organic Coffee Beans");
            coffeeBeans.setInv(500);
            coffeeBeans.setPrice(3.00);
            coffeeBeans.setId(100L);
            coffeeBeans.setMinInv(250);
            coffeeBeans.setMaxInv(750);
            outsourcedPartRepository.save(coffeeBeans);

            InhousePart milk = new InhousePart();
            milk.setPartId(1);
            milk.setName("Locally Sourced Whole Milk");
            milk.setInv(300);
            milk.setPrice(1.00);
            milk.setId(101L);
            milk.setMinInv(200);
            milk.setMaxInv(400);
            inhousePartRepository.save(milk);

            OutsourcedPart sodaWater = new OutsourcedPart();
            sodaWater.setCompanyName("Pellegrino's");
            sodaWater.setName("Soda Water");
            sodaWater.setInv(50);
            sodaWater.setPrice(0.50);
            sodaWater.setId(102L);
            sodaWater.setMinInv(10);
            sodaWater.setMaxInv(100);
            outsourcedPartRepository.save(sodaWater);

            OutsourcedPart swissChoc = new OutsourcedPart();
            swissChoc.setCompanyName("Zimmerman Fine Chocolates");
            swissChoc.setName("Swiss Chocolate Sauce");
            swissChoc.setInv(200);
            swissChoc.setPrice(1.00);
            swissChoc.setId(103L);
            swissChoc.setMinInv(100);
            swissChoc.setMaxInv(300);
            outsourcedPartRepository.save(swissChoc);

            InhousePart iceCream = new InhousePart();
            iceCream.setPartId(2);
            iceCream.setName("Vanilla Ice Cream");
            iceCream.setInv(150);
            iceCream.setPrice(1.50);
            iceCream.setId(104L);
            iceCream.setMinInv(50);
            iceCream.setMaxInv(200);
            inhousePartRepository.save(iceCream);

            Product espresso = new Product(1, "Espresso Shot", 3.50, 75);
            productRepository.save(espresso);
            Product latte = new Product(2, "Latte", 4.50, 150);
            productRepository.save(latte);
            Product mocha = new Product(3, "Mocha", 5.50, 100);
            productRepository.save(mocha);
            Product affogato = new Product(4, "Affogato", 5.00, 50);
            productRepository.save(affogato);
            Product Espressoda = new Product(5, "Espressoda", 4.00, 25);
            productRepository.save(Espressoda);
        }

//        partRepository.deleteAll();
//        productRepository.deleteAll();


//        OutsourcedPart thePart=null;
//        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
//        for(OutsourcedPart part:outsourcedParts){
//            if(part.getName().equals("out test"))thePart=part;
//        }
//
//        System.out.println(thePart.getCompanyName());

        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            System.out.println(part.getName()+" "+part.getCompanyName());
        }

        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());

    }
}
