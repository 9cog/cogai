package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: oia  reason: default package */
/* loaded from: classes.dex */
public final class oia implements oib {
    public final ofi a;
    public final oft b;

    public oia(ofi ofiVar, oft oftVar) {
        this.a = ofiVar;
        this.b = oftVar;
    }

    @Override // defpackage.oib
    public final Iterator a() {
        return new ohz(this);
    }
}
