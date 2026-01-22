package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
/* compiled from: PG */
/* renamed from: osw  reason: default package */
/* loaded from: classes.dex */
public final class osw {
    public static final osw a;
    public static final osw b;
    private static final osu[] g;
    private static final osu[] h;
    public final boolean c;
    public final boolean d;
    public final String[] e;
    public final String[] f;

    static {
        osu osuVar = osu.q;
        osu osuVar2 = osu.r;
        osu osuVar3 = osu.j;
        osu osuVar4 = osu.l;
        osu osuVar5 = osu.k;
        osu osuVar6 = osu.m;
        osu osuVar7 = osu.o;
        osu osuVar8 = osu.n;
        osu[] osuVarArr = {osu.p, osuVar, osuVar2, osuVar3, osuVar4, osuVar5, osuVar6, osuVar7, osuVar8};
        g = osuVarArr;
        osu[] osuVarArr2 = {osu.p, osuVar, osuVar2, osuVar3, osuVar4, osuVar5, osuVar6, osuVar7, osuVar8, osu.h, osu.i, osu.f, osu.g, osu.d, osu.e, osu.c};
        h = osuVarArr2;
        osv osvVar = new osv(true);
        osvVar.e((osu[]) Arrays.copyOf(osuVarArr, 9));
        osvVar.f(otw.a, otw.b);
        osvVar.c();
        osvVar.a();
        osv osvVar2 = new osv(true);
        osvVar2.e((osu[]) Arrays.copyOf(osuVarArr2, 16));
        osvVar2.f(otw.a, otw.b);
        osvVar2.c();
        a = osvVar2.a();
        osv osvVar3 = new osv(true);
        osvVar3.e((osu[]) Arrays.copyOf(osuVarArr2, 16));
        osvVar3.f(otw.a, otw.b, otw.c, otw.d);
        osvVar3.c();
        osvVar3.a();
        b = new osv(false).a();
    }

    public osw(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.c = z;
        this.d = z2;
        this.e = strArr;
        this.f = strArr2;
    }

    public final List a() {
        String[] strArr = this.e;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(osu.t.r(str));
            }
            return obr.as(arrayList);
        }
        return null;
    }

    public final List b() {
        String[] strArr = this.f;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                otw otwVar = otw.a;
                arrayList.add(nxl.K(str));
            }
            return obr.as(arrayList);
        }
        return null;
    }

    public final boolean c(SSLSocket sSLSocket) {
        ogo.e(sSLSocket, "socket");
        if (!this.c) {
            return false;
        }
        String[] strArr = this.f;
        if (strArr != null && !oty.u(strArr, sSLSocket.getEnabledProtocols(), oea.a)) {
            return false;
        }
        String[] strArr2 = this.e;
        if (strArr2 != null && !oty.u(strArr2, sSLSocket.getEnabledCipherSuites(), osu.a)) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof osw)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z = this.c;
        osw oswVar = (osw) obj;
        if (z != oswVar.c) {
            return false;
        }
        if (z && (!Arrays.equals(this.e, oswVar.e) || !Arrays.equals(this.f, oswVar.f) || this.d != oswVar.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        if (this.c) {
            String[] strArr = this.e;
            int i2 = 0;
            if (strArr != null) {
                i = Arrays.hashCode(strArr);
            } else {
                i = 0;
            }
            String[] strArr2 = this.f;
            if (strArr2 != null) {
                i2 = Arrays.hashCode(strArr2);
            }
            return ((((i + 527) * 31) + i2) * 31) + (!this.d ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        if (!this.c) {
            return "ConnectionSpec()";
        }
        String objects = Objects.toString(a(), "[all enabled]");
        String objects2 = Objects.toString(b(), "[all enabled]");
        boolean z = this.d;
        return "ConnectionSpec(cipherSuites=" + objects + ", tlsVersions=" + objects2 + ", supportsTlsExtensions=" + z + ")";
    }
}
