package home.amity.yourgrocerylist;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class CustomAdapter extends RecyclerView.Adapter<CustomAdapter.myViewHolder> {

    ArrayList list;

    public CustomAdapter(ArrayList list ) {
        this.list = list;
    }

    @NonNull
    @Override
    public myViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull myViewHolder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 0;
    }

    public class myViewHolder extends RecyclerView.ViewHolder{
        TextView recyclerViewText;
        Button recyclerViewButton;

        public myViewHolder(@NonNull View itemView) {
            super(itemView);
            recyclerViewText = itemView.findViewById(R.id.recyclerViewText);
            recyclerViewButton = itemView.findViewById(R.id.recyclerViewButton);
        }
    }
}
