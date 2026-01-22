package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
/* compiled from: PG */
/* renamed from: fwk  reason: default package */
/* loaded from: classes.dex */
public final class fwk implements ned {
    public static fwr b(Context context) {
        ogo.e(context, "context");
        PackageManager packageManager = context.getPackageManager();
        ogo.d(packageManager, "getPackageManager(...)");
        return new fwr(packageManager);
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
