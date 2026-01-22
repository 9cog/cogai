package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: oik  reason: default package */
/* loaded from: classes.dex */
public final class oik implements oib {
    public final oib a;
    public final int b;

    public oik(oib oibVar, int i) {
        this.a = oibVar;
        this.b = i;
    }

    @Override // defpackage.oib
    public final Iterator a() {
        return new oij(this);
    }
}
