package defpackage;

import j$.util.Objects;
import java.util.Set;
/* compiled from: PG */
/* renamed from: bjw  reason: default package */
/* loaded from: classes.dex */
public final class bjw {
    private static final lph h = fkx.a;
    public nco a;
    public nco b;
    public nco c;
    public nco d;
    public nco e;
    public nco f;
    eqg g;

    public final void a(final nco ncoVar, final bnr bnrVar, final bns bnsVar) {
        int ordinal = bnsVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                return;
            }
            dwy.f(new Runnable() { // from class: bju
                @Override // java.lang.Runnable
                public final void run() {
                    bjw.this.b(ncoVar, bnrVar, bnsVar);
                }
            });
            return;
        }
        b(ncoVar, bnrVar, bnsVar);
    }

    public final void b(nco ncoVar, bnr bnrVar, bns bnsVar) {
        ((lpe) h.l().j("com/google/android/apps/miphone/aiai/AiAiInitializers", "runInitializers", 88, "AiAiInitializers.java")).K("Initializing %s modules in process: %s and thread: %s", ncoVar.a(), bnrVar, bnsVar);
        for (final bnt bntVar : (Set) ncoVar.a()) {
            try {
                eqg eqgVar = this.g;
                eqgVar.a(bntVar.getClass().getName(), "initialize");
                Objects.requireNonNull(bntVar);
                eqgVar.h(new Runnable() { // from class: bjv
                    @Override // java.lang.Runnable
                    public final void run() {
                        bnt.this.k();
                    }
                });
            } catch (Throwable th) {
                ((lpe) ((lpe) ((lpe) h.g()).i(th)).j("com/google/android/apps/miphone/aiai/AiAiInitializers", "runInitializers", 'c', "AiAiInitializers.java")).s("Error happened executing app initializer");
            }
        }
    }
}
