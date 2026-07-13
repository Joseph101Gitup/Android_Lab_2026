package com.example.project_10_7_2026;

import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private RelativeLayout rootLayout;
    private TextView triggerText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rootLayout = findViewById(R.id.rootLayout);
        triggerText = findViewById(R.id.triggerText);

        // 1. Still register the view for the context menu
        registerForContextMenu(triggerText);

        // 2. Force the context menu to open on a NORMAL click
        triggerText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openContextMenu(v); // This manually forces the context menu to pop up
            }
        });
    }

    // 3. This handles the creation of the regular context menu
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.context_menu, menu);
        menu.setHeaderTitle("Select a Background Color");
    }

    // 4. This handles the item selection
    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        if (itemId == R.id.colorRed) {
            rootLayout.setBackgroundColor(Color.RED);
            return true;
        } else if (itemId == R.id.colorGreen) {
            rootLayout.setBackgroundColor(Color.GREEN);
            return true;
        } else if (itemId == R.id.colorBlue) {
            rootLayout.setBackgroundColor(Color.BLUE);
            return true;
        } else if(itemId == R.id.colorWhite){
            rootLayout.setBackgroundColor(Color.WHITE);
            return true;
        }else{
            return super.onContextItemSelected(item);
        }
    }
}