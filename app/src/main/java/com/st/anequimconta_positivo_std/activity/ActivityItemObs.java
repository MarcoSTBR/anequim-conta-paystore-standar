package com.st.anequimconta_positivo_std.activity;

import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;

import org.json.JSONException;
import org.json.JSONObject;

import java.net.MalformedURLException;
import java.util.List;

import com.st.anequimconta_positivo_std.R;
import com.st.anequimconta_positivo_std.adapter.AdapterSetorObs;
import com.st.anequimconta_positivo_std.conexao.ConexaoSetorObs;
import com.st.anequimconta_positivo_std.dao.PedidoItemDao;
import com.st.anequimconta_positivo_std.dao.ProdutoDao;
import com.st.anequimconta_positivo_std.daoclass.DaoFilter;
import com.st.anequimconta_positivo_std.daoclass.DaoFilters;
import com.st.anequimconta_positivo_std.databinding.ActivityItemObsBinding;
import com.st.anequimconta_positivo_std.entidade.PedidoItem;
import com.st.anequimconta_positivo_std.entidade.Produto;
import com.st.anequimconta_positivo_std.entidade.SetorObs;
import com.st.anequimconta_positivo_std.util.UtilSet;

public class ActivityItemObs extends AppCompatActivity {

    private ActivityItemObsBinding binding ;
    private PedidoItem pedidoItem ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityItemObsBinding.inflate(getLayoutInflater()) ;
        setContentView(binding.getRoot());
        binding.limpar.setOnClickListener(v -> binding.obs.setText(""));
        binding.sair.setOnClickListener(v -> finish());
        binding.gravar.setOnClickListener(v -> gravar());
        setPedidoItem(getIntent().getStringExtra("DATA")) ;
    }

    private void gravar(){
        try {
            pedidoItem.setOBS(binding.obs.getText().toString());
            PedidoItemDao.getPedidoItemDao(this).update(pedidoItem.geJSON());
            finish();
        } catch (JSONException e) {
            e.printStackTrace();
            alert(e.getMessage());
        }
    }

    private void setPedidoItem(String data){
        try {
            pedidoItem = new PedidoItem(new JSONObject(data)) ;
            Produto p = ProdutoDao.getProdutoDao(this).getProduto(pedidoItem.getPRODUTO_ID()) ;
            binding.produto.setText(p.getDescricao());
            binding.obs.setText(pedidoItem.getOBS());
            getSetor(p.getId());
        } catch (JSONException e) {
            e.printStackTrace();
            alert(e.getMessage()) ;
        }
    }

    private void getSetor(int produto_id){
        try {
          DaoFilters f = new DaoFilters();
          f.add(new DaoFilter("LOJA_ID", "=", String.valueOf(UtilSet.getLojaId(this))));
          f.add(new DaoFilter("PRODUTO_ID", "=", String.valueOf(produto_id)));
          f.add(new DaoFilter("STATUS", "=", "1"));
          new ConexaoSetorObs(this, f, "OBSERVACAO") {
              @Override
              public void setorObsOk(List<SetorObs> l) {
                  filter(l);
              }

              @Override
              public void erro(String msg) {
                  alert(msg) ;
              }
          }.execute();
        } catch (MalformedURLException e) {
            e.printStackTrace();
            alert(e.getMessage()) ;
        }

    }

    private void filter(List<SetorObs> l) {
        GridLayoutManager layoutManager = new GridLayoutManager(this,  1);
        binding.gradeObs.setLayoutManager(layoutManager);
        binding.gradeObs.setAdapter(new AdapterSetorObs(this, l) {
            @Override
            public void setorObsOk(SetorObs setorObs) {
                if (binding.obs.getText().length() > 0)
                    binding.obs.setText(binding.obs.getText()+" \n"+setorObs.getOBSERVACAO()) ;
                 else binding.obs.setText(setorObs.getOBSERVACAO()) ;
            }
        });
    }

    private void alert(String msg){
        new AlertDialog.Builder(this)
                .setIcon(R.drawable.ic_notification)
                .setTitle("Atenção")
                .setMessage(msg)
                .setCancelable(false)
                .setPositiveButton("Sim", null)
                .show();
    }


}