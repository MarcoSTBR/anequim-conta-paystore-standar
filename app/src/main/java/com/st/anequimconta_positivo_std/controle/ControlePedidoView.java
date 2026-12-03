package com.st.anequimconta_positivo_std.controle;

import android.app.Activity;

import com.st.anequimconta_positivo_std.dao.PedidoDao;
import com.st.anequimconta_positivo_std.dao.PedidoItemAddDao;
import com.st.anequimconta_positivo_std.dao.PedidoItemDao;
import com.st.anequimconta_positivo_std.daoclass.DaoFilter;
import com.st.anequimconta_positivo_std.daoclass.DaoFilters;
import com.st.anequimconta_positivo_std.entidade.Pedido;
import com.st.anequimconta_positivo_std.entidade.PedidoItem;
import com.st.anequimconta_positivo_std.entidade.PedidoItemAdd;
import com.st.anequimconta_positivo_std.entidade.PedidoItemView;
import com.st.anequimconta_positivo_std.entidade.PedidoView;

import java.util.ArrayList;
import java.util.List;

public class ControlePedidoView {

    private Activity ctx;

    public ControlePedidoView(Activity ctx) {
        this.ctx = ctx;
    }

    public PedidoView getPedido(Pedido pedido){
       return new PedidoView(pedido, getListItems(pedido)) ;
    }

    public PedidoView getPedido(String uuid){
        Pedido pedido = PedidoDao.getPedidoDao(ctx).getPedidoID(uuid) ;
        if (pedido != null) {
            return new PedidoView(pedido, getListItems(pedido));
        }
        else return null ;
    }

    public List<PedidoView> getPedidos(){
        List<PedidoView> list = new ArrayList<>() ;
        DaoFilters f = new DaoFilters() ;
        List<Pedido> l = PedidoDao.getPedidoDao(ctx).getList(f, "") ;
        for (Pedido pedido : l)
            list.add(new PedidoView(pedido, getListItems(pedido))) ;
        return list ;
    }


    private List<PedidoItemView> getListItems(Pedido pedido){
        List<PedidoItemView> list = new ArrayList<PedidoItemView>() ;
        DaoFilters f = new DaoFilters() ;
        f.add(new DaoFilter("PEDIDO_UUID", "=", pedido.getUUID()));
        List<PedidoItem> l = PedidoItemDao.getPedidoItemDao(ctx).getList(f, "") ;
        for (PedidoItem it : l){
            list.add(new PedidoItemView(it, getPedidoItemAdd(it))) ;
        }
        return list ;
    }

    private List<PedidoItemAdd> getPedidoItemAdd(PedidoItem pedidoItem){
      DaoFilters f = new DaoFilters() ;
      f.add(new DaoFilter("PEDIDO_ITEM_UUID", "=", pedidoItem.getUUID()));
      return PedidoItemAddDao.getPedidoItemAddDao(ctx).getList(f, "") ;
    }

    public PedidoView getCorrente() {
        PedidoView pedidoView = null ;
        Pedido pedido = PedidoDao.getPedidoDao(ctx).getPedidoCorrente() ;
        if (pedido != null) pedidoView = new PedidoView(pedido, getListItems(pedido));
        return pedidoView ;
    }
}
