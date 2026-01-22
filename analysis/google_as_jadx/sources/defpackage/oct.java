package defpackage;

import java.util.RandomAccess;
/* compiled from: PG */
/* renamed from: oct  reason: default package */
/* loaded from: classes.dex */
final class oct extends ocu implements RandomAccess {
    private final ocu a;
    private final int b;
    private final int c;

    public oct(ocu ocuVar, int i, int i2) {
        this.a = ocuVar;
        this.b = i;
        obr.h(i, i2, ocuVar.a());
        this.c = i2 - i;
    }

    @Override // defpackage.ocq
    public final int a() {
        return this.c;
    }

    @Override // defpackage.ocu, java.util.List
    public final Object get(int i) {
        obr.f(i, this.c);
        return this.a.get(this.b + i);
    }
}
