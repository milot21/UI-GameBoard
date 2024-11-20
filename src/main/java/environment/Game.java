package environment;


import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;


public class Game extends JFrame implements KeyListener {
  int up = 1, left = 2, down = 3, right = 4, direction = 0;
  public Game() {
    super("Game");
    addKeyListener(this);
    while(true) {
      try{
        if (direction == up) {

        }
      }
      catch(Exception e) {
        break;
      }
    }
  }

  @Override
  public void keyPressed(KeyEvent e) {}
  @Override
  public void keyReleased(KeyEvent e) {}

  public void keyTyped(KeyEvent event) {
    if (event.getKeyChar() == 'w') {
      direction = up;
    }
    if (event.getKeyChar() == 'd') {
      direction = left;
    }
    if (event.getKeyChar() == 's') {
      direction = down;
    }
    if (event.getKeyChar() == 'a') {
      direction = right;
    }
  }
}

