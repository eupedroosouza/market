# market
Este projeto tem como objetivo melhor minha compreensão nas tecnologias Spring MVC + Spring Boot e HTML + Bootstrap + CSS + JS.


O projeto consiste em criar uma loja de produtos digitais (ex: e-book, plugins, licenças, etc). Para isso:
- MercadoPago como gateway de pagamento
- Banco de Dados MariaDB
- Spring MVC + Spring Boot + JPA
- HTML + Bootstrap + CSS + JS
- Docker

##### Produto
~~Estrutura de: id, nome, descrição, imagem, preço.\~~
Estrutura de: id, nome, descrição, imagem, preço, ativado.\
O produto poderá ser acessado via produto/{id} (não optarei ao uso de um slug neste caso).\
Deve haver algoritmos de busca de produtos na página principal.

##### Usuário
Estrutura: id, email, senha, nome, sobrenome, cpf, número de telefone.\
O usuário deve conter uma ficha de cadastro contendo e-mail e senha além de informações adicionais como CPF e número de telefone - o endereço/dados postais não devem ser util neste caso.


##### Administrador
Estrutura: id, usuario, email, senha, mestre (booleano).\
As contas de administração devem ser separadas dos usuários finais, devem possuir um nome de usuario, email e senha.\
O acesso as configurações da loja só pode ser feito com contas de administração "mestres".\
Na primeira inicialização o servidor deve dar conta de criar uma conta de administrador mestre.

##### Pedidos
Estrutura - pedido: id, id do usuario, data, id de pagamento, "compras". \
Estrutura - "compras": id, id do pedido, id do produto, quantidade.\
Todo o pedido é registrado e contem os principais status: pendente de pagamento, concluido, pagamento cancelado, cancelado.

##### Pagamento
O sistema de pagamento será o gateway do MercadoPago usando webhook para retornar os status de pagamento.

##### Compras
Estrutura - carrinho: lista de "item carrinho".\
Estrutura - item carrinho: id do item, quantidade.\
O sistema deve conter um carrinho, nesse caso, salvo na sessão de usuário.\
Ao logar o carrinho local gravado na sessão deve se mesclar ao salvo no banco de dados.\
O usuário deve ter as opções de verem e cancelarem seus pedidos.

##### Sessão
A sessão do usuário deve ser salva no banco de dados principalmente por causa do carrinho.

##### Dashboard 
No dashboard deve conter opções de controle de produtos (criação, edição e exclusão), controle de pedidos, controle de  usuários, controle de administradores (somente para administradores mestres) e das configurações da loja  (somente para administradores mestres). \
Nas configurações da loja devem ficar a parte de configuração de API Key do MP, moeda usada, etc.