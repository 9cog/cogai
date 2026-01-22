package defpackage;
/* compiled from: PG */
/* renamed from: ori  reason: default package */
/* loaded from: classes.dex */
public class ori {
    public final ojc e = new ojc(this, ojd.a);
    public final ojc f;
    public final ojc g;

    public ori() {
        ojd ojdVar = ojd.a;
        this.f = new ojc(this, ojdVar);
        this.g = new ojc(null, ojdVar);
    }

    public boolean bF() {
        return f() instanceof orm;
    }

    public final Object f() {
        return this.e.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
        if (r3.e.d(r2, ((defpackage.orm) r4).a) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ori g() {
        while (true) {
            ori oriVar = (ori) this.f.a;
            ori oriVar2 = oriVar;
            while (true) {
                ori oriVar3 = null;
                while (true) {
                    Object obj = oriVar2.e.a;
                    if (obj == this) {
                        if (oriVar == oriVar2) {
                            return oriVar2;
                        }
                        if (this.f.d(oriVar, oriVar2)) {
                            return oriVar2;
                        }
                    } else if (bF()) {
                        return null;
                    } else {
                        if (obj instanceof orm) {
                            if (oriVar3 != null) {
                                break;
                            }
                            oriVar2 = (ori) oriVar2.f.a;
                        } else {
                            ogo.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                            oriVar3 = oriVar2;
                            oriVar2 = (ori) obj;
                        }
                    }
                }
                oriVar2 = oriVar3;
            }
        }
    }

    public final ori h() {
        orm ormVar;
        Object f = f();
        if (f instanceof orm) {
            ormVar = (orm) f;
        } else {
            ormVar = null;
        }
        if (ormVar != null) {
            return ormVar.a;
        }
        ogo.c(f, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (ori) f;
    }

    public final ori i() {
        ori g = g();
        if (g == null) {
            Object obj = this.f.a;
            while (true) {
                ori oriVar = (ori) obj;
                if (!oriVar.bF()) {
                    return oriVar;
                }
                obj = oriVar.f.a;
            }
        } else {
            return g;
        }
    }

    public final void j(int i) {
        l(new orf(i), i);
    }

    public final void k(ori oriVar) {
        ori oriVar2;
        do {
            oriVar2 = (ori) oriVar.f.a;
            if (f() != oriVar) {
                return;
            }
        } while (!oriVar.f.d(oriVar2, this));
        if (bF()) {
            oriVar.g();
        }
    }

    public final boolean l(ori oriVar, int i) {
        ori i2;
        do {
            i2 = i();
            if (i2 instanceof orf) {
                if ((((orf) i2).a & i) == 0 && i2.l(oriVar, i)) {
                    return true;
                }
                return false;
            }
            oriVar.f.b(i2);
            oriVar.e.b(this);
        } while (!i2.e.d(this, oriVar));
        oriVar.k(this);
        return true;
    }

    public String toString() {
        ogr ogrVar = new ogr(this) { // from class: orh
            @Override // defpackage.ogr
            public final Object b() {
                return okl.a(this.c);
            }
        };
        String b = okl.b(this);
        return ogrVar + "@" + b;
    }
}
