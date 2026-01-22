package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: oim  reason: default package */
/* loaded from: classes.dex */
public final class oim implements oib {
    public final oib a;
    public final oft b;

    public oim(oib oibVar, oft oftVar) {
        this.a = oibVar;
        this.b = oftVar;
    }

    @Override // defpackage.oib
    public final Iterator a() {
        return new oil(this);
    }
}
