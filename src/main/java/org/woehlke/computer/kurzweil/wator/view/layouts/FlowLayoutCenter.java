package org.woehlke.computer.kurzweil.wator.view.layouts;

import java.awt.*;
import java.io.Serializable;

/**
 * &copy; 2006 - 2027 Thomas Woehlke.
 * @author Thomas Woehlke
 *
 * @see <a href="https://en.wikipedia.org/wiki/Wa-Tor">Wikipedia Article</a>
 * @see <a href="https://github.com/thomaswoehlkebochum/wator">GitHub Repository</a>
 * @see <a href="https://java.woehlke.org/kurzweil/wator/">Maven Project Repository</a>
 */
public class FlowLayoutCenter extends FlowLayout implements Serializable {

    static final long serialVersionUID = 242L;

    public FlowLayoutCenter() {
        setAlignment(FlowLayout.CENTER);
    }
}
