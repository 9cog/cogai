package defpackage;

import android.net.Uri;
/* compiled from: PG */
/* renamed from: hxq  reason: default package */
/* loaded from: classes.dex */
public final class hxq {
    public final Uri a;
    public final String b;
    public final hxp c;
    public final int d;
    public final lgq e;
    private final kzi f;
    private final mmm g;

    public hxq() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hxq) {
            hxq hxqVar = (hxq) obj;
            if (this.a.equals(hxqVar.a) && this.b.equals(hxqVar.b) && this.c.equals(hxqVar.c) && this.d == hxqVar.d && hie.T(this.e, hxqVar.e) && this.f.equals(hxqVar.f) && this.g.equals(hxqVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
        lgq lgqVar = this.e;
        return this.g.hashCode() ^ (((((((hashCode * 1000003) ^ this.d) * 1000003) ^ lgqVar.hashCode()) * 1000003) ^ 2040732332) * 1000003);
    }

    public final String toString() {
        mmm mmmVar = this.g;
        kzi kziVar = this.f;
        lgq lgqVar = this.e;
        hxp hxpVar = this.c;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(hxpVar);
        String valueOf3 = String.valueOf(lgqVar);
        String valueOf4 = String.valueOf(kziVar);
        String valueOf5 = String.valueOf(mmmVar);
        return "DownloadRequest{fileUri=" + valueOf + ", urlToDownload=" + this.b + ", downloadConstraints=" + valueOf2 + ", trafficTag=" + this.d + ", extraHttpHeaders=" + valueOf3 + ", inlineDownloadParamsOptional=" + valueOf4 + ", customDownloaderMetadata=" + valueOf5 + "}";
    }

    public hxq(Uri uri, String str, hxp hxpVar, int i, lgq lgqVar, kzi kziVar, mmm mmmVar) {
        this.a = uri;
        this.b = str;
        this.c = hxpVar;
        this.d = i;
        this.e = lgqVar;
        this.f = kziVar;
        this.g = mmmVar;
    }
}
