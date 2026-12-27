package com.example.aplikasiseduhteh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class notif extends RecyclerView.Adapter<notif.ViewHolder> {
    private List<NotifModel> notifList;

    public notif(List<NotifModel> notifList) {
        this.notifList = notifList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_notifikasi, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        NotifModel dataNotif = notifList.get(position);
        holder.tvJudul.setText(dataNotif.getJudul());
        holder.tvPesan.setText(dataNotif.getPesan());

        // 1. Titik Tiga
        holder.btnMore.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(v.getContext(), holder.btnMore);
            popup.getMenu().add("Sematkan");
            popup.getMenu().add("Hapus");

            popup.setOnMenuItemClickListener(item -> {
                if (item.getTitle().equals("Hapus")) {
                    // Hapus dari list dan refresh tampilan
                    notifList.remove(holder.getAdapterPosition());
                    notifyItemRemoved(holder.getAdapterPosition());
                    notifyItemRangeChanged(holder.getAdapterPosition(), notifList.size());
                    Toast.makeText(v.getContext(), "Notifikasi dihapus", Toast.LENGTH_SHORT).show();
                } else if (item.getTitle().equals("Sematkan")) {
                    // Pindah ke paling atas
                    NotifModel pinned = notifList.remove(holder.getAdapterPosition());
                    notifList.add(0, pinned);
                    notifyDataSetChanged();
                    Toast.makeText(v.getContext(), "Berhasil disematkan", Toast.LENGTH_SHORT).show();
                }
                return true;
            });
            popup.show();
        });
    }

    @Override
    public int getItemCount() {
        return notifList != null ? notifList.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvJudul, tvPesan;
        ImageView ivIcon;
        ImageButton btnMore;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // Sesuaikan ID-nya dengan yang ada di XML terbaru
            tvJudul = itemView.findViewById(R.id.tv_notif_judul);
            tvPesan = itemView.findViewById(R.id.tv_notif_pesan);
            ivIcon = itemView.findViewById(R.id.iv_notif_icon);
            btnMore = itemView.findViewById(R.id.btn_more);
        }
    }
}