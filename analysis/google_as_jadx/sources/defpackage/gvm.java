package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
/* compiled from: PG */
/* renamed from: gvm  reason: default package */
/* loaded from: classes.dex */
public final class gvm {
    public static final lph a = fmg.a;

    public static boolean a(Context context) {
        ((lpe) ((lpe) a.c()).j("com/google/android/apps/miphone/aiai/translate/util/ConnectionUtils", "activeNetworkConnection", 28, "ConnectionUtils.java")).s("activeNetworkConnection().");
        if (((ConnectivityManager) context.getSystemService(ConnectivityManager.class)).getActiveNetwork() != null) {
            return true;
        }
        return false;
    }

    public static void b(Context context) {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.c()).j("com/google/android/apps/miphone/aiai/translate/util/ConnectionUtils", "maybeShowDownloadLanguageWithMobileConsent", 101, "ConnectionUtils.java")).s("maybeShowDownloadLanguageWithMobileConsent().");
        if (a(context)) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/translate/util/ConnectionUtils", "isActiveWiFiConnection", 39, "ConnectionUtils.java")).s("no active network connection.");
            } else {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities == null) {
                    ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/translate/util/ConnectionUtils", "isActiveWiFiConnection", 44, "ConnectionUtils.java")).s("no active network capability.");
                } else {
                    ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/translate/util/ConnectionUtils", "isActiveWiFiConnection", 48, "ConnectionUtils.java")).v("wifi connection %b.", Boolean.valueOf(networkCapabilities.hasTransport(1)));
                }
            }
            ((lpe) ((lpe) lphVar.c()).j("com/google/android/apps/miphone/aiai/translate/util/ConnectionUtils", "maybeShowDownloadLanguageWithMobileConsent", 107, "ConnectionUtils.java")).v("wifiOnly pref %b.", false);
            return;
        }
        ((lpe) ((lpe) lphVar.c()).j("com/google/android/apps/miphone/aiai/translate/util/ConnectionUtils", "maybeShowDownloadLanguageWithMobileConsent", 103, "ConnectionUtils.java")).s("no network connection");
    }
}
