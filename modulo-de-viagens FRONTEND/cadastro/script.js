const formulario = document.querySelector('form');
const Inome = document.querySelector('.nome');
const Isenha = document.querySelector('.senha');
const Iemail = document.querySelector('.email');
const Itel = document.querySelector('.tel');

function cadastrar() {
  //metodo que vai acessar a API
  fetch('http://localhost:8080/usuarios', {
    headers: {
      Accept: 'application/json',
      'Content-Type': 'application/json',
    },
    method: 'POST',
    body: JSON.stringify({
      nome: Inome.value,
      senha: Isenha.value,
      email: Iemail.value,
      telefone: Itel.value
    }),
  })
    .then(function (res) {
      console.log(res);
    })
    .catch(function (res) {
      console.log(res);
    });
}

function limpar() {
  //limpando os campos depois de postar os dados
  Inome.value = '';
  Isenha.value = '';
  Iemail.value = '';
  Itel.value = '';
}

formulario.addEventListener('submit', function (event) {
  event.preventDefault();
  // utilizando a funcão cadastrar, nos registramos os dados no banco
  cadastrar();
  limpar();
});
