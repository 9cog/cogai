package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: kyw  reason: default package */
/* loaded from: classes.dex */
public final class kyw extends kyz implements Serializable {
    public static final kyw a = new kyw();
    private static final long serialVersionUID = 1;

    private Object readResolve() {
        return a;
    }

    @Override // defpackage.kyz
    protected final int a(Object obj) {
        return obj.hashCode();
    }

    @Override // defpackage.kyz
    protected final boolean b(Object obj, Object obj2) {
        return obj.equals(obj2);
    }
}
