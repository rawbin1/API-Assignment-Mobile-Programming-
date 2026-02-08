package com.example.apiassignment;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.textfield.TextInputEditText;

import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etTitle, etBody, etUserId;
    private Button btnSubmit, btnViewPosts;
    private TextView tvResponse;
    private RequestQueue requestQueue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etTitle = findViewById(R.id.etTitle);
        etBody = findViewById(R.id.etBody);
        etUserId = findViewById(R.id.etUserId);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnViewPosts = findViewById(R.id.btnViewPosts);
        tvResponse = findViewById(R.id.tvResponse);

        requestQueue = Volley.newRequestQueue(this);

        btnSubmit.setOnClickListener(v -> submitPost());
        btnViewPosts.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ViewPostsActivity.class);
            startActivity(intent);
        });
    }

    private void submitPost() {
        String title = etTitle.getText().toString().trim();
        String body = etBody.getText().toString().trim();
        String userIdStr = etUserId.getText().toString().trim();

        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(body) || TextUtils.isEmpty(userIdStr)) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int userId;
        try {
            userId = Integer.parseInt(userIdStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid User ID", Toast.LENGTH_SHORT).show();
            return;
        }

        JSONObject postData = new JSONObject();
        try {
            postData.put("title", title);
            postData.put("body", body);
            postData.put("userId", userId);
        } catch (JSONException e) {
            e.printStackTrace();
        }

        String url = "https://jsonplaceholder.typicode.com/posts";

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, url, postData,
                response -> {
                    tvResponse.setText("Success!\n\n" + response.toString());
                    Toast.makeText(MainActivity.this, "Post Created!", Toast.LENGTH_SHORT).show();
                },
                error -> {
                    tvResponse.setText("Error: " + error.getMessage());
                    Toast.makeText(MainActivity.this, "Request Failed", Toast.LENGTH_SHORT).show();
                });

        requestQueue.add(jsonObjectRequest);
    }
}