package com.st.anequimconta_positivo_std.conexao;

import android.app.Activity;
import android.util.Log;
import com.st.anequimconta_positivo_std.dao.AcompanhamentoItemDao;
import com.st.anequimconta_positivo_std.daoclass.DaoFilters;
import com.st.anequimconta_positivo_std.entidade.AcompanhamentoItem;
import com.st.anequimconta_positivo_std.util.UtilSet;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.net.MalformedURLException;
import java.net.URL;

public abstract class ConexaoAcompanhamentoItem extends ConexaoServer{

    private Activity ctx ;

    public ConexaoAcompanhamentoItem(Activity ctx, DaoFilters filters, String order) throws MalformedURLException {
        super(ctx);
        msg = "" ;
        method = "POST" ;
        this.ctx = ctx;
        maps.put("class","AfoodAcompanhamentoItem") ;
        maps.put("method","loadAll2") ;
        maps.put("filters",filters.getJSON()) ;
        maps.put("order", order) ;
        url = new URL(UtilSet.getServidorMaster(ctx)) ;
    }

    @Override
    protected void onPostExecute(String s) {
        super.onPostExecute(s);
        Log.i("Acompanhamento Itens", codInt+" "+s) ;
        try {
            JSONObject j = new JSONObject(s) ;
            if (j.getString("status").equals("success")) {
                setJSON(j.getJSONArray("data")) ;
            } else erro(j.getString("data"));
        } catch (JSONException e) {
            e.printStackTrace();
            erro("COD "+codInt+" "+s);
        }
    }

    private void  setJSON(JSONArray j) throws JSONException {
        //List<Acompanhamento> l = new ArrayList<Acompanhamento>();
        AcompanhamentoItemDao.getAcompanhamentoItemDao(ctx).deleteAll();
        for (int i = 0 ; i < j.length() ; i++) {
            AcompanhamentoItemDao.getAcompanhamentoItemDao(ctx).insert(new AcompanhamentoItem(j.getJSONObject(i)).geJSON()) ;
        }
        ok();
    }

    public abstract void ok() ;
    public abstract void erro(String msg) ;
}
