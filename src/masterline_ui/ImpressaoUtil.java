
package masterline_ui;

import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import javax.swing.JOptionPane;

/**
 * MasterLine — Utilitário de impressão de componentes Swing.
 * Permite imprimir qualquer painel visível na tela.
 *
 * @author MasterLine
 * @version 1.0
 */
public class ImpressaoUtil {

    /**
     * Imprime o componente Swing informado, abrindo a caixa de diálogo
     * de impressão do sistema operacional.
     * @param componente componente a ser impresso
     * @param tituloJob nome do trabalho de impressão
     */
    public static void imprimirComponente(Component componente, String tituloJob) {
        PrinterJob job = PrinterJob.getPrinterJob();
        job.setJobName(tituloJob);

        job.setPrintable((graphics, pageFormat, pageIndex) -> {
            if (pageIndex > 0) {
                return Printable.NO_SUCH_PAGE;
            }
            Graphics2D g2d = (Graphics2D) graphics;
            g2d.translate(pageFormat.getImageableX(), pageFormat.getImageableY());

            double escalaX = pageFormat.getImageableWidth() / componente.getWidth();
            double escalaY = pageFormat.getImageableHeight() / componente.getHeight();
            double escala = Math.min(escalaX, escalaY);
            if (escala < 1.0) {
                g2d.scale(escala, escala);
            }

            componente.printAll(graphics);
            return Printable.PAGE_EXISTS;
        });

        boolean prosseguir = job.printDialog();
        if (prosseguir) {
            try {
                job.print();
                JOptionPane.showMessageDialog(componente, "Documento enviado para impressão.", "Imprimir", JOptionPane.INFORMATION_MESSAGE);
            } catch (PrinterException e) {
                JOptionPane.showMessageDialog(componente, "Erro ao imprimir: " + e.getMessage(), "Erro de Impressão", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}