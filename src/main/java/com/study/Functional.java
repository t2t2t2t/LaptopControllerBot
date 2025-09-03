package com.study;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Functional {
    public static void mute() throws IOException {
        String command = "$obj = new-object -com wscript.shell; $obj.SendKeys([char]0xAD)";
        ProcessBuilder pb = new ProcessBuilder("PowerShell.exe", "-Command", command);
        pb.start();
    }



    public static void decreaseBrightness() throws IOException {
        String command = "$current = (Get-WmiObject -Namespace root/WMI -Class WmiMonitorBrightness).CurrentBrightness; " +
                "$newBrightness = [math]::Max(0, $current - 20); " +
                "(Get-WmiObject -Namespace root/WMI -Class WmiMonitorBrightnessMethods).WmiSetBrightness(1, $newBrightness)";

        ProcessBuilder pb = new ProcessBuilder("PowerShell.exe", "-Command", command);
        pb.start();
    }

    public static void increaseBrightness() throws IOException {
        String command = "$current = (Get-WmiObject -Namespace root/WMI -Class WmiMonitorBrightness).CurrentBrightness; " +
                "$newBrightness = [math]::Min($current + 20, 100); " +
                "(Get-WmiObject -Namespace root/WMI -Class WmiMonitorBrightnessMethods).WmiSetBrightness(1, $newBrightness)";

        ProcessBuilder pb = new ProcessBuilder("PowerShell.exe", "-Command", command);
        pb.start();
    }

    public static void spaceButton(int keycode) throws AWTException {
        Robot robot = new Robot();
        robot.keyPress(keycode);
        robot.keyRelease(keycode);
    }

    public static String takeScreenshot() throws AWTException, IOException {
        Robot robot = new Robot();
        Rectangle screenRect = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        BufferedImage screenFullImage = robot.createScreenCapture(screenRect);

        String folderPath = System.getProperty("user.home") + "/Desktop/screenshots_bot";
        File folder = new File(folderPath);
        if (!folder.exists()) {
            folder.mkdirs();
        }
        String fileName = "screen_" + java.time.LocalDateTime.now().toString()
                .replace(':', '-')
                .replace('.', '_')
                + ".png";

        File file = new File(folderPath, fileName);
        ImageIO.write(screenFullImage, "png", file);
        return "Скриншот сохранён: " + file.getAbsolutePath();
    }
}
