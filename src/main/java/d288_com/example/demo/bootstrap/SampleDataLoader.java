package d288_com.example.demo.bootstrap;

import d288_com.example.demo.dao.CustomerRepository;
import d288_com.example.demo.dao.DivisionRepository;
import d288_com.example.demo.entities.Customer;
import d288_com.example.demo.entities.Division;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


@Component
public class SampleDataLoader implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final DivisionRepository divisionRepository;

    public SampleDataLoader(CustomerRepository customerRepository, DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        if (customerRepository.count() >= 5) return;
        Division georgia = divisionRepository.getReferenceById(10L);

        Customer eric = new Customer();
        eric.setFirstName("Eric");
        eric.setLastName("brooks");
        eric.setAddress("1234 Lane street");
        eric.setPostalCode("12345");
        eric.setPhone("1234567890");
        eric.setDivision(georgia);
        customerRepository.save(eric);

        Customer angelica = new Customer();
        angelica.setFirstName("Angelica");
        angelica.setLastName("miles");
        angelica.setAddress("1234 looney street");
        angelica.setPostalCode("12543");
        angelica.setPhone("0987654321");
        angelica.setDivision(georgia);
        customerRepository.save(angelica);

        Customer john = new Customer();
        john.setFirstName("John");
        john.setLastName("smiths");
        john.setAddress("12 Lazy street");
        john.setPostalCode("12309");
        john.setPhone("50423408765");
        john.setDivision(georgia);
        customerRepository.save(john);

        Customer asta = new Customer();
        asta.setFirstName("Asta");
        asta.setLastName("black");
        asta.setAddress("1234 clover street");
        asta.setPostalCode("12356");
        asta.setPhone("1234567345");
        asta.setDivision(georgia);
        customerRepository.save(asta);

        Customer yami = new Customer();
        yami.setFirstName("Yami");
        yami.setLastName("hue");
        yami.setAddress("12 Clover street");
        yami.setPostalCode("3456");
        yami.setPhone("12345634550");
        yami.setDivision(georgia);
        customerRepository.save(yami);


    }
}
