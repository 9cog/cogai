package defpackage;

import android.net.ssl.SSLSockets;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
/* compiled from: PG */
/* renamed from: oxd  reason: default package */
/* loaded from: classes.dex */
public final class oxd implements oxj {
    @Override // defpackage.oxj
    public final String a(SSLSocket sSLSocket) {
        ogo.e(sSLSocket, "sslSocket");
        String applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol != null && !ogo.i(applicationProtocol, "")) {
            return applicationProtocol;
        }
        return null;
    }

    @Override // defpackage.oxj
    public final void b(SSLSocket sSLSocket, String str, List list) {
        ogo.e(sSLSocket, "sslSocket");
        ogo.e(list, "protocols");
        try {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            oxc oxcVar = oxc.b;
            sSLParameters.setApplicationProtocols((String[]) nxl.z(list).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e) {
            throw new IOException("Android internal error", e);
        }
    }

    @Override // defpackage.oxj
    public final boolean c() {
        return nxl.y();
    }

    @Override // defpackage.oxj
    public final boolean d(SSLSocket sSLSocket) {
        ogo.e(sSLSocket, "sslSocket");
        return SSLSockets.isSupportedSocket(sSLSocket);
    }

    @Override // defpackage.oxj
    public final /* synthetic */ void e() {
    }
}
