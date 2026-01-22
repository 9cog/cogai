package defpackage;

import java.io.Serializable;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lhy  reason: default package */
/* loaded from: classes.dex */
public final class lhy implements Serializable {
    private static final long serialVersionUID = 0;
    final Object[] a;

    public lhy(Object[] objArr) {
        this.a = objArr;
    }

    Object readResolve() {
        return lhz.H(this.a);
    }
}
