package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: lzi  reason: default package */
/* loaded from: classes.dex */
public final class lzi extends lyw {
    private lzh b;

    public lzi(lgh lghVar, boolean z, Executor executor, lzb lzbVar) {
        super(lghVar, z, false);
        this.b = new lzf(this, lzbVar, executor);
        q();
    }

    @Override // defpackage.lyw
    public final void h() {
        lzh lzhVar = this.b;
        if (lzhVar != null) {
            lzhVar.f();
        }
    }

    @Override // defpackage.lyo
    protected final void l() {
        lzh lzhVar = this.b;
        if (lzhVar != null) {
            lzhVar.h();
        }
    }

    @Override // defpackage.lyw
    public final void s(lyv lyvVar) {
        super.s(lyvVar);
        if (lyvVar == lyv.OUTPUT_FUTURE_DONE) {
            this.b = null;
        }
    }

    public lzi(lgh lghVar, boolean z, Executor executor, Callable callable) {
        super(lghVar, z, false);
        this.b = new lzg(this, callable, executor);
        q();
    }

    @Override // defpackage.lyw
    public final void f(int i, Object obj) {
    }
}
