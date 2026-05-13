package com.example.hamburgueriaz;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Variável global para controlar a quantidade
    int quantidade = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    // Método para o botão de somar (+)
    public void somar(View view) {
        quantidade++;
        exibirQuantidade();
    }

    // Método para o botão de subtrair (-)
    public void subtrair(View view) {
        if (quantidade > 0) {
            quantidade--;
            exibirQuantidade();
        }
    }

    // Atualiza o número da quantidade na tela
    private void exibirQuantidade() {
        TextView txtQuantidade = findViewById(R.id.txt_quantidade);
        txtQuantidade.setText(String.valueOf(quantidade));
    }

    // Método principal chamado pelo botão ENVIAR PEDIDO
    public void enviarPedido(View view) {
        // 1. Captura o nome digitado
        EditText editNome = findViewById(R.id.edit_nome);
        String nome = editNome.getText().toString();

        // 2. Referencia as CheckBoxes dos adicionais
        CheckBox checkBacon = findViewById(R.id.check_bacon);
        CheckBox checkQueijo = findViewById(R.id.check_queijo);
        CheckBox checkOnion = findViewById(R.id.check_onion);

        // 3. Lógica de cálculo do preço
        int precoBase = 20;
        int precoAdicionais = 0;

        if (checkBacon.isChecked()) precoAdicionais += 2;
        if (checkQueijo.isChecked()) precoAdicionais += 2;
        if (checkOnion.isChecked()) precoAdicionais += 3;

        int precoFinal = (precoBase + precoAdicionais) * quantidade;

        // 4. Monta a string do resumo do pedido
        String mensagem = "Nome: " + nome;
        mensagem += "\nAdicionar Bacon? " + (checkBacon.isChecked() ? "Sim" : "Não");
        mensagem += "\nAdicionar Queijo? " + (checkQueijo.isChecked() ? "Sim" : "Não");
        mensagem += "\nAdicionar Onion Rings? " + (checkOnion.isChecked() ? "Sim" : "Não");
        mensagem += "\nQuantidade: " + quantidade;
        mensagem += "\nPreço final: R$ " + precoFinal;

        // 5. EXIBE O RESUMO NA TELA (Para conferir o valor no emulador)
        TextView txtResumo = findViewById(R.id.txt_resumo);
        txtResumo.setText(mensagem);

        // 6. DISPARA O INTENT DE E-MAIL
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra(Intent.EXTRA_SUBJECT, "Pedido de " + nome);
        intent.putExtra(Intent.EXTRA_TEXT, mensagem);

        // Verifica se há um app de e-mail para abrir
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        }
    }
}