package com.st.anequimconta_positivo_std.pospag.paystore.utilis;

import android.content.Context;
import android.content.pm.PackageManager;
import android.preference.PreferenceManager;
import android.util.Log;

import br.com.phoebus.android.payments.api.ApplicationInfo;
import br.com.phoebus.android.payments.api.Credentials;

public class CredentialsUtils {

    public static String getApplicationId(Context ctx){
        return PreferenceManager.getDefaultSharedPreferences(ctx)
                .getString("APPLICATION_ID", "5040");
    }

    public static void setApplicationId(Context ctx, String id){
        PreferenceManager.getDefaultSharedPreferences(ctx).edit()
                .putString("APPLICATION_ID", id)
                .commit() ;
    }

    public static String getSecretToken(Context ctx){
        return PreferenceManager.getDefaultSharedPreferences(ctx)
                .getString("SECRET_TOKEN", "MwMr6NUdEvqTafSr8cuagMuY3azMlgI9Qb1rSnnH4TzO2Qhmy4GjCfzyJqpOe1c5");
    }

    public static void setSecretToken(Context ctx, String id){
        PreferenceManager.getDefaultSharedPreferences(ctx).edit()
                .putString("SECRET_TOKEN", id)
                .commit()  ;
    }


    public static Credentials getMyCredentials(Context ctx) {
        Credentials credentials = new Credentials();
        credentials.setApplicationId(getApplicationId(ctx));
        credentials.setSecretToken(getSecretToken(ctx));
        Log.i("Credentials","ID TOKEN "+credentials.getApplicationId()+" "+credentials.getSecretToken() );
        return credentials;
    }

    public static ApplicationInfo getMyAppInfo(Context ctx, PackageManager packageManager, String packageName) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo = new ApplicationInfo();
        applicationInfo.setCredentials(getMyCredentials(ctx));
        applicationInfo.setSoftwareVersion(packageManager.getPackageInfo(packageName, 0).versionName);
        return applicationInfo;
    }

}
