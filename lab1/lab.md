
Lab 1

Welcome to lab 1!

In this lab you'll be introduced to a number of fundamental concepts and tools you'll need to get you started programming an FRC robot.

Key learnings:

- How to use VSCode.
- How to build and deploy robot software.
- How to use the DriverStation software.
- How to use ShuffleBoard Software.
- How to communicate with your robot.

# Step 1
 1) Open the NetworkTableClient and NetworkTableDemo projects.
 2) Connect to your robot with a network cable.
 3) Deploy the NetworkTableDemo to the robot.
 4) Start the NetworkTableClient command line application and the Driver Station software.
 5) From the NetworkTableClient command line, type "hello, robot" and press enter.

Discussion
 - What are you observations?
 - Explore the code. Which app is a Publisher and which is a Subscriber?

# Step 2
1) The Client publishes data to the network table and the robot reads data from the network table. 
 - Modify the code so the robot writes values back to the network table and the client reads the value. 
 - Modify the client so it can read the new topic.

2) The apps send strings of characters back and forth. There are other types that can be published. 
 - Update one of the Client's publisher to send Doubles to the topic.
 - Update the Robot to read Double values from the topic.

3) Modify the client and server to use the "SmartDashboard" table instead of the "defaulttable".
 - Redeploy and rerun the applications.

Discussion
 - What are your observations? 
 - Is there anything different in Shuffleboard?
 - How do you think Shuffleboard gets its data?

# Step 3

 1) Add a text box to shuffleboard to send data to the robot
  - add the following code

```
    Shuffleboard.getTab("My Tab")
        .add("My String Value", "")
        .withWidget(BuiltInWidgets.kTextView);
```

  - add code to your robot loop to read the value from the network table.
