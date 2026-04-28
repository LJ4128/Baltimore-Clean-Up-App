package org.balitmorecityschools.baltimoreclean_upapp;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.Nullable;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.bumptech.glide.Glide;

import java.io.File;
import java.io.IOException;

public class ReportActivity extends AppCompatActivity {
    private Button pictureBTN;
    private Button submitBTN;
    private EditText typeET;
    private EditText locationET;
    private ImageView photoIV;
    private File photoFile;
    private Uri photoUri;
    final int CAMERA_REQUEST_CODE = 1001;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);
        pictureBTN = findViewById(R.id.pictureBTN);
        submitBTN = findViewById(R.id.submitBTN);
        typeET = findViewById(R.id.typeET);
        locationET = findViewById(R.id.locationET);
        photoIV = findViewById(R.id.photoIV);
        pictureBTN.setOnClickListener(v -> {
            try
            {
                photoFile = createImageFile();
                photoUri = FileProvider.getUriForFile(this, getPackageName() + ".fileprovider",photoFile);
                Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoUri);
                cameraIntent.addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
                startActivityForResult(cameraIntent,CAMERA_REQUEST_CODE);
            }
            catch (IOException e) {
                e.printStackTrace();
            }
        });
    }

    private File createImageFile() throws IOException
    {
        File imageDir = new File(getCacheDir(), "images");
        if (!imageDir.exists()){
            imageDir.mkdirs();
        }
        return File.createTempFile("captured_", ".jpg", imageDir);
    }

    @Override
    @Deprecated
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == CAMERA_REQUEST_CODE && resultCode == RESULT_OK){
            Glide.with(this).load(photoUri).into(photoIV);
        }
    }
}