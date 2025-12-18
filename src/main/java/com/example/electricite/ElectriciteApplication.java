package com.example.electricite;

import com.example.electricite.model.Reclamation;
import com.example.electricite.repository.ReclamationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@SpringBootApplication
public class ElectriciteApplication {

	public static void main(String[] args) {
		SpringApplication.run(ElectriciteApplication.class, args);
	}

	@Bean
	public CommandLineRunner testReclamationCRUD(ReclamationRepository reclamationRepository) {
		return args -> {
			Scanner scanner = new Scanner(System.in);
			boolean running = true;

			while (running) {
				System.out.println("\n📋 MENU DE GESTION DES RÉCLAMATIONS");
				System.out.println("1. Ajouter une réclamation");
				System.out.println("2. Afficher toutes les réclamations");
				System.out.println("3. Modifier une réclamation");
				System.out.println("4. Supprimer une réclamation");
				System.out.println("5. Quitter");
				System.out.print("👉 Choisissez une option : ");
				int choix = scanner.nextInt();
				scanner.nextLine(); // consommer retour chariot

				switch (choix) {
					case 1:
						System.out.print("Nom : ");
						String name = scanner.nextLine();
						System.out.print("Email : ");
						String email = scanner.nextLine();
						System.out.print("Téléphone : ");
						String phone = scanner.nextLine();
						System.out.print("Adresse : ");
						String address = scanner.nextLine();
						System.out.print("Type de service : ");
						String serviceType = scanner.nextLine();
						System.out.print("Description du projet : ");
						String projectDescription = scanner.nextLine();

						Reclamation newRec = new Reclamation();
						newRec.setName(name);
						newRec.setEmail(email);
						newRec.setPhone(phone);
						newRec.setAddress(address);
						newRec.setServiceType(serviceType);
						newRec.setProjectDescription(projectDescription);
						newRec.setResolved(false);
						reclamationRepository.save(newRec);
						System.out.println("✅ Réclamation ajoutée avec ID : " + newRec.getId());
						break;

					case 2:
						List<Reclamation> all = reclamationRepository.findAll();
						System.out.println("📄 Liste des réclamations :");
						all.forEach(r -> System.out.println(
								"ID: " + r.getId()
										+ " | Nom: " + r.getName()
										+ " | Email: " + r.getEmail()
										+ " | Résolue: " + r.isResolved()
										+ " | Description: " + r.getProjectDescription()));
						break;

					case 3:
						System.out.print("ID de la réclamation à modifier : ");
						Long idToUpdate = scanner.nextLong();
						scanner.nextLine();
						Optional<Reclamation> optionalRec = reclamationRepository.findById(idToUpdate);
						if (optionalRec.isPresent()) {
							Reclamation recToUpdate = optionalRec.get();
							System.out.print("Nom : ");
							recToUpdate.setName(scanner.nextLine());
							System.out.print("Email : ");
							recToUpdate.setEmail(scanner.nextLine());
							System.out.print("Téléphone : ");
							recToUpdate.setPhone(scanner.nextLine());
							System.out.print("Adresse : ");
							recToUpdate.setAddress(scanner.nextLine());
							System.out.print("Type de service : ");
							recToUpdate.setServiceType(scanner.nextLine());
							System.out.print("Description du projet : ");
							recToUpdate.setProjectDescription(scanner.nextLine());
							System.out.print("Résolue ? (true/false) : ");
							recToUpdate.setResolved(scanner.nextBoolean());
							scanner.nextLine();

							reclamationRepository.save(recToUpdate);
							System.out.println("🔁 Réclamation mise à jour !");
						} else {
							System.out.println("❌ Réclamation non trouvée.");
						}
						break;

					case 4:
						System.out.print("ID de la réclamation à supprimer : ");
						Long idToDelete = scanner.nextLong();
						scanner.nextLine();
						if (reclamationRepository.existsById(idToDelete)) {
							reclamationRepository.deleteById(idToDelete);
							System.out.println("✅ Réclamation supprimée.");
						} else {
							System.out.println("❌ Réclamation non trouvée.");
						}
						break;

					case 5:
						running = false;
						System.out.println("👋 Au revoir !");
						break;

					default:
						System.out.println("❗ Choix invalide !");
				}
			}
			scanner.close();
		};
	}
}