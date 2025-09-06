package com.example.airsecureagent.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.airsecureagent.R;
import com.example.airsecureagent.model.Passenger;

import java.util.List;

public class PassengerAdapter extends RecyclerView.Adapter<PassengerAdapter.PassengerViewHolder> {

    private Context context;
    private List<Passenger> passengers;
    private OnPassengerClickListener clickListener;

    public interface OnPassengerClickListener {
        void onPassengerClick(Passenger passenger);
        void onDeleteClick(Passenger passenger);
    }

    public PassengerAdapter(Context context, List<Passenger> passengers) {
        this.context = context;
        this.passengers = passengers;
    }

    public void setOnPassengerClickListener(OnPassengerClickListener listener) {
        this.clickListener = listener;
    }

    @NonNull
    @Override
    public PassengerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_passenger, parent, false);
        return new PassengerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PassengerViewHolder holder, int position) {
        Passenger passenger = passengers.get(position);
        holder.bind(passenger);
    }

    @Override
    public int getItemCount() {
        return passengers.size();
    }

    public void updatePassengers(List<Passenger> newPassengers) {
        this.passengers = newPassengers;
        notifyDataSetChanged();
    }

    class PassengerViewHolder extends RecyclerView.ViewHolder {
        private ImageView iconBiometric;
        private TextView textTipoDato;
        private TextView textPaisOrigen;
        private TextView textTiempoRespuesta;
        private TextView textResultado;
        private TextView textFecha;
        private ImageView iconDelete;

        public PassengerViewHolder(@NonNull View itemView) {
            super(itemView);
            iconBiometric = itemView.findViewById(R.id.iconBiometric);
            textTipoDato = itemView.findViewById(R.id.textTipoDato);
            textPaisOrigen = itemView.findViewById(R.id.textPaisOrigen);
            textTiempoRespuesta = itemView.findViewById(R.id.textTiempoRespuesta);
            textResultado = itemView.findViewById(R.id.textResultado);
            textFecha = itemView.findViewById(R.id.textFecha);
            iconDelete = itemView.findViewById(R.id.iconDelete);
        }

        public void bind(Passenger passenger) {
            // Set biometric type icon
            setBiometricIcon(passenger.getTipoDato());

            // Set texts with new fields
            textTipoDato.setText(passenger.getTipoDato());
            textPaisOrigen.setText(passenger.getPaisOrigen());
            textTiempoRespuesta.setText(String.format("%.1f s", passenger.getTiempoRespuesta()));
            textResultado.setText(passenger.getResultado());
            textFecha.setText(passenger.getFormattedDate());

            // Set result color
            setResultColor(passenger.getResultado());

            // Set click listeners
            itemView.setOnClickListener(v -> {
                if (clickListener != null) {
                    clickListener.onPassengerClick(passenger);
                }
            });

            iconDelete.setOnClickListener(v -> {
                if (clickListener != null) {
                    clickListener.onDeleteClick(passenger);
                }
            });
        }

        private void setBiometricIcon(String tipoDato) {
            int iconResource;
            int tintColor;

            switch (tipoDato) {
                case Passenger.TIPO_HUELLA:
                    iconResource = android.R.drawable.ic_secure;
                    tintColor = context.getResources().getColor(R.color.accent_blue, null);
                    break;
                case Passenger.TIPO_IRIS:
                    iconResource = android.R.drawable.ic_menu_view;
                    tintColor = context.getResources().getColor(R.color.accent_green, null);
                    break;
                case Passenger.TIPO_PASAPORTE:
                    iconResource = android.R.drawable.ic_menu_agenda;
                    tintColor = context.getResources().getColor(R.color.accent_orange, null);
                    break;
                default:
                    iconResource = android.R.drawable.ic_menu_info_details;
                    tintColor = context.getResources().getColor(R.color.text_secondary, null);
                    break;
            }

            iconBiometric.setImageResource(iconResource);
            iconBiometric.setColorFilter(tintColor);
        }

        private void setResultColor(String resultado) {
            int color;

            switch (resultado) {
                case Passenger.RESULTADO_EXITO:
                    color = context.getResources().getColor(R.color.success_green, null);
                    break;
                case Passenger.RESULTADO_ERROR:
                    color = context.getResources().getColor(R.color.error_red, null);
                    break;
                case Passenger.RESULTADO_TIMEOUT:
                    color = context.getResources().getColor(R.color.timeout_orange, null);
                    break;
                default:
                    color = context.getResources().getColor(R.color.text_secondary, null);
                    break;
            }

            textResultado.setTextColor(color);
        }
    }
}
