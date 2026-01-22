package defpackage;

import java.io.Serializable;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lgo  reason: default package */
/* loaded from: classes.dex */
public final class lgo implements Serializable {
    private static final long serialVersionUID = 0;
    final Object[] a;

    public lgo(Object[] objArr) {
        this.a = objArr;
    }

    Object readResolve() {
        return lgq.l(this.a);
    }
}
