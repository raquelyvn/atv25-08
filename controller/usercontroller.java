const Usermodel = require('../model/usermodel');

class Usercontroller {
  constructor() {
    this.model = new Usermodel();
  }
}

getUsers() {
  console.log("controller: recebendo requisição para listar usuários.");
  const users = this.model.getAll();
  console.log("controller: recebeudados do model. Preparando resposta.");
  return users;
}

module.exports = Usercontroller;