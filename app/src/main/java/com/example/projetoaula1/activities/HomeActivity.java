package com.example.projetoaula1.activities;

import android.os.AsyncTask;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.projetoaula1.R;
import com.example.projetoaula1.activities.models.Endereco;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity {

    private EditText editTextCEP;
    private Button buttonPesquisar;
    private ListView listViewHistorico;
    private ArrayList<Endereco> historicoBusca = new ArrayList<>();
    private ArrayAdapter<Endereco> adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        TextView lblSaldacao = findViewById(R.id.lblSaldacao);

        String nomeUsuario = getIntent().getStringExtra("nome_usuario");

        if (nomeUsuario != null && !nomeUsuario.isEmpty()) {
            lblSaldacao.setText("Bem-vindo, " + nomeUsuario + "!");
        }

        editTextCEP = findViewById(R.id.editTextCEP);
        buttonPesquisar = findViewById(R.id.buttonPesquisar);
        listViewHistorico = findViewById(R.id.listViewHistorico);
        adapter = new ArrayAdapter<>(this, R.layout.list_item, historicoBusca);
        listViewHistorico.setAdapter(adapter);
        buttonPesquisar.setOnClickListener(v -> {
            String cep = editTextCEP.getText().toString().trim();
            if (cep.length() == 8) {
                new BuscaCepTask().execute(cep);
            } else {
                Toast.makeText(this, "CEP inválido. Insira 8 dígitos.", Toast.LENGTH_SHORT).show();
            }
        });

        listViewHistorico.setOnItemClickListener((parent, view, position, id) -> {
            Endereco selecionado = historicoBusca.get(position);
            fillEditFieldsForEdit(selecionado, position);
        });
        listViewHistorico.setOnItemLongClickListener((parent, view, position, id) -> {
            Endereco selecionado = historicoBusca.get(position);
            new AlertDialog.Builder(this)
                    .setTitle("Excluir Item")
                    .setMessage("Confirma a exclusão deste endereço?\n\n" + selecionado.toString())
                    .setPositiveButton("Excluir", (dialog, which) -> {
                        historicoBusca.remove(position);
                        adapter.notifyDataSetChanged();
                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
            return true;
        });

    }

    private void fillEditFieldsForEdit(final Endereco endereco, final int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = this.getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_edit_endereco, null);
        builder.setView(dialogView);

        final EditText editLogradouro = dialogView.findViewById(R.id.editLogradouro);
        final EditText editComplemento = dialogView.findViewById(R.id.editComplemento);
        final EditText editBairro = dialogView.findViewById(R.id.editBairro);

        editLogradouro.setText(endereco.getLogradouro());
        editComplemento.setText(endereco.getComplemento());
        editBairro.setText(endereco.getBairro());

        builder.setTitle("Editar Endereço")
                .setPositiveButton("Salvar", (dialog, which) -> {
                    endereco.setLogradouro(editLogradouro.getText().toString());
                    endereco.setComplemento(editComplemento.getText().toString());
                    endereco.setBairro(editBairro.getText().toString());
                    historicoBusca.set(position, endereco);
                    adapter.notifyDataSetChanged();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }


    private class BuscaCepTask extends AsyncTask<String, Void, Endereco> {

        @Override
        protected Endereco doInBackground(String... strings) {
            HttpURLConnection urlConnection = null;
            BufferedReader reader = null;

            try {
                URL url = new URL("https://viacep.com.br/ws/" + strings[0] + "/json/");
                urlConnection = (HttpURLConnection) url.openConnection();
                urlConnection.setRequestMethod("GET");
                urlConnection.connect();

                InputStream inputStream = urlConnection.getInputStream();
                StringBuilder buffer = new StringBuilder();
                if (inputStream == null) {
                    return null;
                }
                reader = new BufferedReader(new InputStreamReader(inputStream));

                String line;
                while ((line = reader.readLine()) != null) {
                    buffer.append(line).append("\n");
                }

                if (buffer.length() == 0) {
                    return null;
                }

                JSONObject jsonObject = new JSONObject(buffer.toString());
                if (jsonObject.has("erro")) {
                    return null;
                }

                return new Endereco(
                        jsonObject.getString("cep"),
                        jsonObject.getString("logradouro"),
                        jsonObject.getString("complemento"),
                        jsonObject.getString("bairro"),
                        jsonObject.getString("localidade"),
                        jsonObject.getString("uf")
                );

            } catch (IOException | JSONException e) {
                e.printStackTrace();
                return null;
            } finally {
                if (urlConnection != null) {
                    urlConnection.disconnect();
                }
                if (reader != null) {
                    try {
                        reader.close();
                    } catch (final IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        @Override
        protected void onPostExecute(Endereco endereco) {
            if (endereco != null) {
                historicoBusca.add(endereco);
                adapter.notifyDataSetChanged();
            } else {
                Toast.makeText(HomeActivity.this, "CEP não encontrado ou inválido.", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
