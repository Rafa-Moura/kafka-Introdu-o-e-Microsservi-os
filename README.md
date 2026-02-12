### KAFKA

Topico: São unidades que armazenam mensagens publicadas por produtores para que ejam consumidas por consumidores

Partitions: São partições (fragmentos possíveis) de um mesmo tópico. Ou seja, se eu crio o topico A e determino que
ele tenha 3 partiçõs, significa que existirá: A.1, A.2, A.3. Com isso, podemos dividir as partições em diferentes consumidores
(réplicas) para evitar que aconteça sobrecarga.

### Comandos úteis

```
O kafka sempre vai rodar dentro da pasta que contém os arquivos sh (linux, mac) e bat (windows)
No caso do arquivo yaml abaixo. Nós vamos acessar a pasta do kafka local (baixada previamente) e 
acessar bin/windows e no caso do powershell, os comandos precisam começar com .\. Exemplo:

Descrevendo os tópicos do servidor:
C:\kafka\bin\windows> .\kafka-topics.bat --bootstrap-server localhost:9092 --describe

Arquivo YAML para rodar o KAFKA com docker. Atualmente eu executo o KAFKA iniciando o docker-compose e executo as funções
pelo powershell dentro da pasta de instalação do kafka.

PS: Quando executo os comandos dentro do docker-desktop recebo alguns erros.

PS: Ao utilizar partições, é necessário que as chaves das mensagens públicas sejam únicas. Mensagaens com mesma chave
caem na mesma partição

services:
  broker:
    image: apache/kafka:4.1.0
    hostname: broker
    container_name: broker
    ports:
      - '9092:9092'
    environment:
      KAFKA_NODE_ID: 1
      KAFKA_LISTENER_SECURITY_PROTOCOL_MAP: 'CONTROLLER:PLAINTEXT,PLAINTEXT:PLAINTEXT,PLAINTEXT_HOST:PLAINTEXT'
      KAFKA_ADVERTISED_LISTENERS: 'PLAINTEXT_HOST://localhost:9092,PLAINTEXT://broker:19092'
      KAFKA_PROCESS_ROLES: 'broker,controller'
      KAFKA_CONTROLLER_QUORUM_VOTERS: '1@broker:29093'
      KAFKA_LISTENERS: 'CONTROLLER://:29093,PLAINTEXT_HOST://:9092,PLAINTEXT://:19092'
      KAFKA_INTER_BROKER_LISTENER_NAME: 'PLAINTEXT'
      KAFKA_CONTROLLER_LISTENER_NAMES: 'CONTROLLER'
      CLUSTER_ID: '4L6g3nShT-eMCtK--X86sw'
      KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR: 1
      KAFKA_GROUP_INITIAL_REBALANCE_DELAY_MS: 0
      KAFKA_TRANSACTION_STATE_LOG_MIN_ISR: 1
      KAFKA_TRANSACTION_STATE_LOG_REPLICATION_FACTOR: 1
      KAFKA_SHARE_COORDINATOR_STATE_TOPIC_REPLICATION_FACTOR: 1
      KAFKA_SHARE_COORDINATOR_STATE_TOPIC_MIN_ISR: 1
      KAFKA_LOG_DIRS: '/tmp/kraft-combined-logs'
      
CRIA UM TOPICO
C:\kafka\bin\windows> .\kafka-topics.bat --create --topic <NOME_TOPICO> --bootstrap-server localhost:9092 --partitions <QTD particoes> --replication-factor <QTD replicas>

CONSOME MENSAGENS DO TOPICO DESDE O INÍCIO
C:\kafka\bin\windows> .\kafka-console-consumer.bat --topic <NOME_TOPICO> --bootstrap-server localhost:9092 --from-beginning

PRODUZ UMA MENSAGEM DENTRO DO TOPICO
C:\kafka\bin\windows> .\kafka-console-producer.bat --topic pedido.email --broker-list localhost:9092

ALTERA OS DADOS DE UM TOPICO
C:\kafka\bin\windows> .\kafka-topics.bat --alter --bootstrap-server localhost:9092 --topic pedido.criado --partitions 3
```