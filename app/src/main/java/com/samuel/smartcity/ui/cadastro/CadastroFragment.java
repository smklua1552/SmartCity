package com.samuel.smartcity.ui.cadastro;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.samuel.smartcity.R;
import com.samuel.smartcity.data.ItemRepository;
import com.samuel.smartcity.model.Item;

public class CadastroFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_cadastro, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        EditText titulo = view.findViewById(R.id.editTitulo);
        EditText desc = view.findViewById(R.id.editDescricao);
        Button salvar = view.findViewById(R.id.btnSalvar);

        salvar.setOnClickListener(v -> {
            String t = titulo.getText().toString();
            String d = desc.getText().toString();

            ItemRepository.getInstance().add(new Item(t, d));

            titulo.setText("");
            desc.setText("");
        });
    }
}
