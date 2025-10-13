package frc.robot;

import java.util.EnumSet;

import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableEvent;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.networktables.PubSubOption;
import edu.wpi.first.networktables.StringSubscriber;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.shuffleboard.BuiltInWidgets;
import edu.wpi.first.wpilibj.shuffleboard.Shuffleboard;

public class Robot extends TimedRobot {

  NetworkTableInstance defaultNetworkTableInstance;
  final StringSubscriber turnDirection;

  private final SparkMax turnMotor;
  private final SparkMaxConfig turnMotorConfig;

  public Robot() {

    defaultNetworkTableInstance = NetworkTableInstance.getDefault();

    Shuffleboard.getTab("My Tab")
      .add("turnDirection", "")
      .withWidget(BuiltInWidgets.kTextView);

    NetworkTable shuffleboardNetworkTable = defaultNetworkTableInstance.getTable("Shuffleboard");
    turnDirection = shuffleboardNetworkTable.getStringTopic("My Tab/turnDirection").subscribe("", PubSubOption.keepDuplicates(true), PubSubOption.sendAll(true));

    turnMotorConfig = new SparkMaxConfig();
    turnMotorConfig.smartCurrentLimit(40);
    turnMotor = new SparkMax(24, MotorType.kBrushless);    
    turnMotor.configure(turnMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    // Set up a listener for changes to the value
    // defaultNetworkTable.addListener(stringSubscriber, 
    //   EnumSet.of(NetworkTableEvent.Kind.kValueAll),
    //   event -> {
    //         
    //   });
  }
  @Override
  public void robotPeriodic() {

  }

  @Override
  public void teleopPeriodic(){
    var direction = turnDirection.get();
    System.out.println(direction);

    if( direction.equals("left") ) {
      turnMotor.set(-0.5);
    } else if( direction.equals("right") ) {
      turnMotor.set(0.5);
    } else {
      turnMotor.set(0);
    }
    
  }
}
