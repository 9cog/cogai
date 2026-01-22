package defpackage;

import java.security.GeneralSecurityException;
import java.util.EnumSet;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
/* compiled from: PG */
/* renamed from: nym  reason: default package */
/* loaded from: classes.dex */
public final class nym extends ngz {
    static final nzj a;
    public static final long b;
    static final nud c;
    private static final nxo k;
    private final ntm l;
    private SSLSocketFactory m;
    public final nzl j = nxx.i;
    public final nud d = c;
    public final nud e = new nxq(nrh.o);
    public final nzj f = a;
    public long g = Long.MAX_VALUE;
    public final long h = nrh.k;
    public int i = 4194304;

    static {
        Logger.getLogger(nym.class.getName());
        nzi nziVar = new nzi(nzj.a);
        nziVar.a(nzh.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, nzh.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, nzh.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, nzh.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, nzh.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, nzh.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256);
        nziVar.c(nzu.TLS_1_2);
        nziVar.b();
        a = new nzj(nziVar);
        b = TimeUnit.DAYS.toNanos(1000L);
        nyh nyhVar = new nyh();
        k = nyhVar;
        c = new nxq(nyhVar);
        EnumSet.of(nkn.MTLS, nkn.CUSTOM_MANAGERS);
    }

    public nym(String str) {
        this.l = new ntm(str, new nyj(this), new nyi());
    }

    @Override // defpackage.ngz
    public final nio b() {
        return this.l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final SSLSocketFactory c() {
        try {
            if (this.m == null) {
                this.m = SSLContext.getInstance("Default", nzs.b.c).getSocketFactory();
            }
            return this.m;
        } catch (GeneralSecurityException e) {
            throw new RuntimeException("TLS Provider failure", e);
        }
    }
}
