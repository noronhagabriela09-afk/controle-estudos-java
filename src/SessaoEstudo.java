public class SessaoEstudo {
    private String tema;
    private String data;
    private int minutos;
    private String anotacao;

    public SessaoEstudo(String tema, String data, int minutos, String anotacao) {
        this.tema = tema;
        this.data = data;
        this.minutos = minutos;
        this.anotacao = anotacao;
    }

    @Override
    public String toString() {
        return data + " - " + tema + " (" + minutos + " min): " + anotacao;

    }

    public String getTema() {
        return tema;
    }

    public int getMinutos() {
            return minutos;
        }

    }








