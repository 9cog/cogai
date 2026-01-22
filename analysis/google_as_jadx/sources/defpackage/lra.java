package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: lra  reason: default package */
/* loaded from: classes.dex */
public final class lra extends lre {
    public static final lra a = new lra(lrg.a);
    public final AtomicReference b;

    public lra(lre lreVar) {
        this.b = new AtomicReference(lreVar);
    }

    @Override // defpackage.lre
    public final lpt a() {
        return ((lre) this.b.get()).a();
    }

    @Override // defpackage.lre
    public final lrm b() {
        return ((lre) this.b.get()).b();
    }

    @Override // defpackage.lre
    public final void c(String str, Level level, boolean z) {
        ((lre) this.b.get()).c(str, level, z);
    }
}
