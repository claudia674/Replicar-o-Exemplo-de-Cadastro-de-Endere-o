# Plano de Implementação - Tela de Splash (Splash Screen)

Este plano descreve a criação de uma tela inicial de carregamento (Splash Screen) para o aplicativo, proporcionando uma transição profissional ao iniciar o app.

## Revisão do Usuário Necessária

> [!NOTE]
> A tela de Splash será exibida por 3 segundos. Utilizaremos o logo padrão do Android (`ic_launcher`) como placeholder, mas você poderá substituí-lo por sua própria imagem depois.

## Alterações Propostas

### 1. Layout da Splash
Criar uma interface simples e limpa para o carregamento.

#### [NEW] [activity_splash.xml](file:///C:/Users/claudia32967876/AndroidStudioProjects/CadastroEndereco/app/src/main/res/layout/activity_splash.xml)
- Exibir o ícone do aplicativo centralizado.
- Exibir o nome do aplicativo ou uma mensagem de "Carregando...".

---

### 2. Classe da Splash
Implementar a lógica de espera e transição.

#### [NEW] [SplashActivity.java](file:///C:/Users/claudia32967876/AndroidStudioProjects/CadastroEndereco/app/src/main/java/com/example/cadastroendereco/SplashActivity.java)
- Usar um `Handler` para aguardar 3000ms (3 segundos).
- Iniciar a `CadastroActivity` e encerrar a Splash (`finish()`) para que o usuário não volte para ela ao clicar no botão "voltar" do celular.

---

### 3. Configuração do Manifesto
Definir a Splash como a tela de entrada oficial.

#### [MODIFY] [AndroidManifest.xml](file:///C:/Users/claudia32967876/AndroidStudioProjects/CadastroEndereco/app/src/main/AndroidManifest.xml)
- Mover o `intent-filter` (MAIN/LAUNCHER) da `CadastroActivity` para a `SplashActivity`.
- Definir `CadastroActivity` como `exported="false"` (opcional, por segurança).

## Plano de Verificação

### Verificação Manual
1. Iniciar o aplicativo.
2. Observar a tela de Splash por 3 segundos.
3. Verificar se o aplicativo navega automaticamente para a tela de Cadastro inicial.
