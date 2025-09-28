package Vue;

import Configuration.DBConnection;
import DTO.EmployeDTO;
import Model.Employe;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.sql.*;
import java.time.chrono.JapaneseDate;
import java.util.List;

import static jdk.internal.agent.Agent.getText;

public class EmployeUi extends JFrame {

    private JLabel lId, lNom, lGender, lAge, lBloodGrp, lContactNo, lQualification, lDoj, lAdresse;
    private JTextField tId, tNom,  tAge, tBloodGrp, tContactNo, tDoj;
    private JRadioButton rMale, rFemale;
    private JComboBox<String> cmQualification, cmBloodGrp;
    private JTextArea taAdresse;
    private JLabel lPhoto;
//    private JDateChooser dtDoj;
    private JButton bReload, bajouter, bUpdate, bDelete, bClear, bUpload, bRecherche;
    JTable table;
    DefaultTableModel model;

    String path;
    byte[] userimage;

    private EmployeDTO dto = new EmployeDTO();

    private static final Font font = new Font("Tahoma", Font.BOLD, 14);

    private static final Dimension dimLabel = new Dimension(25, 20);
    private static final Dimension dimTextfield = new Dimension(40, 20);

    public EmployeUi() throws SQLException {
        this.setSize(950, 500);
        this.setTitle("GESTION EMPLOYES");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());

