package com.example.practical;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    EditText username, password;
    Button loginBtn;
    LoginDB mydb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        loginBtn = findViewById(R.id.login);

        mydb = new LoginDB(this);

        loginBtn.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {

                String user = username.getText().toString();
                String pass = password.getText().toString();

                if(user.isEmpty() || pass.isEmpty()){
                    showMessage("Error", "Please enter all fields");
                    return;
                }

                Cursor res = mydb.checkData(user, pass);

                if(res.getCount() > 0) {

                    // ✅ Alert Dialog instead of Intent
                    showMessage("Success", "Login Successful");

                } else {

                    showMessage("Error", "Invalid Username or Password");
                }

                res.close(); // Important
            }
        });
    }

    // ✅ Alert Dialog Method
    public void showMessage(String title, String msg) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(title);
        builder.setMessage(msg);
        builder.setCancelable(true);
        builder.show();
    }
}