package defpackage;

import java.util.Objects;
/* compiled from: PG */
/* renamed from: dpz  reason: default package */
/* loaded from: classes.dex */
public final class dpz implements iyw {
    public final ico a = new ico((byte[]) null, (char[]) null);
    private final izb b = dps.a;

    @Override // defpackage.iyw
    public final iyt a(iyx iyxVar) {
        Class cls = iyxVar.c;
        if (ogo.i(cls, dpu.class)) {
            return new dpy(this);
        }
        if (ogo.i(cls, dpt.class)) {
            return new dpx(this);
        }
        Objects.toString(iyxVar);
        throw new IllegalArgumentException("not supported: ".concat(iyxVar.toString()));
    }

    @Override // defpackage.iyw
    public final /* synthetic */ iyt b(iyx iyxVar) {
        return hie.o(this, iyxVar);
    }

    @Override // defpackage.iyw
    public final izb c() {
        return this.b;
    }
}
