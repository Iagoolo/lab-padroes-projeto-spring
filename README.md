# Explorando Padrões de Projetos na Prática com Java

Esse repositório consiste em um projeto realizado, por meio do fork de um outro repositório da DIO para um projeto do 
bootcamp de Java, que tem como objetivo explorar os padrões de projeto na prática. O projeto foi desenvolvido utilizando 
o Spring Framework, que é um framework amplamente utilizado para desenvolvimento de aplicações Java.

## Padrões de Projeto

Repositório com as implementações dos padrões de projeto explorados no Lab "Explorando Padrões de Projetos na Prática com Java". 
Especificamente, este projeto explorou alguns padrões usando o Spring Framework, são eles:
- Singleton
- Strategy/Repository
- Facade

## Evolução do Projeto

A partir do repositório original, foi feita a adição de um novo domínio (mais especificamente, uma nova entidade): Encomenda.
Foi também criada a interface EmpresaFrete, o enum TipoFrete as classes implementações CORREIOS e EXPRESS, que implementa a interface EmpresaFrete. 
Além disso, foram criadas as classes Encomenda e EncomendaRepository, que representam a entidade Encomenda e o repositório 
para gerenciar as encomendas.

Foram criadas também as classes EncomendaService / EncomendaServiceImpl (Facade + seleção dinâmica do Strategy via 
Map<TipoFrete, EmpresaFrete>), EncomendaRestController, GeocodingService / GeocodingServiceImpl (com fallback para cidade/UF), 
NominatimService (OpenFeign), DistanciaService / DistanciaServiceImpl (fórmula de Haversine) e os DTOs (EncomendaRequest, 
Coordenadas, NominatimResponse).

## API Nominatim

Para conseguir calcular as distâncias entre os endereços de origem e destino, foi utilizada a API Nominatim, que é uma 
API de geocodificação que permite obter informações sobre endereços e coordenadas geográficas. São obtidas a latitute e a 
longitude dos pontos e com isso é possível calcular a distância entre eles. A API Nominatim é gratuita e de fácil utilização, 
sendo uma ótima opção para projetos que necessitam de geocodificação.

## Como Executar o Projeto

Para executar o projeto, siga os passos abaixo:
1. Clone este repositório para o seu ambiente local.
2. Certifique-se de ter o Java e o Maven instalados em sua máquina.
3. Navegue até o diretório do projeto e execute o comando `mvn spring-boot:run` para iniciar a aplicação.
4. A aplicação estará disponível em `http://localhost:8080/swagger-ui.html`.