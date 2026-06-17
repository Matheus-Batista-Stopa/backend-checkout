package com.checkout.api;

import com.checkout.api.model.Customer;
import com.checkout.api.service.CustomerService;

public class Main {
    public static void main(String[] args) {

        CustomerService customerService = new CustomerService();

        System.out.println("=== CRIANDO CLIENTES ===");

        System.out.println(customerService.createCustomer(
                "   João   da   Silva   ",
                "(14) 99889-1503",
                "JOAO@GMAIL.COM"
        ));

        System.out.println(customerService.createCustomer(
                "Maria Oliveira",
                "14 99777 1111",
                "maria@gmail.com"
        ));

        System.out.println(customerService.createCustomer(
                "Pedro Santos",
                "14996662222",
                "pedro@gmail.com"
        ));

        System.out.println("\n=== BUSCAR POR ID ===");
        System.out.println(customerService.findCustomerById(1L));
        System.out.println(customerService.findCustomerById(2L));

        System.out.println("\n=== TODOS OS CLIENTES ===");
        customerService.findAllCustomers()
                .forEach(System.out::println);

        System.out.println("\n=== BUSCAR POR NOME ===");
        customerService.findCustomersByName("maria")
                .forEach(System.out::println);

        System.out.println("\n=== BUSCAR POR TELEFONE ===");
        customerService.findCustomersByPhone("99889")
                .forEach(System.out::println);

        System.out.println("\n=== BUSCAR POR EMAIL ===");
        customerService.findCustomersByEmail("GMAIL")
                .forEach(System.out::println);

        System.out.println("\n=== BUSCA PERSONALIZADA (Predicate) ===");
        customerService.findCustomersBy(customer ->
                        customer.getName().contains("Pedro"))
                .forEach(System.out::println);

        System.out.println("\n=== ATUALIZANDO CLIENTE ID 1 ===");

        Customer atualizado = customerService.updateCustomer(
                1L,
                "   João    Silva   Santos   ",
                "14998891503",
                "joao.silva@gmail.com"
        );

        System.out.println(atualizado);

        System.out.println("\n=== LISTA APÓS ATUALIZAÇÃO ===");
        customerService.findAllCustomers()
                .forEach(System.out::println);

        System.out.println("\n=== CLIENTES ATIVOS ===");
        customerService.findActiveCustomers()
                .forEach(System.out::println);

        System.out.println("\n=== DESATIVANDO CLIENTE ID 2 ===");
        customerService.deactivateCustomer(2L);

        System.out.println("\nATIVOS:");
        customerService.findActiveCustomers()
                .forEach(System.out::println);

        System.out.println("\nINATIVOS:");
        customerService.findInactiveCustomers()
                .forEach(System.out::println);

        System.out.println("\n=== REATIVANDO CLIENTE ID 2 ===");
        customerService.activateCustomer(2L);

        System.out.println("\nATIVOS:");
        customerService.findActiveCustomers()
                .forEach(System.out::println);

        System.out.println("\n=== TESTE DE EXCEÇÕES ===");

        try {
            customerService.findCustomerById(999L);
        } catch (Exception e) {
            System.out.println("Erro ao buscar cliente: " + e.getMessage());
        }

        try {
            customerService.createCustomer(
                    "",
                    "14999999999",
                    "teste@gmail.com"
            );
        } catch (Exception e) {
            System.out.println("Erro ao criar cliente: " + e.getMessage());
        }

        try {
            customerService.createCustomer(
                    "Cliente Teste",
                    "123",
                    "teste@gmail.com"
            );
        } catch (Exception e) {
            System.out.println("Erro ao criar cliente: " + e.getMessage());
        }

        try {
            customerService.createCustomer(
                    "Cliente Teste",
                    "14999999999",
                    "email-invalido"
            );
        } catch (Exception e) {
            System.out.println("Erro ao criar cliente: " + e.getMessage());
        }

        System.out.println("\n=== ESTADO FINAL DO REPOSITÓRIO ===");
        customerService.findAllCustomers()
                .forEach(System.out::println);

    }

}
