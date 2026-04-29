import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class BookForm extends JFrame {
    private JPanel mainPanel;
    private JTable tableBooks;
    private JButton btnAddBook;
    private BookDAO dao = new BookDAO();

    public BookForm() {
        setContentPane(mainPanel);
        setTitle("Ćwiczenie");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400,300);

        String[] columns = {"Tytuł", "Autor", "Rok"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        tableBooks.setModel(model);


        btnAddBook.addActionListener(e -> {
            Book testBook = new Book("XYZ", "Andrzej Nowak", 2000);
            dao.addBook(testBook);
            refreshTable();
        });
    }

    private void refreshTable() {
        DefaultTableModel model = (DefaultTableModel) tableBooks.getModel();
        model.setRowCount(0);

        for (Book b : dao.getAll()) {
            Object[] row = { b.getTitle(), b.getAuthor(), b.getYear() };
            model.addRow(row);
        }
    }

    public static void main(String[] args) {
        BookForm frame = new BookForm();
        frame.setVisible(true);
    }
}
