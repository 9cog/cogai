package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.util.Log;
/* compiled from: PG */
/* renamed from: avk  reason: default package */
/* loaded from: classes.dex */
public final class avk {
    public static final String a = apt.a("NetworkStateTracker");

    public static final aud a(ConnectivityManager connectivityManager) {
        boolean z;
        boolean z2;
        NetworkCapabilities networkCapabilities;
        ogo.e(connectivityManager, "<this>");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z3 = true;
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            z = true;
        } else {
            z = false;
        }
        ogo.e(connectivityManager, "<this>");
        try {
            ogo.e(connectivityManager, "<this>");
            Network activeNetwork = connectivityManager.getActiveNetwork();
            ogo.e(connectivityManager, "<this>");
            networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        } catch (SecurityException e) {
            apt.b();
            Log.e(a, "Unable to validate active network", e);
        }
        if (networkCapabilities != null) {
            z2 = networkCapabilities.hasCapability(16);
            boolean isActiveNetworkMetered = connectivityManager.isActiveNetworkMetered();
            if (activeNetworkInfo != null || activeNetworkInfo.isRoaming()) {
                z3 = false;
            }
            return new aud(z, z2, isActiveNetworkMetered, z3);
        }
        z2 = false;
        boolean isActiveNetworkMetered2 = connectivityManager.isActiveNetworkMetered();
        if (activeNetworkInfo != null) {
        }
        z3 = false;
        return new aud(z, z2, isActiveNetworkMetered2, z3);
    }
}
