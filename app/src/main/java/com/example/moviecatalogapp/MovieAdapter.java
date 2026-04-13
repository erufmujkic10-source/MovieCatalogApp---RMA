package com.example.moviecatalogapp;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.ViewHolder> {
    private List<Movie> movies;
    private OnItemClickListener listener;

    public interface OnItemClickListener { void onItemClick(Movie movie); }

    public MovieAdapter(List<Movie> movies, OnItemClickListener listener) {
        this.movies = movies;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_movie, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int p) {
        Movie m = movies.get(p);
        h.t.setText(m.getTitle());
        h.g.setText(m.getGenre());
        h.r.setRating(m.getRating() / 2);
        h.i.setImageResource(m.getImageResId());
        h.itemView.setOnClickListener(v -> listener.onItemClick(m));
    }

    @Override
    public int getItemCount() { return movies.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView t, g; RatingBar r; ImageView i;
        public ViewHolder(View v) {
            super(v);
            t = v.findViewById(R.id.movieTitle);
            g = v.findViewById(R.id.movieGenre);
            r = v.findViewById(R.id.movieRating);
            i = v.findViewById(R.id.moviePoster);
        }
    }
}