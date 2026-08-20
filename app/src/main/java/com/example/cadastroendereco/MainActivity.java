package com.example.cadastroendereco;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MainActivity extends AppCompatActivity {

    EditText rua, cep, cidade, complemento;
    Button btCadastrarEndereco, btnListar, btnVoltarCadastro;
    Spinner uf;
    ArrayAdapter<CharSequence> adaptadorComboBox;

    Connection con = null;
    PreparedStatement stmt = null;
    ResultSet rs = null;
    String sql;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        rua = findViewById(R.id.rua);
        cep = findViewById(R.id.cep);
        cidade = findViewById(R.id.cidade);
        complemento = findViewById(R.id.complemento);
        btCadastrarEndereco = findViewById(R.id.btCadastrarEndereco);
        btnListar = findViewById(R.id.btnListar);
        btnVoltarCadastro = findViewById(R.id.btnVoltarCadastro);
        uf = findViewById(R.id.uf);

        btnVoltarCadastro.setOnClickListener(v -> finish());

        btnListar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ListarEnderecosActivity.class);
            startActivity(intent);
        });

        adaptadorComboBox = ArrayAdapter.createFromResource(this,
                R.array.comboBoxUf, android.R.layout.simple_spinner_item);
        adaptadorComboBox.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        uf.setAdapter(adaptadorComboBox);

        btCadastrarEndereco.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new Thread(() -> {
                    try {
                        con = ConexaoMySQL.conectar();
                        sql = "INSERT INTO endereco(rua,cep,cidade,uf,complemento,id_pessoa) " +
                                "VALUES(?,?,?,?,?,(SELECT id_pessoa FROM pessoa ORDER BY id_pessoa DESC LIMIT 1));";
                        stmt = con.prepareStatement(sql);
                        stmt.setString(1, rua.getText().toString());
                        stmt.setString(2, cep.getText().toString());
                        stmt.setString(3, cidade.getText().toString());
                        stmt.setString(4, uf.getSelectedItem().toString());
                        stmt.setString(5, complemento.getText().toString());
                        stmt.execute();

                        runOnUiThread(() -> {
                            new AlertDialog.Builder(MainActivity.this)
                                    .setMessage("Cadastro com Sucesso!!!")
                                    .show();
                        });

                        stmt.close();
                        con.close();

                    } catch (SQLException e) {
                        runOnUiThread(() -> {
                            String msgErro = e.getMessage();
                            if (msgErro != null) {
                                if (msgErro.contains("Communications link failure")) {
                                    msgErro = "Não foi possível conectar ao servidor MySQL. " +
                                            "\n1. Verifique se o IP e a Porta estão corretos em ConexaoMySQL.java." +
                                            "\n2. Se estiver usando o emulador e o MySQL for local, use o IP 10.0.2.2." +
                                            "\n3. Verifique se o servidor MySQL está rodando.";
                                } else if (msgErro.contains("Access denied for user")) {
                                    msgErro = "Acesso negado ao Banco de Dados! " +
                                            "\nO usuário ou a senha estão incorretos no arquivo ConexaoMySQL.java." +
                                            "\n\nDica: Verifique se o usuário 'root' do seu MySQL possui uma senha.";
                                }
                            }
                            
                            new AlertDialog.Builder(MainActivity.this)
                                    .setTitle("Erro de Cadastro")
                                    .setMessage(msgErro)
                                    .setPositiveButton("OK", null)
                                    .show();
                        });
                    }
                }).start();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );
    }
}