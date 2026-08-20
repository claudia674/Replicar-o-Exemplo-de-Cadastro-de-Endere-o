package com.example.cadastroendereco;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ListarEnderecosActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    Button btnVoltarLista;
    EnderecoAdapter adapter;
    List<Endereco> listaEnderecos = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_listar_enderecos);

        recyclerView = findViewById(R.id.recyclerViewEnderecos);
        btnVoltarLista = findViewById(R.id.btnVoltarLista);
        
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        btnVoltarLista.setOnClickListener(v -> finish());

        carregarEnderecos();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void carregarEnderecos() {
        new Thread(() -> {
            try {
                Connection con = ConexaoMySQL.conectar();
                String sql = "SELECT * FROM endereco ORDER BY id_endereco DESC";
                PreparedStatement stmt = con.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();

                listaEnderecos.clear();
                while (rs.next()) {
                    listaEnderecos.add(new Endereco(
                            rs.getInt("id_endereco"),
                            rs.getString("rua"),
                            rs.getString("cep"),
                            rs.getString("cidade"),
                            rs.getString("uf"),
                            rs.getString("complemento")
                    ));
                }

                rs.close();
                stmt.close();
                con.close();

                runOnUiThread(() -> {
                    adapter = new EnderecoAdapter(listaEnderecos, this::confirmarExclusao);
                    recyclerView.setAdapter(adapter);
                });

            } catch (SQLException e) {
                runOnUiThread(() -> Toast.makeText(this, "Erro ao carregar: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }
        }).start();
    }

    private void confirmarExclusao(Endereco endereco) {
        new AlertDialog.Builder(this)
                .setTitle("Excluir Endereço")
                .setMessage("Deseja realmente excluir este endereço?")
                .setPositiveButton("Sim", (dialog, which) -> excluirEndereco(endereco))
                .setNegativeButton("Não", null)
                .show();
    }

    private void excluirEndereco(Endereco endereco) {
        new Thread(() -> {
            try {
                Connection con = ConexaoMySQL.conectar();
                String sql = "DELETE FROM endereco WHERE id_endereco = ?";
                PreparedStatement stmt = con.prepareStatement(sql);
                stmt.setInt(1, endereco.getId());
                stmt.execute();

                stmt.close();
                con.close();

                runOnUiThread(() -> {
                    Toast.makeText(this, "Excluído com sucesso!", Toast.LENGTH_SHORT).show();
                    carregarEnderecos();
                });

            } catch (SQLException e) {
                runOnUiThread(() -> Toast.makeText(this, "Erro ao excluir: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }
        }).start();
    }
}