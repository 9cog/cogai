package defpackage;
/* compiled from: PG */
/* renamed from: olq  reason: default package */
/* loaded from: classes.dex */
public abstract class olq extends ori implements oku, olh {
    public olt d;

    public abstract void a(Throwable th);

    public abstract boolean b();

    @Override // defpackage.olh
    public final oly bB() {
        return null;
    }

    @Override // defpackage.oku
    public final void bC() {
        Object B;
        Object f;
        ori oriVar;
        orm ormVar;
        olt e = e();
        do {
            B = e.B();
            if (B instanceof olq) {
                if (B != this) {
                    return;
                }
            } else if ((B instanceof olh) && ((olh) B).bB() != null) {
                do {
                    f = f();
                    if (f instanceof orm) {
                        ori oriVar2 = ((orm) f).a;
                        return;
                    } else if (f == this) {
                        ori oriVar3 = (ori) f;
                        return;
                    } else {
                        ogo.c(f, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        oriVar = (ori) f;
                        ormVar = (orm) oriVar.g.a;
                        if (ormVar == null) {
                            ormVar = new orm(oriVar);
                            oriVar.g.b(ormVar);
                        }
                    }
                } while (!this.e.d(f, ormVar));
                oriVar.g();
                return;
            } else {
                return;
            }
        } while (!e.d.d(B, olu.g));
    }

    @Override // defpackage.olh
    public final boolean bD() {
        return true;
    }

    public final olt e() {
        olt oltVar = this.d;
        if (oltVar != null) {
            return oltVar;
        }
        ogo.h("job");
        return null;
    }

    @Override // defpackage.ori
    public final String toString() {
        String a = okl.a(this);
        String b = okl.b(this);
        String b2 = okl.b(e());
        return a + "@" + b + "[job@" + b2 + "]";
    }
}
