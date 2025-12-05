# UserListFullProject

Android example app (Kotlin) demonstrating:
- RecyclerView with ListAdapter + DiffUtil
- Retrofit + OkHttp + Gson
- ViewModel + LiveData + Coroutines
- Glide for avatar images
- SwipeRefreshLayout for refresh
- ViewBinding enabled

## Setup
1. Replace BASE_URL in `app/src/main/java/com/example/userlistapp/network/NetworkModule.kt` with your real API endpoint (or use https://reqres.in/api/ for testing).
2. Open Android Studio -> File -> New -> Import Project -> select this folder.
3. Sync Gradle and run the app.
4. To publish on GitHub:
   ```bash
   git init
   git add .
   git commit -m "Initial commit"
   git branch -M main
   git remote add origin https://github.com/<your-username>/<repo-name>.git
   git push -u origin main
   ```
