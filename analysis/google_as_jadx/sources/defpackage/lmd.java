package defpackage;

import j$.util.Objects;
import java.util.AbstractMap;
/* compiled from: PG */
/* renamed from: lmd  reason: default package */
/* loaded from: classes.dex */
final class lmd extends lgq {
    final /* synthetic */ lme a;

    public lmd(lme lmeVar) {
        this.a = lmeVar;
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        return true;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        hgz.as(i, this.a.c);
        lme lmeVar = this.a;
        int i2 = i + i;
        Object requireNonNull = Objects.requireNonNull(lmeVar.a[lmeVar.b + i2]);
        lme lmeVar2 = this.a;
        return new AbstractMap.SimpleImmutableEntry(requireNonNull, Objects.requireNonNull(lmeVar2.a[i2 + (lmeVar2.b ^ 1)]));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.c;
    }

    @Override // defpackage.lgq, defpackage.lgh
    public Object writeReplace() {
        return super.writeReplace();
    }
}
