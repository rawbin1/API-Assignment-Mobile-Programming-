package com.example.apiassignment;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class PostAdapter extends ArrayAdapter<Post> {

    public PostAdapter(@NonNull Context context, @NonNull List<Post> objects) {
        super(context, 0, objects);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_post, parent, false);
        }

        Post post = getItem(position);

        TextView tvTitle = convertView.findViewById(R.id.tvPostTitle);
        TextView tvBody = convertView.findViewById(R.id.tvPostBody);
        TextView tvMeta = convertView.findViewById(R.id.tvPostMeta);

        if (post != null) {
            tvTitle.setText(post.getTitle());
            tvBody.setText(post.getBody());
            tvMeta.setText("#" + post.getId() + " • User " + post.getUserId());
        }

        return convertView;
    }
}
