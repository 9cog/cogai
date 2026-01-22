package defpackage;

import android.os.IBinder;
/* compiled from: PG */
/* renamed from: hcn  reason: default package */
/* loaded from: classes.dex */
public final class hcn implements hda {
    public final hdo a;
    private final dyy b = new dyy();
    private final hcm c = new hcm();
    private final bqp d = bqp.a().a();
    private long f = -1;
    private bqu e = bqu.a;

    public hcn(hdo hdoVar) {
        this.a = hdoVar;
    }

    @Override // defpackage.brc
    public final long a() {
        return this.f;
    }

    @Override // defpackage.brc
    public final IBinder b() {
        return null;
    }

    @Override // defpackage.brc
    public final bqp c() {
        return this.d;
    }

    @Override // defpackage.brc
    public final bqu d() {
        return this.e;
    }

    @Override // defpackage.brc
    public final bra e() {
        return this.c;
    }

    @Override // defpackage.brc
    public final /* bridge */ /* synthetic */ brc f() {
        return null;
    }

    @Override // defpackage.brc
    public final brd g() {
        return this.a;
    }

    @Override // defpackage.brc
    public final lhz h() {
        return lmi.a;
    }

    @Override // defpackage.brc
    public final lhz i() {
        return lmi.a;
    }

    @Override // defpackage.brc
    public final String j() {
        return null;
    }

    @Override // defpackage.brc
    public final String k() {
        return "<ACTIVITY_EVENT>";
    }

    @Override // defpackage.hda
    public final dyy n() {
        return this.b;
    }

    @Override // defpackage.hda
    public final hdo o() {
        return this.a;
    }

    @Override // defpackage.hda
    public final void q(long j) {
        this.f = j;
    }

    public final void r(bqu bquVar) {
        if (bquVar == null) {
            bquVar = bqu.a;
        }
        this.e = bquVar;
        this.b.b();
    }

    @Override // defpackage.hda
    public final void s() {
    }

    @Override // defpackage.brc
    public final void m(String str) {
    }

    @Override // defpackage.hda
    public final void p(brc brcVar) {
    }

    @Override // defpackage.brc
    public final void l(String str, bra braVar) {
    }
}
