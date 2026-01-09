package com.example.fragmentexample;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

/**
 * MainActivity is the single Activity in this app.
 * It acts as a host (container) for Fragments.
 * We use the FragmentManager to add, replace, and manage Fragments dynamically.
 *
 * This demonstrates the modern recommended approach: Single Activity + Multiple Fragments.
 */
public class MainActivity extends AppCompatActivity implements ListFragment.OnItemSelectedListener {

    /**
     * onCreate is called when the Activity is first created.
     * Here we set the layout and initially load the ListFragment into the container.
     *
     * savedInstanceState is null on first launch, but not null after configuration changes
     * (like screen rotation). We only add the initial fragment if it's the first launch.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Set the layout that contains only a FrameLayout as a placeholder for fragments
        setContentView(R.layout.activity_main);

        // Only add the ListFragment on first creation (not on rotation recreate)
        if (savedInstanceState == null) {
            // Begin a fragment transaction
            // Add ListFragment to the container (fragment_container FrameLayout)
            getSupportFragmentManager().beginTransaction()
                    .add(R.id.fragment_container, new ListFragment())
                    .commit();
        }
    }

    /**
     * This method is called by ListFragment when a user selects an item from the list.
     * It implements the OnItemSelectedListener interface defined in ListFragment.
     *
     * Communication pattern: Fragment → Activity (using interface callback)
     * This is the standard and safe way for fragments to communicate with their host activity.
     *
     * @param item The name of the selected fruit (e.g., "Apple")
     */
    @Override
    public void onItemSelected(String item) {
        // Create a new instance of DetailFragment and pass the selected item via arguments
        DetailFragment detailFragment = DetailFragment.newInstance(item);

        // Start a new fragment transaction
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();

        // Replace whatever fragment is currently in the container with the DetailFragment
        transaction.replace(R.id.fragment_container, detailFragment);

        // Add this transaction to the back stack so the user can press Back to return to the list
        transaction.addToBackStack(null);

        // Commit the transaction — this makes the change visible
        transaction.commit();
    }

    //    Option menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_example) {
            startActivity(new Intent(this, MenuDemoActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }


}