package com.example.fragmentexample;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

/**
 * DetailFragment displays detailed information about a selected fruit.
 * It receives the fruit name via arguments (safe and recommended method).
 *
 * This shows how to pass data to a Fragment and display dynamic content.
 */
public class DetailFragment extends Fragment {

    // Key used to store/retrieve the selected item in the fragment's arguments bundle
    private static final String ARG_ITEM = "selected_item";

    /**
     * Factory method to create a new instance of DetailFragment with data.
     * This is the BEST PRACTICE instead of using constructors.
     *
     * @param item The name of the fruit to display
     * @return A new instance of DetailFragment with arguments set
     */
    public static DetailFragment newInstance(String item) {
        DetailFragment fragment = new DetailFragment();
        Bundle args = new Bundle();
        args.putString(ARG_ITEM, item);  // Store the selected item
        fragment.setArguments(args);     // Attach arguments to fragment
        return fragment;
    }

    /**
     * onCreateView: Inflate layout and populate views with data.
     */
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_detail, container, false);

        // Find the TextViews
        TextView itemNameText = view.findViewById(R.id.detail_item_name);
        TextView descriptionText = view.findViewById(R.id.detail_description);

        // Safely retrieve the passed argument
        if (getArguments() != null) {
            String item = getArguments().getString(ARG_ITEM);

            // Display the fruit name prominently
            itemNameText.setText(item);

            // Map fruit name to its description string resource
            int descriptionResId;
            switch (item) {
                case "Apple":
                    descriptionResId = R.string.apple_description;
                    break;
                case "Banana":
                    descriptionResId = R.string.banana_description;
                    break;
                case "Orange":
                    descriptionResId = R.string.orange_description;
                    break;
                case "Grape":
                    descriptionResId = R.string.grape_description;
                    break;
                case "Mango":
                    descriptionResId = R.string.mango_description;
                    break;
                default:
                    descriptionResId = R.string.apple_description; // fallback
            }

            // Set the description text from strings.xml
            descriptionText.setText(descriptionResId);
        }

        return view;
    }
}