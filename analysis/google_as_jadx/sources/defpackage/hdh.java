package defpackage;

import android.graphics.Insets;
import android.os.IBinder;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: hdh  reason: default package */
/* loaded from: classes.dex */
public final class hdh implements hda {
    public static final bqp a = bqp.a().a();
    public final bqu b;
    public final String c;
    public final bra d;
    public final hdo e;
    public bqp f;
    private final brc k;
    private final dyy i = new dyy();
    public long g = -1;
    public boolean h = false;
    private final Map j = new HashMap();
    private final Set l = new HashSet();

    private hdh(bqu bquVar, String str, bra braVar, bqp bqpVar, hdo hdoVar, hda hdaVar) {
        this.b = bquVar;
        this.c = str;
        this.d = braVar;
        this.f = bqpVar;
        this.e = hdoVar;
        this.k = hdaVar;
        Insets insets = Insets.NONE;
    }

    public static hdh r(bqu bquVar, String str, bqp bqpVar, hdo hdoVar, hda hdaVar) {
        hde hdeVar = new hde();
        if (bqpVar == null) {
            bqpVar = a;
        }
        return t(bquVar, str, hdeVar, bqpVar, hdoVar, hdaVar);
    }

    public static hdh t(bqu bquVar, String str, bra braVar, bqp bqpVar, hdo hdoVar, hda hdaVar) {
        hdh hdhVar = new hdh(bquVar, str, braVar, bqpVar, hdoVar, hdaVar);
        if (hdaVar != null) {
            hdaVar.p(hdhVar);
        }
        hdhVar.u();
        return hdhVar;
    }

    @Override // defpackage.brc
    public final long a() {
        return this.g;
    }

    @Override // defpackage.brc
    public final IBinder b() {
        return this.f.e;
    }

    @Override // defpackage.brc
    public final bqp c() {
        return this.f;
    }

    @Override // defpackage.brc
    public final bqu d() {
        return this.b;
    }

    @Override // defpackage.brc
    public final bra e() {
        return this.d;
    }

    @Override // defpackage.brc
    public final brc f() {
        return this.k;
    }

    @Override // defpackage.brc
    public final brd g() {
        return this.e;
    }

    @Override // defpackage.brc
    public final lhz h() {
        return lhz.G(this.l);
    }

    @Override // defpackage.brc
    public final lhz i() {
        if (this.l.isEmpty()) {
            return lmi.a;
        }
        HashSet hashSet = new HashSet();
        ArrayDeque arrayDeque = new ArrayDeque(h());
        while (!arrayDeque.isEmpty()) {
            brc brcVar = (brc) arrayDeque.poll();
            hashSet.add(brcVar);
            if (brcVar.h() != null && !brcVar.h().isEmpty()) {
                arrayDeque.addAll(brcVar.h());
            }
        }
        return lhz.G(hashSet);
    }

    @Override // defpackage.brc
    public final String j() {
        brc brcVar = this.k;
        if (brcVar == null) {
            return null;
        }
        return brcVar.k();
    }

    @Override // defpackage.brc
    public final String k() {
        return this.c;
    }

    @Override // defpackage.brc
    public final void l(String str, bra braVar) {
        if (j() != null) {
            return;
        }
        this.j.put(str, braVar);
    }

    @Override // defpackage.brc
    public final void m(String str) {
        if (j() != null) {
            return;
        }
        this.j.remove(str);
    }

    @Override // defpackage.hda
    public final dyy n() {
        return this.i;
    }

    @Override // defpackage.hda
    public final hdo o() {
        return this.e;
    }

    @Override // defpackage.hda
    public final void p(brc brcVar) {
        if (equals(brcVar)) {
            return;
        }
        this.l.add(brcVar);
    }

    @Override // defpackage.hda
    public final void q(long j) {
        this.g = j;
    }

    public final void u() {
        brc v;
        if (!wr.w(this) && (v = wr.v(this)) != null) {
            v.l(this.c, this.d);
        }
    }

    @Override // defpackage.hda
    public final void s() {
    }
}
