# Walkthrough - Listagem e Exclusão de Endereços

Adicionamos uma nova funcionalidade completa para organizar os endereços cadastrados, permitindo visualizá-los em uma lista e excluir registros indesejados.

## Novas Funcionalidades

### 1. Tela de Listagem (RecyclerView)
- Criamos a [ListarEnderecosActivity.java](file:///C:/Users/claudia32967876/AndroidStudioProjects/CadastroEndereco/app/src/main/java/com/example/cadastroendereco/ListarEnderecosActivity.java), que busca todos os registros do MySQL e os exibe de forma organizada em cartões.
- Cada item da lista mostra a **Rua**, **Cidade/UF** e o **CEP**.

### 2. Opção de Excluir
- Adicionamos um ícone de lixeira em cada item da lista.
- Ao clicar, o sistema solicita uma confirmação e, se aceito, remove o registro permanentemente do banco de dados MySQL e atualiza a lista automaticamente.

### 3. Organização e Navegação
- **Botões de Acesso:** Adicionamos botões "Ver Endereços" tanto na tela inicial ([CadastroActivity](file:///C:/Users/claudia32967876/AndroidStudioProjects/CadastroEndereco/app/src/main/java/com/example/cadastroendereco/CadastroActivity.java)) quanto na tela de cadastro ([MainActivity](file:///C:/Users/claudia32967876/AndroidStudioProjects/CadastroEndereco/app/src/main/java/com/example/cadastroendereco/MainActivity.java)).
- **Arquitetura:** Criamos classes de suporte como [Endereco.java](file:///C:/Users/claudia32967876/AndroidStudioProjects/CadastroEndereco/app/src/main/java/com/example/cadastroendereco/Endereco.java) (modelo) e [EnderecoAdapter.java](file:///C:/Users/claudia32967876/AndroidStudioProjects/CadastroEndereco/app/src/main/java/com/example/cadastroendereco/EnderecoAdapter.java) (adaptador de lista).

### 4. Navegação Facilitada (Botão Voltar)
- **Novos Botões:** Adicionamos botões "Voltar" nas telas de **Cadastro** e **Listagem**.
- **Melhoria:** Agora o usuário pode retornar facilmente para a tela inicial (`CadastroActivity`) sem precisar usar o botão físico ou gesto do sistema, tornando o fluxo mais intuitivo.

### 5. Tela de Splash (Splash Screen)
- **Visual:** Criamos uma tela inicial com o ícone do aplicativo e uma barra de progresso, dando uma aparência profissional logo no início.
- **Duração:** A tela é exibida por 3 segundos antes de abrir automaticamente a tela principal de cadastro.
- **Navegação:** Configuramos o Android para que, ao apertar o botão "voltar" do celular, o usuário não retorne para a tela de Splash.

### 6. Design Suave e Neutro (Pastel)
- **Paleta de Cores:** Substituímos as cores fortes por tons pastel e neutros. Agora o aplicativo usa um **Verde Menta**, **Rosa Pastel**, **Azul Bebê** e **Lavanda**.
- **Contraste:** Ajustamos a cor do texto dos botões para um cinza escuro neutro (`text_dark`), garantindo legibilidade sobre as cores claras.
- **Fundo:** A tela de Splash agora usa um fundo `Off-White` quase branco, tornando a inicialização muito mais leve.

## Como Testar
1. Feche o aplicativo completamente e abra-o novamente.
2. Você verá a nova tela de **Splash** com o título "Cadastro de Endereço".
3. Aguarde 3 segundos e o app abrirá a tela inicial.

1. Abra o aplicativo e clique em **Ver Endereços Salvos**.
2. Verifique se a lista carrega os dados que você já cadastrou.
3. Tente excluir um endereço clicando no ícone vermelho da lixeira.
4. Cadastre um novo endereço e volte na lista para ver se ele apareceu no topo.

> [!IMPORTANT]
> A funcionalidade de exclusão utiliza o campo `id_endereco` como referência. Certifique-se de que sua tabela MySQL possui essa chave primária configurada corretamente.
