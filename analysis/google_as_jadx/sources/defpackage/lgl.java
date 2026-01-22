package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: lgl  reason: default package */
/* loaded from: classes.dex */
public final class lgl extends lgf {
    public lgl() {
        super(4);
    }

    @Override // defpackage.lgf, defpackage.lgg
    public final /* synthetic */ void c(Object obj) {
        super.b(obj);
    }

    @Override // defpackage.lgg
    /* renamed from: g */
    public final lgq f() {
        this.c = true;
        return lgq.g(this.a, this.b);
    }

    public final void h(Object obj) {
        super.b(obj);
    }

    public final void i(Iterable iterable) {
        super.d(iterable);
    }

    public final void j(Iterator it) {
        while (it.hasNext()) {
            super.b(it.next());
        }
    }

    public lgl(int i) {
        super(i);
    }
}
