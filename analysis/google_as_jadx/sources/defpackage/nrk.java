package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: nrk  reason: default package */
/* loaded from: classes.dex */
public final class nrk extends noa implements nzb {
    private static final nhp L;
    public static final niu q;
    public boolean A;
    public int B;
    public int C;
    public final nye D;
    public final nzf E;
    public final nyu F;
    public boolean G;
    public final obr H;
    public nzc I;
    public int J;
    public final /* synthetic */ nyn K;
    private final int M;
    public nkf r;
    public niy s;
    public Charset t;
    public boolean u;
    public final Object v;
    public List w;
    public final oyj x;
    public boolean y;
    public boolean z;

    static {
        nrj nrjVar = new nrj();
        L = nrjVar;
        q = nhq.a(":status", nrjVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nrk(nyn nynVar, int i, nxr nxrVar, Object obj, nye nyeVar, nzf nzfVar, nyu nyuVar, int i2) {
        super(i, nxrVar, nynVar.b);
        this.K = nynVar;
        this.t = StandardCharsets.UTF_8;
        this.x = new oyj();
        this.y = false;
        this.z = false;
        this.A = false;
        this.G = true;
        this.J = -1;
        this.v = obj;
        this.D = nyeVar;
        this.E = nzfVar;
        this.F = nyuVar;
        this.B = i2;
        this.C = i2;
        this.M = i2;
        int i3 = obq.a;
        this.H = obp.a;
    }

    public static Charset i(niy niyVar) {
        String str = (String) niyVar.b(nrh.h);
        if (str != null) {
            String[] split = str.split("charset=", 2);
            try {
                return Charset.forName(split[split.length - 1].trim());
            } catch (Exception unused) {
            }
        }
        return StandardCharsets.UTF_8;
    }

    public static void j(niy niyVar) {
        niyVar.d(q);
        niyVar.d(nhs.b);
        niyVar.d(nhs.a);
    }

    @Override // defpackage.noa, defpackage.ntu
    public final void e(boolean z) {
        if (!this.m) {
            this.F.h(this.J, null, npc.PROCESSED, false, nzw.CANCEL, null);
        } else {
            this.F.h(this.J, null, npc.PROCESSED, false, null, null);
        }
        hgz.an(this.n, "status should have been reported on deframer closed");
        this.k = true;
        if (this.o && z) {
            f(nkf.j.f("Encountered end-of-stream mid-frame"), true, new niy());
        }
        Runnable runnable = this.l;
        if (runnable != null) {
            runnable.run();
            this.l = null;
        }
    }

    public final nkf h(niy niyVar) {
        char charAt;
        Integer num = (Integer) niyVar.b(q);
        if (num == null) {
            return nkf.j.f("Missing HTTP status code");
        }
        String str = (String) niyVar.b(nrh.h);
        if (str != null && str.length() >= 16) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.startsWith("application/grpc") && (lowerCase.length() == 16 || (charAt = lowerCase.charAt(16)) == '+' || charAt == ';')) {
                return null;
            }
        }
        return nrh.a(num.intValue()).b("invalid content-type: ".concat(String.valueOf(str)));
    }

    public final nzc k() {
        nzc nzcVar;
        synchronized (this.v) {
            nzcVar = this.I;
        }
        return nzcVar;
    }

    @Override // defpackage.ntu
    public final void l(int i) {
        int i2 = this.C - i;
        this.C = i2;
        int i3 = this.M;
        if (i2 <= i3 * 0.5f) {
            int i4 = i3 - i2;
            this.B += i4;
            this.C = i2 + i4;
            this.D.f(this.J, i4);
        }
    }

    public final void m(nkf nkfVar, boolean z, niy niyVar) {
        if (this.A) {
            return;
        }
        this.A = true;
        if (this.G) {
            nyu nyuVar = this.F;
            nyn nynVar = this.K;
            nyuVar.v.remove(nynVar);
            nyuVar.i(nynVar);
            this.w = null;
            this.x.w();
            this.G = false;
            if (niyVar == null) {
                niyVar = new niy();
            }
            f(nkfVar, true, niyVar);
            return;
        }
        this.F.h(this.J, nkfVar, npc.PROCESSED, z, nzw.CANCEL, niyVar);
    }

    @Override // defpackage.ntu
    public final void n(Throwable th) {
        m(nkf.d(th), true, new niy());
    }

    public final void o() {
        boolean z;
        if (this.i != null) {
            z = true;
        } else {
            z = false;
        }
        hgz.am(z);
        synchronized (this.a) {
            hgz.an(!this.e, "Already allocated");
            this.e = true;
        }
        super.b();
        nxx nxxVar = this.b;
        nxxVar.b++;
        nxxVar.a.a();
    }

    public final void p(nkf nkfVar, niy niyVar) {
        m(nkfVar, false, niyVar);
    }
}
