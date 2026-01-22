package defpackage;

import java.io.Serializable;
import java.util.Comparator;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lie  reason: default package */
/* loaded from: classes.dex */
public final class lie implements Serializable {
    private static final long serialVersionUID = 0;
    final Comparator a;
    final Object[] b;

    public lie(Comparator comparator, Object[] objArr) {
        this.a = comparator;
        this.b = objArr;
    }

    Object readResolve() {
        lid lidVar = new lid(this.a);
        lidVar.m(this.b);
        return lidVar.g();
    }
}
