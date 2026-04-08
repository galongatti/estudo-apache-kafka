#  Anotações sobre Apache kafka

## Introdução

### O que é event streaming?
Tecnicamente falando, o event streaming é a prática de capturar dados em tempo real a partir de fontes de eventos — como bancos de dados, sensores, dispositivos móveis, serviços em nuvem e aplicações de software — na forma de fluxos de eventos; armazenar esses fluxos de eventos de forma durável para recuperação posterior; manipular, processar e reagir a esses fluxos de eventos tanto em tempo real quanto retrospectivamente; e rotear os fluxos de eventos para diferentes tecnologias de destino conforme necessário. O event streaming garante, portanto, um fluxo contínuo e a interpretação dos dados, de modo que a informação certa esteja no lugar certo, no momento certo.

### O que é Apache Kafka?
Apache Kafka é uma plataforma de event streaming que combina três capacidades que permitem o desenvolvimento de ferramentas para event streaming com uma única solução:

1) Pulicação(escrita) e subscrição (leitura) aos fluxos de eventos, incluindo a importação e exportações de seus dados apartir de outros sistemas.
2) Armazenamento dos eventos de maneira duravel e segura pelo tempo que quiser.
3) Processamento de evento conforme eles ocorrem ou reprocessamento.

### Funcionamento do Kafka:
Kafka é um sistema distribuido composto por servidores e clientes que comunicam-se através do protocolo TCP. Pode ser implementado em hardwares bare-metal, maquinas virtuais, e container em infra on-premisse e núvem pública.

- Servidores: O Kafka é executado em cluster, composto por um ou mais servidores, que podem estar espalhados em diversos datacenters e regiões. Entre esses servidores, podemos ter:
1) Servidores que formam a camada de armazenamento, conhecidos como brokers.
2) Servidores que executam o Kafka Connect, responsáveis por importar e exportar os dados dos eventos para integrar o Kafka com outros sistemas, como banco de dados relacionais e outros clusters de Kafka.

O Kafka é uma ferramenta preparada para ambientes críticos, no qual o cluster fornece alta disponibilidade e tolerancia a falhas: se um dos servidores falharem, outros servidores poderão assumir o trabalho para assegurar a continuidade das operações.

- Clients: Trata-se de ferramentas que permitem você escrever aplicações distribuidas que leem, escrevem e processam os eventos em paralelo, de maneira escalavel e tolerante a falhas. https://kafka.apache.org/42/streams/
