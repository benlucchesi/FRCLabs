
import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.networktables.NetworkTablesJNI;
import edu.wpi.first.networktables.PubSubOption;
import edu.wpi.first.networktables.StringPublisher;
import edu.wpi.first.networktables.StringSubscriber;
import edu.wpi.first.networktables.StringTopic;
import edu.wpi.first.util.CombinedRuntimeLoader;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

import org.opencv.core.Core;

import edu.wpi.first.cscore.CameraServerJNI;
import edu.wpi.first.cscore.OpenCvLoader;
import edu.wpi.first.math.jni.EigenJNI;
import edu.wpi.first.util.WPIUtilJNI;

/**
 * Program
 */
public class Program {
    public static void main(String[] args) throws IOException, InterruptedException {
        NetworkTablesJNI.Helper.setExtractOnStaticLoad(false);
        WPIUtilJNI.Helper.setExtractOnStaticLoad(false);
        EigenJNI.Helper.setExtractOnStaticLoad(false);
        CameraServerJNI.Helper.setExtractOnStaticLoad(false);
        OpenCvLoader.Helper.setExtractOnStaticLoad(false);
        CombinedRuntimeLoader.loadLibraries(Program.class, "wpiutiljni", "wpimathjni", "ntcorejni", Core.NATIVE_LIBRARY_NAME, "cscorejni");


        System.out.println("Your program has started...");
        // get the default instance of NetworkTables
        NetworkTableInstance networkTable = NetworkTableInstance.getDefault();

        // start the client with a team number
        networkTable.startClient4("simple client");
        networkTable.setServerTeam(6352);
        
        // connect to IP address
        networkTable.setServer("10.63.52.129");
        // OR
        // get IP address from driver station
        // networkTable.startDSClient();

        // get a table and publish/subscribe to topics
        NetworkTable table = networkTable.getTable("SmartDashboard");
        StringTopic turnDirectionTopic = table.getStringTopic("turnDirection");
        StringPublisher turnDirectionPublisher = turnDirectionTopic.publish(PubSubOption.keepDuplicates(true), PubSubOption.sendAll(true));

        // Read characters from standard input (keyboard)
        Scanner reader = new Scanner(new InputStreamReader(System.in));
        System.out.println("Enter characters (press 'q' to quit):");
        String input;
        while (( input = reader.next()) != null) { // Read until end of stream or 'q'

            System.out.println("command  - " + input);

            if (input.equals("q")) {
                System.out.println("exiting...");
                break; // Exit loop if 'q' is entered
            }

            if( input.equals("j") ) {
                turnDirectionPublisher.set("left");
            } else if( input.equals("k") ) {
                turnDirectionPublisher.set("right");
            }

            if( input.equals("s")){
                turnDirectionPublisher.set("stop");
            }
        }
        reader.close();
    }

    Double tryParseDouble(String value) {
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
