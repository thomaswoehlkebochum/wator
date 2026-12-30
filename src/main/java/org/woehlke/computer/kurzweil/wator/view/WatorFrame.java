package org.woehlke.computer.kurzweil.wator.view;

import lombok.Getter;
import lombok.extern.log4j.Log4j2;
import org.woehlke.computer.kurzweil.wator.config.ComputerKurzweilProperties;
import org.woehlke.computer.kurzweil.wator.control.WatorController;
import org.woehlke.computer.kurzweil.wator.model.simevo.WatorModel;
import org.woehlke.computer.kurzweil.wator.view.canvas.WatorCanvas;

import javax.accessibility.Accessible;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.awt.image.ImageObserver;
import java.io.Serial;
import java.io.Serializable;

import static javax.swing.SwingConstants.CENTER;

/**
 * This Frame is the Container for running the Simulation.
 * It contains a World Data Model, a Controller Thread and a WorldCanvas View.
 *
 * @see WatorModel
 * @see WatorController
 * @see WatorCanvas
 *
 * @see ComputerKurzweilProperties
 *
 * @see javax.swing.JFrame
 * @see java.awt.image.ImageObserver
 * @see java.awt.event.WindowListener
 *
 * &copy; 2006 - 2027 Thomas Woehlke.
 * @author Thomas Woehlke
 *
 * @see <a href="https://en.wikipedia.org/wiki/Wa-Tor">Wikipedia Article</a>
 * @see <a href="https://github.com/thomaswoehlkebochum/wator">GitHub Repository</a>
 * @see <a href="https://java.woehlke.org/kurzweil/wator/">Maven Project Repository</a>
 * Date: 04.02.2006
 * Time: 18:47:46
 */
@Log4j2
@Getter
public class WatorFrame extends JFrame implements MenuContainer,
    WindowListener, ActionListener, ImageObserver, Accessible {

    @Serial
    private final static long serialVersionUID = 8006650992007354638L;

    private final static int EXIT_STATUS = 0;

    private final static int HEIGHT_OF_TITLE = 30;

    private final static int HEIGHT_OF_STATISTICS = 0;

    private transient final ComputerKurzweilProperties computerKurzweilProperties;

    /**
     * Subtitle Label for DesktopApp and Title Label for Applet.
     */
    private final JLabel subTitleLabel;

    /**
     * Copyright Label
     */
    private final JLabel copyrightLabel;

    /**
     * ControllerThread for Interachtions between Model and View (MVC-Pattern).
     */
    private transient final WatorController watorController;

    /**
     * The View for the World. Food and Cells are painted to the Canvas.
     */
    private final WatorCanvas canvas;

    /**
     * Data Model for the Simulation. The World contains the Bacteria Cells and the Food.
     */
    private transient final WatorModel watorModel;

    private volatile Rectangle rectangleBounds;
    private volatile Dimension dimensionSize;

    public WatorFrame(ComputerKurzweilProperties computerKurzweilProperties) {
        super(computerKurzweilProperties.getWator().getView().getTitle());
        this.computerKurzweilProperties = computerKurzweilProperties;
        this.watorModel = new WatorModel(
            computerKurzweilProperties
        );
        this.canvas = new WatorCanvas(this.watorModel);
        this.watorController = new WatorController(
            this.watorModel, this.canvas,this
        );
        String subTitle =  computerKurzweilProperties.getWator().getView().getSubtitle();
        String copyright =  computerKurzweilProperties.getWator().getView().getCopyright();
        this.subTitleLabel = new JLabel(subTitle, CENTER);
        this.copyrightLabel = new JLabel(copyright, CENTER);
        this.setLayout(new BorderLayout());
        this.add(this.subTitleLabel, BorderLayout.NORTH);
        this.add(this.canvas, BorderLayout.CENTER);
        addWindowListener(this);
        showMeInit();
    }

    public void showMeInit() {
        pack();
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        double width =  this.watorModel.getWorldDimensions().getX();
        double height = this.watorModel.getWorldDimensions().getY() + 60;
        double startX = (screenSize.getWidth() - width) / 2d;
        double startY = (screenSize.getHeight() - height) / 2d;
        int myheight = Double.valueOf(height).intValue();
        int mywidth = Double.valueOf(width).intValue();
        int mystartX = Double.valueOf(startX).intValue();
        int mystartY = Double.valueOf(startY).intValue();
        this.rectangleBounds = new Rectangle(mystartX, mystartY, mywidth, myheight);
        this.dimensionSize = new Dimension(mywidth, myheight);
        this.setBounds(this.rectangleBounds);
        this.setSize(this.dimensionSize);
        this.setPreferredSize(this.dimensionSize);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setVisible(true);
        toFront();
    }

    /**
     * Things to do, to show the Application Window again.
     */

    public void showMe(){
        setMyBounds();
        setVisible(true);
        toFront();
    }

    public void start() {
        watorController.start();
    }

    public void windowOpened(WindowEvent e) {
        showMe();
    }

    private void setMyBounds(){
        int height = this.watorModel.getWorldDimensions().getY();
        int width = this.watorModel.getWorldDimensions().getX();
        int TITLE_HEIGHT = HEIGHT_OF_TITLE + HEIGHT_OF_STATISTICS;
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        double startX = (screenSize.getWidth() - height) / 2d;
        double startY = (screenSize.getHeight() - width) / 2d;
        int myheight = Double.valueOf(height).intValue() + TITLE_HEIGHT;
        int mywidth = Double.valueOf(width).intValue();
        int mystartX = Double.valueOf(startX).intValue();
        int mystartY = Double.valueOf(startY).intValue();
        setBounds(mystartX, mystartY, mywidth, myheight);
    }

    public void windowClosing(WindowEvent e) {
        System.exit(EXIT_STATUS);
    }

    public void windowClosed(WindowEvent e) {
        System.exit(EXIT_STATUS);
    }

    public void windowIconified(WindowEvent e) {

    }

    public void windowDeiconified(WindowEvent e) {
        showMe();
    }

    public void windowActivated(WindowEvent e) {
        toFront();
    }

    public void windowDeactivated(WindowEvent e) {
    }

    public void update(){}

    public void actionPerformed(ActionEvent actionEvent) {

    }
}
