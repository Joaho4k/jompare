package com.example.jompare;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.ArrayList;

public class CelularAdapter extends RecyclerView.Adapter<CelularAdapter.ViewHolder> {

    private List<Celular> lista;
    private List<Celular> listaCompleta;

    public interface OnItemClickListener{
        void onItemClick(Celular celular);
        void onItemLongClick(Celular celular);
    }

    private OnItemClickListener listener;

    public CelularAdapter(List<Celular> lista, OnItemClickListener listener){

        this.lista = lista;
        this.listener = listener;
        this.listaCompleta = new ArrayList<>(lista);

    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_celular,parent,false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,int position){

        Celular celular = lista.get(position);

        holder.marcaModelo.setText(celular.getMarca()+" "+celular.getModelo());
        holder.procesador.setText("Procesador: "+celular.getProcesador());
        holder.ram.setText("RAM: "+celular.getRam());
        holder.almacenamiento.setText("Almacenamiento: "+celular.getAlmacenamiento());

        holder.itemView.setOnClickListener(v ->
                listener.onItemClick(celular));

        holder.itemView.setOnLongClickListener(v ->{
            listener.onItemLongClick(celular);
            return true;
        });

    }

    @Override
    public int getItemCount(){
        return lista.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{

        TextView marcaModelo;
        TextView procesador;
        TextView ram;
        TextView almacenamiento;

        public ViewHolder(@NonNull View itemView){
            super(itemView);

            marcaModelo=itemView.findViewById(R.id.txtMarcaModelo);
            procesador=itemView.findViewById(R.id.txtProcesador);
            ram=itemView.findViewById(R.id.txtRam);
            almacenamiento=itemView.findViewById(R.id.txtAlmacenamiento);
        }
    }
    public void filtrar(String texto){

        lista.clear();

        if(texto.isEmpty()){

            lista.addAll(listaCompleta);

        }else{

            texto = texto.toLowerCase();

            for(Celular celular : listaCompleta){

                if(celular.getMarca().toLowerCase().contains(texto)
                        || celular.getModelo().toLowerCase().contains(texto)
                        || celular.getProcesador().toLowerCase().contains(texto)
                        || celular.getRam().toLowerCase().contains(texto)
                        || celular.getAlmacenamiento().toLowerCase().contains(texto)){

                    lista.add(celular);

                }

            }

        }

        notifyDataSetChanged();

    }
}