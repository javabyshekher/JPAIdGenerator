package in.ashokit.app.runner;

import in.ashokit.app.entity.Product;
import in.ashokit.app.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class MyRunner implements ApplicationRunner {

    @Autowired
    ProductRepository  repo;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        saveProdcut();
    }

    private void saveProdcut() {
        Product p = new Product();
        p.setPname("Mobile"); p.setPrice(15000.0);
        p = repo.save(p);
        System.out.println("id : " + p.getPid());
    }
}
