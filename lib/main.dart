import 'package:flutter/material.dart';
import 'screens/home_screen.dart';

void main() {
  runApp(JemMobileApp());
}

class JemMobileApp extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'JEM Mobile',
      debugShowCheckedModeBanner: false,
      theme: ThemeData(
        primarySwatch: Colors.blue,
      ),
      home: HomeScreen(),
    );
  }
}
