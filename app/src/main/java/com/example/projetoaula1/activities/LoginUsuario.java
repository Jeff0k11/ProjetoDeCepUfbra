package com.example.projetoaula1.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projetoaula1.R;
import com.example.projetoaula1.activities.models.Usuario;

import java.util.ArrayList;

public class LoginUsuario extends AppCompatActivity {
    private EditText loginUsuario, senhaUsuario;

    private Button button;

    private TextView criarConta;

    private static ArrayList<Usuario> listaUsuarios = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initComponents();

        // Adiciona o usuário admin padrão se a lista estiver vazia
        if (listaUsuarios.isEmpty()) {
            listaUsuarios.add(new Usuario("Administrador", "", "", "admin", "123"));
        }

        // Recebe e adiciona um novo usuário da tela de cadastro
        Usuario novoUsuario = (Usuario) getIntent().getSerializableExtra("usuario_cadastrado");
        if (novoUsuario != null) {
            listaUsuarios.add(novoUsuario);
        }

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                logarUsuario();
            }
        });

        criarConta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginUsuario.this, CadastroUsuario.class);
                startActivity(intent);
            }
        });
    }

    private void logarUsuario() {
        String login = loginUsuario.getText().toString();
        String senha = senhaUsuario.getText().toString();

        if (login.isEmpty() || senha.isEmpty()) {
            Toast.makeText(LoginUsuario.this, "Por favor, preencha todos os campos.", Toast.LENGTH_LONG).show();
            return;
        }

        for (Usuario usuario : listaUsuarios) {
            if (login.equals(usuario.getLogin()) && senha.equals(usuario.getSenha())) {
                Toast.makeText(LoginUsuario.this, "Usuário " + login + " logado com sucesso!", Toast.LENGTH_LONG).show();
                Intent intent = new Intent(LoginUsuario.this, HomeActivity.class);
                intent.putExtra("nome_usuario", usuario.getNome());
                startActivity(intent);
                finish();
                return;
            }
        }

        Toast.makeText(LoginUsuario.this, "Login ou senha inválidos.", Toast.LENGTH_LONG).show();
    }

    private void initComponents(){
        loginUsuario = findViewById(R.id.loginUsuario);
        senhaUsuario = findViewById(R.id.senhaUsuario);
        button = findViewById(R.id.button);
        criarConta = findViewById(R.id.criarConta);
    }
}
