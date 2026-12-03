package sonora;

public interface Cronometravel {
    int getDuracaoSegundos();

    default String getDuracaoFormatada() {
        int total = getDuracaoSegundos();
        int minutos = total / 60;
        int segundos = total % 60;
        return minutos + (segundos < 10 ? ":0" : ":") + segundos;
    }
}
