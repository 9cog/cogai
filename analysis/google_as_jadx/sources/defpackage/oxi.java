package defpackage;

import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
/* compiled from: PG */
/* renamed from: oxi  reason: default package */
/* loaded from: classes.dex */
public final class oxi implements oxj {
    private oxj a;
    private final pac b;

    public oxi(pac pacVar) {
        this.b = pacVar;
    }

    private final synchronized oxj f(SSLSocket sSLSocket) {
        if (this.a == null && this.b.a(sSLSocket)) {
            ogo.e(sSLSocket, "sslSocket");
            Class<?> cls = sSLSocket.getClass();
            Class<?> cls2 = cls;
            while (cls2 != null && !ogo.i(cls2.getSimpleName(), "OpenSSLSocketImpl")) {
                cls2 = cls2.getSuperclass();
                if (cls2 == null) {
                    Objects.toString(cls);
                    throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type ".concat(String.valueOf(cls)));
                }
            }
            ogo.b(cls2);
            this.a = new oxh(cls2);
        }
        return this.a;
    }

    @Override // defpackage.oxj
    public final String a(SSLSocket sSLSocket) {
        ogo.e(sSLSocket, "sslSocket");
        oxj f = f(sSLSocket);
        if (f != null) {
            return f.a(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.oxj
    public final void b(SSLSocket sSLSocket, String str, List list) {
        ogo.e(sSLSocket, "sslSocket");
        ogo.e(list, "protocols");
        oxj f = f(sSLSocket);
        if (f != null) {
            f.b(sSLSocket, str, list);
        }
    }

    @Override // defpackage.oxj
    public final boolean c() {
        return true;
    }

    @Override // defpackage.oxj
    public final boolean d(SSLSocket sSLSocket) {
        ogo.e(sSLSocket, "sslSocket");
        return this.b.a(sSLSocket);
    }

    @Override // defpackage.oxj
    public final /* synthetic */ void e() {
    }
}
