package defpackage;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.RemoteActionCompat;
import androidx.core.graphics.drawable.IconCompat;
/* compiled from: PG */
/* renamed from: mhl  reason: default package */
/* loaded from: classes.dex */
public final class mhl {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Intent e;
    public final int f;

    public mhl(String str, String str2, String str3, String str4, Intent intent, int i) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("titleWithEntity and titleWithoutEntity should not be both null");
        }
        this.a = str;
        this.b = str2;
        hgz.at(str3);
        this.c = str3;
        this.d = str4;
        hgz.at(intent);
        this.e = intent;
        this.f = i;
    }

    static /* synthetic */ CharSequence a(mhl mhlVar) {
        if (!TextUtils.isEmpty(mhlVar.b)) {
            return mhlVar.b;
        }
        return mhlVar.a;
    }

    private final RemoteActionCompat c(Context context, Intent intent, IconCompat iconCompat, boolean z, ResolveInfo resolveInfo) {
        Bundle bundle;
        String str;
        String str2 = null;
        if (Build.VERSION.SDK_INT > 34) {
            bundle = ActivityOptions.makeBasic().setPendingIntentCreatorBackgroundActivityStartMode(1).toBundle();
        } else {
            bundle = null;
        }
        PendingIntent activity = PendingIntent.getActivity(context, this.f, intent, 201326592, bundle);
        CharSequence a = a(this);
        if (TextUtils.isEmpty(a)) {
            mic.m("Custom titleChooser return null, fallback to the default titleChooser");
            a = a(this);
        }
        PackageManager packageManager = context.getPackageManager();
        if (!TextUtils.isEmpty(this.d)) {
            if (resolveInfo != null && resolveInfo.activityInfo != null && !"android".equals(resolveInfo.activityInfo.packageName) && resolveInfo.activityInfo.applicationInfo != null) {
                str2 = packageManager.getApplicationLabel(resolveInfo.activityInfo.applicationInfo).toString();
            }
            if (!TextUtils.isEmpty(str2)) {
                str = String.format(this.d, str2);
                RemoteActionCompat remoteActionCompat = new RemoteActionCompat(iconCompat, a, str, activity);
                remoteActionCompat.f = z;
                return remoteActionCompat;
            }
        }
        str = this.c;
        RemoteActionCompat remoteActionCompat2 = new RemoteActionCompat(iconCompat, a, str, activity);
        remoteActionCompat2.f = z;
        return remoteActionCompat2;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final par b(Context context) {
        IconCompat iconCompat;
        boolean z;
        IconCompat iconCompat2;
        ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(this.e, 65536);
        if (resolveActivity != null && resolveActivity.activityInfo != null) {
            ActivityInfo activityInfo = resolveActivity.activityInfo;
            if (activityInfo.exported && (activityInfo.permission == null || tx.b(context, activityInfo.permission) == 0)) {
                String str = resolveActivity.activityInfo.packageName;
                String str2 = resolveActivity.activityInfo.name;
                if (str != null && str2 != null) {
                    Intent intent = new Intent(this.e);
                    if (!"android".equals(str)) {
                        intent.setComponent(new ComponentName(str, str2));
                        if (resolveActivity.activityInfo.getIconResource() != 0) {
                            try {
                                iconCompat = IconCompat.e(context.createPackageContext(str, 0), resolveActivity.activityInfo.getIconResource());
                            } catch (PackageManager.NameNotFoundException e) {
                                Log.e("androidtc", "createIconFromPackage: failed to create package context", e);
                                iconCompat = null;
                            }
                            z = true;
                            if (iconCompat != null) {
                                iconCompat2 = IconCompat.e(context, 17301573);
                            } else {
                                iconCompat2 = iconCompat;
                            }
                            return new par(intent, c(context, intent, iconCompat2, z, resolveActivity), (byte[]) null);
                        }
                    }
                    iconCompat = null;
                    z = false;
                    if (iconCompat != null) {
                    }
                    return new par(intent, c(context, intent, iconCompat2, z, resolveActivity), (byte[]) null);
                }
                mic.m("packageName or className is null");
                return null;
            }
            String.valueOf(resolveActivity.activityInfo);
            return null;
        }
        if ("android.intent.action.VIEW".equals(this.e.getAction())) {
            String scheme = this.e.getScheme();
            if (a.m(scheme, "http") || a.m(scheme, "https")) {
                return new par(new Intent(this.e), c(context, this.e, IconCompat.e(context, 17301573), false, resolveActivity), (byte[]) null);
            }
        }
        mic.m("resolveInfo or activityInfo is null");
        return null;
    }
}
