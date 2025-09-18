package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import entities.enums.OrderStatus;

public class Program {

	public static void main(String[] args) throws ParseException {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

		System.out.println("Insira os dados do cliente: ");
		System.out.print("Nome: ");
		String nomeCliente = sc.nextLine();
		System.out.print("E-mail: ");
		String email = sc.nextLine();
		System.out.print("Data de nascimento (DD/MM/AAAA): ");
		Date aniversario = sdf.parse(sc.next());

		Client cli = new Client(nomeCliente, email, aniversario);

		System.out.println();
		System.out.println("Insira os dados do pedido:");
		System.out.print("Status: ");
		OrderStatus status = OrderStatus.valueOf(sc.next());

		System.out.println("Quantos itens há neste pedido?");
		int n = sc.nextInt();

		Order order = new Order(new Date(), status, cli);

		for (int i = 0; i < n; i++) {
			System.out.println("Insira os dados do item nº" + (i + 1));
			System.out.print("Nome do produto: ");
			sc.nextLine();
			String nomeProduto = sc.nextLine();

			System.out.println("Preço do produto: ");
			double valorProduto = sc.nextDouble();

			System.out.println("Quantidade: ");
			int quantidadeDoProduto = sc.nextInt();

			Product product = new Product(nomeProduto, valorProduto);
			OrderItem oi = new OrderItem(quantidadeDoProduto, valorProduto, product);

			order.addItem(oi);
		}

		System.out.println(order);

		sc.close();
	}

}
