package com.tamilsoul.filemanager;
import android.os.Bundle;
import android.os.Environment;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.io.File;
import java.util.*;
import com.binary.hyperdroid.windows.config.UIPermissions;
public class MainActivity extends AppCompatActivity {
ListView listView; TextView pathText; File currentDir;
List<File> fileList = new ArrayList<>();
@Override protected void onCreate(Bundle s) {
super.onCreate(s);
setContentView(R.layout.activity_main);
listView = findViewById(R.id.listView);
pathText = findViewById(R.id.pathText);
if(!UIPermissions.hasPermission(this)) {
UIPermissions.requestPermission(this, getPackageName());
} else { openDir(Environment.getExternalStorageDirectory()); }
listView.setOnItemClickListener((p,v,pos,id) -> {
File f = fileList.get(pos);
if(f.isDirectory()) openDir(f);
else Toast.makeText(this, f.getName(), Toast.LENGTH_SHORT).show();
});
}
void openDir(File dir) {
currentDir = dir;
pathText.setText(dir.getAbsolutePath());
fileList.clear();
File[] files = dir.listFiles();
if(files != null) fileList.addAll(Arrays.asList(files));
List<String> names = new ArrayList<>();
for(File f : fileList) names.add((f.isDirectory() ? "📁 " : "📄 ") + f.getName());
listView.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, names));
}
@Override public void onBackPressed() {
if(currentDir != null && !currentDir.getAbsolutePath().equals("/sdcard")) openDir(currentDir.getParentFile());
else super.onBackPressed();
}
}
