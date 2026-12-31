package br.com.kakyz;

import java.util.Scanner;

import br.com.kakyz.infrastructure.database.SQLiteAplicativoRepository;
import br.com.kakyz.infrastructure.database.SQLiteConnectionFactory;
import br.com.kakyz.presentation.Menu;
import br.com.kakyz.repository.AplicativoRepository;
import br.com.kakyz.service.AplicativoService;

public class App {
    public static void main( String[] args ) {
        System.out.println(System.getProperty("user.dir"));
        SQLiteConnectionFactory sqLiteConnectionFactory = new SQLiteConnectionFactory();
        AplicativoRepository aplicativoRepository = new SQLiteAplicativoRepository(sqLiteConnectionFactory);
        AplicativoService aplicativoService = new AplicativoService(aplicativoRepository);

        Scanner entrada = new Scanner(System.in);
        Menu menu = new Menu(aplicativoService, entrada);


        menu.iniciar();
        entrada.close();
    
    }


}
