package edu.supmti.hadoop;

import java.io.IOException;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.BlockLocation;
import org.apache.hadoop.fs.FileStatus;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;

public class HadoopFileStatus {

    public static void main(String[] args) {

        if (args.length != 3) {
            System.out.println("Usage: HadoopFileStatus <directory> <filename> <new_filename>");
            System.exit(1);
        }

        String hdfsDir = args[0];
        String oldName = args[1];
        String newName = args[2];

        Configuration conf = new Configuration();

        try {
            FileSystem fs = FileSystem.get(conf);

            Path filepath = new Path(hdfsDir, oldName);

            if (!fs.exists(filepath)) {
                System.out.println("File does not exist !");
                System.exit(1);
            }

            FileStatus status = fs.getFileStatus(filepath);

            System.out.println("File Name       : " + status.getPath().getName());
            System.out.println("File Size       : " + status.getLen() + " bytes");
            System.out.println("File Owner      : " + status.getOwner());
            System.out.println("File Permission : " + status.getPermission());
            System.out.println("Replication     : " + status.getReplication());
            System.out.println("Block Size      : " + status.getBlockSize());

            BlockLocation[] blocks = fs.getFileBlockLocations(status, 0, status.getLen());

            for (BlockLocation b : blocks) {
                System.out.println("Block offset: " + b.getOffset());
                System.out.println("Block length: " + b.getLength());
                System.out.print("Hosts: ");
                for (String h : b.getHosts()) System.out.print(h + " ");
                System.out.println("\n");
            }

            // rename
            fs.rename(filepath, new Path(hdfsDir, newName));

            System.out.println("✔ File renamed!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
