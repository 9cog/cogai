package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: blg  reason: default package */
/* loaded from: classes.dex */
public final class blg implements blb {
    public final afr a = new blc();
    private final agp b;

    public blg(agp agpVar) {
        this.b = agpVar;
    }

    @Override // defpackage.blb
    public final int a() {
        return ((Number) wl.n(this.b, true, false, new bld(1, (byte[]) null))).intValue();
    }

    @Override // defpackage.blb
    public final List b() {
        return (List) wl.n(this.b, true, false, new bld(2, (char[]) null));
    }

    @Override // defpackage.blb
    public final void c(String str) {
        ogo.e(str, "appKey");
        wl.n(this.b, false, true, new blf(str, 1));
    }

    @Override // defpackage.blb
    public final void d() {
        wl.n(this.b, false, true, new bld(0));
    }

    @Override // defpackage.blb
    public final void e(long j, long j2) {
        wl.n(this.b, false, true, new ble(j, j2));
    }

    @Override // defpackage.blb
    public final void f(bla blaVar) {
        wl.n(this.b, false, true, new blf(this, blaVar, 0));
    }
}
