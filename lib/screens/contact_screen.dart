import 'package:flutter/material.dart';

class ContactScreen extends StatefulWidget {
  @override
  _ContactScreenState createState() => _ContactScreenState();
}

class _ContactScreenState extends State<ContactScreen> {
  final _formKey = GlobalKey<FormState>();
  final Map<String, String> form = {};

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: Text("Contact")),
      body: Padding(
        padding: const EdgeInsets.all(16.0),
        child: Form(
          key: _formKey,
          child: ListView(
            children: [
              TextFormField(
                decoration: InputDecoration(labelText: "Nom complet"),
                onSaved: (val) => form['name'] = val ?? '',
              ),
              TextFormField(
                decoration: InputDecoration(labelText: "Email"),
                keyboardType: TextInputType.emailAddress,
                onSaved: (val) => form['email'] = val ?? '',
              ),
              TextFormField(
                decoration: InputDecoration(labelText: "Téléphone"),
                keyboardType: TextInputType.phone,
                onSaved: (val) => form['phone'] = val ?? '',
              ),
              TextFormField(
                decoration: InputDecoration(labelText: "Adresse"),
                onSaved: (val) => form['address'] = val ?? '',
              ),
              DropdownButtonFormField(
                items: ['Électricité', 'VMC', 'Placo', 'Autre']
                    .map((e) => DropdownMenuItem(value: e, child: Text(e)))
                    .toList(),
                onChanged: (val) => form['serviceType'] = val.toString(),
                decoration: InputDecoration(labelText: "Type de service"),
              ),
              TextFormField(
                decoration: InputDecoration(labelText: "Description du projet"),
                maxLines: 5,
                onSaved: (val) => form['projectDescription'] = val ?? '',
              ),
              SizedBox(height: 20),
              ElevatedButton(
                onPressed: () {
                  _formKey.currentState?.save();
                  print(form); // Plus tard, tu enverras au backend
                  ScaffoldMessenger.of(context).showSnackBar(SnackBar(content: Text("Demande envoyée !")));
                },
                child: Text("Envoyer"),
              ),
            ],
          ),
        ),
      ),
    );
  }
}
