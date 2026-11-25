/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mystudentlistah;

import java.io.*;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;

/**
 *
 * @author antagoni
 */
public class FXMLDocumentController implements Initializable {
    
    private Label label;
    @FXML
    private MenuItem saveButton;
    @FXML
    private TextField nameField;
    @FXML
    private TextField surnameField;
    @FXML
    private TextField codeField;
    @FXML
    private Button addButton;
    @FXML
    private Button removeButton;
    @FXML
    private TableView<Student> studentTable;
    @FXML
    private TableColumn<Student, String> nameClm;
    @FXML
    private TableColumn<Student, String> surnameClm;
    @FXML
    private TableColumn<Student, String> codeClm;
    
    private ObservableList<Student> studentList;

    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        studentList = FXCollections.observableArrayList();
        
        studentTable.setItems(studentList);
        
        // Gestione delle colonne
        nameClm.setCellValueFactory(r -> new SimpleStringProperty(r.getValue().getName()));
        surnameClm.setCellValueFactory(new PropertyValueFactory("surname"));
        codeClm.setCellValueFactory(new PropertyValueFactory("code"));
        
        // Editing delle colonne
        nameClm.setCellFactory(TextFieldTableCell.forTableColumn());
        surnameClm.setCellFactory(TextFieldTableCell.forTableColumn());
        codeClm.setCellFactory(TextFieldTableCell.forTableColumn());
                
        BooleanBinding missingField = nameField.textProperty().isEmpty().or(surnameField.textProperty().isEmpty()).or(codeField.textProperty().isEmpty());
        addButton.disableProperty().bind(missingField);
        saveButton.disableProperty().bind(Bindings.isEmpty(studentList));
        removeButton.disableProperty().bind(Bindings.isEmpty(studentList));
    }   
    
    private void clearFields() {
        nameField.clear();
        surnameField.clear();
        codeField.clear();
    }
    
    private FileChooser myChooser() {
        FileChooser fc = new FileChooser();
        ExtensionFilter bin = new ExtensionFilter("File binari (*.bin)", "*.bin");
        
        ExtensionFilter obj = new ExtensionFilter("Oggetti serializzati (*.obj)", "*.obj");
        
        ExtensionFilter csv = new ExtensionFilter("File CSV (*.csv)", "*.csv");
        
        fc.getExtensionFilters().addAll(bin, obj, csv);
        
        return fc;
    }

    @FXML
    private void openFile(ActionEvent event) {
        FileChooser fc = myChooser();
        File f = fc.showOpenDialog(null);
        
        if (f == null) {
            return;
        }
        
        if (f.getName().endsWith(".bin")) {
            // lettura datastream
            readDIS(f);
        } else if (f.getName().endsWith(".obj")) {
            // lettura serializzato
            readOBJ(f);
        } else if (f.getName().endsWith(".csv")) {
            readCSV(f);
        }
    }

    @FXML
    private void saveFile(ActionEvent event) {
        FileChooser fc = myChooser();
        File f = fc.showSaveDialog(null);
        
        if (f == null) {
            return;
        }

        if (f.getName().endsWith(".bin")) {
            // salvataggio datastream
            saveDOS(f);
        } else if (f.getName().endsWith(".obj")) {
            // salvataggio serializzato
            saveOBJ(f);
        } else if (f.getName().endsWith(".csv")) {
            // salvataggio CSV
            saveCSV(f);
        }
    }
    
    private void saveDOS(File f) {
        try (DataOutputStream dos = new DataOutputStream( new BufferedOutputStream(new FileOutputStream(f)))) {
            for (Student s : studentList) {
                dos.writeUTF(s.getName());
                dos.writeUTF(s.getSurname());
                dos.writeUTF(s.getCode());
            }
        } catch (IOException ex) {
            Logger.getLogger(FXMLDocumentController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    private void saveOBJ(File f) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(f)))) {
            oos.writeObject(new ArrayList<Student>(studentList));
        } catch (IOException ex) {
            Logger.getLogger(FXMLDocumentController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    private void readDIS(File f) {
        try (DataInputStream dis = new DataInputStream(new BufferedInputStream(new FileInputStream(f)))) {
            studentList.clear();
            while (true) {
                String name = dis.readUTF();
                String surname = dis.readUTF();
                String code = dis.readUTF();
                
                Student s = new Student(name, surname, code);
                studentList.add(s);
            }
        } catch (EOFException ex) {
            // Logger.getLogger(FXMLDocumentController.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(FXMLDocumentController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    private void readOBJ(File f) {
        try (ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream(f)))) {
            studentList.clear();
            
            List<Student> list = (List<Student>) ois.readObject();
                    
            studentList.addAll(list);
        } catch (IOException ex) {
            Logger.getLogger(FXMLDocumentController.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(FXMLDocumentController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    private void readCSV(File f) {
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            if (br.readLine() == null) return;
            studentList.clear();
            String line = null;
            while((line = br.readLine()) != null) {
                String fields[] = line.split(";");
                Student s = new Student(fields[0], fields[1], fields[2]);
                studentList.add(s);
            }
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(FXMLDocumentController.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(FXMLDocumentController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void saveCSV(File f) {
        try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(f)))) {
            pw.println("NOME;COGNOME;MATRICOLA");

            for (Student s : studentList) {
                pw.append(s.getName());
                pw.append(';');
                pw.append(s.getSurname());
                pw.append(';');
                pw.append(s.getCode());
                pw.println();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void quitApp(ActionEvent event) {
    }

    @FXML
    private void addStudent(ActionEvent event) {
        studentList.add(new Student(nameField.getText(), surnameField.getText(), codeField.getText()));
        System.out.println(studentList);
        clearFields();
    }

    @FXML
    private void removeStudent(ActionEvent event) {
            Student s = studentTable.getSelectionModel().getSelectedItem();
            
            studentList.remove(s);
    }

    @FXML
    private void updateName(TableColumn.CellEditEvent<Student, String> event) {
        Student s = studentTable.getSelectionModel().getSelectedItem();
        s.setName(event.getNewValue());
    }

    @FXML
    private void updateSurname(TableColumn.CellEditEvent<Student, String> event) {
        Student s = studentTable.getSelectionModel().getSelectedItem();
        s.setSurname(event.getNewValue());
    }

    @FXML
    private void updateCode(TableColumn.CellEditEvent<Student, String> event) {
        Student s = studentTable.getSelectionModel().getSelectedItem();
        s.setCode(event.getNewValue());
    }
    
}
