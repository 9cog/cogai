package defpackage;

import android.os.StrictMode;
import java.util.concurrent.ThreadFactory;
/* compiled from: PG */
/* renamed from: hrb  reason: default package */
/* loaded from: classes.dex */
public final class hrb implements ned {
    public static mar b(ThreadFactory threadFactory, mar marVar, int i, kzi kziVar, ico icoVar) {
        Boolean bool = false;
        kziVar.c(bool);
        bool.getClass();
        hsm hsmVar = new hsm("Lite", i, false, hso.a);
        return new hrk(mgb.B(gsc.i(hsmVar, gsc.h(hsmVar.a, new hqv(new hrq(threadFactory), new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), gsc.k(icoVar, hsmVar))), marVar);
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
