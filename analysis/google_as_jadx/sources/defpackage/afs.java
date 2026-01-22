package defpackage;
/* compiled from: PG */
/* renamed from: afs  reason: default package */
/* loaded from: classes.dex */
public abstract class afs extends agz {
    public afs(agp agpVar) {
        super(agpVar);
    }

    public final void b(Object obj) {
        akg d = d();
        try {
            c(d, obj);
            d.a.executeInsert();
        } finally {
            f(d);
        }
    }

    protected abstract void c(akg akgVar, Object obj);
}
