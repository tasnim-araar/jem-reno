import 'package:flutter/material.dart';

class FooterWidget extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    final currentYear = DateTime.now().year;
    return Container(
      color: Colors.blueGrey[900],
      padding: EdgeInsets.all(16),
      child: Column(
        children: [
          Row(
            mainAxisAlignment: MainAxisAlignment.center,
            children: [
              Icon(Icons.facebook, color: Colors.white),
              SizedBox(width: 10),
              Icon(Icons.camera_alt, color: Colors.white), // Instagram
            ],
          ),
          SizedBox(height: 10),
          Text("© $currentYear JEM RENO ELECTRIQUE. Tous droits réservés.", style: TextStyle(color: Colors.white)),
          Text("Site web réalisé avec passion pour votre satisfaction", style: TextStyle(color: Colors.white)),
        ],
      ),
    );
  }
}
