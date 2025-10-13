

* Lab 2

Welcome to lab 2!

At this point, you should have a good understanding of how data is sent to and from the robot. In this lab, we'll build on the previous skills to start controlling a motor.

Key learnings:

- how to energize a motor.
- how to send commands to control which direction a motor spins
- how to use a xbox controller to control the direction a motor spins

# Step 1
 1) Deploy the MotorDemo to the robot and start the Client from the driver station.
 2) Open shuffleboard.
 3) type "left" or "right" into the Client and hit enter.
 4) type "left" or "right" into the "turnDirection" field in shuffleboard.

Discussion
 - Can you explain why shuffleboard and the Client were able to control the wheel direction?
 - How did you stop the motor?
 
# Step 2
1) Add the following code to hook up the x-box controller to change the wheel direction.

```
// add to class
private final XboxController xBoxController;

// add to Robot constructor
xBoxController = new XboxController(0);

// add to teleopPeriodic
turnMotor.set(xBoxController.getLeftX());
```

Discussion
- how easy is to control the motor direction?
- how do you know what direction the a motor is pointing?