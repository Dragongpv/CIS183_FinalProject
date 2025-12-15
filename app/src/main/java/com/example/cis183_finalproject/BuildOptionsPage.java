package com.example.cis183_finalproject;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class BuildOptionsPage extends AppCompatActivity {

    Button btn_j_userBuilds;
    Button btn_j_allBuilds;
    Button btn_j_newBuild;
    ListView ls_j_buildList;
    DatabaseHelper db;
    String loggedUser;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_build_options_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btn_j_userBuilds = findViewById(R.id.btn_v_buildOptions_userBuilds);
        btn_j_allBuilds = findViewById(R.id.btn_v_buildOptions_allBuilds);
        btn_j_newBuild = findViewById(R.id.btn_v_buildOptions_newBuild);
        ls_j_buildList = findViewById(R.id.ls_v_buildOptions_buildsList);

        loggedUser = DatabaseHelper.loggedUsername;
        db = new DatabaseHelper(this);

        btn_j_newBuild.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                //here will take me to the build creating page
                startActivity(new Intent(BuildOptionsPage.this, NewBuildPage.class));

            }
        });

        btn_j_userBuilds.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                //here will call a SQL statement that will pull builds that match with the logged in users username
                //it will then fill the listview

                Log.d("BUILDS", "Loading builds for user: " + DatabaseHelper.loggedUsername);
                ArrayList<Build> builds = db.getBuildsForUser(DatabaseHelper.loggedUsername);
                BuildInfoAdapter adapter = new BuildInfoAdapter(BuildOptionsPage.this, builds, db);

                ls_j_buildList.setAdapter(adapter);


            }
        });

        btn_j_allBuilds.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                //here will just pull all builds and then fill the listview
                ArrayList<Build> builds = db.getAllBuilds();
                BuildInfoAdapter adapter = new BuildInfoAdapter(BuildOptionsPage.this, builds, db);

                ls_j_buildList.setAdapter(adapter);
            }
        });

        ls_j_buildList.setOnItemLongClickListener((parent, view, position, id) -> {
            // Get the build that was long-clicked
            Build selectedBuild = (Build) parent.getItemAtPosition(position);

            // Check if it belongs to the logged-in user
            if (selectedBuild.bUsername.equals(loggedUser)) {
                // Delete from database
                db.deleteBuildById(selectedBuild.buildId);

                // Remove from the ListView
                ArrayList<Build> currentBuilds = new ArrayList<>();
                for (int i = 0; i < ls_j_buildList.getAdapter().getCount(); i++) {
                    currentBuilds.add((Build) ls_j_buildList.getAdapter().getItem(i));
                }
                currentBuilds.remove(position);

                // Update the adapter
                BuildInfoAdapter adapter = new BuildInfoAdapter(BuildOptionsPage.this, currentBuilds, db);
                ls_j_buildList.setAdapter(adapter);

                Log.d("BUILDS", "Deleted build: " + selectedBuild.name);
            }
            else
            {
                Log.d("BUILDS", "Cannot delete build: not owned by logged-in user");
            }

            return true; // true = we handled the long click
        });

        ls_j_buildList.setOnItemClickListener((parent, view, position, id) -> {
            Build selectedBuild = (Build) parent.getItemAtPosition(position);

            // Only allow editing if the build belongs to the logged-in user
            if (selectedBuild.bUsername.equals(loggedUser))
            {
                // Create Intent to open NewBuildPage
                Intent intent = new Intent(BuildOptionsPage.this, NewBuildPage.class);
                intent.putExtra("buildId", selectedBuild.buildId); // pass the buildId
                startActivity(intent);
            }
        });


    }


}