import entity.Author;
import entity.Book;
import entity.Library;

import java.util.*;

public class SistemaLivraria {
    private static final String  YES    =   "sim";
    private static final String  NO     =   "nao";

    public static void main(String[] args) {

        Calendar calendar   =   Calendar.getInstance();
        calendar.set(1839,5,21);
        Author author   =   new Author(1,"Machado de Assis", calendar.getTime());
        calendar.set(1920,1,10);
        Author author1   =  new Author(2,"Clarice Lispector", calendar.getTime());
        Scanner scanner = new Scanner(System.in);

        Book domCasmurro    =   new Book(1, "Dom Casmurro", author, true, new Date(), new Date());
        Book aguaViva    =   new Book(2, "Água Viva", author1, true, new Date(), new Date());

        Library library =   new Library();

        library.addAuthor(author);
        library.addAuthor(author1);

        library.addBook(domCasmurro);
        library.addBook(aguaViva);

        while (true) {

            System.out.println("Deseja ver os livros disponíveis? (sim/nao)");
            String resposta = scanner.nextLine().toLowerCase();

            if ( YES.equals(resposta) ) {
                if (  "".equals(library.getBooksAvailable())  || library.getBooksAvailable() == null ) {
                    System.out.println("Não possui livros disponíveis para emprestimo" );
                    break;
                } else {

                    System.out.println("Livros disponíveis para emprestar:" );
                    System.out.println( library.getBooksAvailable());

                    System.out.println("Digite o ID do livro que você deseja emprestar:");
                    int idBook = scanner.nextInt();
                    scanner.nextLine();
                    Book    book    =   library.findBook(idBook);

                    System.out.println("Informe seu nome: ");
                    String namClient = scanner.nextLine();

                    if ( book != null && book.isAvailable() ) {
                        library.loan(book, namClient);
                        System.out.println("O livro " + book.getTitle() + " foi emprestado para " + namClient);

                    } else {
                        System.out.println("Livro não encontrado ou não disponível para empréstimo.");
                    }

                }

            } else if ( NO.equals(resposta) ) {
                System.out.println("Obrigado por utilizar o sistema da biblioteca.");
                break;
            } else {
                System.out.println("Resposta inválida. Por favor, responda com 'sim' ou 'nao'.");
            }
        }

        scanner.close();

    }
}
