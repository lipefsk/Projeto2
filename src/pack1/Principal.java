package pack1;

import java.time.LocalDate;
import java.time.Period;

public class Principal {

    public static void main(String[] args) {

        calcularIdade(10, 4, 2000);
    }

    public static void calcularIdade(int dia, int mes, int ano) {

        if (mes < 1 || mes > 12) {
            System.out.println("Mês inválido!");
            return;
        }

        int diasNoMes = 31;

        switch (mes) {
            case 4: case 6: case 9: case 11:
                diasNoMes = 30;
                break;

            case 2:
                if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
                    diasNoMes = 29;
                } else {
                    diasNoMes = 28;
                }
                break;
        }

        if (dia < 1 || dia > diasNoMes) {
            System.out.println("Dia inválido para o mês informado!");
            return;
        }

        try {
            LocalDate hoje = LocalDate.now();
            LocalDate nascimento = LocalDate.of(ano, mes, dia);

            if (nascimento.isAfter(hoje)) {
                System.out.println("Data inválida: está no futuro.");
                return;
            }

            Period idade = Period.between(nascimento, hoje);

            System.out.println(
                "Idade "
                + idade.getYears() + " ano(s), "
                + idade.getMonths() + " mês(es), "
                + idade.getDays() + " dia(s)"
            );

        } catch (Exception e) {
            System.out.println("Data inválida!");
        }
    }
}