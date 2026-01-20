package br.com.luiz.tabelaFipe.principal;

import br.com.luiz.tabelaFipe.model.FipeItem;
import br.com.luiz.tabelaFipe.model.FipeModelsResponse;
import br.com.luiz.tabelaFipe.model.VehicleInfo;
import br.com.luiz.tabelaFipe.service.ApiClient;
import br.com.luiz.tabelaFipe.service.JacksonJsonConverter;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Principal {
    private Scanner scanner = new Scanner(System.in);
    private final String BASE_URL = "https://parallelum.com.br/fipe/api/v1/";
    private ApiClient apiClient = new ApiClient();
    private JacksonJsonConverter jacksonJsonConverter = new JacksonJsonConverter();
  public void showMenu(){
    var menu = """
        *** CONSULTA - TABELA FIPE ***
        Para iniciar, escolha o tipo de veículo dque deseja consultar
        
        VEÍCULOS
        ---------------
        Carro
        Moto
        Caminhão
        ---------------
        
        Digite a categoria desejada: 
        """;

    System.out.println(menu);

    var option = scanner.nextLine();

    String address;

    if(option.toLowerCase().contains("carr")) {
      address = BASE_URL + "carros/marcas/";
    } else if (option.toLowerCase().contains("mot")){
      address = BASE_URL + "motos/marcas/";
    }else {
      address = BASE_URL + "caminhoes/marcas/";
    }

    var json = apiClient.getData(address);
    var brands = jacksonJsonConverter.getList(json, FipeItem.class);
    brands.stream()
            .sorted(Comparator.comparing(i -> Integer.parseInt(i.code()))) // Order by code - It is necessary to convert 'code' from String to Integer when sorting
                .forEach(System.out::println); // print each brand in a single line

    System.out.println("Digite o código do veículo desejado: ");
    var brandCode = scanner.nextLine();

    address += brandCode + "/modelos";

    System.out.println(address);

    var jsonBrand = apiClient.getData(address);
    System.out.println("Response aqui: " + jsonBrand);

    var modelsList = jacksonJsonConverter.getData(jsonBrand, FipeModelsResponse.class);

    var brandName = brands.stream()
        .filter(b -> b.code().equals(brandCode))
        .map(FipeItem::name)
        .findFirst()
        .orElse("Marca desconhecida");

    System.out.println("Modelos da marca " + brandName);
    modelsList.items().stream()
        .sorted(Comparator.comparing(b -> Integer.parseInt(b.code())))
        .forEach(System.out::println);

    System.out.println("Digite o nome do veículo que deseja buscar: ");
    var vehicleModel = scanner.nextLine();

    List<FipeItem> filteredModels = modelsList.items().stream()
        .filter(m -> m.name().toLowerCase().contains(vehicleModel.toLowerCase()))
        .collect(Collectors.toList());

    filteredModels.forEach(System.out::println);

//    System.out.println(filteredModels);

    System.out.println("Por favor, digite o código do modelo desejado: ");
    var vehicleCode = scanner.nextLine();

    address += "/" + vehicleCode + "/anos";
    var jsonVehicleYear = apiClient.getData(address);

    var vehiclesByYear = jacksonJsonConverter.getList(jsonVehicleYear, FipeItem.class);

    vehiclesByYear.forEach(System.out::println);

    System.out.println("Digite o código do modelo para buscar os valores da Tabela Fipe: ");
    var vehicleFinalCode = scanner.nextLine();

    address += "/" + vehicleFinalCode;
    var jsonFinal = apiClient.getData(address);

    var vehicleInfo = jacksonJsonConverter.getData(jsonFinal, VehicleInfo.class);
    System.out.println(vehicleInfo);
  }
}
