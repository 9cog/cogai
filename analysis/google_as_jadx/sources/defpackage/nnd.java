package defpackage;

import java.io.IOException;
import java.net.SocketAddress;
/* compiled from: PG */
/* renamed from: nnd  reason: default package */
/* loaded from: classes.dex */
public final class nnd extends SocketAddress {
    private static final long serialVersionUID = -8567592561863414695L;
    private nnh a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized nnh a() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void b(nnh nnhVar) {
        boolean z;
        if (this.a == nnhVar) {
            z = true;
        } else {
            z = false;
        }
        hgz.am(z);
        this.a = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void c(nnh nnhVar) {
        if (this.a == null) {
            this.a = nnhVar;
        } else {
            throw new IOException("Server instance already registered");
        }
    }
}
