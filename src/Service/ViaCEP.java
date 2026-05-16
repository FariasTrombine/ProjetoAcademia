package Service;

import Model.Endereco;
import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ViaCEP {

    public Endereco buscarEndereco (String cep)  {

        cep = cep.replaceAll ("\\D", "");

        if (cep.length()!= 8){
            throw new IllegalArgumentException("CEP inválido.");
        }

        String endereco = "https://viacep.com.br/ws/" + cep + "/json/";

        try {
        HttpClient client  = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder().
                uri(URI.create(endereco)).build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        String json =  response.body();

        if (json.contains("erro")){
            throw  new IllegalArgumentException("Não encontrado.");
        }

        Gson gson = new Gson();
        return gson.fromJson(json, Endereco.class);

    } catch (Exception e) {
            System.out.println("ERRO"+ e.getMessage());
        }
        return null;
    }
}
