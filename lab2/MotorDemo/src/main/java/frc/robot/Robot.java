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

public class Robot extends TimedRobot {

  NetworkTableInstance defaultNetworkTable;
  final StringSubscriber turnDirection;

  private final SparkMax turnMotor;
  private final SparkMaxConfig turnMotorConfig;

  public Robot() {

    defaultNetworkTable = NetworkTableInstance.getDefault();
    NetworkTable datatable = defaultNetworkTable.getTable("SmartDashboard");

    turnDirection = datatable.getStringTopic("turnDirection").subscribe("", PubSubOption.keepDuplicates(true), PubSubOption.sendAll(true));

    turnMotor = new SparkMax(24, MotorType.kBrushless);    
    turnMotorConfig = new SparkMaxConfig();
    turnMotorConfig.smartCurrentLimit(40);

    turnMotor.configure(turnMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    // Set up a listener for changes to the value
    // defaultNetworkTable.addListener(stringSubscriber, 
    //   EnumSet.of(NetworkTableEvent.Kind.kValueAll),
    //   event -> {
    //         put code here to handle the change
    //   });
  }
  @Override
  public void robotPeriodic() {

  }

  String lastTurnDirection = "";
  @Override
  public void teleopPeriodic(){
    var direction = turnDirection.get();
    if( direction == lastTurnDirection ) return;
    lastTurnDirection = direction;

    if( direction.equals("left") ) {
      turnMotor.set(-0.5);
    } else if( direction.equals("right") ) {
      turnMotor.set(0.5);
    } else {
      turnMotor.set(0);
    }
  }
}
