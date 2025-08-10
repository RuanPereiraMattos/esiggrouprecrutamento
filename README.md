# Esig Group Recrutamento

1. Dentro de resources foi criado o 'esig_group_recrutamento.sql' para a criação do banco de dados e de todas as tabelas
2. Neste link https://github.com/RuanPereiraMattos/XlsxReader.git existe o repositório no GitHub que foi usado para ler
   o arquivo que a empresa Esig Group me mandou para realizar a 'leitura' das informações de uma planilha para realizar
   a inserção no banco de dados
3. Controllers, Models e Repositories: Cargo, Vencimentos, CargoVencimentos, Pessoa e PessoaSalarioConsoliado. Foram
   criados para a manipulação dos dados do mysql para o front-end html para o cliente poder ver as informações de
   maneira organizada.
4. Obs.: Como foram 'oferecidos' desafios, venho por meio deste comentar o único desafio que consegui completar e que
   fico muito orgulhoso pois foi apenas depois de ter feito o mesmo, que fui ler na lista de desafios que ele estava la.
   Que no caso é o desafio de quando o usuário solicita o cálculo dos salários, realizar de forma assincrina, pois como
   são 3000 registros, demora um tempo até o código passar por todos. Venho aqui felizmente escrever que acabei fazendo
   sozinho sem saber que era desafio pois vi que demorava muito a resposta para o cliente.

## Instruções para utilização desse projeto

1. Tendo em mãos a planilha nescessária para preenchimento do banco de dados com as informações corretas, dentro de
   resources aqui mesmo nesse projeto, existe o arquivo .sql para a criação do banco de dados assim como as tabelas.
   Sugiro que você vá por dentro do mysql dentro do terminal mesmo e execute por lá.
2. Após criar o banco de dados e as tabelas, faça download do XlsxReader através deste
   link: https://github.com/RuanPereiraMattos/XlsxReader.git e execute o código passando o arquivo xlsx correto para a
   aplicação. Mas lembrando, execute através de alguma IDE ou se for usar direto através do .JAR que também está nesse
   link, execute atraves do terminal com o seguinte comando "java -jar XlsxReader.jar".
3. Após a inserção dos dados dentro das tabelas é hora de colocar esse projecto para rodar. Não sei exatamente como será
   o nome final dele, pois esto neste exato momento escrevendo esse arquivo antes desmo de criar o diretório no GitHub
   pois já quero que tudo vá junto para o Gitub.