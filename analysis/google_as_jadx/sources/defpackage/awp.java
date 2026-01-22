package defpackage;

import android.util.Log;
import androidx.work.OverwritingInputMerger;
/* compiled from: PG */
/* renamed from: awp */
/* loaded from: classes.dex */
public final class awp {
    public static final /* synthetic */ int y = 0;
    private static final String z = apt.a("WorkSpec");
    public final String a;
    public aqg b;
    public String c;
    public String d;
    public apa e;
    public apa f;
    public long g;
    public long h;
    public long i;
    public aow j;
    public int k;
    public aor l;
    public long m;
    public long n;
    public long o;
    public long p;
    public boolean q;
    public aqd r;
    public int s;
    public final int t;
    public long u;
    public int v;
    public final int w;
    public String x;

    public awp(String str, aqg aqgVar, String str2, String str3, apa apaVar, apa apaVar2, long j, long j2, long j3, aow aowVar, int i, aor aorVar, long j4, long j5, long j6, long j7, boolean z2, aqd aqdVar, int i2, int i3, long j8, int i4, int i5, String str4) {
        ogo.e(str, "id");
        ogo.e(aqgVar, "state");
        ogo.e(str2, "workerClassName");
        ogo.e(str3, "inputMergerClassName");
        ogo.e(apaVar, "input");
        ogo.e(apaVar2, "output");
        ogo.e(aowVar, "constraints");
        ogo.e(aorVar, "backoffPolicy");
        ogo.e(aqdVar, "outOfQuotaPolicy");
        this.a = str;
        this.b = aqgVar;
        this.c = str2;
        this.d = str3;
        this.e = apaVar;
        this.f = apaVar2;
        this.g = j;
        this.h = j2;
        this.i = j3;
        this.j = aowVar;
        this.k = i;
        this.l = aorVar;
        this.m = j4;
        this.n = j5;
        this.o = j6;
        this.p = j7;
        this.q = z2;
        this.r = aqdVar;
        this.s = i2;
        this.t = i3;
        this.u = j8;
        this.v = i4;
        this.w = i5;
        this.x = str4;
    }

    public static /* synthetic */ awp f(awp awpVar, String str, aqg aqgVar, String str2, apa apaVar, int i, long j, int i2, int i3, long j2, int i4, int i5) {
        String str3;
        aqg aqgVar2;
        String str4;
        String str5;
        apa apaVar2;
        apa apaVar3;
        long j3;
        long j4;
        long j5;
        aow aowVar;
        int i6;
        aor aorVar;
        String str6;
        long j6;
        long j7;
        long j8;
        long j9;
        boolean z2;
        aqd aqdVar;
        int i7;
        int i8;
        long j10;
        long j11;
        int i9;
        if ((i5 & 1) != 0) {
            str3 = awpVar.a;
        } else {
            str3 = str;
        }
        if ((i5 & 2) != 0) {
            aqgVar2 = awpVar.b;
        } else {
            aqgVar2 = aqgVar;
        }
        if ((i5 & 4) != 0) {
            str4 = awpVar.c;
        } else {
            str4 = str2;
        }
        if ((i5 & 8) != 0) {
            str5 = awpVar.d;
        } else {
            str5 = null;
        }
        if ((i5 & 16) != 0) {
            apaVar2 = awpVar.e;
        } else {
            apaVar2 = apaVar;
        }
        if ((i5 & 32) != 0) {
            apaVar3 = awpVar.f;
        } else {
            apaVar3 = null;
        }
        if ((i5 & 64) != 0) {
            j3 = awpVar.g;
        } else {
            j3 = 0;
        }
        if ((i5 & 128) != 0) {
            j4 = awpVar.h;
        } else {
            j4 = 0;
        }
        if ((i5 & 256) != 0) {
            j5 = awpVar.i;
        } else {
            j5 = 0;
        }
        if ((i5 & 512) != 0) {
            aowVar = awpVar.j;
        } else {
            aowVar = null;
        }
        if ((i5 & 1024) != 0) {
            i6 = awpVar.k;
        } else {
            i6 = i;
        }
        if ((i5 & 2048) != 0) {
            aorVar = awpVar.l;
        } else {
            aorVar = null;
        }
        if ((i5 & 4096) != 0) {
            str6 = str3;
            j6 = awpVar.m;
        } else {
            str6 = str3;
            j6 = 0;
        }
        if ((i5 & 8192) != 0) {
            j7 = awpVar.n;
        } else {
            j7 = j;
        }
        if ((i5 & 16384) != 0) {
            j8 = awpVar.o;
        } else {
            j8 = 0;
        }
        if ((32768 & i5) != 0) {
            j9 = awpVar.p;
        } else {
            j9 = 0;
        }
        if ((65536 & i5) != 0) {
            z2 = awpVar.q;
        } else {
            z2 = false;
        }
        boolean z3 = z2;
        if ((131072 & i5) != 0) {
            aqdVar = awpVar.r;
        } else {
            aqdVar = null;
        }
        if ((262144 & i5) != 0) {
            i7 = awpVar.s;
        } else {
            i7 = i2;
        }
        if ((524288 & i5) != 0) {
            i8 = awpVar.t;
        } else {
            i8 = i3;
        }
        if ((1048576 & i5) != 0) {
            j10 = j4;
            j11 = awpVar.u;
        } else {
            j10 = j4;
            j11 = j2;
        }
        if ((i5 & 2097152) != 0) {
            i9 = awpVar.v;
        } else {
            i9 = i4;
        }
        int i10 = awpVar.w;
        String str7 = awpVar.x;
        String str8 = str6;
        ogo.e(str8, "id");
        ogo.e(aqgVar2, "state");
        ogo.e(str4, "workerClassName");
        ogo.e(str5, "inputMergerClassName");
        ogo.e(apaVar2, "input");
        ogo.e(apaVar3, "output");
        ogo.e(aowVar, "constraints");
        ogo.e(aorVar, "backoffPolicy");
        ogo.e(aqdVar, "outOfQuotaPolicy");
        aor aorVar2 = aorVar;
        return new awp(str8, aqgVar2, str4, str5, apaVar2, apaVar3, j3, j10, j5, aowVar, i6, aorVar2, j6, j7, j8, j9, z3, aqdVar, i7, i8, j11, i9, i10, str7);
    }

