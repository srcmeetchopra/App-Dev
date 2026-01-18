package com.srcmeetchopra.myapplication;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
//Stating today 2026/01/19
/*just set up the git and github
    //these are some commands i have to remember
    git status                          :Most Important. Shows what branch you're on and if you have unsaved changes.
    git checkout main                   :Switches you to your stable "Gold" branch.
    git pull                            :If you work on two computers, this "downloads" the latest changes from GitHub.

For Creating & Saving

git checkout -b feature/learning-intents                                # 1. Create a new branch for the lesson
                                                                        # 2. Write your Java code in Android Studio...
git add .                                                               # 3. Stage your changes (prepare the snapshot)
git commit -m "Complete: Passed data between activities using Intent"   # 4. Save locally with a clear message

For Merging

git checkout main                       # 1. Switch back to main
git merge feature/learning-intents      # 2. Bring the new code into main
git push origin main                    # 3. Upload the stable code to GitHub
git branch -d feature/learning-intents  # 4. Clean up the old branch

For When things go wrong

git checkout -- <file>                      :Discards changes in a specific file and reverts it to the last save.
git reset --hard HEAD                       :The Nuclear Option. Wipes out all uncommitted changes since your last save.
"git commit --amend -m ""New message"""     :Fixes a typo in your very last commit message.

For Tracking your Progress

git log --oneline --graph --all
*/

@Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}