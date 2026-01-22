package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: oaw  reason: default package */
/* loaded from: classes.dex */
public final class oaw extends oat {
    private final oas a;
    private Object b;
    private boolean c = false;

    public oaw(oas oasVar) {
        this.a = oasVar;
    }

    @Override // defpackage.ogl
    public final void ad(nkf nkfVar, niy niyVar) {
        if (nkfVar.h()) {
            if (!this.c) {
                this.a.n(new nki(nkf.j.f("No value received for unary call"), niyVar));
            }
            this.a.d(this.b);
            return;
        }
        this.a.n(new nki(nkfVar, niyVar));
    }

    @Override // defpackage.ogl
    public final void af(Object obj) {
        if (!this.c) {
            this.b = obj;
            this.c = true;
            return;
        }
        throw new nki(nkf.j.f("More than one value received for unary call"));
    }

    @Override // defpackage.oat
    public final void f() {
        this.a.a.c(2);
    }

    @Override // defpackage.ogl
    public final void ae(niy niyVar) {
    }
}
