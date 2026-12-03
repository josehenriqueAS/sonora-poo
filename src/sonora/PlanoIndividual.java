package sonora;

/*
 * Depois da generalização, esta classe não precisa de membros próprios:
 * o preço e o cálculo da mensalidade são herdados de PlanoPago.
 * A classe é mantida para representar o tipo concreto de plano individual.
 */
public class PlanoIndividual extends PlanoPago {

    public PlanoIndividual(double precoMensal) {
        super("Individual", 1, precoMensal);
    }
}
