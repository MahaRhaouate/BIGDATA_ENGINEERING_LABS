package edu.ensias.hadoop;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class HDFSInfo {
    public static void main(String[] args) {
        // Vérifier le nombre d'arguments
        if (args.length != 1) {
            System.out.println("❌ Utilisation : hadoop jar HDFSInfo.jar <chemin_fichier>");
            System.exit(1);
        }

        // Lire le nom du fichier passé en argument
        String cheminFichier = args[0];

        // Créer la configuration Hadoop
        Configuration conf = new Configuration();
        conf.set("fs.defaultFS", "hdfs://hadoop-master:9000");

        try {
            // Récupérer le système de fichiers Hadoop
            FileSystem fs = FileSystem.get(conf);
            Path fichier = new Path(cheminFichier);

            // Vérifier l'existence du fichier
            if (!fs.exists(fichier)) {
                System.out.println("❌ Le fichier n'existe pas sur HDFS : " + fichier);
                fs.close();
                return;
            }

            // Obtenir les informations des blocs
            FileStatus status = fs.getFileStatus(fichier);
            BlockLocation[] blocs = fs.getFileBlockLocations(status, 0, status.getLen());

            System.out.println("✅ Informations sur les blocs du fichier : " + fichier);
            System.out.println("Nombre de blocs : " + blocs.length);

            for (int i = 0; i < blocs.length; i++) {
                System.out.println("\nBloc " + (i + 1) + ":");
                System.out.println(" - Taille : " + blocs[i].getLength());
                System.out.println(" - Hôtes : ");
                for (String host : blocs[i].getHosts()) {
                    System.out.println("   * " + host);
                }
            }

            fs.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
