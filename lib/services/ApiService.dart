import 'dart:convert';
import 'package:http/http.dart' as http;

class ApiService {
  final String baseUrl = "http://10.0.2.2:8080";

  Future<List<dynamic>> getReclamations() async {
    final response = await http.get(Uri.parse('$baseUrl/reclamations'));
    if (response.statusCode == 200) {
      return jsonDecode(response.body);
    } else {
      throw Exception('Erreur API: ${response.statusCode}');
    }
  }

  Future<void> createReclamation(Map<String, dynamic> data) async {
    final response = await http.post(
      Uri.parse('$baseUrl/reclamations'),
      headers: {"Content-Type": "application/json"},
      body: jsonEncode(data),
    );
    if (response.statusCode != 201) {
      throw Exception('Erreur API: ${response.statusCode}');
    }
  }
}
