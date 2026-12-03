package com.st.anequimconta_positivo_std.dao;

import android.content.Context;

import com.st.anequimconta_positivo_std.daoclass.Dao;
import com.st.anequimconta_positivo_std.daoclass.DaoCampoTipo;
import com.st.anequimconta_positivo_std.daoclass.DaoCampos;
import com.st.anequimconta_positivo_std.daoclass.DaoFilters;
import com.st.anequimconta_positivo_std.entidade.GradeVendasItem;
import com.st.anequimconta_positivo_std.daoclass.DaoPrimaryKeyTipo;

import org.json.JSONArray;
import org.json.JSONException;

import java.util.ArrayList;
import java.util.List;

public class GradeVendasItemDao extends Dao {

    private static GradeVendasItemDao gradeVendasItemDao ;

    public static GradeVendasItemDao getGradeVendasItensDao(Context ctx) {
        if (gradeVendasItemDao == null) {
            gradeVendasItemDao = new GradeVendasItemDao(ctx) ;
            return gradeVendasItemDao ;
        } else return gradeVendasItemDao ;
    }
    public GradeVendasItemDao(Context ctx) {
        super(ctx);
    }

    @Override
    public String getTabela() {
        return "GRADE_VENDAS_ITEM";
    }

    @Override
    public DaoPrimaryKeyTipo getTipoPrimaryKey() {
        return DaoPrimaryKeyTipo.tpkNormal;
    }

    @Override
    public String getID() {
        return "id";
    }

    @Override
    public List<DaoCampos> getCampos() {
        List<DaoCampos> l = new ArrayList<DaoCampos>() ;
        l.add(new DaoCampos("GRADE_VENDAS_ID", DaoCampoTipo.dbInt, true)) ;
        l.add(new DaoCampos("PRODUTO_ID", DaoCampoTipo.dbInt, true)) ;
        l.add(new DaoCampos("PRECO", DaoCampoTipo.dbDecimal, true)) ;
        l.add(new DaoCampos("COMISSAO", DaoCampoTipo.dbDecimal, true)) ;
        l.add(new DaoCampos("STATUS", DaoCampoTipo.dbInt, true)) ;
        return l;
    }

    public List<GradeVendasItem> getList(DaoFilters filters, String order) throws JSONException {
        List<GradeVendasItem> l = new ArrayList<GradeVendasItem>() ;
        JSONArray jaa = findAll(filters, order) ;
        for (int i = 0 ; i < jaa.length() ; i++) {
            l.add(new GradeVendasItem(jaa.getJSONObject(i))) ;
        }
        return l ;
    }


}
