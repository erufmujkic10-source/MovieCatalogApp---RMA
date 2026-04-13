package com.example.moviecatalogapp;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class DetailsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        Movie m = (Movie) getIntent().getSerializableExtra("movie");
        if (m != null) {
            ((ImageView) findViewById(R.id.detailImage)).setImageResource(m.getImageResId());
            ((TextView) findViewById(R.id.detailTitle)).setText(m.getTitle());
            ((TextView) findViewById(R.id.detailGenre)).setText(m.getGenre());
            ((TextView) findViewById(R.id.detailDescription)).setText(m.getDescription());
            ((RatingBar) findViewById(R.id.detailRating)).setRating(m.getRating() / 2);

            RecyclerView rv = findViewById(R.id.actorsRecyclerView);
            rv.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
            rv.setAdapter(new ActorAdapter(m.getActors()));
        }
    }
}