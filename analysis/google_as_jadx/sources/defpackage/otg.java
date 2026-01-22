package defpackage;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: otg  reason: default package */
/* loaded from: classes.dex */
public final class otg {
    public final otw a;
    public final osu b;
    public final List c;
    private final obx d;

    public otg(otw otwVar, osu osuVar, List list, ofi ofiVar) {
        ogo.e(otwVar, "tlsVersion");
        ogo.e(list, "localCertificates");
        this.a = otwVar;
        this.b = osuVar;
        this.c = list;
        this.d = new ocf(new otf(ofiVar));
    }

    private static final String b(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        ogo.d(type, "getType(...)");
        return type;
    }

    public final List a() {
        return (List) this.d.a();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof otg) {
            otg otgVar = (otg) obj;
            if (otgVar.a == this.a && ogo.i(otgVar.b, this.b) && ogo.i(otgVar.a(), a()) && ogo.i(otgVar.c, this.c)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.a.hashCode() + 527) * 31) + this.b.hashCode()) * 31) + a().hashCode()) * 31) + this.c.hashCode();
    }

    public final String toString() {
        List<Certificate> a = a();
        ArrayList arrayList = new ArrayList(obr.aC(a));
        for (Certificate certificate : a) {
            arrayList.add(b(certificate));
        }
        String obj = arrayList.toString();
        otw otwVar = this.a;
        osu osuVar = this.b;
        List<Certificate> list = this.c;
        ArrayList arrayList2 = new ArrayList(obr.aC(list));
        for (Certificate certificate2 : list) {
            arrayList2.add(b(certificate2));
        }
        return "Handshake{tlsVersion=" + otwVar + " cipherSuite=" + osuVar + " peerCertificates=" + obj + " localCertificates=" + arrayList2 + "}";
    }
}
