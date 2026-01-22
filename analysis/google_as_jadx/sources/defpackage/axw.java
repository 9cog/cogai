package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
/* compiled from: PG */
/* renamed from: axw  reason: default package */
/* loaded from: classes.dex */
public final class axw {
    static {
        apt.a("PackageManagerHelper");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
        defpackage.apt.b();
        r5.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context, Class cls, boolean z) {
        int i;
        try {
            int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, cls.getName()));
            boolean z2 = false;
            if (componentEnabledSetting != 0 && componentEnabledSetting == 1) {
                z2 = true;
            }
            PackageManager packageManager = context.getPackageManager();
            ComponentName componentName = new ComponentName(context, cls.getName());
            if (true != z) {
                i = 2;
            } else {
                i = 1;
            }
            packageManager.setComponentEnabledSetting(componentName, i, 1);
            apt.b();
            cls.getName();
        } catch (Exception unused) {
            apt.b();
            cls.getName();
        }
    }
}
