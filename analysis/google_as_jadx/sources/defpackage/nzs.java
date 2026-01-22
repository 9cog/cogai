package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
/* compiled from: PG */
/* renamed from: nzs  reason: default package */
/* loaded from: classes.dex */
public class nzs {
    public final Provider c;
    public static final Logger a = Logger.getLogger(nzs.class.getName());
    private static final String[] d = {"com.google.android.gms.org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLProvider", "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider", "com.google.android.libraries.stitch.sslguard.SslGuardProvider"};
    public static final nzs b = f();

    public nzs(Provider provider) {
        this.c = provider;
    }

    public static byte[] e(List list) {
        oyj oyjVar = new oyj();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            nzt nztVar = (nzt) list.get(i);
            if (nztVar != nzt.HTTP_1_0) {
                oyjVar.I(nztVar.e.length());
                oyjVar.R(nztVar.e);
            }
        }
        return oyjVar.B();
    }

    private static nzs f() {
        Provider provider;
        int i;
        int i2;
        Provider[] providers = Security.getProviders();
        int length = providers.length;
        int i3 = 0;
        loop0: while (true) {
            if (i3 < length) {
                Provider provider2 = providers[i3];
                String[] strArr = d;
                int length2 = strArr.length;
                for (int i4 = 0; i4 < 5; i4++) {
                    String str = strArr[i4];
                    if (str.equals(provider2.getClass().getName())) {
                        a.logp(Level.FINE, "io.grpc.okhttp.internal.Platform", "getAndroidSecurityProvider", "Found registered provider {0}", str);
                        provider = provider2;
                        break loop0;
                    }
                }
                i3++;
            } else {
                provider = null;
                break;
            }
        }
        if (provider != null) {
            nzn nznVar = new nzn((Object) null, "setUseSessionTickets", new Class[]{Boolean.TYPE});
            nzn nznVar2 = new nzn((Object) null, "setHostname", new Class[]{String.class});
            nzn nznVar3 = new nzn(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
            nzn nznVar4 = new nzn((Object) null, "setAlpnProtocols", new Class[]{byte[].class});
            try {
                Class<?> cls = Class.forName("android.net.TrafficStats");
                cls.getMethod("tagSocket", Socket.class);
                cls.getMethod("untagSocket", Socket.class);
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
            }
            if (!provider.getName().equals("GmsCore_OpenSSL") && !provider.getName().equals("Conscrypt") && !provider.getName().equals("Ssl_Guard")) {
                try {
                    nzs.class.getClassLoader().loadClass("android.net.Network");
                } catch (ClassNotFoundException e) {
                    a.logp(Level.FINE, "io.grpc.okhttp.internal.Platform", "isAtLeastAndroid5", "Can't find class", (Throwable) e);
                    try {
                        nzs.class.getClassLoader().loadClass("android.app.ActivityOptions");
                        i2 = 2;
                    } catch (ClassNotFoundException e2) {
                        a.logp(Level.FINE, "io.grpc.okhttp.internal.Platform", "isAtLeastAndroid41", "Can't find class", (Throwable) e2);
                        i2 = 3;
                    }
                    i = i2;
                }
            }
            i = 1;
            return new nzo(nznVar, nznVar2, nznVar3, nznVar4, provider, i);
        }
        try {
            Provider provider3 = SSLContext.getDefault().getProvider();
            try {
                try {
                    SSLContext sSLContext = SSLContext.getInstance("TLS", provider3);
                    sSLContext.init(null, null, null);
                    SSLEngine.class.getMethod("getApplicationProtocol", null).invoke(sSLContext.createSSLEngine(), null);
                    return new nzp(provider3, SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", null));
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException unused2) {
                    Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN");
                    Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");
                    return new nzq(cls2.getMethod("put", SSLSocket.class, cls3), cls2.getMethod("get", SSLSocket.class), cls2.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"), provider3);
                }
            } catch (ClassNotFoundException | NoSuchMethodException unused3) {
                return new nzs(provider3);
            }
        } catch (NoSuchAlgorithmException e3) {
            throw new RuntimeException(e3);
        }
    }

    public String a(SSLSocket sSLSocket) {
        return null;
    }

    public int c() {
        return 3;
    }

    public void d(SSLSocket sSLSocket) {
    }

    public void b(SSLSocket sSLSocket, String str, List list) {
    }
}
