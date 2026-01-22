package defpackage;

import android.os.Handler;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: vm  reason: default package */
/* loaded from: classes.dex */
public final class vm implements Runnable {
    private final Callable a;
    private final vp b;
    private final Handler c;

    public vm(Handler handler, Callable callable, vp vpVar) {
        this.a = callable;
        this.b = vpVar;
        this.c = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kpr kprVar;
        try {
            kprVar = ((ve) this.a).call();
        } catch (Exception unused) {
            kprVar = null;
        }
        this.c.post(new vl(this.b, kprVar));
    }
}
