package defpackage;

import android.net.Uri;
import android.util.Pair;
import com.google.android.libraries.storage.protostore.MappedCounterCacheVersion;
/* compiled from: PG */
/* renamed from: jzq  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class jzq implements lzc {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ jzq(jzx jzxVar, Uri uri, int i) {
        this.c = i;
        this.b = jzxVar;
        this.a = uri;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.concurrent.Future, java.lang.Object] */
    @Override // defpackage.lzc
    public final man a(Object obj) {
        if (this.c != 0) {
            Void r10 = (Void) obj;
            return mgb.I(((jzx) this.b).c((Uri) this.a));
        }
        Object P = mgb.P(this.b);
        if (P.equals(obj)) {
            return mgb.I(obj);
        }
        Object obj2 = this.a;
        jzx jzxVar = (jzx) obj2;
        MappedCounterCacheVersion mappedCounterCacheVersion = (MappedCounterCacheVersion) mgb.P(jzxVar.e.c());
        Uri uri = (Uri) mgb.P(jzxVar.a);
        Pair pair = (Pair) jzxVar.h.get();
        long a = mappedCounterCacheVersion.a();
        if (pair != null && a == ((Long) pair.second).longValue()) {
            hgz.an(P.equals(pair.first), "Cache is inconsistent when it shouldn't be");
        }
        kwc p = kjt.p("Write ".concat(String.valueOf(jzxVar.f)), kxa.a);
        try {
            ((jzx) obj2).f(uri, obj, mappedCounterCacheVersion);
            p.close();
            return mgb.I(obj);
        } catch (Throwable th) {
            try {
                p.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public /* synthetic */ jzq(jzx jzxVar, man manVar, int i) {
        this.c = i;
        this.a = jzxVar;
        this.b = manVar;
    }
}
