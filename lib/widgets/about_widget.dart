import 'package:flutter/material.dart';

class AboutWidget extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    return Container(
      padding: EdgeInsets.all(16),
      child: Column(
        children: [
          Text("À propos de nous", style: TextStyle(fontSize: 24, fontWeight: FontWeight.bold)),
          SizedBox(height: 10),
          Text("JEM RENO ELECTRIQUE est une entreprise spécialisée dans les travaux d'électricité et de second œuvre, basée à Toulouse."),
          SizedBox(height: 5),
          Text("Dirigée par Yosri Jemai, notre entreprise s'engage à fournir des services de qualité."),
          SizedBox(height: 5),
          Text("Notre expertise couvre tous les domaines de l'électricité résidentielle et commerciale, ainsi que les travaux de plâtrerie et d'isolation."),
          SizedBox(height: 10),
          Image.asset('assets/images/A_propos.jpeg'),
        ],
      ),
    );
  }
}
