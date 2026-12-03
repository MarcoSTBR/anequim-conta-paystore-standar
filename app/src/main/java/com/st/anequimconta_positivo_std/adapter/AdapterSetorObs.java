package com.st.anequimconta_positivo_std.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import com.st.anequimconta_positivo_std.R;
import com.st.anequimconta_positivo_std.entidade.SetorObs;

public abstract class AdapterSetorObs extends RecyclerView.Adapter<AdapterSetorObs.SetorObsHold>{

    private Context ctx ;
    private List<SetorObs> list ;

    public AdapterSetorObs(Context ctx, List<SetorObs> list) {
        this.ctx = ctx;
        this.list = list;
    }

    @NonNull
    @Override
    public SetorObsHold onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(ctx).inflate(R.layout.layout_grade_obs, parent, false) ;
        return new SetorObsHold(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SetorObsHold holder, int position) {
        holder.bind(list.get(position));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class SetorObsHold extends RecyclerView.ViewHolder implements View.OnClickListener {

        private TextView text ;

        public SetorObsHold(@NonNull View itemView) {
            super(itemView);
            itemView.setOnClickListener(this);
            text = itemView.findViewById(R.id.obs) ;
        }

        public void bind(SetorObs a){
            text.setText(a.getOBSERVACAO());
        }

        @Override
        public void onClick(View v) {
            setorObsOk(list.get(getAdapterPosition()));
        }
    }

    public abstract void setorObsOk(SetorObs setorObs) ;
}