        initComportement();
        this.setVisible(true);
    }

    private void initComportement() throws SQLException {

        JPanel container = new JPanel();
        container.setLayout(new BorderLayout());
        container.setPreferredSize(new Dimension(850, 250));
        container.setBackground(Color.green);


        JPanel panel = new JPanel(new GridLayout(8, 2));
        panel.setPreferredSize(new Dimension(450, 10));

        lId = new JLabel("Employe ID");
        lId.setFont(font);
        lId.setPreferredSize(new Dimension(dimLabel));
        panel.add(lId);
        tId = new JTextField();
        tId.setFont(new Font("Tahoma", Font.BOLD, 12));
        panel.add(tId);

        lNom = new JLabel("Nom");
        lNom.setFont(font);
        lNom.setPreferredSize(new Dimension(dimLabel));
        panel.add(lNom);
        tNom = new JTextField();
        tNom.setFont(new Font("Tahoma", Font.BOLD, 12));
        tNom.setPreferredSize(new Dimension(dimTextfield));
        panel.add(tNom);

       lGender = new JLabel("Genre");
       lGender.setFont(font);
       panel.add(lGender);
        JPanel genderPan = new JPanel(new FlowLayout(FlowLayout.LEFT));
        rMale = new JRadioButton("Male");
        rMale.setFont(font);
        rFemale = new JRadioButton("Female");
        rFemale.setFont(font);

        ButtonGroup bg = new ButtonGroup();
        bg.add(rMale);
        bg.add(rFemale);
        genderPan.add(rMale);
        genderPan.add(rFemale);
        panel.add(genderPan);
        this.add(panel);

        lAge = new JLabel("Age");
        lAge.setFont(font);
        lAge.setPreferredSize(new Dimension(dimLabel));
        panel.add(lAge);
        tAge = new JTextField();
        tAge.setFont(new Font("Tahoma", Font.BOLD, 12));
        tAge.setPreferredSize(new Dimension(dimTextfield));
        panel.add(tAge);

        lBloodGrp = new JLabel("Blood Group");
        lBloodGrp.setFont(font);
        lBloodGrp.setPreferredSize(new Dimension(dimLabel));
        panel.add(lBloodGrp);
        cmBloodGrp = new JComboBox<>(new String[]{"A+", "A-", "B+", "B-", "O+", "O-"});
        cmBloodGrp.setFont(font);
        panel.add(cmBloodGrp);
//        tBloodGrp = new JTextField();
//        tBloodGrp.setFont(new Font("Tahoma", Font.BOLD, 12));
//        tBloodGrp.setPreferredSize(new Dimension(dimTextfield));
//        panel.add(tBloodGrp);

        lContactNo = new JLabel("Contact No");
        lContactNo.setFont(font);
        lContactNo.setPreferredSize(new Dimension(dimLabel));
        panel.add(lContactNo);
        tContactNo = new JTextField();
        tContactNo.setFont(new Font("Tahoma", Font.BOLD, 12));
        tContactNo.setPreferredSize(new Dimension(dimTextfield));
        panel.add(tContactNo);

        lQualification = new JLabel("Qualification");
        lQualification.setFont(font);
        lQualification.setPreferredSize(new Dimension(dimLabel));
        panel.add(lQualification);
        cmQualification = new JComboBox<>(new  String[]{"B.Com", "Engineering", "PhD", "Civil Engineer", "Dotrate"});
        cmQualification.setFont(font);
        cmQualification.setPreferredSize(new Dimension(dimTextfield));
        panel.add(cmQualification);

        lDoj = new JLabel("DOJ");
        lDoj.setFont(font);
        lDoj.setPreferredSize(new Dimension(dimLabel));
        panel.add(lDoj);
        tDoj = new JTextField();
        tDoj.setFont(new Font("Tahoma", Font.BOLD, 12));
        panel.add(tDoj);

        JPanel pann = new JPanel(new GridLayout(1, 2));
        pann.setPreferredSize(new Dimension(150, 100));

        lAdresse = new JLabel("Adresse");
        lAdresse.setFont(font);
        pann.add(lAdresse);
        taAdresse = new JTextArea(5, 20);
        taAdresse.setFont(new Font("Tahoma", Font.BOLD, 12));
        taAdresse.setBorder(BorderFactory.createLineBorder(Color.black, 1));
        pann.add(taAdresse);

        JPanel pane = new JPanel();
        pane.setLayout(new GridLayout(0, 2));
        JPanel photoPan = new JPanel(new BorderLayout());
        lPhoto = new JLabel();
        lPhoto.setPreferredSize(new Dimension(10, 10));
        lPhoto.setBorder(BorderFactory.createLineBorder(Color.black, 2));
        photoPan.add(lPhoto);

        bUpload = new JButton("Upload Image");
        bUpload.setFont(font);
        bUpload.setFont(new Font("TimesRoman", Font.BOLD, 15));
        bUpload.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.showOpenDialog(null);
                File file = fileChooser.getSelectedFile();
                path = file.getAbsolutePath();
                try {
                    BufferedImage img = ImageIO.read(file);
                    Image scale = img.getScaledInstance(130, 130, Image.SCALE_SMOOTH);
                    ImageIcon imageIcon = new ImageIcon(scale);
                    lPhoto.setIcon(imageIcon);

                    ByteArrayOutputStream byteArry = new ByteArrayOutputStream();
                    ImageIO.write(img, "jpg", byteArry);
                    userimage = byteArry.toByteArray();
                    JOptionPane.showMessageDialog(null, "Employé ajouté !! "+userimage.length);
                    //JOptionPane.showMessageDialog(null, userimage.toString());
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        photoPan.add(bUpload, BorderLayout.SOUTH);
        pane.add(photoPan);

        table = new JTable();
        table.setBackground(Color.white);
        table.setForeground(Color.DARK_GRAY);
        DefaultTableModel model = new DefaultTableModel(new String[] {"Employe ID", "Nom", "Genre", "Age", "Blood Group", "ContractNo", "Qualification", "DOJ", "Adresse"}, 0);
        table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD,12));//Fond de l'entete de la table
        table.setFont(new Font("Tahoma", Font.BOLD,12));//Fond de lignes de la table
        table.getTableHeader().setBackground(Color.white);
        table.getTableHeader().setForeground(Color.black);
        table.setModel(model);

        JScrollPane scropane = new JScrollPane(table);
        reload();

        JPanel pan = new JPanel();
        pan.setLayout(new GridLayout(0, 6));
        JPanel buttonPan = new JPanel();
        bReload = new JButton("Reload");
        bReload.setBackground(Color.darkGray);
        bReload.setForeground(Color.white);
        bReload.setFont(font);
        bReload.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                reload();
            }
        });
        bajouter = new JButton("Save");
        bajouter.setBackground(Color.green);
        bajouter.setFont(font);
        bajouter.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Employe employe = new Employe(tNom.getText(), rMale.isSelected() ? "Male" : "Female", Integer.parseInt(tAge.getText()), (String) cmBloodGrp.getSelectedItem(), tContactNo.getText(), cmQualification.getSelectedItem().toString(), Date.valueOf(tDoj.getText()), taAdresse.getText());
                employe.setPhoto(userimage);

                EmployeDTO employeDTO = new EmployeDTO();
                employeDTO.save(employe);
                reload();
            }
        });

        bUpdate = new JButton("Update");
        bUpdate.setBackground(Color.decode("#12aabc"));
        bUpdate.setFont(font);
        bUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Employe employe = new Employe(Integer.parseInt(tId.getText()), tNom.getText(), rMale.isSelected() ? "Male" : "Female", Integer.parseInt(tAge.getText()), (String) cmBloodGrp.getSelectedItem(), tContactNo.getText(), cmQualification.getSelectedItem().toString(), Date.valueOf(tDoj.getText()), taAdresse.getText());
                employe.setPhoto(userimage);
                EmployeDTO employeDTO = new EmployeDTO();
                employeDTO.update(employe);
                reload();
            }
        });
        bDelete = new JButton("Delete");
        bDelete.setBackground(Color.RED);
        bDelete.setForeground(Color.white);
        bDelete.setFont(font);
        bDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Employe employe = new Employe(Integer.parseInt(tId.getText()));
                EmployeDTO employeDTO = new EmployeDTO();
                employeDTO.delete(employe);
                reload();
            }
        });
        bClear = new JButton("Clear");
        bClear.setBackground(Color.cyan);
        bClear.setFont(font);
        bClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tId.setText("");
                tNom.setText("");
                rMale.setSelected(false);
                rFemale.setSelected(false);
                tAge.setText("");
                cmBloodGrp.setSelectedItem("");
                tContactNo.setText("");
                cmQualification.setSelectedItem(-1);
                tDoj.setText("");
                taAdresse.setText("");
                lPhoto.setIcon(null);
                JOptionPane.showMessageDialog(null, "Champs de textes vidés avec succés !!");
            }
        });
        bRecherche = new JButton("Recherche");
        bRecherche.setBackground(Color.green);
        bRecherche.setFont(font);
        bRecherche.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Connection con = null;
                try {
                    con = DBConnection.getConnect();
                    String sql = "select * from employe where id = ?";
                    String id = tId.getText();
                    PreparedStatement pst = con.prepareStatement(sql);
                    pst.setInt(1, Integer.parseInt(id));
                    ResultSet rst = pst.executeQuery();
                    rst.next();
                    tId.setText("");
                    tNom.setText(rst.getString(2));
                    String genre = rst.getString(3);
                    if ("Male".equals(genre)){
                        rMale.setSelected(true);
                    }else {
                        rFemale.setSelected(true);
                    }
                    tAge.setText(String.valueOf(rst.getInt(4)));
                    String bloodgroup = rst.getString("bloodgroup");
                    cmBloodGrp.setSelectedItem(bloodgroup);
                    tContactNo.setText(rst.getString(6));
                    String qualification = rst.getString("qualification");
                    cmQualification.setSelectedItem(qualification);
                    tDoj.setText(String.valueOf(rst.getDate(8)));
                    taAdresse.setText(rst.getString(9));
//                    Blob blob = (rst.getBlob("photo"));
//                    byte[] bite = blob.getBytes(1, (int)blob.length());
                    byte[] imgbyte = rst.getBytes("Photo");
                    if (imgbyte != null && imgbyte.length > 0){
                        ImageIcon icon = new ImageIcon(imgbyte);

                        Image scale = icon.getImage().getScaledInstance(130, 130, Image.SCALE_REPLICATE);
                        lPhoto.setIcon(new ImageIcon(scale));
                    }else {
                        lPhoto.setText("aucune image");
                    }
                    JOptionPane.showMessageDialog(null, "Employé trouvé");
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        buttonPan.add(bReload);
        buttonPan.add(bajouter);
        buttonPan.add(bUpdate);
        buttonPan.add(bDelete);
        buttonPan.add(bClear);
        buttonPan.add(bRecherche);

        container.add(panel, BorderLayout.WEST);
        container.add(pann, BorderLayout.CENTER);
        container.add(pane, BorderLayout.EAST);
        container.add(buttonPan, BorderLayout.SOUTH);
        this.add(container, BorderLayout.NORTH);
        this.add(scropane);
    }

    public void reload() {
        List<Employe> list = dto.getEmploye();
        model = new DefaultTableModel(new  String[] {"Employe ID", "Nom", "Genre", "Age", "Blood Group", "ContractNo", "Qualification", "DOJ", "Adresse", "Photo"}, 0);
        for (Employe employe: list){
            model.addRow(new Object[]{
                    employe.getId(),
                    employe.getNom(),
                    employe.getGender(),
                    employe.getAge(),
                    employe.getGroupBlood(),
                    employe.getContact(),
                    employe.getQualification(),
                    employe.getDoj(),
                    employe.getAdresse(),
                    employe.getPhoto()
            });
        }

        table.setModel(model);
    }
}
