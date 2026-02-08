package com.example.apiassignment;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class ViewPostsActivity extends AppCompatActivity {

    private ListView lvPosts;
    private PostAdapter adapter;
    private List<Post> postList;
    private RequestQueue requestQueue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_posts);

        lvPosts = findViewById(R.id.lvPosts);
        postList = new ArrayList<>();
        adapter = new PostAdapter(this, postList);
        lvPosts.setAdapter(adapter);

        requestQueue = Volley.newRequestQueue(this);

        fetchPosts();

        lvPosts.setOnItemClickListener((parent, view, position, id) -> {
            Post post = postList.get(position);
            showPostDetails(post);
        });
    }

    private void fetchPosts() {
        String url = "https://jsonplaceholder.typicode.com/posts";

        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject jsonObject = response.getJSONObject(i);
                            int userId = jsonObject.getInt("userId");
                            int id = jsonObject.getInt("id");
                            String title = jsonObject.getString("title");
                            String body = jsonObject.getString("body");

                            postList.add(new Post(userId, id, title, body));
                        }
                        adapter.notifyDataSetChanged();
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(ViewPostsActivity.this, "Parsing Error", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast
                        .makeText(ViewPostsActivity.this, "Request Failed: " + error.getMessage(), Toast.LENGTH_SHORT)
                        .show());

        requestQueue.add(jsonArrayRequest);
    }

    private void showPostDetails(Post post) {
        new AlertDialog.Builder(this)
                .setTitle(post.getTitle())
                .setMessage(post.getBody() + "\n\nID: " + post.getId() + "\nUser ID: " + post.getUserId())
                .setPositiveButton("Close", null)
                .show();
    }
}
