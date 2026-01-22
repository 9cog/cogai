package defpackage;
/* compiled from: PG */
/* renamed from: nec  reason: default package */
/* loaded from: classes.dex */
public final class nec implements neh, nco {
    private static final Object a = new Object();
    private volatile neh b;
    private volatile Object c = a;

    private nec(neh nehVar) {
        this.b = nehVar;
    }

    public static nco b(neh nehVar) {
        if (nehVar instanceof nco) {
            return (nco) nehVar;
        }
        ogl.U(nehVar);
        return new nec(nehVar);
    }

    public static neh c(neh nehVar) {
        ogl.U(nehVar);
        if (nehVar instanceof nec) {
            return nehVar;
        }
        return new nec(nehVar);
    }

    private final synchronized Object d() {
        Object obj = this.c;
        Object obj2 = a;
        if (obj == obj2) {
            Object a2 = this.b.a();
            Object obj3 = this.c;
            if (obj3 != obj2 && obj3 != a2) {
                throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + a2 + ". This is likely due to a circular dependency.");
            }
            this.c = a2;
            this.b = null;
            return a2;
        }
        return obj;
    }

    @Override // defpackage.obt, defpackage.obs
    public final Object a() {
        Object obj = this.c;
        if (obj == a) {
            return d();
        }
        return obj;
    }
}
