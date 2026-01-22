package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: jkj  reason: default package */
/* loaded from: classes.dex */
public final class jkj implements Iterable {
    public final Object[] a;
    public int b;
    public int c;

    public jkj() {
        hgz.aa(true);
        this.a = new Object[1025];
    }

    public static final int a(int i) {
        return (i + 1) % 1025;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new jki(this);
    }
}
