import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RadioButtonPetApp extends JFrame implements ActionListener {

    private JRadioButton birdButton, catButton, dogButton, rabbitButton, pigButton;
    private JLabel imageLabel;

    public RadioButtonPetApp() {

        setTitle("Radio Button Pet Application");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel radioPanel = new JPanel();
        radioPanel.setLayout(new GridLayout(5, 1));

        birdButton = new JRadioButton("Bird");
        catButton = new JRadioButton("Cat");
        dogButton = new JRadioButton("Dog");
        rabbitButton = new JRadioButton("Rabbit");
        pigButton = new JRadioButton("Pig");

        ButtonGroup group = new ButtonGroup();
        group.add(birdButton);
        group.add(catButton);
        group.add(dogButton);
        group.add(rabbitButton);
        group.add(pigButton);

        radioPanel.add(birdButton);
        radioPanel.add(catButton);
        radioPanel.add(dogButton);
        radioPanel.add(rabbitButton);
        radioPanel.add(pigButton);

        birdButton.addActionListener(this);
        catButton.addActionListener(this);
        dogButton.addActionListener(this);
        rabbitButton.addActionListener(this);
        pigButton.addActionListener(this);

        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

        add(radioPanel, BorderLayout.WEST);
        add(imageLabel, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String imagePath = "";

        if (birdButton.isSelected()) {
            imagePath = "C:\\Users\\USER\\Desktop\\RadioButtonPetApp\\bird.jpg";
        } else if (catButton.isSelected()) {
            imagePath = "C:\\Users\\USER\\Desktop\\RadioButtonPetApp\\cat.jpg";
        } else if (dogButton.isSelected()) {
            imagePath = "C:\\Users\\USER\\Desktop\\RadioButtonPetApp\\dog.jpg";
        } else if (rabbitButton.isSelected()) {
            imagePath = "C:\\Users\\USER\\Desktop\\RadioButtonPetApp\\rabbit.jpg";
        } else if (pigButton.isSelected()) {
            imagePath = "C:\\Users\\USER\\Desktop\\RadioButtonPetApp\\pig.jpg";
        }

        ImageIcon icon = new ImageIcon(imagePath);
        Image scaled = icon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(scaled));
        imageLabel.revalidate();
        imageLabel.repaint();
    }

    public static void main(String[] args) {
        new RadioButtonPetApp();
    }
}