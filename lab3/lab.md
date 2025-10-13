* Lab 3

Welcome to lab 3!

So far we've learned how communicate with the robot and engergize a motor. The motor moves, but its difficult to control and we have no idea which direction a motor is pointing unless we can physically see the motor.

Key learnings:

- how to determine the position of a motor.
- how to control the position of motor accurately
- PID Controller

* Step 1
The robot code, as writen uses an absolute encoder to to determine the absolute position of a wheel. Its a terrible implementation, but it will demonstate a few points. Deploy the robot code and try to use it to turn the wheel 'right' and 'left'.

Discuss
What is the value range of the absolute encoder? How can we make them easier to work with in our program?

* Step 2
The robot code, as written, uses the value of the encoder to move the wheel into the 45 and 135 degree position. If the encoder detects the position is past where its supposed to be, if moves the motor backwards. If the encoder detects the psition if before where its try to turn the wheel to, it turns the motor forward.

Discuss
Can you think of a way to get the motor to stop in the exact position we want it to?

* Step 3
Implement the strategy from the discussion in step 2.


* Step 4
Build your own swerve drive controller! Using what you know about energizing motors, reading an encoder, try adding the code needed to both steer and drive a swerve drive module. To do this, you'll need to figure out the address of the motor driver hooked up to the second motor the swerve drive module you're using, and add the necessary code to drive the motor. Use an XBox controller to drive the wheel forward and backwards, and turn the wheel left and right.

Discussion
What the limitations of this type of drive system?