package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: nws  reason: default package */
/* loaded from: classes.dex */
final class nws implements nxg {
    @Override // defpackage.nxu
    public final void d(nxt nxtVar) {
        while (true) {
            InputStream g = nxtVar.g();
            if (g != null) {
                try {
                    g.close();
                } catch (IOException e) {
                    while (true) {
                        InputStream g2 = nxtVar.g();
                        if (g2 == null) {
                            break;
                        }
                        try {
                            g2.close();
                        } catch (IOException e2) {
                            nxa.b.logp(Level.WARNING, "io.grpc.internal.ServerImpl$NoopListener", "messagesAvailable", "Exception closing stream", (Throwable) e2);
                        }
                    }
                    throw new RuntimeException(e);
                }
            } else {
                return;
            }
        }
    }

    @Override // defpackage.nxg
    public final void b() {
    }

    @Override // defpackage.nxu
    public final void e() {
    }

    @Override // defpackage.nxg
    public final void a(nkf nkfVar) {
    }
}
