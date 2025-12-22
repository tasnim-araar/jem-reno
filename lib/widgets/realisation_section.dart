import 'package:flutter/material.dart';

class RealisationSection extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    // Placeholder pour tes réalisations, tu pourras ajouter une liste d’albums
    return Container(
      padding: EdgeInsets.all(16),
      child: Column(
        children: [
          Text("Nos Réalisations", style: TextStyle(fontSize: 24, fontWeight: FontWeight.bold)),
          SizedBox(height: 10),
          GridView.count(
            shrinkWrap: true,
            crossAxisCount: 2,
            crossAxisSpacing: 10,
            mainAxisSpacing: 10,
            physics: NeverScrollableScrollPhysics(),
            children: List.generate(4, (index) => Container(
              color: Colors.grey[300],
              child: Center(child: Text('Projet ${index+1}')),
            )),
          ),
        ],
      ),
    );
  }
}
