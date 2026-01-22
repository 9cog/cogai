package defpackage;

import java.text.ParseException;
import java.text.SimpleDateFormat;
/* compiled from: PG */
/* renamed from: iiq  reason: default package */
/* loaded from: classes.dex */
public final class iiq implements ilo {
    public static final hfc b = new hfc();
    public final lgq a;
    public final hfc c;

    public iiq() {
        throw null;
    }

    public static void b(mcx mcxVar, inn innVar, inc incVar) {
        String j = mcxVar.j();
        try {
            innVar.i(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssX", iik.a).parse(j));
        } catch (ParseException e) {
            throw new iiv(String.format("Error parsing expiry date %s for superpack %s", j, incVar), e);
        }
    }

    public static void c(mcx mcxVar, iin iinVar) {
        mcxVar.l();
        while (mcxVar.p()) {
            iinVar.a(mcxVar.j());
        }
        mcxVar.n();
    }

    @Override // defpackage.ilo
    public final String a() {
        return "JsonManifestParser";
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof iiq) {
            iiq iiqVar = (iiq) obj;
            if (this.c.equals(iiqVar.c) && hie.T(this.a, iiqVar.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ ((this.c.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        lgq lgqVar = this.a;
        String valueOf = String.valueOf(this.c);
        String valueOf2 = String.valueOf(lgqVar);
        return "JsonManifestParser{extraHandler=" + valueOf + ", indexSpecs=" + valueOf2 + "}";
    }

    public iiq(hfc hfcVar, lgq lgqVar) {
        this.c = hfcVar;
        this.a = lgqVar;
    }
}
