package desafioJantar;

public class Pessoa {
	String nome;
 double peso;

Pessoa(String nome, double peso){
	this.peso = peso;
	this.nome = nome;
	}
void comer(Comida comida) {
if(comida != null) {
	this.peso+= comida.peso;
}}
 String apresentar(){
	 return "Ola eu sou" + nome + "e peso"+ peso + "kgs";

}}

