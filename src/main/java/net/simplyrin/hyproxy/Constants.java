package net.simplyrin.hyproxy;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Created by SimplyRin on 2026/01/14.
 *
 * Copyright (C) 2026 SimplyRin
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
public class Constants {
    public static boolean DEBUG_MODE = false;
    private static BufferedWriter logWriter = null;
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
    
    public static void initLogFile() {
        if (DEBUG_MODE) {
            try {
                logWriter = new BufferedWriter(new FileWriter("logs.txt", true));
                log("[INFO] Initialized log file: logs.txt");
            } catch (IOException e) {
                System.err.println("Failed to initialize log file: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
    
    public static void log(String message) {
        if (!DEBUG_MODE) {
            return;
        }
        
        String timestamp = LocalDateTime.now().format(TIME_FORMATTER);
        String logMessage = "[" + timestamp + "] " + message;
        
        System.out.println(logMessage);
        
        if (logWriter != null) {
            try {
                logWriter.write(logMessage);
                logWriter.newLine();
                logWriter.flush();
            } catch (IOException e) {
                System.err.println("Log write error: " + e.getMessage());
            }
        }
    }
    
    public static void closeLogFile() {
        if (logWriter != null) {
            try {
                log("[INFO] Closing log file.");
                logWriter.close();
                logWriter = null;
            } catch (IOException e) {
                System.err.println("Failed to close log file: " + e.getMessage());
            }
        }
    }
}
