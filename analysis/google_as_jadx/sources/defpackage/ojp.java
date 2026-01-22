package defpackage;

import java.util.concurrent.CancellationException;
/* compiled from: PG */
/* renamed from: ojp  reason: default package */
/* loaded from: classes.dex */
public final class ojp extends ojv {
    public final oiz a;

    public ojp(oei oeiVar, Throwable th, boolean z) {
        super(th == null ? new CancellationException(a.al(oeiVar, "Continuation ", " was cancelled normally")) : th, z);
        this.a = new oiz(false, ojd.a);
    }
}
