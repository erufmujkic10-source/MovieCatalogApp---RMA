package com.example.moviecatalogapp;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ActorAdapter extends RecyclerView.Adapter<ActorAdapter.ViewHolder> {
    private List<Actor> actors;
    public ActorAdapter(List<Actor> actors) { this.actors = actors; }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_actor, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int p) {
        Actor a = actors.get(p);
        h.n.setText(a.getName());
        h.i.setImageResource(a.getImageResId());
    }

    @Override
    public int getItemCount() { return actors.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView n; ImageView i;
        public ViewHolder(View v) {
            super(v);
            n = v.findViewById(R.id.actorName);
            i = v.findViewById(R.id.actorImage);
        }
    }
}