package projeto_LPA.pooModificacoes;

class ObjetoAnimal {
    public static void main(String[] args) {
        ImplementandoConceitos Animal = new ImplementandoConceitos();

        Animal.setNome("Bolt");
        Animal.setRaca("Labrador");
        Animal.setCor("Marrom");
        Animal.setPorte("Médio");
        Animal.setPeso("25kg");
        
        System.out.println("-----ANIMAL-----");
        System.out.println();
        System.out.println("Nome: " + Animal.getNome());
        System.out.println("Raça: " + Animal.getRaca());
        System.out.println("Cor: " + Animal.getCor());
        System.out.println("Porte: " + Animal.getPorte());
        System.out.println("Peso: " + Animal.getPorte());
    }
}
