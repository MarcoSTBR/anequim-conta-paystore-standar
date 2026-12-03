package com.st.anequimconta_positivo_std.activity;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;

import com.st.anequimconta_positivo_std.R;
import com.st.anequimconta_positivo_std.adapter.AdapterConfMaisVendidos;
import com.st.anequimconta_positivo_std.controle.ControleGradeView;
import com.st.anequimconta_positivo_std.controle.ControleMaisVendidos;
import com.st.anequimconta_positivo_std.databinding.ActivityConfiguracaoBinding;
import com.st.anequimconta_positivo_std.entidade.GradeView;
import com.st.anequimconta_positivo_std.impressao.util.UtilContaParam;
import com.st.anequimconta_positivo_std.util.UtilSet;

import java.util.List;

public class ActivityConfiguracao extends AppCompatActivity {

    private ActivityConfiguracaoBinding binding ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityConfiguracaoBinding.inflate(getLayoutInflater()) ;
        setContentView(binding.getRoot());
    }

    @Override
    protected void onResume() {
        super.onResume();
        setValoresMaisVendidos() ;
        setButtonsMasiVendidos() ;
        setOutrosvalores() ;
    }

    private void setOutrosvalores(){
        binding.quantLarConta.setText(String.valueOf(UtilContaParam.getlargMaxConta(this)));
        binding.maisLarConta.setOnClickListener(v -> {
            int l = UtilContaParam.getlargMaxConta(ActivityConfiguracao.this) ;
            UtilContaParam.setlargMaxConta(ActivityConfiguracao.this,  l + 1) ;
            setOutrosvalores();
        });
        binding.menosLarConta.setOnClickListener(v -> {
            int l = UtilContaParam.getlargMaxConta(ActivityConfiguracao.this) ;
            if (l < 30)
                Toast.makeText(ActivityConfiguracao.this, "Valor Inválido!", Toast.LENGTH_SHORT).show();
             else
                UtilContaParam.setlargMaxConta(ActivityConfiguracao.this,  l - 1) ;
            setOutrosvalores();
        });

        binding.quantFontConta.setText(String.valueOf(UtilContaParam.getTamFont(this)));
        binding.maisFontConta.setOnClickListener(v -> {
            int l = UtilContaParam.getTamFont(ActivityConfiguracao.this) ;
            UtilContaParam.setTamFont(ActivityConfiguracao.this,  l + 1) ;
            setOutrosvalores();
        });
        binding.menosFontConta.setOnClickListener(v -> {
            int l = UtilContaParam.getTamFont(ActivityConfiguracao.this) ;
            if (l < 5)
                Toast.makeText(ActivityConfiguracao.this, "Valor Inválido!", Toast.LENGTH_SHORT).show();
            else
                UtilContaParam.setTamFont(ActivityConfiguracao.this,  l - 1) ;
            setOutrosvalores();
        });

    }

    private void setButtonsMasiVendidos(){
        binding.maisLinhas.setOnClickListener(view -> {
            int lin = ControleMaisVendidos.getColunas(ActivityConfiguracao.this) ;
            ControleMaisVendidos.setColunas(ActivityConfiguracao.this, ++lin) ;
            binding.quantLinhas.setText(String.valueOf(ControleMaisVendidos.getColunas(ActivityConfiguracao.this)));
        });
        binding.menosLinhas.setOnClickListener(view -> {
            int lin = ControleMaisVendidos.getColunas(ActivityConfiguracao.this) ;
            if (lin <= 1) {
                alert("Quantidade  Inválida!");
            } else {
                ControleMaisVendidos.setColunas(ActivityConfiguracao.this, --lin);
                binding.quantLinhas.setText(String.valueOf(ControleMaisVendidos.getColunas(ActivityConfiguracao.this)));
            }
        });
    }

    private void setValoresMaisVendidos() {
        binding.quantLinhas.setText(String.valueOf(ControleMaisVendidos.getColunas(this)));
        binding.numeroTerminal.setText("Número do Terminal : "+ UtilSet.getSerialNumberMAC(this));
        binding.gradeConfMaisVendidos.setLayoutManager(new GridLayoutManager(this, 1));
        binding.gradeConfMaisVendidos.setAdapter(new AdapterConfMaisVendidos(this, getGrade()) {
            @Override
            public void selecionado(GradeView g) {
                ControleMaisVendidos.setGradeID(ActivityConfiguracao.this, g.getGrade().getId());
                ControleMaisVendidos.getControleMaisVendidos(ActivityConfiguracao.this).atualizar();
                setValoresMaisVendidos();
                alert(g.getGrade().getDescricao()+ " Selecionado!") ;
            }
        });

        binding.desmarcarGrade.setOnClickListener(view->{
            ControleMaisVendidos.setGradeID(ActivityConfiguracao.this, 0);
            ControleMaisVendidos.getControleMaisVendidos(ActivityConfiguracao.this).atualizar();
            setValoresMaisVendidos();
            alert("Todos Desmarcados!") ;
        });
    }

    private void alert(String msg){
        new AlertDialog.Builder(this)
                .setIcon(R.drawable.ic_notification)
                .setTitle("Atenção")
                .setMessage(msg)
                .setCancelable(false)
                .setPositiveButton("Ok", null)
                .show();
    }

    private List<GradeView> getGrade(){
        return ControleGradeView.getControleGradeView(this).getList() ;
    }

}