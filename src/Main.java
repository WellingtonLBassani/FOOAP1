void main(){
    Bateria bateria = new Bateria(60, 4000);
    Celular celular = new Celular("Xiaomi","X4",bateria);

    celular.carregarCelular();
    celular.usarCelular(20);
    System.out.println(celular);

    //desafio melhorar o gastar bateria


}