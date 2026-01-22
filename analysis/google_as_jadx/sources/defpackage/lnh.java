package defpackage;

import j$.util.Objects;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: lnh  reason: default package */
/* loaded from: classes.dex */
public final class lnh extends llb {
    final /* synthetic */ lnj a;

    public lnh(lnj lnjVar) {
        this.a = lnjVar;
    }

    @Override // defpackage.llb
    public final Set a() {
        return new lni(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: b */
    public final Map get(Object obj) {
        if (this.a.g(obj)) {
            return new lnf(this.a, Objects.requireNonNull(obj));
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.a.g(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        return (Map) this.a.b.remove(obj);
    }
}
