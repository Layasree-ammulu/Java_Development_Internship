import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class FileManager extends JFrame {

    private JList<String> fileList;
    private DefaultListModel<String> listModel;
    private JTextArea fileContent;
    private File currentDirectory;

    public FileManager() {
        setTitle("Simple File Manager");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // LEFT PANEL – File List
        listModel = new DefaultListModel<>();
        fileList = new JList<>(listModel);
        JScrollPane leftPane = new JScrollPane(fileList);

        // RIGHT PANEL – File Viewer
        fileContent = new JTextArea();
        fileContent.setEditable(false);
        JScrollPane rightPane = new JScrollPane(fileContent);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPane, rightPane);
        splitPane.setDividerLocation(250);
        add(splitPane);

        // MENU BAR
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Options");

        JMenuItem openFolder = new JMenuItem("Open Folder");
        JMenuItem openFile = new JMenuItem("Open File");
        JMenuItem createFile = new JMenuItem("Create New File");
        JMenuItem deleteFile = new JMenuItem("Delete File");
        JMenuItem renameFile = new JMenuItem("Rename File");

        menu.add(openFolder);
        menu.add(openFile);
        menu.add(createFile);
        menu.add(deleteFile);
        menu.add(renameFile);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        // EVENT HANDLERS
        openFolder.addActionListener(e -> selectFolder());
        openFile.addActionListener(e -> openSelectedFile());
        createFile.addActionListener(e -> createNewFile());
        deleteFile.addActionListener(e -> deleteSelectedFile());
        renameFile.addActionListener(e -> renameSelectedFile());

        fileList.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    openSelectedFile();
                }
            }
        });

        setVisible(true);
    }

    // 1️⃣ SELECT FOLDER
    private void selectFolder() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            currentDirectory = chooser.getSelectedFile();
            loadFiles();
        }
    }

    // LOAD FILES INTO LIST
    private void loadFiles() {
        listModel.clear();
        fileContent.setText("");

        File[] files = currentDirectory.listFiles();
        if (files != null) {
            for (File f : files) {
                listModel.addElement(f.getName());
            }
        }
    }

    // 2️⃣ OPEN SELECTED FILE
    private void openSelectedFile() {
        if (currentDirectory == null) return;

        String selected = fileList.getSelectedValue();
        if (selected == null) return;

        File file = new File(currentDirectory, selected);

        if (file.isDirectory()) {
            currentDirectory = file;
            loadFiles();
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            fileContent.setText("");
            String line;
            while ((line = br.readLine()) != null) {
                fileContent.append(line + "\n");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Cannot open file!");
        }
    }

    // 3️⃣ CREATE NEW FILE
    private void createNewFile() {
        if (currentDirectory == null) return;

        String name = JOptionPane.showInputDialog("Enter file name:");
        if (name == null || name.trim().isEmpty()) return;

        File newFile = new File(currentDirectory, name);

        try {
            if (newFile.createNewFile()) {
                loadFiles();
                JOptionPane.showMessageDialog(this, "File created successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "File already exists!");
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error creating file!");
        }
    }

    // 4️⃣ DELETE FILE
    private void deleteSelectedFile() {
        if (currentDirectory == null) return;

        String selected = fileList.getSelectedValue();
        if (selected == null) return;

        File file = new File(currentDirectory, selected);

        if (file.delete()) {
            loadFiles();
            JOptionPane.showMessageDialog(this, "File deleted.");
        } else {
            JOptionPane.showMessageDialog(this, "Unable to delete file.");
        }
    }

    // 5️⃣ RENAME FILE
    private void renameSelectedFile() {
        if (currentDirectory == null) return;

        String selected = fileList.getSelectedValue();
        if (selected == null) return;

        String newName = JOptionPane.showInputDialog("New name:");
        if (newName == null || newName.trim().isEmpty()) return;

        File oldFile = new File(currentDirectory, selected);
        File newFile = new File(currentDirectory, newName);

        if (oldFile.renameTo(newFile)) {
            loadFiles();
            JOptionPane.showMessageDialog(this, "File renamed.");
        } else {
            JOptionPane.showMessageDialog(this, "Rename failed.");
        }
    }

    public static void main(String[] args) {
        new FileManager();
    }
}
