package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: lih  reason: default package */
/* loaded from: classes.dex */
public abstract class lih extends ldu implements Serializable {
    private static final long serialVersionUID = 912559;

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static lnk t(Object obj, Object obj2, Object obj3) {
        a.x(obj, "rowKey");
        a.x(obj2, "columnKey");
        a.x(obj3, "value");
        return new lnn(obj, obj2, obj3);
    }

    @Override // defpackage.ldu
    public final /* bridge */ /* synthetic */ Iterator c() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.ldu
    @Deprecated
    public final void f() {
        throw new UnsupportedOperationException();
    }

    public abstract lgy j();

    public abstract lgy k();

    @Override // defpackage.lnl
    public /* bridge */ /* synthetic */ Map n() {
        throw null;
    }

    public final lgh o() {
        Collection collection = this.a;
        if (collection == null) {
            collection = b();
            this.a = collection;
        }
        return (lgh) collection;
    }

    public final lgy p(Object obj) {
        a.x(obj, "rowKey");
        return (lgy) hgz.aB((lgy) k().get(obj), lmh.a);
    }

    @Override // defpackage.ldu, defpackage.lnl
    /* renamed from: q */
    public final lhz d() {
        return (lhz) super.d();
    }

    public final lhz r() {
        return j().keySet();
    }

    public final lhz s() {
        return k().keySet();
    }

    abstract Object writeReplace();
}
