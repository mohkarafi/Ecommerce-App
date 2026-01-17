package com.ecommerce.costumer;

import com.ecommerce.exceptions.CustomerNotFoundException;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;


    public String createCustomer(CustomerRequest customerRequest) {
        Customer customer = customerMapper.toCustomer(customerRequest);
        var customerSaved =  customerRepository.save(customer);
        return customerSaved.getId();
    }
    ////////////////

    public Customer findCustomerById(String id) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException(
                String.format("cannot find customer with id %s", id)
        ));
        return customer;
    }

   public List<CustomerResponse> findAllCustomers() {
        List<Customer> customer = customerRepository.findAll();
       return  customer.stream().map(customerMapper::toCostumerRequest).collect(Collectors.toList());
   }

    public String updateCustomer(String id, CustomerRequest customerRequest) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException(
                String.format("cannot update customer : No Customer found with the provided id %s", id)
        ));
       // customer.setId(customerRequest.getId());
       //  customer.setFirstName(customerRequest.getFirstName());
       //  customer.setLastName(customerRequest.getLastName());
       //  customer.setAddress(customerRequest.getAddress());
        //  var customerUpdated =  customerRepository.save(customer);
        //  return customerUpdated.getLastName() + customerUpdated.getFirstName();

        mergeCustomer(customer , customerRequest);
       var customerUpdated =  customerRepository.save(customer);
       return customerUpdated.getId();
    }

    private void mergeCustomer(Customer customer, CustomerRequest customerRequest) {
        if (StringUtils.isNotBlank(customerRequest.getFirstName())) {
            customer.setFirstName(customerRequest.getFirstName());
        }
        if (StringUtils.isNotBlank(customerRequest.getLastName())) {
            customer.setLastName(customerRequest.getLastName());
        }
        if (StringUtils.isNotBlank(customerRequest.getEmail())) {
            customer.setEmail(customerRequest.getEmail());
        }
        if (customer.getAddress() != null) {
            customer.setAddress(customerRequest.getAddress());
        }
    }

    public List<CustomerResponse> findCustomerByAddress(String address) {
        List<Customer> customers = customerRepository.findCustomerByAddress_City(address);
        return  customers.stream().map(customerMapper::toCostumerRequest).collect(Collectors.toList());
    }

    public String deleteCustomer(String id) {
        var customer = customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException(
                String.format("cannot find customer with id %s", id)
        ));
        customerRepository.delete(customer);
        return customer.getId();
    }
}
