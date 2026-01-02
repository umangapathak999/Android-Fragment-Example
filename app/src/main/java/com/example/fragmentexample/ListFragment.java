package com.example.fragmentexample;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.fragment.app.Fragment;

/**
 * ListFragment displays a simple list of fruits using a ListView.
 * When an item is clicked, it notifies the host Activity via a callback interface.
 *
 * This shows how a Fragment can have its own layout and behavior while reusing UI components.
 */
public class ListFragment extends Fragment {

    /**
     * Define an interface for communication.
     * Any Activity hosting this fragment MUST implement this interface.
     * This is the recommended way for Fragments to send data/events to the Activity.
     */
    public interface OnItemSelectedListener {
        void onItemSelected(String item);
    }

    // Reference to the Activity that implements the listener
    private OnItemSelectedListener listener;

    /**
     * onCreateView is where we inflate the fragment's layout and set up the UI.
     *
     * @param inflater  Used to inflate XML layout
     * @param container Parent view that this fragment's UI will be attached to
     * @param savedInstanceState Previous saved state (if any)
     * @return The root View of the fragment
     */
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_list, container, false);

        // Find the ListView in the layout
        ListView listView = view.findViewById(R.id.list_view);

        // Data: Array of fruit names
        String[] fruits = {"Apple", "Banana", "Orange", "Grape", "Mango"};

        // Create an adapter to bind data to ListView
        // Using built-in simple_list_item_1 layout for each row
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),                    // Context
                android.R.layout.simple_list_item_1, // Row layout
                fruits                                      // Data source
        );

        // Attach adapter to ListView
        listView.setAdapter(adapter);

        // Set click listener on ListView items
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Get the selected fruit name
                String selectedItem = fruits[position];

                // Safely notify the Activity through the listener
                if (listener != null) {
                    listener.onItemSelected(selectedItem);
                }
            }
        });

        // Return the fully configured view
        return view;
    }

    /**
     * Called when the fragment is attached to its host Activity.
     * We use this to get a reference to the Activity and verify it implements our listener.
     */
    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        // Check if the host Activity implements the required interface
        if (context instanceof OnItemSelectedListener) {
            listener = (OnItemSelectedListener) context;
        } else {
            // Throw exception if not implemented — this prevents runtime crashes
            throw new RuntimeException(context.toString()
                    + " must implement OnItemSelectedListener");
        }
    }

    /**
     * Called when the fragment is detached from the Activity.
     * Clean up the listener reference to prevent memory leaks.
     */
    @Override
    public void onDetach() {
        super.onDetach();
        listener = null;
    }
}