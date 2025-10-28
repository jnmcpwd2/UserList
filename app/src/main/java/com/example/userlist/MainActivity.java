package com.example.userlist;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Button;

import java.util.ArrayList;
import java.util.List;


public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private boolean isGrid = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.usersRecyclerView);
        Button switchButton = findViewById(R.id.switchLayoutButton);

        List<User> users = new ArrayList<>();
        users.add(new User("Jan", "Kowalski", R.drawable.ic_user1));
        users.add(new User("Anna", "Nowak", R.drawable.ic_user2));
        users.add(new User("Piotr", "Zieliński", R.drawable.ic_user3));
        users.add(new User("Karolina", "Mazur", R.drawable.ic_user1));
        users.add(new User("Tomasz", "Lewandowski", R.drawable.ic_user2));
        users.add(new User("Maria", "Wójcik", R.drawable.ic_user3));

        UserAdapter adapter = new UserAdapter(users);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        switchButton.setOnClickListener(v -> {
            if (isGrid) {
                recyclerView.setLayoutManager(new LinearLayoutManager(this));
                switchButton.setText("Tryb siatki");
            } else {
                recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
                switchButton.setText("Tryb listy");
            }
            isGrid = !isGrid;
        });
    }
}
