package defpackage;

import android.content.Context;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: ibn  reason: default package */
/* loaded from: classes.dex */
public final class ibn implements icd {
    public final Context a;
    public final hgz b;
    private final Executor c;
    private final huz d;
    private final kas e;

    public ibn(Context context, hgz hgzVar, kas kasVar, Executor executor, huz huzVar) {
        this.a = context;
        this.b = hgzVar;
        this.e = kasVar;
        this.c = executor;
        this.d = huzVar;
    }

    @Override // defpackage.icd
    public final man a() {
        return this.e.b(new ibk(7), this.c);
    }

    public final man b(final ian ianVar, final int i) {
        man a;
        if (i <= ianVar.d) {
            ian a2 = ian.a(i);
            int ordinal = a2.ordinal();
            if (ordinal != 1) {
                if (ordinal != 2) {
                    String name = a2.name();
                    a = mgb.H(new UnsupportedOperationException("Upgrade to version " + name + "not supported!"));
                } else {
                    a = ihe.d(this.e.b(new ibl(this, 2), this.c)).e(new ibk(5), this.c).a(IOException.class, new ibk(6), this.c);
                }
            } else {
                a = ihe.d(this.e.b(new ibl(this, 4), this.c)).e(new ibk(8), this.c).a(IOException.class, new ibk(1), this.c);
            }
            return knj.D(a, new lzc() { // from class: ibi
                @Override // defpackage.lzc
                public final man a(Object obj) {
                    if (((Boolean) obj).booleanValue()) {
                        ian ianVar2 = ianVar;
                        int i2 = i;
                        ibn ibnVar = ibn.this;
                        hgz.e(ibnVar.a, ian.a(i2));
                        return ibnVar.b(ianVar2, i2 + 1);
                    }
                    return mgb.I(false);
                }
            }, this.c);
        }
        return mgb.I(true);
    }

    @Override // defpackage.icd
    public final man c() {
        AtomicReference atomicReference = new AtomicReference(new ArrayList());
        return knj.C(this.e.b(new ibj(this, atomicReference, 2), this.c), new ibl(atomicReference, 3), this.c);
    }

    @Override // defpackage.icd
    public final man d() {
        if (hgz.d(this.a)) {
            this.d.t();
            Context context = this.a;
            final ian ianVar = ian.USE_CHECKSUM_ONLY;
            ian g = hgz.g(context);
            int i = ianVar.d;
            int i2 = g.d;
            if (i == i2) {
                return mgb.I(true);
            }
            if (i < i2) {
                iey.f("%s Cannot migrate back from value %s to %s. Clear everything!", "ProtoDataStoreSharedFilesMetadata", g, ianVar);
                String valueOf = String.valueOf(g);
                String valueOf2 = String.valueOf(ianVar);
                new Exception("Downgraded file key from " + valueOf + " to " + valueOf2 + ".");
                hgz.e(this.a, ianVar);
                return mgb.I(false);
            }
            return ihe.d(b(ianVar, i2 + 1)).b(Exception.class, new lzc(this) { // from class: ibm
                public final /* synthetic */ ibn a;

                {
                    this.a = this;
                }

                @Override // defpackage.lzc
                public final man a(Object obj) {
                    if (r3 != 0) {
                        this.a.i(ianVar);
                        return mgb.H((Exception) obj);
                    }
                    this.a.i(ianVar);
                    return mgb.I((Boolean) obj);
                }
            }, this.c).f(new lzc(this) { // from class: ibm
                public final /* synthetic */ ibn a;

                {
                    this.a = this;
                }

                @Override // defpackage.lzc
                public final man a(Object obj) {
                    if (r3 != 0) {
                        this.a.i(ianVar);
                        return mgb.H((Exception) obj);
                    }
                    this.a.i(ianVar);
                    return mgb.I((Boolean) obj);
                }
            }, this.c);
        }
        int i3 = iey.a;
        hgz.f(this.a);
        Context context2 = this.a;
        this.d.t();
        hgz.e(context2, ian.USE_CHECKSUM_ONLY);
        return mgb.I(false);
    }

    @Override // defpackage.icd
    public final man e(hvw hvwVar) {
        return knj.C(f(new lmy(hvwVar)), new ibl(hvwVar, 1), lzj.a);
    }

    @Override // defpackage.icd
    public final man f(lhz lhzVar) {
        return knj.C(this.e.a(), new ibj(this, lhzVar, 1), lzj.a);
    }

    @Override // defpackage.icd
    public final man g(hvw hvwVar) {
        return ihe.d(this.e.b(new ibl(gsc.E(hvwVar, this.a), 0), this.c)).e(new ibk(3), this.c).a(IOException.class, new ibk(4), this.c);
    }

    @Override // defpackage.icd
    public final man h(hvw hvwVar, hvy hvyVar) {
        return ihe.d(this.e.b(new ibj(gsc.E(hvwVar, this.a), hvyVar, 0), this.c)).e(new ibk(0), this.c).a(IOException.class, new ibk(2), this.c);
    }

    public final void i(ian ianVar) {
        if (hgz.g(this.a).d != ianVar.d && !hgz.e(this.a, ianVar)) {
            iey.c(bfn.e(ianVar, "Failed to commit migration version to disk. Fail to set target version to ", "."));
            new Exception(bfn.e(ianVar, "Fail to set target version ", "."));
        }
    }
}
