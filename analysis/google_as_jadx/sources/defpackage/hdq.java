package defpackage;

import j$.util.Optional;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: hdq  reason: default package */
/* loaded from: classes.dex */
public final class hdq implements ekd {
    public static final lph a = fmi.a;
    public final ndp b;
    private final mar c;

    public hdq(ndp ndpVar, mar marVar) {
        this.b = ndpVar;
        this.c = marVar;
    }

    private final man a() {
        return this.c.b(new Callable() { // from class: hdp
            /* JADX WARN: Type inference failed for: r5v3, types: [hcl, java.lang.Object] */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ((lpe) hdq.a.m().j("com/google/android/apps/miphone/aiai/visualcortex/settings/VisualCortexClearDataDelegate", "clearData", 46, "VisualCortexClearDataDelegate.java")).s("Clearing the visual cortex pipeline.");
                ?? r5 = hdq.this.b.a;
                if (r5 != 0) {
                    r5.a();
                }
                return true;
            }
        });
    }

    @Override // defpackage.ekd
    public final man d(int i) {
        return a();
    }

    @Override // defpackage.ekd
    public final man e(int i, long j, long j2) {
        return a();
    }

    @Override // defpackage.ekd
    public final /* synthetic */ Optional f() {
        return Optional.empty();
    }

    @Override // defpackage.ekd
    public final boolean i(int i) {
        if (i == 1) {
            return true;
        }
        return false;
    }
}
