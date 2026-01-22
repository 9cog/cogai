package defpackage;

import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: itn  reason: default package */
/* loaded from: classes.dex */
final class itn implements itk {
    private final Executor a;

    public itn(Executor executor) {
        this.a = executor;
    }

    @Override // defpackage.itk
    public final void a(mer merVar) {
        this.a.execute(merVar);
    }

    @Override // defpackage.itk
    public final boolean c() {
        return false;
    }

    @Override // defpackage.itk
    public final void b(meq meqVar, boolean z) {
    }
}
