import 'package:flutter/material.dart';

// Importer tous les widgets utilisés
import '../widgets/navbar_widget.dart';
import '../widgets/hero_widget.dart';
import '../widgets/about_widget.dart';
import '../widgets/service_card.dart';
import '../widgets/realisation_section.dart';
import '../widgets/footer_widget.dart';
import 'contact_screen.dart';

class HomeScreen extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    return Scaffold(
      drawer: NavbarWidget(), // Drawer pour mobile
      appBar: AppBar(title: Text("JEM RENO ELECTRIQUE")),
      body: SingleChildScrollView(
        child: Column(
          children: [
            HeroWidget(),
            AboutWidget(),
            // Section Services
            Padding(
              padding: const EdgeInsets.all(16.0),
              child: Column(
                children: [
                  Text('Nos Services', style: TextStyle(fontSize: 24, fontWeight: FontWeight.bold)),
                  SizedBox(height: 10),
                  ServiceCard(
                    title: 'Électricité générale',
                    imagePath: 'assets/images/services/ARELECTRICITE.jpg',
                    description: 'Installation neuve, rénovation complète et dépannage électrique.',
                  ),
                  ServiceCard(
                    title: 'VMC',
                    imagePath: 'assets/images/services/Installation-VMC.jpg',
                    description: 'Installation et dépannage de ventilation mécanique.',
                  ),
                  ServiceCard(
                    title: 'Placo & Isolation',
                    imagePath: 'assets/images/services/placo_isolation.jpeg',
                    description: 'Travaux de plâtrerie, isolation, faux plafonds et cloisons.',
                  ),
                ],
              ),
            ),
            RealisationSection(),
            FooterWidget(),
          ],
        ),
      ),
      floatingActionButton: FloatingActionButton(
        onPressed: () {
          Navigator.push(context, MaterialPageRoute(builder: (_) => ContactScreen()));
        },
        child: Icon(Icons.contact_mail),
        tooltip: 'Demander un devis',
      ),
    );
  }
}
