package offline.calendar.application;

import android.app.Application;
import android.content.Context;
import android.util.Log;


public class App extends Application {

    private static Context sContext;

    public static void setAppContext(Context context) {
        sContext = context;
    }
    public static Context getAppContext() {

        return sContext;
    }

    @Override
    public void onCreate() {
        super.onCreate();

        sContext = getApplicationContext();
        Log.d("App", "onCreate called");
    }
}
