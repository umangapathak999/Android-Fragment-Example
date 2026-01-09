package com.example.fragmentexample;

import android.app.Dialog;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class ExampleDialogFragment extends DialogFragment {

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        return new AlertDialog.Builder(requireContext())
                .setTitle("DialogFragment")
                .setMessage("This dialog uses androidx DialogFragment.")
                .setPositiveButton("OK", null)
                .create();
    }
}
