package defpackage;

import android.os.StrictMode;
import java.util.concurrent.ThreadFactory;
/* compiled from: PG */
/* renamed from: hra  reason: default package */
/* loaded from: classes.dex */
public final class hra implements ned {
    public static mar b(ThreadFactory threadFactory, mar marVar, hso hsoVar, kzi kziVar, ico icoVar) {
        Boolean bool = false;
        kziVar.c(bool);
        bool.getClass();
        hsm hsmVar = new hsm("BG", 4, false, hsoVar);
        hss k = gsc.k(icoVar, hsmVar);
        String str = hsmVar.a;
        StrictMode.ThreadPolicy.Builder penaltyLog = new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyLog();
        penaltyLog.detectResourceMismatches();
        penaltyLog.detectUnbufferedIo();
        return new hrk(mgb.B(gsc.i(hsmVar, gsc.h(str, new hqv(new hrq(threadFactory), penaltyLog.build())), k)), marVar);
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
