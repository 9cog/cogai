package defpackage;
/* compiled from: PG */
/* renamed from: nej  reason: default package */
/* loaded from: classes.dex */
public final class nej implements neh {
    private static final Object a = new Object();
    private volatile neh b;
    private volatile Object c = a;

    private nej(neh nehVar) {
        this.b = nehVar;
    }

    public static neh b(neh nehVar) {
        if (!(nehVar instanceof nej) && !(nehVar instanceof nec)) {
            return new nej(nehVar);
        }
        return nehVar;
    }

    @Override // defpackage.obt, defpackage.obs
    public final Object a() {
        Object obj = this.c;
        if (obj == a) {
            neh nehVar = this.b;
            if (nehVar == null) {
                return this.c;
            }
            Object a2 = nehVar.a();
            this.c = a2;
            this.b = null;
            return a2;
        }
        return obj;
    }
}
