package defpackage;

import android.net.Uri;
/* compiled from: PG */
/* renamed from: jzk  reason: default package */
/* loaded from: classes.dex */
public final class jzk {
    public final Uri a;
    public final mpk b;
    public final kzi c;
    public final lgq d;
    public final boolean e;
    public final hfc f;

    public jzk() {
        throw null;
    }

    public static jzj a() {
        jzj jzjVar = new jzj(null);
        jzjVar.f = kad.a;
        jzjVar.c();
        jzjVar.f(true);
        return jzjVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jzk) {
            jzk jzkVar = (jzk) obj;
            if (this.a.equals(jzkVar.a) && this.b.equals(jzkVar.b) && this.c.equals(jzkVar.c) && hie.T(this.d, jzkVar.d) && this.f.equals(jzkVar.f) && this.e == jzkVar.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.f.hashCode();
        if (true != this.e) {
            i = 1237;
        } else {
            i = 1231;
        }
        return ((i ^ (hashCode * 1000003)) * 1000003) ^ 1237;
    }

    public final String toString() {
        hfc hfcVar = this.f;
        lgq lgqVar = this.d;
        kzi kziVar = this.c;
        mpk mpkVar = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(mpkVar);
        String valueOf3 = String.valueOf(kziVar);
        String valueOf4 = String.valueOf(lgqVar);
        String valueOf5 = String.valueOf(hfcVar);
        return "ProtoDataStoreConfig{uri=" + valueOf + ", schema=" + valueOf2 + ", handler=" + valueOf3 + ", migrations=" + valueOf4 + ", variantConfig=" + valueOf5 + ", useGeneratedExtensionRegistry=" + this.e + ", enableTracing=false}";
    }

    public jzk(Uri uri, mpk mpkVar, kzi kziVar, lgq lgqVar, hfc hfcVar, boolean z) {
        this.a = uri;
        this.b = mpkVar;
        this.c = kziVar;
        this.d = lgqVar;
        this.f = hfcVar;
        this.e = z;
    }
}
