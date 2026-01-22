package defpackage;

import java.io.ObjectInputStream;
import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lbm  reason: default package */
/* loaded from: classes.dex */
final class lbm extends lbr implements Serializable, las {
    private static final long serialVersionUID = 1;
    transient las a;

    public lbm(lco lcoVar) {
        super(lcoVar);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        this.a = c().i(this.n);
    }

    private Object readResolve() {
        return this.a;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        return ((lbp) this.a).c(obj);
    }

    @Override // defpackage.las
    public final Object b(Object obj) {
        throw null;
    }
}
