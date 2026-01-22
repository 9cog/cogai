package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.as.R;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesMissingManifestValueException;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PG */
/* renamed from: hiz  reason: default package */
/* loaded from: classes.dex */
public class hiz {
    public static final int b;

    static {
        AtomicBoolean atomicBoolean = hjk.b;
        b = 244910000;
    }

    public final int b(Context context) {
        return c(context, b);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:1|(2:2|3)|4|(4:8|2c|15|(2:17|(2:19|20))(2:22|23))|38|(4:40|(3:42|(1:48)(1:46)|47)|49|(11:51|52|(2:117|118)(1:54)|55|56|57|eb|64|(1:66)(2:(2:89|(1:91))|(3:97|(1:99)(4:100|(2:105|106)|102|(1:104))|(7:71|72|73|(3:76|(2:78|79)|74)|80|81|(1:84)(1:83))(2:69|70))(1:96))|67|(0)(0)))|121|52|(0)(0)|55|56|57|eb|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01a6, code lost:
        android.util.Log.w("GooglePlayServicesUtil", java.lang.String.valueOf(r2).concat(" requires Google Play services, but they are missing."));
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(Context context, int i) {
        boolean z;
        PackageInfo packageInfo;
        boolean z2;
        Bundle bundle;
        AtomicBoolean atomicBoolean = hjk.b;
        try {
            context.getResources().getString(R.string.common_google_play_services_unknown_issue);
        } catch (Throwable unused) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        if (!"com.google.android.gms".equals(context.getPackageName()) && !hjk.b.get()) {
            synchronized (hmm.a) {
                if (!hmm.b) {
                    hmm.b = true;
                    try {
                        bundle = hne.b(context).f(context.getPackageName(), 128).metaData;
                    } catch (PackageManager.NameNotFoundException e) {
                        Log.wtf("MetadataValueReader", "This should never happen.", e);
                    }
                    if (bundle != null) {
                        bundle.getString("com.google.app.id");
                        hmm.c = bundle.getInt("com.google.android.gms.version");
                    }
                }
            }
            int i2 = hmm.c;
            if (i2 != 0) {
                if (i2 != 244910000) {
                    throw new GooglePlayServicesIncorrectManifestValueException(i2);
                }
            } else {
                throw new GooglePlayServicesMissingManifestValueException();
            }
        }
        int i3 = 0;
        if (!hnb.c(context)) {
            if (hnb.a == null) {
                if (!context.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                hnb.a = Boolean.valueOf(z2);
            }
            if (!hnb.a.booleanValue()) {
                z = true;
                grx.i(true);
                String packageName = context.getPackageName();
                PackageManager packageManager = context.getPackageManager();
                if (!z) {
                    try {
                        packageInfo = packageManager.getPackageInfo("com.android.vending", 134225984);
                    } catch (PackageManager.NameNotFoundException unused2) {
                        Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires the Google Play Store, but it is missing."));
                    }
                } else {
                    packageInfo = null;
                }
                PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.gms", 134217792);
                grx.n(context);
                synchronized (hjl.class) {
                    if (hjl.a == null) {
                        hjj.a(context);
                        hjl.a = new hjl(context);
                    }
                }
                if (!hjl.a(packageInfo2)) {
                    Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but their signature is invalid."));
                } else {
                    if (z) {
                        grx.n(packageInfo);
                        if (!hjl.a(packageInfo)) {
                            Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play Store, but its signature is invalid."));
                        }
                    }
                    if (z && packageInfo != null && !packageInfo.signatures[0].equals(packageInfo2.signatures[0])) {
                        Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play Store, but its signature doesn't match that of Google Play services."));
                    } else {
                        if (hnd.b(packageInfo2.versionCode) < hnd.b(i)) {
                            Log.w("GooglePlayServicesUtil", "Google Play services out of date for " + packageName + ".  Requires " + i + " but found " + packageInfo2.versionCode);
                            i3 = 2;
                        } else {
                            ApplicationInfo applicationInfo = packageInfo2.applicationInfo;
                            if (applicationInfo == null) {
                                try {
                                    applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                                } catch (PackageManager.NameNotFoundException e2) {
                                    Log.wtf("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they're missing when getting application info."), e2);
                                    i3 = 1;
                                    if (i3 == 1) {
                                    }
                                }
                            }
                            if (!applicationInfo.enabled) {
                                i3 = 3;
                            }
                        }
                        if (i3 == 1) {
                            try {
                                for (PackageInstaller.SessionInfo sessionInfo : context.getPackageManager().getPackageInstaller().getAllSessions()) {
                                    if ("com.google.android.gms".equals(sessionInfo.getAppPackageName())) {
                                        return 18;
                                    }
                                }
                                if (!context.getPackageManager().getApplicationInfo("com.google.android.gms", 8192).enabled) {
                                    return 1;
                                }
                                return 18;
                            } catch (PackageManager.NameNotFoundException | Exception unused3) {
                                return 1;
                            }
                        }
                        return i3;
                    }
                }
                i3 = 9;
                if (i3 == 1) {
                }
            }
        }
        z = false;
        grx.i(true);
        String packageName2 = context.getPackageName();
        PackageManager packageManager2 = context.getPackageManager();
        if (!z) {
        }
        PackageInfo packageInfo22 = packageManager2.getPackageInfo("com.google.android.gms", 134217792);
        grx.n(context);
        synchronized (hjl.class) {
        }
    }

    public final Intent d(Context context, int i, String str) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return null;
            }
            int i2 = hme.a;
            Uri fromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(fromParts);
            return intent;
        } else if (context != null && hnb.c(context)) {
            int i3 = hme.a;
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        } else {
            StringBuilder sb = new StringBuilder("gcore_");
            sb.append(b);
            sb.append("-");
            if (!TextUtils.isEmpty(str)) {
                sb.append(str);
            }
            sb.append("-");
            if (context != null) {
                sb.append(context.getPackageName());
            }
            sb.append("-");
            if (context != null) {
                try {
                    ico b2 = hne.b(context);
                    sb.append(((Context) b2.a).getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
                } catch (PackageManager.NameNotFoundException unused) {
                }
            }
            String sb2 = sb.toString();
            int i4 = hme.a;
            Intent intent3 = new Intent("android.intent.action.VIEW");
            Uri.Builder appendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
            if (!TextUtils.isEmpty(sb2)) {
                appendQueryParameter.appendQueryParameter("pcampaignid", sb2);
            }
            intent3.setData(appendQueryParameter.build());
            intent3.setPackage("com.android.vending");
            intent3.addFlags(524288);
            return intent3;
        }
    }

    public final PendingIntent e(Context context, int i, String str) {
        Intent d = d(context, i, str);
        if (d == null) {
            return null;
        }
        return PendingIntent.getActivity(context, 0, d, 201326592);
    }
}
