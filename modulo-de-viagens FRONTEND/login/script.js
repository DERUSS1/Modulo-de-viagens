const Inome = document.querySelector('.nome');
const Isenha = document.querySelector('.senha');
const botaoEntrar = document.querySelector('button');

function logar() {
    // 1. Pega os valores digitados (.value) usando as variáveis corretas
    const nomeValor = Inome.value;
    const senhaValor = Isenha.value;

    console.log("2. Valores digitados -> Nome: " + nomeValor + " | Senha: " + senhaValor);

    // 2. Cria o objeto com os valores corretos para enviar ao back-end
    const dadosUsuario = {
        nome: nomeValor,
        senha: senhaValor
    };

    console.log("3. Função logar() foi chamada. Enviando dados para a API...");

    fetch('http://localhost:8080/usuarios/login', {
        method: 'POST',
        headers: {
            'Accept': 'application/json',
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(dadosUsuario)
    })
    .then(response => {
        console.log("4. Resposta recebida do servidor:", response);
        if (response.ok) {
            return response.json();
        } else {
            throw new Error("Usuário ou senha inválidos!");
        }
    })
    .then(usuario => {
        console.log("5. Login efetuado com sucesso para:", usuario.nome);
        
        // Redireciona para a pasta e arquivo desejados
        window.location.href = '../tela-inicial/index.html';
    })
    .catch(error => {
        console.error("6. Erro capturado no catch:", error);
        alert("Usuário ou senha inválidos!");
    });
}

if (botaoEntrar) {
  botaoEntrar.addEventListener('click', function (event) {
    event.preventDefault();
    console.log("1. Botão 'Entrar' foi clicado!");
    logar();
  });
} else {
  console.log("Aviso: Botão não foi encontrado pelo querySelector.");
}