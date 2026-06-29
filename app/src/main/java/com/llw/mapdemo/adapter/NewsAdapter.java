package com.llw.mapdemo.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.bumptech.glide.Glide;
import com.llw.mapdemo.databinding.ItemNewsBinding;
import com.llw.mapdemo.entity.NewsBeen;
import java.util.List;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class NewsAdapter extends RecyclerView.Adapter<NewsAdapter.MyViewHolder> {
    ItemNewsBinding itemBinding;

    private Context context;
    private List<NewsBeen> examBeens;
    private OnItemClickListener onItemClickListener;

    public NewsAdapter(Context context, List<NewsBeen> examBeens, OnItemClickListener onItemClickListener) {
        this.context = context;
        this.examBeens = examBeens;
        this.onItemClickListener = onItemClickListener;
    }

    public interface OnItemClickListener {
        void onItemClicked(int postion);
    }

    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {


        itemBinding = ItemNewsBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);


        MyViewHolder holder = new MyViewHolder(itemBinding);

        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        Glide.with(context).load(examBeens.get(position).getThumbnail_pic_s()).into(holder.itemErrorQuestionBinding.ivImage);
        holder.itemErrorQuestionBinding.tvTitle.setText(examBeens.get(position).getTitle());
        holder.itemErrorQuestionBinding.tvTime.setText(examBeens.get(position).getDate());
        holder.itemErrorQuestionBinding.llAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onItemClickListener.onItemClicked(position);
            }
        });
    }


    @Override
    public int getItemCount() {
        return examBeens.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder {

        private ItemNewsBinding itemErrorQuestionBinding;

        public MyViewHolder(ItemNewsBinding itemErrorQuestionBinding) {
            super(itemErrorQuestionBinding.getRoot());
            this.itemErrorQuestionBinding = itemErrorQuestionBinding;
        }
    }

}
