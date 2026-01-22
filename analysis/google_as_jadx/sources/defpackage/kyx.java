package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: kyx  reason: default package */
/* loaded from: classes.dex */
public final class kyx extends kyz implements Serializable {
    public static final kyx a = new kyx();
    private static final long serialVersionUID = 1;

    private Object readResolve() {
        return a;
    }

    @Override // defpackage.kyz
    protected final int a(Object obj) {
        return System.identityHashCode(obj);
    }

    @Override // defpackage.kyz
    protected final boolean b(Object obj, Object obj2) {
        return false;
    }
}
