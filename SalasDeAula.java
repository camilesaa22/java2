import java.util.ArrayList;

public class SalasDeAula extends Sistema implements Reserva {
    protected int capacidade;
    protected String bloco;
    ArrayList<String> horarios = ("MAB", "MCD", "MEF", "TAB", "TCD", "TEF", "NAB", "NCD").;


    public SalasDeAula(int capacidade, String bloco, String horario) {
        super(horario);
        capacidade = this.capacidade;
        for (int i = 0; i < 8; i++){
           horarios.add(this.horario);
        }
    }

    @Override
    public void agendar() {

        for (String horario: horarios){


            if (horarios.get(horario).equals)
            horarios.add(horario);

        }
        for (int j = 0; j < 8; j++){


            if (horarios.contains()){

                System.out.println("Agendamento aprovado");
            } else{
                System.out.println("Impossível agendar");
            }

        }

    }
}
