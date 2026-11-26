import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.awt.event.*;

public class GUIPincel extends JFrame{
    
    //Atributos de la aplicación
    private MatrizColor matriz;
    private ColorRGB nuevoColor;
    
    //Objetos Gráficos
    //BOTONES
    private JButton boton;   
    private JButton [][] botonMatriz;
    private JCheckBox  consultar;
    
    //ETIQUETAS
    private JLabel etiquetaRojo;
    private JLabel etiquetaVerde;
    private JLabel etiquetaAzul; 
    
    //CAMPOS DE TEXTO
    private JTextField rojo;
    private JTextField verde;
    private JTextField azul;
    
    //PANELES
    private JPanel panelMenu;
    private JPanel panelMatriz;   

    //
    private JPanel panelContainerControlColor;
    private JPanel panelContainerBoton;
    private JPanel panelColores;
    private JPanel panelControlColor;
    
    public GUIPincel(MatrizColor c){
        super("Pincel de IPOO");
        setSize(700, 600);
        getContentPane().setLayout(new BorderLayout()); 
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    

        matriz=c;
        nuevoColor= new ColorRGB(0,0,0);
        
        inicializarPanelMenu();
        inicializarPanelMatriz();

        getContentPane().add(panelMatriz, BorderLayout.NORTH);
        getContentPane().add(panelMenu, BorderLayout.SOUTH);
    }

    private void establecerColorMatriz(int f, int c, ColorRGB color){
        botonMatriz[f][c].setBackground(new Color(color.obtenerRojo(), color.obtenerVerde(), color.obtenerAzul()));
        
        ColorRGB colorActual = matriz.obtenerColor(f, c);
        colorActual.establecerRojo(color.obtenerRojo());
        colorActual.establecerVerde(color.obtenerVerde());
        colorActual.establecerAzul(color.obtenerAzul());
    }

    private void inicializarPanelMatriz(){
        panelMatriz = new JPanel();
        panelMatriz.setLayout(new GridLayout(matriz.cantFilas(), matriz.cantColumnas()));
        panelMatriz.setBorder(new EmptyBorder(80, 15, 15, 15));
        
        OyenteMatriz oyente = new OyenteMatriz();
        
        botonMatriz = new JButton[matriz.cantFilas()][matriz.cantColumnas()];
        for(int f=0; f<matriz.cantFilas(); f++){
            for(int c=0; c<matriz.cantColumnas(); c++){
                botonMatriz[f][c] = new JButton();
                botonMatriz[f][c].setPreferredSize(new Dimension(50, 30));
                
                botonMatriz[f][c].setActionCommand(f+"-"+c);
                botonMatriz[f][c].addActionListener(oyente);
                
                establecerColorMatriz(f, c, new ColorRGB(255, 255, 255));

                panelMatriz.add(botonMatriz[f][c]);
            }
        }
    }
    

    private void crearPanelColores(){
        etiquetaRojo = new JLabel("Rojo");
        etiquetaRojo.setBorder(BorderFactory.createEmptyBorder(0,10,0,10));
        rojo = new JTextField(3);
        rojo.setText("0");

        etiquetaVerde = new JLabel("Verde");    
        etiquetaVerde.setBorder(BorderFactory.createEmptyBorder(0,10,0,10));
        verde = new JTextField(3);
        verde.setText("0");

        etiquetaAzul = new JLabel("Azul");
        etiquetaAzul.setBorder(BorderFactory.createEmptyBorder(0,10,0,10));
        azul = new JTextField(3);
        azul.setText("0");

        panelColores = new JPanel();
        panelColores.setLayout(new GridLayout(3, 2, 5, 5));
        panelColores.add(etiquetaRojo);
        panelColores.add(rojo);
        panelColores.add(etiquetaVerde);
        panelColores.add(verde);
        panelColores.add(etiquetaAzul);
        panelColores.add(azul);

    }

    private void crearPanelContainerBoton(){
        boton = new JButton("Confirmar color");
        boton.addActionListener(new OyenteBotonPincel());
        consultar = new JCheckBox("Ver RGB");
        consultar.addActionListener(new OyenteBotonCheckBox());
        

        panelContainerBoton = new JPanel();
        panelContainerBoton.setLayout(new FlowLayout());
        panelContainerBoton.add(boton);
        panelContainerBoton.add(consultar);
    }

    private void crearPanelContainerControlColor(){
        panelControlColor = new JPanel();
        panelControlColor.setLayout(new FlowLayout());
        panelControlColor.setBackground(Color.BLACK);
        panelControlColor.setPreferredSize(new Dimension(50, 50));

        panelContainerControlColor = new JPanel();
        panelContainerControlColor.setLayout(new FlowLayout());
        panelContainerControlColor.add(panelControlColor, BorderLayout.CENTER);
    }

    private void inicializarPanelMenu(){
        crearPanelColores();
        crearPanelContainerBoton();
        crearPanelContainerControlColor();

        panelMenu = new JPanel();
        panelMenu.setLayout(new BorderLayout());
        panelMenu.add(panelColores, BorderLayout.WEST);
        panelMenu.add(panelContainerBoton, BorderLayout.SOUTH);
        panelMenu.add(panelContainerControlColor, BorderLayout.CENTER);
    }
    
    
    private class OyenteMatriz implements ActionListener{
        public void actionPerformed(ActionEvent e){
            String comando = e.getActionCommand();
            String[] partes = comando.split("-");
            int f = Integer.parseInt(partes[0]);
            int c = Integer.parseInt(partes[1]);
        
            establecerColorMatriz(f, c, nuevoColor);
        }
    }
    
    private class OyenteBotonPincel implements ActionListener{
        public void actionPerformed(ActionEvent e){
            //guardar
            int r = nuevoColor.obtenerRojo();
            int g = nuevoColor.obtenerVerde();
            int b = nuevoColor.obtenerAzul();

            //tratamos de etab lce
            if(!nuevoColor.establecerRojo(Integer.parseInt(rojo.getText())) || !nuevoColor.establecerVerde(Integer.parseInt(verde.getText())) || !nuevoColor.establecerAzul(Integer.parseInt(azul.getText()))){
                JOptionPane.showMessageDialog(null, "Ingrese valores validos", "Error", JOptionPane.ERROR_MESSAGE);
                nuevoColor.establecerRojo(r);
                nuevoColor.establecerVerde(g);
                nuevoColor.establecerAzul(b);

                rojo.setText(r + "");
                verde.setText(g + "");
                azul.setText(b + "" );
                
            }

            panelControlColor.setBackground(new Color(nuevoColor.obtenerRojo(), nuevoColor.obtenerVerde(), nuevoColor.obtenerAzul()));
        }
    }
    
    private class OyenteBotonCheckBox implements ActionListener{
        public void actionPerformed(ActionEvent e){
            if(consultar.isSelected()){
                 for(int f=0; f<matriz.cantFilas(); f++){
                    for(int c=0; c<matriz.cantColumnas(); c++){
                        botonMatriz[f][c].setEnabled(false);
                        botonMatriz[f][c].setText(matriz.obtenerColor(f, c).toString());
                        
                    }
                }
            }
            else{
                for(int f=0; f<matriz.cantFilas(); f++){
                    for(int c=0; c<matriz.cantColumnas(); c++){
                        botonMatriz[f][c].setEnabled(true);
                        botonMatriz[f][c].setText("");
                    }
                }
            }

        }
    } 
}
