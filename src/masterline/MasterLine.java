package masterline;

import javax.swing.UnsupportedLookAndFeelException;

/**
 *
 * MasterLine — Sistema de Gestão de Painéis Elétricos de Linha
 *
 * Curso Técnico em Desenvolvimento de Sistemas — Senac EAD Projeto Integrador
 * UC15
 *
 * @author MasterLine
 * @version 1.0
 *
 */
public class MasterLine {

    public static void main(String[] args) {
        try {
            javax.swing.UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatDarkLaf());
        } catch (UnsupportedLookAndFeelException e) {
            e.printStackTrace();
        }

        java.awt.EventQueue.invokeLater(() -> {
            new masterline_ui.TelaPrincipal().setVisible(true);
        });
    }
}
