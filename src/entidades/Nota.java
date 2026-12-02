package entidades;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.format.TextStyle;
import java.util.Locale;


public class Nota {

    private String nome ;
    private LocalDate data ;
    private LocalTime hora ;
    private static final DateTimeFormatter FORMATO_MES_BR = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter FORMATO_HORA =  DateTimeFormatter.ofPattern("HH:mm") ;
    private static final Locale local = Locale.of("pt" , "BR") ;
    private Path diretorio ;
    private Path arquivo ;
    private static final  DateTimeFormatter formatoCompleto = DateTimeFormatter
            .ofLocalizedDate(FormatStyle.FULL).withLocale(local) ;


    public Nota() {
        this.data = LocalDate.now() ;
        this.hora = LocalTime.now() ;
        criarNome();
        this.diretorio = Paths.get("C:\\notas-diarias-programa\\"+getMes()) ;
        this.arquivo = diretorio.resolve(getNome());
        criarArquivo();
    }

    // métodos
    private void criarNome(){
        this.nome = data.format(FORMATO_MES_BR).concat(".txt");
    }


    private void criarArquivo(){
        try {
            if(!Files.exists(diretorio)){
                Files.createDirectories(diretorio) ;
            }
            if(!Files.exists(arquivo)){
                Files.createFile(arquivo);
                Files.writeString(arquivo , LocalDate.now().format(formatoCompleto) + "\n\n");            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String getMes(){
        return data.getMonth()
                .getDisplayName(TextStyle.FULL, local)
                .toUpperCase(local);
    }

    public void adicionarNota(String anotacao){

        String horarioAnotacao = "[" + LocalTime.now().format(FORMATO_HORA)  +"] - " ;

        try {
            Files.writeString(arquivo , horarioAnotacao +  anotacao + System.lineSeparator()
            ,StandardCharsets.UTF_8 , StandardOpenOption.APPEND) ;

        }catch (IOException e){
            throw new RuntimeException(e);
        }

    }

    // getters e setters

    public String getNome() {
        return nome;
    }

    public LocalDate getData() {
        return data;
    }

    public LocalTime getHora() {
        return hora;
    }




}
