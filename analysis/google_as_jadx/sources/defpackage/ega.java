package defpackage;

import android.content.Context;
import android.content.IntentFilter;
/* compiled from: PG */
/* renamed from: ega  reason: default package */
/* loaded from: classes.dex */
public final class ega implements ned {
    public static efw b(Context context) {
        efz efzVar = new efz(context);
        efzVar.e();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        efzVar.a.registerReceiver(efzVar, intentFilter);
        return efzVar;
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
