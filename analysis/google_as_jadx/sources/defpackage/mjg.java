package defpackage;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.UserManager;
import android.util.Log;
import androidx.core.app.RemoteActionCompat;
import androidx.core.graphics.drawable.IconCompat;
/* compiled from: PG */
/* renamed from: mjg  reason: default package */
/* loaded from: classes.dex */
final class mjg implements mjj {
    private static final IconCompat c = IconCompat.g(new byte[0]);
    public final Context a;
    public final Bundle b;
    private final PackageManager d;
    private final pac e;

    public mjg(Context context) {
        Bundle bundle;
        PackageManager packageManager = context.getPackageManager();
        Object systemService = context.getSystemService("user");
        if (systemService instanceof UserManager) {
            bundle = ((UserManager) systemService).getUserRestrictions();
        } else {
            bundle = new Bundle();
        }
        pac pacVar = new pac(context, null);
        hgz.at(context);
        this.a = context;
        hgz.at(packageManager);
        this.d = packageManager;
        hgz.at(bundle);
        this.b = bundle;
        this.e = pacVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x007d, code lost:
        if (defpackage.tx.b((android.content.Context) r4.a, r1.permission) != 0) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RemoteActionCompat a(Intent intent, String str, String str2, int i) {
        boolean z;
        ResolveInfo resolveActivity;
        PendingIntent pendingIntent;
        pac pacVar;
        ActivityInfo activityInfo;
        Bundle bundle;
        ResolveInfo resolveActivity2 = this.d.resolveActivity(intent, 0);
        if (resolveActivity2 != null && resolveActivity2.activityInfo != null) {
            IconCompat iconCompat = c;
            String str3 = resolveActivity2.activityInfo.packageName;
            if (!"android".equals(str3)) {
                intent.setClassName(str3, resolveActivity2.activityInfo.name);
                if (resolveActivity2.activityInfo.getIconResource() != 0) {
                    try {
                        iconCompat = IconCompat.e(this.a.createPackageContext(str3, 0), resolveActivity2.activityInfo.getIconResource());
                        z = true;
                    } catch (PackageManager.NameNotFoundException e) {
                        Log.e("LegacyTextClassifier", "Icon resource error", e);
                    }
                    resolveActivity = this.d.resolveActivity(intent, 0);
                    if (resolveActivity != null && resolveActivity.activityInfo != null) {
                        pacVar = this.e;
                        activityInfo = resolveActivity.activityInfo;
                        if (!((Context) pacVar.a).getPackageName().equals(activityInfo.packageName)) {
                            if (activityInfo.exported) {
                                if (activityInfo.permission != null) {
                                }
                            }
                        }
                        Context context = this.a;
                        if (Build.VERSION.SDK_INT <= 34) {
                            bundle = ActivityOptions.makeBasic().setPendingIntentCreatorBackgroundActivityStartMode(1).toBundle();
                        } else {
                            bundle = null;
                        }
                        pendingIntent = PendingIntent.getActivity(context, i, intent, 201326592, bundle);
                        if (pendingIntent != null) {
                            RemoteActionCompat remoteActionCompat = new RemoteActionCompat(iconCompat, str, str2, pendingIntent);
                            remoteActionCompat.f = z;
                            return remoteActionCompat;
                        }
                    }
                    pendingIntent = null;
                    if (pendingIntent != null) {
                    }
                }
            }
            z = false;
            resolveActivity = this.d.resolveActivity(intent, 0);
            if (resolveActivity != null) {
                pacVar = this.e;
                activityInfo = resolveActivity.activityInfo;
                if (!((Context) pacVar.a).getPackageName().equals(activityInfo.packageName)) {
                }
                Context context2 = this.a;
                if (Build.VERSION.SDK_INT <= 34) {
                }
                pendingIntent = PendingIntent.getActivity(context2, i, intent, 201326592, bundle);
                if (pendingIntent != null) {
                }
            }
            pendingIntent = null;
            if (pendingIntent != null) {
            }
        }
        return null;
    }
}
