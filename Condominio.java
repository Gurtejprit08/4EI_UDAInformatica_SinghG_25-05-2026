package com.progettoudaui;
import java.io.*;
import java.util.ArrayList;

public class Condominio {
    private ArrayList<Appartamento> appartamenti;

    public Condominio() {
        appartamenti = new ArrayList<>();
    }

    private boolean control(int id){
        if(id < 0 || id >= appartamenti.size()){
            System.out.println("Indice non valido");
            return false;
        }
        return true;
    }

    public void insert(Appartamento a){
        appartamenti.add(a);
    }
    public void remove(int id){
        if(!control(id)) return;
        appartamenti.remove(id);

    }
    public void list(){
        for(Appartamento a : appartamenti){
            System.out.println(a);
        }
    }

    public void modify(int id) throws IOException {
        if(!control(id)) return;
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Inserisci elettricita:");
        double elettricita = Double.parseDouble(input.readLine());

        System.out.println("Inserisci gas:");
        double gas = Double.parseDouble(input.readLine());

        System.out.println("Inserisci acqua:");
        double acqua = Double.parseDouble(input.readLine());

        System.out.println("Inserisci teleriscaldamento:");
        double teleriscaldamento = Double.parseDouble(input.readLine());

        System.out.println("Inserisci telefonia:");
        double telefonia = Double.parseDouble(input.readLine());

        Appartamento a = appartamenti.get(id);

        a.setElettricita(elettricita);
        a.setGas(gas);
        a.setAcqua(acqua);
        a.setTeleriscaldamento(teleriscaldamento);
        a.setTelefonia(telefonia);

    }

    public void replace(Appartamento a,int id){
        if(!control(id)) return;
        appartamenti.set(id,a);
    }
    public void show(int id){
        if(!control(id)) return;
        System.out.println(appartamenti.get(id));
    }

    //salvare i dati nel file path
    public void write(String path){
        File file = new File(path);
        try{
            if(!file.exists()){
                file.createNewFile();
            }
            try(DataOutputStream dos = new DataOutputStream(new FileOutputStream(file))){
                for(Appartamento a : appartamenti){
                    dos.writeDouble(a.getElettricita());
                    dos.writeDouble(a.getGas());
                    dos.writeDouble(a.getAcqua());
                    dos.writeDouble(a.getTeleriscaldamento());
                    dos.writeDouble(a.getTelefonia());
                }
            }
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }

    public ArrayList<Appartamento> getAppartamenti() {
        return appartamenti;
    }

    //leggere i dati nel file
    public void read(String path){
        appartamenti.clear();
        File file = new File(path);
        try{
            if(!file.exists()){
                System.out.println("File non trovato");
                return;
            }
            try(DataInputStream reader = new DataInputStream(new FileInputStream(file))){
                while(reader.available() > 0){
                    double elettricita = reader.readDouble();
                    double gas = reader.readDouble();
                    double acqua = reader.readDouble();
                    double teleriscaldamento = reader.readDouble();
                    double telefonia = reader.readDouble();

                    Appartamento a = new Appartamento(
                            elettricita,
                            gas,
                            acqua,
                            teleriscaldamento,
                            telefonia
                    );
                    appartamenti.add(a);
                }
            }
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }

}
