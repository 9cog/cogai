package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: lfp  reason: default package */
/* loaded from: classes.dex */
final class lfp extends lfq {
    final /* synthetic */ Iterable[] a;

    public lfp(Iterable[] iterableArr) {
        this.a = iterableArr;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new lip(new lfo(this.a));
    }
}
