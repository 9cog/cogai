package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: kst  reason: default package */
/* loaded from: classes.dex */
public final class kst implements Iterable {
    final /* synthetic */ Object a;

    public kst(Object obj) {
        this.a = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new kss(this.a);
    }
}
