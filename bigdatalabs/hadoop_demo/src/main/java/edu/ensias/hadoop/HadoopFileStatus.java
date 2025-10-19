package edu.ensias.hadoop;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class HadoopFileStatus {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("❌ Utilisation : hadoop jar HadoopFileStatus.jar <chemin> <nom_fichier> <nouveau_nom>");
            System.exit(1);
        }

        String chemin = args[0];
        String nomFichier = args[1];
        String nouveauNom = args[2];

        Configuration conf = new Configuration();
        conf.set("fs.defaultFS", "hdfs://hadoop-master:9000");

        try {
            FileSystem fs = FileSystem.get(conf);

            // Construire le chemin complet du fichier HDFS
            Path nomComplet = new Path(chemin + "/" + nomFichier);
            FileStatus infos = fs.getFileStatus(nomComplet);

            System.out.println("✅ Informations sur le fichier :");
            System.out.println("Nom du fichier : " + infos.getPath().getName());
            System.out.println("Taille : " + infos.getLen() + " octets");
            System.out.println("Réplication : " + infos.getReplication());
            System.out.println("Taille du bloc : " + infos.getBlockSize());

            // Renommer le fichier
            Path nouveauChemin = new Path(chemin + "/" + nouveauNom);
            fs.rename(nomComplet, nouveauChemin);
            System.out.println("✅ Fichier renommé en : " + nouveauNom);

            fs.close();

        } catch (IOException e) {
            System.err.println("❌ Erreur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
