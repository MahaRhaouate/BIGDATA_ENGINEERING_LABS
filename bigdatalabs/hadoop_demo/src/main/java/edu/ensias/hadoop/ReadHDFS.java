package edu.ensias.hadoop;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.FSDataInputStream;
import org.apache.hadoop.fs.Path;

public class ReadHDFS {
    public static void main(String[] args) {
        // Vérification des arguments
        if (args.length != 1) {
            System.out.println("❌ Utilisation : hadoop jar ReadHDFS.jar <chemin_fichier>");
            System.exit(1);
        }

        String fichier = args[0]; // le chemin complet du fichier à lire

        try {
            // Configuration Hadoop
            Configuration conf = new Configuration();
            conf.set("fs.defaultFS", "hdfs://hadoop-master:9000");

            // Initialisation du système de fichiers
            FileSystem fs = FileSystem.get(conf);
            Path path = new Path(fichier);

            // Vérifier si le fichier existe
            if (!fs.exists(path)) {
                System.out.println("❌ Le fichier " + fichier + " n'existe pas sur HDFS.");
                fs.close();
                return;
            }

            // Lire le contenu du fichier
            System.out.println("📖 Contenu du fichier : " + fichier + "\n");

            FSDataInputStream inputStream = fs.open(path);
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));

            String ligne;
            while ((ligne = reader.readLine()) != null) {
                System.out.println(ligne);
            }

            // Fermer les flux
            reader.close();
            fs.close();

            System.out.println("\n✅ Lecture terminée avec succès.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
