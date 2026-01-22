package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: kzw  reason: default package */
/* loaded from: classes.dex */
public final class kzw implements Iterable {
    final /* synthetic */ CharSequence a;
    final /* synthetic */ mjx b;

    public kzw(mjx mjxVar, CharSequence charSequence) {
        this.a = charSequence;
        this.b = mjxVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.b.b(this.a);
    }

    public final String toString() {
        kze kzeVar = new kze(", ");
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        kzeVar.f(sb, this);
        sb.append(']');
        return sb.toString();
    }
}
