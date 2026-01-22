package defpackage;

import com.google.android.apps.miphone.aiai.actions.data.federated.ActionDatabase;
import j$.util.Optional;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: bnd  reason: default package */
/* loaded from: classes.dex */
public final class bnd implements bme {
    public static final lph a;
    public final ActionDatabase b;
    private final maq c;

    static {
        lph lphVar = fmf.a;
        ogo.d(lphVar, "textClassifier(...)");
        a = lphVar;
    }

    public bnd(ActionDatabase actionDatabase, maq maqVar) {
        ogo.e(actionDatabase, "actionDb");
        this.b = actionDatabase;
        this.c = maqVar;
    }

    @Override // defpackage.bme
    public final boolean a() {
        ActionDatabase actionDatabase = this.b;
        abo aboVar = actionDatabase.k;
        jbg jbgVar = actionDatabase.j;
        if (jbgVar == null) {
            ogo.h("connectionManager");
            jbgVar = null;
        }
        return jbgVar.b();
    }

    @Override // defpackage.ekd
    public final man d(final int i) {
        man b = this.c.b(new Callable() { // from class: bnc
            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (!a.j(i)) {
                    return false;
                }
                wl.n(((blt) bnd.this.b.z()).a, false, true, new bls(0));
                bnd.a.l().s("BrellaDataManager - All stored data in DB was cleared.");
                return true;
            }
        });
        ogo.d(b, "submit(...)");
        return b;
    }

    @Override // defpackage.ekd
    public final man e(final int i, final long j, final long j2) {
        man b = this.c.b(new Callable() { // from class: bnb
            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (!a.j(i)) {
                    return false;
                }
                final long j3 = j2;
                final long j4 = j;
                wl.n(((blt) bnd.this.b.z()).a, false, true, new oft() { // from class: blr
                    @Override // defpackage.oft
                    public final Object a(Object obj) {
                        aih l = ((bdx) obj).l("DELETE FROM actions WHERE timestamp_millis >= ? AND timestamp_millis < ?");
                        long j5 = j3;
                        try {
                            l.g(1, j4);
                            l.g(2, j5);
                            l.m();
                            l.j();
                            return null;
                        } catch (Throwable th) {
                            l.j();
                            throw th;
                        }
                    }
                });
                bnd.a.l().C("BrellaDataManager - DB data cleared between [%d,%d).", j4, j3);
                return true;
            }
        });
        ogo.d(b, "submit(...)");
        return b;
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
