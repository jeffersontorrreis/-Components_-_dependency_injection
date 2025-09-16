package com.example.demo;

import com.example.demo.entities.Order;
import com.example.demo.services.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import java.util.Locale;
import java.util.Scanner;

@SpringBootApplication
@ComponentScan({"com.example"})
public class DemoApplication implements CommandLineRunner {

    private OrderService orderService;

    public DemoApplication(OrderService orderService) {
        this.orderService = orderService;
    }

    public static void main(String[] args) {

        SpringApplication.run(DemoApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Dados do pedido: ");
        Integer code = sc.nextInt();
        System.out.print("Valor básico: ");
        Double basic = sc.nextDouble();
        System.out.print("Porcentagem de desconto: ");
        Double discount = sc.nextDouble();
        System.out.println();

        Order order = new Order(code, basic, discount);

        System.out.print("Codigo do pedido: " + order.getCode());
        System.out.println();
        System.out.printf("valor total: R$ %.2f", orderService.total(order));

    sc.close();
    }
}
