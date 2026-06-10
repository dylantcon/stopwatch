/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package stopwatch;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author dylan
 */
public class Stopwatch 
{
  private static final int INIT_WINDOW_X = 640;
  private static final int INIT_WINDOW_Y = 480;
  
  public static void main(String[] args)
  {
    // build the GUI on the Event Dispatch Thread
    SwingUtilities.invokeLater( () ->
    {
      JFrame window = new JFrame( "Stopwatch" );
      window.setSize( INIT_WINDOW_X, INIT_WINDOW_Y );
      window.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
      window.add( new StopwatchPanel() );
      window.setVisible( true );
    });
  }
  
}

class StopwatchPanel extends JPanel implements ActionListener
{
  private final Timer timer;
  private final int delay = 25;
  
  private final JLabel display;
  private final JButton pauseButton;
  private final JButton resetButton;
  
  private int msec;
  private int sec;
  private int min;
  
  private final String displayText;
  
  public StopwatchPanel()
  {
    timer = new Timer( delay, this );
    this.msec = 0;
    this.sec = 0;
    this.min = 0;
    
    displayText = this.updateDisplayString();
    display = new JLabel( displayText );
    pauseButton = new JButton( "START" );
    resetButton = new JButton( "RESET" );
    
    Font mono = new Font( "Monospaced", Font.BOLD, 14 );
    display.setFont( mono );
    pauseButton.setFont( mono );
    resetButton.setFont( mono );
    
    initButtonListeners();
    initTimerListener();
    
    this.add( display );
    this.add( pauseButton );
    this.add( resetButton );
  }
  
  private void initButtonListeners()
  {
    pauseButton.addActionListener( new ButtonListener( this ) );
    resetButton.addActionListener( new ButtonListener( this ) );
  }
  
  private void initTimerListener()
  {
    timer.addActionListener( this );
  }
  
  private void flipPauseState()
  {
    if ( !timer.isRunning() )
    {
      timer.start();
      pauseButton.setText( "STOP" );
    }
    else if ( timer.isRunning() )
    {
      timer.stop();
      pauseButton.setText( "START" );
    }
  }
  
  private void resetStopwatch()
  {
    this.msec = 0;
    this.sec = 0;
    this.min = 0;
    if ( timer.isRunning() )
    {
      timer.restart();
    }
    this.updateDisplay();
  }
  
  private String updateDisplayString()
  {    
    return String.format( "%02d:%02d:%03d", min, sec, msec );
  }
  
  private void updateDisplay()
  {
    display.setText( updateDisplayString() );
    this.repaint();
  }
  
  @Override
  public void actionPerformed( ActionEvent evt )
  {
    msec += delay;
    if ( msec >= 1000 )
    {
      msec = 0;
      sec++;
    }
    if ( sec >= 60 )
    {
      sec = 0;
      min++;
    }
    this.updateDisplay();
  }
 
  static class ButtonListener implements ActionListener
  {
    private final StopwatchPanel sP;
    private final JButton pB;
    private final JButton rB;
    
    public ButtonListener( StopwatchPanel sP )
    {
      this.sP = sP;
      pB = sP.pauseButton;
      rB = sP.resetButton;
    }
    
    @Override
    public void actionPerformed( ActionEvent evt )
    {
      Object source = evt.getSource();
      
      if ( source == pB )
        sP.flipPauseState();
      else if ( source == rB )
        sP.resetStopwatch();
    }
  }
}