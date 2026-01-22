package defpackage;

import android.util.Log;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
/* compiled from: PG */
/* renamed from: oxc  reason: default package */
/* loaded from: classes.dex */
public class oxc {
    private static final Logger a;
    public static volatile oxc b;

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0084, code lost:
        if (java.lang.Integer.parseInt(r0) >= 9) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00dc  */
    static {
        oxc oxcVar;
        Level level;
        oxc oxcVar2 = null;
        if (nxl.A()) {
            CopyOnWriteArraySet copyOnWriteArraySet = oxf.a;
            for (Map.Entry entry : oxf.b.entrySet()) {
                String str = (String) entry.getValue();
                Logger logger = Logger.getLogger((String) entry.getKey());
                if (oxf.a.add(logger)) {
                    logger.setUseParentHandlers(false);
                    if (Log.isLoggable(str, 4)) {
                        level = Level.INFO;
                    } else {
                        level = Level.WARNING;
                    }
                    logger.setLevel(level);
                    logger.addHandler(oxg.a);
                }
            }
            if (owx.a) {
                oxcVar = new owx();
            } else {
                oxcVar = null;
            }
            if (oxcVar == null) {
                int i = owy.a;
                ogo.b(null);
            }
            oxcVar2 = oxcVar;
        } else {
            if (oxb.a) {
                oxcVar = new oxb();
            } else {
                oxcVar = null;
            }
            if (oxcVar == null) {
                int i2 = oxa.a;
                String property = System.getProperty("java.specification.version", "unknown");
                try {
                    ogo.b(property);
                } catch (NumberFormatException unused) {
                }
            }
            oxcVar2 = oxcVar;
        }
        b = oxcVar2;
        a = Logger.getLogger(otm.class.getName());
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
            Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
            Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
            Method method = cls.getMethod("put", SSLSocket.class, cls2);
            Method method2 = cls.getMethod("get", SSLSocket.class);
            Method method3 = cls.getMethod("remove", SSLSocket.class);
            ogo.b(method);
            ogo.b(method2);
            ogo.b(method3);
            ogo.b(cls3);
            ogo.b(cls4);
            oxcVar2 = new oxa(method, method2, method3, cls3, cls4);
        } catch (ClassNotFoundException | NoSuchMethodException unused2) {
        }
        if (oxcVar2 == null) {
            oxcVar2 = new oxc();
        }
        b = oxcVar2;
        a = Logger.getLogger(otm.class.getName());
        if (oxcVar2 == null) {
        }
        b = oxcVar2;
        a = Logger.getLogger(otm.class.getName());
    }

    public String a(SSLSocket sSLSocket) {
        ogo.e(sSLSocket, "sslSocket");
        return null;
    }

    public X509TrustManager b(SSLSocketFactory sSLSocketFactory) {
        try {
            Class<?> cls = Class.forName("sun.security.ssl.SSLContextImpl");
            ogo.b(cls);
            Object j = oty.j(sSLSocketFactory, cls, "context");
            if (j == null) {
                return null;
            }
            return (X509TrustManager) oty.j(j, X509TrustManager.class, "trustManager");
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (RuntimeException e) {
            if (ogo.i(e.getClass().getName(), "java.lang.reflect.InaccessibleObjectException")) {
                return null;
            }
            throw e;
        }
    }

    public oxo c(X509TrustManager x509TrustManager) {
        ogo.e(x509TrustManager, "trustManager");
        return new oxm(i(x509TrustManager));
    }

    public void d(SSLSocket sSLSocket, String str, List list) {
        ogo.e(sSLSocket, "sslSocket");
        ogo.e(list, "protocols");
    }

    public boolean e(String str) {
        return true;
    }

    public void f(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        ogo.e(socket, "socket");
        ogo.e(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i);
    }

    public void g(String str, Object obj) {
        if (obj == null) {
            str = str.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        l(str, 5, (Throwable) obj);
    }

    public Object h() {
        if (a.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    public oxn i(X509TrustManager x509TrustManager) {
        ogo.e(x509TrustManager, "trustManager");
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        return new oxn((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void j(SSLSocket sSLSocket) {
        ogo.e(sSLSocket, "sslSocket");
    }

    public final SSLSocketFactory k(X509TrustManager x509TrustManager) {
        ogo.e(x509TrustManager, "trustManager");
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            ogo.d(sSLContext, "getInstance(...)");
            sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
            ogo.d(socketFactory, "getSocketFactory(...)");
            return socketFactory;
        } catch (GeneralSecurityException e) {
            e.toString();
            throw new AssertionError("No System TLS: ".concat(e.toString()), e);
        }
    }

    public final void l(String str, int i, Throwable th) {
        Level level;
        if (i == 5) {
            level = Level.WARNING;
        } else {
            level = Level.INFO;
        }
        a.log(level, str, th);
    }

    public final String toString() {
        String simpleName = getClass().getSimpleName();
        ogo.d(simpleName, "getSimpleName(...)");
        return simpleName;
    }
}
