package classe;

public class AreaCirc {
double raio;
static final double PI = 3.14;
//Aqui o PI chamando os modificadores static e final ele fica PI
//por convenção
// Definido como static ainda pode ser mudado mas o final define
//fixo o PI
AreaCirc(double raioInicial) {
	raio = raioInicial;
}
double area() {
	return PI * (raio * raio);
}
//Aqui o metodo pertence a classe e não a instancia
//static transforma o atributo de objeto e atributo de classe
static double area(double raio) {
	return PI * (raio*raio);
}}
