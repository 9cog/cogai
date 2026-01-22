package defpackage;

import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
/* compiled from: PG */
/* renamed from: oxb  reason: default package */
/* loaded from: classes.dex */
public final class oxb extends oxc {
    public static final boolean a;

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
        if (r0.intValue() >= 9) goto L9;
     */
    static {
        Integer num;
        String property = System.getProperty("java.specification.version");
        if (property != null) {
            num = ogy.l(property);
        } else {
            num = null;
        }
        boolean z = true;
        if (num == null) {
            try {
                SSLSocket.class.getMethod("getApplicationProtocol", null);
            } catch (NoSuchMethodException unused) {
                z = false;
                a = z;
            }
        }
        a = z;
    }

    @Override // defpackage.oxc
    public final String a(SSLSocket sSLSocket) {
        ogo.e(sSLSocket, "sslSocket");
        try {
            String applicationProtocol = sSLSocket.getApplicationProtocol();
            if (applicationProtocol != null) {
                if (!ogo.i(applicationProtocol, "")) {
                    return applicationProtocol;
                }
            }
        } catch (UnsupportedOperationException unused) {
        }
        return null;
    }

    @Override // defpackage.oxc
    public final X509TrustManager b(SSLSocketFactory sSLSocketFactory) {
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on JDK 9+");
    }

    @Override // defpackage.oxc
    public final void d(SSLSocket sSLSocket, String str, List list) {
        ogo.e(sSLSocket, "sslSocket");
        ogo.e(list, "protocols");
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        sSLParameters.setApplicationProtocols((String[]) nxl.z(list).toArray(new String[0]));
        sSLSocket.setSSLParameters(sSLParameters);
    }
}
