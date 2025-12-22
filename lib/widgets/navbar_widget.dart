import 'package:flutter/material.dart';

class NavbarWidget extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    return Drawer(
      child: ListView(
        padding: EdgeInsets.zero,
        children: [
          DrawerHeader(
            decoration: BoxDecoration(color: Colors.blueAccent),
            child: Row(
              children: [
                Image.asset('assets/logoo.png', width: 50, height: 50),
                SizedBox(width: 10),
                Text('JEM RENO ELECTRIQUE', style: TextStyle(color: Colors.white, fontSize: 18)),
              ],
            ),
          ),
          ListTile(
            title: Text('Accueil'),
            onTap: () => Navigator.pop(context),
          ),
          ListTile(
            title: Text('À propos'),
            onTap: () => Navigator.pop(context),
          ),
          ListTile(
            title: Text('Services'),
            onTap: () => Navigator.pop(context),
          ),
          ListTile(
            title: Text('Nos Réalisations'),
            onTap: () => Navigator.pop(context),
          ),
          ListTile(
            title: Text('Contact'),
            onTap: () => Navigator.pop(context),
          ),
        ],
      ),
    );
  }
}
