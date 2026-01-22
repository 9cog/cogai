package defpackage;

import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: lkw  reason: default package */
/* loaded from: classes.dex */
final class lkw extends lkv {
    final /* synthetic */ lkx a;

    public lkw(lkx lkxVar) {
        this.a = lkxVar;
    }

    @Override // defpackage.lkv
    public final Map a() {
        return this.a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return this.a.a();
    }
}
