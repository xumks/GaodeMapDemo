package com.llw.mapdemo.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.amap.api.services.core.PoiItem;
import com.llw.mapdemo.R;

import java.util.List;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;

public class PoiAdapter extends RecyclerView.Adapter<PoiAdapter.ViewHolder> {

    private Context context;
    private List<PoiItem> recommendBeens;
    private OnClickListener onClickListener;

    public PoiAdapter(Context context, List<PoiItem> recommendBeens, OnClickListener onClickListener) {
        this.context = context;
        this.recommendBeens = recommendBeens;
        this.onClickListener = onClickListener;
    }

    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_address, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, final int position) {

        holder.tvName.setText(recommendBeens.get(position).getTitle());
        holder.tvAddress.setText(
                recommendBeens.get(position).getCityName() +
                        recommendBeens.get(position).getAdName() +
                        recommendBeens.get(position).getSnippet());

        holder.ll_all.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClickListener.onItemClicked(position);
            }
        });

    }

    @Override
    public int getItemCount() {
        return recommendBeens.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.tv_name)
        TextView tvName;
        @BindView(R.id.tv_address)
        TextView tvAddress;
        @BindView(R.id.ll_all)
        LinearLayout ll_all;

        ViewHolder(View view) {
            super(view);
            ButterKnife.bind(this, view);
        }
    }


    public interface OnClickListener {
        void onItemClicked(int position);
    }
}