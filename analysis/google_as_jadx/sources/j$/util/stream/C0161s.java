package j$.util.stream;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
/* renamed from: j$.util.stream.s  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class C0161s extends AbstractSet {
    final /* synthetic */ C0166t a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0161s(C0166t c0166t) {
        this.a = c0166t;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        Boolean bool = Boolean.FALSE;
        C0166t c0166t = this.a;
        return j$.desugar.sun.nio.fs.g.b(new Object[]{new AbstractMap.SimpleImmutableEntry(bool, c0166t.b), new AbstractMap.SimpleImmutableEntry(Boolean.TRUE, c0166t.a)}).iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 2;
    }
}
