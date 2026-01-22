package defpackage;

import java.security.Provider;
import java.util.List;
import javax.net.ssl.SSLSocket;
/* compiled from: PG */
/* renamed from: nzo  reason: default package */
/* loaded from: classes.dex */
final class nzo extends nzs {
    private final nzn d;
    private final nzn e;
    private final nzn f;
    private final nzn g;
    private final int h;

    public nzo(nzn nznVar, nzn nznVar2, nzn nznVar3, nzn nznVar4, Provider provider, int i) {
        super(provider);
        this.d = nznVar;
        this.e = nznVar2;
        this.f = nznVar3;
        this.g = nznVar4;
        this.h = i;
    }

    @Override // defpackage.nzs
    public final String a(SSLSocket sSLSocket) {
        byte[] bArr;
        if (this.f.b(sSLSocket) && (bArr = (byte[]) this.f.a(sSLSocket, new Object[0])) != null) {
            return new String(bArr, nzv.b);
        }
        return null;
    }

    @Override // defpackage.nzs
    public final void b(SSLSocket sSLSocket, String str, List list) {
        if (str != null) {
            this.d.c(sSLSocket, true);
            this.e.c(sSLSocket, str);
        }
        if (this.g.b(sSLSocket)) {
            this.g.a(sSLSocket, e(list));
        }
    }

    @Override // defpackage.nzs
    public final int c() {
        return this.h;
    }
}
