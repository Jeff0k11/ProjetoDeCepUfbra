package com.example.projetoaula1.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.projetoaula1.R;
import com.example.projetoaula1.activities.models.Usuario;

public class CadastroUsuario extends AppCompatActivity {
    private EditText nomeUsuario, cpfUsuario, enderecoUsuario, loginUsuario, senhaUsuario, confirmarSenhaUsuario;

    private Button button2;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_usuario);
        initComponents();

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                salvarUsuario();
            }

        });

    }

    private void initComponents(){
        nomeUsuario = findViewById(R.id.nomeUsuario);
        cpfUsuario = findViewById(R.id.cpfUsuario);
        enderecoUsuario = findViewById(R.id.enderecoUsuario);
        loginUsuario = findViewById(R.id.loginUsuario);
        senhaUsuario = findViewById(R.id.senhaUsuario);
        confirmarSenhaUsuario = findViewById(R.id.confirmarSenhaUsuario);
        button2 = findViewById(R.id.button2);
    }

    private void salvarUsuario(){
        String nome = nomeUsuario.getText().toString();
        String cpf = cpfUsuario.getText().toString();
        String endereco = enderecoUsuario.getText().toString();
        String login = loginUsuario.getText().toString();
        String senha = senhaUsuario.getText().toString();
        String confirmarSenha = confirmarSenhaUsuario.getText().toString();

        if (nome.isEmpty()) {
            Toast.makeText(CadastroUsuario.this, "Preencher o campo de nome!", Toast.LENGTH_LONG).show();
        } else if (cpf.isEmpty()) {
            Toast.makeText(CadastroUsuario.this, "Preencher o campo de CPF!", Toast.LENGTH_LONG).show();
        } else if (endereco.isEmpty()) {
            Toast.makeText(CadastroUsuario.this, "Preencher o campo de endereço!", Toast.LENGTH_LONG).show();
        } else if (login.isEmpty()) {
            Toast.makeText(CadastroUsuario.this, "Preencher o campo de login!", Toast.LENGTH_LONG).show();
        } else if (senha.isEmpty()) {
            Toast.makeText(CadastroUsuario.this, "Preencher o campo de senha!", Toast.LENGTH_LONG).show();
        } else if (confirmarSenha.isEmpty()) {
            Toast.makeText(CadastroUsuario.this, "Preencher o campo de confirmação de senha!", Toast.LENGTH_LONG).show();
        } else if (!senha.equals(confirmarSenha)) {
            Toast.makeText(CadastroUsuario.this, "As senhas não coincidem!", Toast.LENGTH_LONG).show();
        } else {
            Usuario novoUsuario = new Usuario(nome, cpf, endereco, login, senha);

            Toast.makeText(CadastroUsuario.this, "Usuário Cadastrado com sucesso!", Toast.LENGTH_LONG).show();
            Intent intent = new Intent(CadastroUsuario.this, LoginUsuario.class);
            intent.putExtra("usuario_cadastrado", novoUsuario);
            startActivity(intent);
            finish();
        }
    }
}
