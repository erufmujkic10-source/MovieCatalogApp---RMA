package com.example.moviecatalogapp;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView rv = findViewById(R.id.mainRecyclerView);


        rv.setLayoutManager(new GridLayoutManager(this, 2));

        List<Movie> movies = new ArrayList<>();


        movies.add(new Movie("The Dark Knight", "Akcija", 9.5f,
                "Batman se suočava sa Jokerom u borbi za dušu Gothama.",
                R.drawable.tdk,
                postaviGarnituru("Christian Bale", "Heath Ledger", "Gary Oldman", "Morgan Freeman", "Cillian Murphy")));


        movies.add(new Movie("Inception", "Sci-Fi", 8.8f, "Lopov koji prodire u snove dobija zadatak da usadi ideju.", R.drawable.inception,
                postaviGarnituru("Leonardo DiCaprio", "Joseph Gordon-Levitt", "Elliot Page", "Tom Hardy", "Ken Watanabe")));


        movies.add(new Movie("The Godfather", "Krimi", 9.2f, "Saga o moćnoj mafijaškoj porodici Corleone.", R.drawable.thegodfather,
                postaviGarnituru("Marlon Brando", "Al Pacino", "James Caan", "Robert Duvall", "Diane Keaton")));


        movies.add(new Movie("Pulp Fiction", "Drama", 8.9f, "Isprepletene priče o kriminalcima u Los Anđelesu.", R.drawable.pulpfiction,
                postaviGarnituru("John Travolta", "Samuel L. Jackson", "Uma Thurman", "Bruce Willis", "Harvey Keitel")));


        movies.add(new Movie("The Matrix", "Akcija", 8.7f, "Haker otkriva da je svet oko njega kompjuterska simulacija.", R.drawable.matrix,
                postaviGarnituru("Keanu Reeves", "Laurence Fishburne", "Carrie-Anne Moss", "Hugo Weaving", "Joe Pantoliano")));


        movies.add(new Movie("Gladiator", "Povijesni", 8.5f, "Rimski general traži osvetu protiv korumpiranog cara.", R.drawable.gladiator,
                postaviGarnituru("Russell Crowe", "Joaquin Phoenix", "Connie Nielsen", "Richard Harris", "Djimon Hounsou")));


        movies.add(new Movie("Interstellar", "Sci-Fi", 8.6f, "Tim istraživača putuje kroz crvotočinu u svemiru.", R.drawable.interstellar,
                postaviGarnituru("Matthew McConaughey", "Anne Hathaway", "Jessica Chastain", "Michael Caine", "Matt Damon")));


        movies.add(new Movie("Fight Club", "Drama", 8.8f, "Nezadovoljni radnik i prodavac sapuna osnivaju tajni klub.", R.drawable.fightclub,
                postaviGarnituru("Brad Pitt", "Edward Norton", "Helena Bonham Carter", "Jared Leto", "Meat Loaf")));


        movies.add(new Movie("Seven", "Triler", 8.6f, "Dva detektiva jure serijskog ubicu koji koristi 7 smrtnih grehova.", R.drawable.seven,
                postaviGarnituru("Brad Pitt", "Morgan Freeman", "Gwyneth Paltrow", "Kevin Spacey", "John C. McGinley")));


        movies.add(new Movie("The Silence of the Lambs", "Horor", 8.6f, "Mlada agentkinja FBI traži pomoć od kanibala doktora.", R.drawable.tstl,
                postaviGarnituru("Jodie Foster", "Anthony Hopkins", "Scott Glenn", "Ted Levine", "Anthony Heald")));


        movies.add(new Movie("Saving Private Ryan", "Ratni", 8.6f, "Grupa vojnika kreće u misiju spašavanja jednog čoveka.", R.drawable.spr,
                postaviGarnituru("Tom Hanks", "Matt Damon", "Tom Sizemore", "Edward Burns", "Vin Diesel")));


        movies.add(new Movie("The Green Mile", "Drama", 8.6f, "Čuvari u zatvoru svedoče natprirodnim moćima jednog zatvorenika.", R.drawable.greenmile,
                postaviGarnituru("Tom Hanks", "Michael Clarke Duncan", "David Morse", "Sam Rockwell", "Bonnie Hunt")));


        movies.add(new Movie("Parasite", "Triler", 8.5f, "Siromašna porodica se polako infiltrira u dom bogate porodice.", R.drawable.parasite,
                postaviGarnituru("Song Kang-ho", "Lee Sun-kyun", "Cho Yeo-jeong", "Choi Woo-shik", "Park So-dam")));


        movies.add(new Movie("Joker", "Drama", 8.4f, "Prikaz mentalnog propadanja propalog komičara Artura Fleka.", R.drawable.joker,
                postaviGarnituru("Joaquin Phoenix", "Robert De Niro", "Zazie Beetz", "Frances Conroy", "Brett Cullen")));


        movies.add(new Movie("The Departed", "Krimi", 8.5f, "Policajac na tajnom zadatku i krtica pokušavaju se otkriti.", R.drawable.departed,
                postaviGarnituru("Leonardo DiCaprio", "Matt Damon", "Jack Nicholson", "Mark Wahlberg", "Alec Baldwin")));


        movies.add(new Movie("Django Unchained", "Vestern", 8.4f, "Oslobođeni rob kreće u potragu za svojom ženom.", R.drawable.django,
                postaviGarnituru("Jamie Foxx", "Christoph Waltz", "Leonardo DiCaprio", "Kerry Washington", "Samuel L. Jackson")));


        movies.add(new Movie("The Prestige", "Misterija", 8.5f, "Rivalstvo dva mađioničara dovodi do opsesije i tragedije.", R.drawable.pestige,
                postaviGarnituru("Hugh Jackman", "Christian Bale", "Michael Caine", "Scarlett Johansson", "Rebecca Hall")));


        movies.add(new Movie("Whiplash", "Muzički", 8.5f, "Mladi bubnjar pokušava da dostigne savršenstvo uz surovog učitelja.", R.drawable.whiplash,
                postaviGarnituru("Miles Teller", "J.K. Simmons", "Paul Reiser", "Melissa Benoist", "Austin Stowell")));


        movies.add(new Movie("Leon: The Professional", "Krimi", 8.5f, "Profesionalni ubica preuzima brigu o mladoj devojčici.", R.drawable.leon,
                postaviGarnituru("Jean Reno", "Natalie Portman", "Gary Oldman", "Danny Aiello", "Peter Appel")));


        movies.add(new Movie("Avengers: Endgame", "Akcija", 8.4f, "Osvetnici se okupljaju poslednji put da vrate red u svemir.", R.drawable.avengers,
                postaviGarnituru("Robert Downey Jr.", "Chris Evans", "Mark Ruffalo", "Chris Hemsworth", "Scarlett Johansson")));

        rv.setAdapter(new MovieAdapter(movies, m -> {
            Intent i = new Intent(MainActivity.this, DetailsActivity.class);
            i.putExtra("movie", m);
            startActivity(i);
        }));
    }

    private List<Actor> postaviGarnituru(String g1, String g2, String g3, String g4, String g5) {
        List<Actor> lista = new ArrayList<>();
        lista.add(new Actor(g1, android.R.drawable.ic_menu_myplaces));
        lista.add(new Actor(g2, android.R.drawable.ic_menu_myplaces));
        lista.add(new Actor(g3, android.R.drawable.ic_menu_myplaces));
        lista.add(new Actor(g4, android.R.drawable.ic_menu_myplaces));
        lista.add(new Actor(g5, android.R.drawable.ic_menu_myplaces));
        return lista;
    }
}