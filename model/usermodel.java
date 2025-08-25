class Usermodel {
  constructor() {
    this.users = [
      { id:1, name: "maria", email: "maria@email.com"},
    {id:2, name: "joao", email: "joao@email.com"}
    ];
  }
}

getAll() {
  console.log("model: buscando todos os usuarios...");
  return this.users;
}
}
module.exports = Usermodel;