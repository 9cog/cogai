package defpackage;
/* compiled from: PG */
/* renamed from: lae  reason: default package */
/* loaded from: classes.dex */
public final class lae implements lab {
    private static final lab a = new lab() { // from class: lad
        @Override // defpackage.lab
        public final Object a() {
            throw new IllegalStateException();
        }
    };
    private volatile lab b;
    private Object c;
    private final luy d = new luy(null, null);

    public lae(lab labVar) {
        hgz.at(labVar);
        this.b = labVar;
    }

    @Override // defpackage.lab
    public final Object a() {
        lab labVar = this.b;
        lab labVar2 = a;
        if (labVar != labVar2) {
            synchronized (this.d) {
                if (this.b != labVar2) {
                    Object a2 = this.b.a();
                    this.c = a2;
                    this.b = labVar2;
                    return a2;
                }
            }
        }
        return this.c;
    }

    public final String toString() {
        Object obj = this.b;
        if (obj == a) {
            obj = "<supplier that returned " + String.valueOf(this.c) + ">";
        }
        return bfn.e(obj, "Suppliers.memoize(", ")");
    }
}
