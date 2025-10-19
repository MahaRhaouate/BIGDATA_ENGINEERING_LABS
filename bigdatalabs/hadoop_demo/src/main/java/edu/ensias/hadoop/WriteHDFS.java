package edu.ensias.hadoop;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class WriteHDFS {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("❌ Utilisation : hadoop jar WriteHDFS.jar <chemin_fichier>");
            System.exit(1);
        }

        try {
            Configuration conf = new Configuration();
            conf.set("fs.defaultFS", "hdfs://hadoop-master:9000"); // important pour HDFS
            FileSystem fs = FileSystem.get(conf);
            Path nomcomplet = new Path(args[0]);

            if (!fs.exists(nomcomplet)) {
                FSDataOutputStream outStream = fs.create(nomcomplet);
                outStream.writeUTF("Bonjour tout le monde !");
                outStream.close();
                System.out.println("✅ Fichier créé avec succès : " + args[0]);
            } else {
                System.out.println("⚠️ Le fichier existe déjà : " + args[0]);
            }

            fs.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
