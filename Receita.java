import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
public class Receita {
    public static void main(String [] args) throws IOException
    {
        if(args.length == 0)
            {
                System.out.println("\u001B[91mInforme o nome da receita, exemplo: java Receita.java 'Nome da Receita', programa encerrado!\u001B[0m");
                return;
            }

        FileWriter arquivo = new FileWriter(args[0]+".txt");

        Scanner leia = new Scanner(System.in);

        System.out.println("Quais ingredientes serão utilizados?");
        String[] ingredientes = new String[20];
        for(int i = 0;true;i++)
            {
                ingredientes[i] = leia.nextLine();
                if(ingredientes[i].isBlank())
                    {
                        break;
                    }
            }

        System.out.println("Diga as etapas da receita: ");
        String[] etapas = new String[20];
        for(int i = 0;true;i++)
            {
                etapas[i] = leia.nextLine();
                if(etapas[i].isBlank())
                    {
                        break;
                    }
            }
            leia.close();

        System.out.println("\u001B[92mUm arquivo txt foi criado com sua receita, obrigado! :)\u001B[0m");

        arquivo.write("======== "+args[0]+" ========\n");
        
        arquivo.write("---Ingredientes necessários---\n");
        for (String ing : ingredientes) 
        {
            if(ing != null)
                {
                    if(!ing.isBlank())
                        {
                            arquivo.write(ing+"\n");
                        }
                }
        }

        arquivo.write("---Etapas---\n");
        byte cont = 1;
        for(String passos : etapas)
            {
                if(passos != null)
                    {
                        if(!passos.isBlank())
                        {
                            arquivo.write("Passo "+cont+":\n");
                            arquivo.write(passos+"\n\n");
                            cont++;
                        }
                    }
            }
        
        arquivo.close();
        
    }
    
}
