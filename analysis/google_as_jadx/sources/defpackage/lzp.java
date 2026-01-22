package defpackage;

import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: lzp  reason: default package */
/* loaded from: classes.dex */
public final class lzp implements lzb {
    final /* synthetic */ Callable a;

    public lzp(Callable callable) {
        this.a = callable;
    }

    @Override // defpackage.lzb
    public final man a() {
        return mgb.I(this.a.call());
    }

    public final String toString() {
        return this.a.toString();
    }
}
