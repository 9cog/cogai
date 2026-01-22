package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: ohv  reason: default package */
/* loaded from: classes.dex */
public final class ohv implements oib {
    public final oib a;
    public final int b;

    public ohv(oib oibVar, int i) {
        this.a = oibVar;
        this.b = i;
    }

    @Override // defpackage.oib
    public final Iterator a() {
        return new ohu(this);
    }
}
