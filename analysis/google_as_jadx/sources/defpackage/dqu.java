package defpackage;

import j$.util.Optional;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: dqu  reason: default package */
/* loaded from: classes.dex */
public final class dqu implements ekd {
    public static final lph a;
    public final jfj b;
    private final maq c;

    static {
        lph lphVar = fld.a;
        ogo.d(lphVar, "chronicle(...)");
        a = lphVar;
    }

    public dqu(jfj jfjVar, maq maqVar) {
        ogo.e(jfjVar, "dataCache");
        this.b = jfjVar;
        this.c = maqVar;
    }

    @Override // defpackage.ekd
    public final man d(int i) {
        if (!a.j(i)) {
            return mgb.I(false);
        }
        man b = this.c.b(new Callable() { // from class: dqt
            @Override // java.util.concurrent.Callable
            public final Object call() {
                dqu.a.l().t("[DataCacheStorage] clearAllData triggered, %d entries removed.", dqu.this.b.a());
                return true;
            }
        });
        ogo.b(b);
        return b;
    }

    @Override // defpackage.ekd
    public final man e(int i, long j, long j2) {
        return d(i);
    }

    @Override // defpackage.ekd
    public final /* synthetic */ Optional f() {
        return Optional.empty();
    }

    @Override // defpackage.ekd
    public final boolean i(int i) {
        return a.j(i);
    }
}