    public final long a() {
        return ann.f(d(), this.k, this.l, this.m, this.n, this.s, e(), this.g, this.i, this.h, this.u);
    }

    public final void b(long j) {
        if (j < 900000) {
            apt.b();
            Log.w(z, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        long k = ogl.k(j, 900000L);
        long k2 = ogl.k(j, 900000L);
        if (k < 900000) {
            apt.b();
            Log.w(z, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        this.h = ogl.k(k, 900000L);
        if (k2 < 300000) {
            apt.b();
            Log.w(z, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (k2 > this.h) {
            apt.b();
            Log.w(z, a.as(k, "Flex duration greater than interval duration; Changed to "));
        }
        this.i = ogl.m(k2, 300000L, this.h);
    }

    public final boolean c() {
        if (!ogo.i(aow.a, this.j)) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        if (this.b == aqg.ENQUEUED && this.k > 0) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        if (this.h != 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof awp)) {
            return false;
        }
        awp awpVar = (awp) obj;
        if (ogo.i(this.a, awpVar.a) && this.b == awpVar.b && ogo.i(this.c, awpVar.c) && ogo.i(this.d, awpVar.d) && ogo.i(this.e, awpVar.e) && ogo.i(this.f, awpVar.f) && this.g == awpVar.g && this.h == awpVar.h && this.i == awpVar.i && ogo.i(this.j, awpVar.j) && this.k == awpVar.k && this.l == awpVar.l && this.m == awpVar.m && this.n == awpVar.n && this.o == awpVar.o && this.p == awpVar.p && this.q == awpVar.q && this.r == awpVar.r && this.s == awpVar.s && this.t == awpVar.t && this.u == awpVar.u && this.v == awpVar.v && this.w == awpVar.w && ogo.i(this.x, awpVar.x)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode();
        int l = a.l(this.g);
        int l2 = a.l(this.h);
        int l3 = (((((((((((hashCode2 * 31) + l) * 31) + l2) * 31) + a.l(this.i)) * 31) + this.j.hashCode()) * 31) + this.k) * 31) + this.l.hashCode();
        int l4 = a.l(this.m);
        int l5 = a.l(this.n);
        int l6 = a.l(this.o);
        int l7 = a.l(this.p);
        int g = (((((((((((((l3 * 31) + l4) * 31) + l5) * 31) + l6) * 31) + l7) * 31) + a.g(this.q)) * 31) + this.r.hashCode()) * 31) + this.s;
        int l8 = (((((g * 31) + this.t) * 31) + a.l(this.u)) * 31) + this.v;
        String str = this.x;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return (((l8 * 31) + this.w) * 31) + hashCode;
    }

    public final String toString() {
        return "{WorkSpec: " + this.a + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ awp(String str, aqg aqgVar, String str2, String str3, apa apaVar, apa apaVar2, long j, long j2, long j3, aow aowVar, int i, aor aorVar, long j4, long j5, long j6, long j7, boolean z2, aqd aqdVar, int i2, long j8, int i3, int i4, String str4, int i5) {
        this(str, r4, str2, r6, (i5 & 16) != 0 ? apa.a : apaVar, (i5 & 32) != 0 ? apa.a : apaVar2, (i5 & 64) != 0 ? 0L : j, (i5 & 128) != 0 ? 0L : j2, (i5 & 256) != 0 ? 0L : j3, (i5 & 512) != 0 ? aow.a : aowVar, (i5 & 1024) != 0 ? 0 : i, (i5 & 2048) != 0 ? aor.EXPONENTIAL : aorVar, (i5 & 4096) != 0 ? 30000L : j4, (i5 & 8192) != 0 ? -1L : j5, (i5 & 16384) != 0 ? 0L : j6, (32768 & i5) != 0 ? -1L : j7, ((65536 & i5) == 0) & z2, (131072 & i5) != 0 ? aqd.RUN_AS_NON_EXPEDITED_WORK_REQUEST : aqdVar, (262144 & i5) != 0 ? 0 : i2, 0, (1048576 & i5) != 0 ? Long.MAX_VALUE : j8, (2097152 & i5) != 0 ? 0 : i3, (4194304 & i5) != 0 ? -256 : i4, (i5 & 8388608) != 0 ? null : str4);
        String str5;
        aqg aqgVar2 = (i5 & 2) != 0 ? aqg.ENQUEUED : aqgVar;
        if ((i5 & 8) != 0) {
            String name = OverwritingInputMerger.class.getName();
            ogo.d(name, "OverwritingInputMerger::class.java.name");
            str5 = name;
        } else {
            str5 = str3;
        }
    }
}
