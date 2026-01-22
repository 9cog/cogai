package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
/* compiled from: PG */
/* renamed from: nyw  reason: default package */
/* loaded from: classes.dex */
final class nyw extends nyx {
    private static final nzn d = new nzn((Object) null, "setUseSessionTickets", new Class[]{Boolean.TYPE});
    private static final nzn e = new nzn((Object) null, "setHostname", new Class[]{String.class});
    private static final nzn f = new nzn(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
    private static final nzn g = new nzn((Object) null, "setAlpnProtocols", new Class[]{byte[].class});
    private static final nzn h = new nzn(byte[].class, "getNpnSelectedProtocol", new Class[0]);
    private static final nzn i = new nzn((Object) null, "setNpnProtocols", new Class[]{byte[].class});
    private static final Method j;
    private static final Method k;
    private static final Method l;
    private static final Method m;
    private static final Method n;
    private static final Method o;
    private static final Constructor p;

    /* JADX WARN: Can't wrap try/catch for region: R(12:1|2|3|(6:5|6|7|8|9|10)|(2:12|13)|14|15|16|(2:18|19)|20|21|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x010d, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x010e, code lost:
        r8 = r0;
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x011f, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0120, code lost:
        r8 = r0;
        r0 = null;
     */
    static {
        NoSuchMethodException e2;
        Method method;
        Method method2;
        Method method3;
        ClassNotFoundException e3;
        Method method4;
        NoSuchMethodException noSuchMethodException;
        ClassNotFoundException classNotFoundException;
        Method method5;
        Method method6;
        Method method7;
        Class<?> cls;
        Constructor<?> constructor = null;
        try {
            method2 = SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
            try {
                method = SSLParameters.class.getMethod("getApplicationProtocols", null);
                try {
                    method6 = SSLSocket.class.getMethod("getApplicationProtocol", null);
                    try {
                        cls = Class.forName("android.net.ssl.SSLSockets");
                        method7 = cls.getMethod("isSupportedSocket", SSLSocket.class);
                    } catch (ClassNotFoundException e4) {
                        method4 = null;
                        classNotFoundException = e4;
                        method3 = method6;
                    } catch (NoSuchMethodException e5) {
                        method4 = null;
                        noSuchMethodException = e5;
                        method3 = method6;
                    }
                } catch (ClassNotFoundException e6) {
                    e3 = e6;
                    method3 = null;
                    method4 = method3;
                    classNotFoundException = e3;
                    nyx.a.logp(Level.FINER, "io.grpc.okhttp.OkHttpProtocolNegotiator$AndroidNegotiator", "<clinit>", "Failed to find Android 10.0+ APIs", (Throwable) classNotFoundException);
                    method5 = null;
                    method6 = method3;
                    method7 = method4;
                    l = method2;
                    m = method;
                    n = method6;
                    j = method7;
                    k = method5;
                    Method method8 = SSLParameters.class.getMethod("setServerNames", List.class);
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    o = method8;
                    p = constructor;
                } catch (NoSuchMethodException e7) {
                    e2 = e7;
                    method3 = null;
                    method4 = method3;
                    noSuchMethodException = e2;
                    nyx.a.logp(Level.FINER, "io.grpc.okhttp.OkHttpProtocolNegotiator$AndroidNegotiator", "<clinit>", "Failed to find Android 10.0+ APIs", (Throwable) noSuchMethodException);
                    method5 = null;
                    method6 = method3;
                    method7 = method4;
                    l = method2;
                    m = method;
                    n = method6;
                    j = method7;
                    k = method5;
                    Method method82 = SSLParameters.class.getMethod("setServerNames", List.class);
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
                    o = method82;
                    p = constructor;
                }
            } catch (ClassNotFoundException e8) {
                e3 = e8;
                method = null;
                method3 = null;
            } catch (NoSuchMethodException e9) {
                e2 = e9;
                method = null;
                method3 = null;
            }
        } catch (ClassNotFoundException e10) {
            e3 = e10;
            method = null;
            method2 = null;
            method3 = null;
        } catch (NoSuchMethodException e11) {
            e2 = e11;
            method = null;
            method2 = null;
            method3 = null;
        }
        try {
            method5 = cls.getMethod("setUseSessionTickets", SSLSocket.class, Boolean.TYPE);
        } catch (ClassNotFoundException e12) {
            classNotFoundException = e12;
            method3 = method6;
            method4 = method7;
            nyx.a.logp(Level.FINER, "io.grpc.okhttp.OkHttpProtocolNegotiator$AndroidNegotiator", "<clinit>", "Failed to find Android 10.0+ APIs", (Throwable) classNotFoundException);
            method5 = null;
            method6 = method3;
            method7 = method4;
            l = method2;
            m = method;
            n = method6;
            j = method7;
            k = method5;
            Method method822 = SSLParameters.class.getMethod("setServerNames", List.class);
            constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
            o = method822;
            p = constructor;
        } catch (NoSuchMethodException e13) {
            noSuchMethodException = e13;
            method3 = method6;
            method4 = method7;
            nyx.a.logp(Level.FINER, "io.grpc.okhttp.OkHttpProtocolNegotiator$AndroidNegotiator", "<clinit>", "Failed to find Android 10.0+ APIs", (Throwable) noSuchMethodException);
            method5 = null;
            method6 = method3;
            method7 = method4;
            l = method2;
            m = method;
            n = method6;
            j = method7;
            k = method5;
            Method method8222 = SSLParameters.class.getMethod("setServerNames", List.class);
            constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
            o = method8222;
            p = constructor;
        }
        l = method2;
        m = method;
        n = method6;
        j = method7;
        k = method5;
        Method method82222 = SSLParameters.class.getMethod("setServerNames", List.class);
        try {
            constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
        } catch (ClassNotFoundException e14) {
            ClassNotFoundException classNotFoundException2 = e14;
            nyx.a.logp(Level.FINER, "io.grpc.okhttp.OkHttpProtocolNegotiator$AndroidNegotiator", "<clinit>", "Failed to find Android 7.0+ APIs", (Throwable) classNotFoundException2);
            o = method82222;
            p = constructor;
        } catch (NoSuchMethodException e15) {
            NoSuchMethodException noSuchMethodException2 = e15;
            nyx.a.logp(Level.FINER, "io.grpc.okhttp.OkHttpProtocolNegotiator$AndroidNegotiator", "<clinit>", "Failed to find Android 7.0+ APIs", (Throwable) noSuchMethodException2);
            o = method82222;
            p = constructor;
        }
        o = method82222;
        p = constructor;
    }

    public nyw(nzs nzsVar) {
        super(nzsVar);
    }

    @Override // defpackage.nyx
    public final String a(SSLSocket sSLSocket) {
        Method method = n;
        if (method != null) {
            try {
                return (String) method.invoke(sSLSocket, null);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException(e2);
            } catch (InvocationTargetException e3) {
                if (e3.getTargetException() instanceof UnsupportedOperationException) {
                    nyx.a.logp(Level.FINER, "io.grpc.okhttp.OkHttpProtocolNegotiator$AndroidNegotiator", "getSelectedProtocol", "Socket unsupported for getApplicationProtocol, will try old methods");
                } else {
                    throw new RuntimeException(e3);
                }
            }
        }
        if (this.c.c() == 1) {
            try {
                byte[] bArr = (byte[]) f.a(sSLSocket, new Object[0]);
                if (bArr != null) {
                    return new String(bArr, nzv.b);
                }
            } catch (Exception e4) {
                nyx.a.logp(Level.FINE, "io.grpc.okhttp.OkHttpProtocolNegotiator$AndroidNegotiator", "getSelectedProtocol", "Failed calling getAlpnSelectedProtocol()", (Throwable) e4);
            }
        }
        if (this.c.c() != 3) {
            try {
                byte[] bArr2 = (byte[]) h.a(sSLSocket, new Object[0]);
                if (bArr2 != null) {
                    return new String(bArr2, nzv.b);
                }
            } catch (Exception e5) {
                nyx.a.logp(Level.FINE, "io.grpc.okhttp.OkHttpProtocolNegotiator$AndroidNegotiator", "getSelectedProtocol", "Failed calling getNpnSelectedProtocol()", (Throwable) e5);
            }
        }
        return null;
    }

    @Override // defpackage.nyx
    public final String b(SSLSocket sSLSocket, String str, List list) {
        String a = a(sSLSocket);
        if (a == null) {
            return super.b(sSLSocket, str, list);
        }
        return a;
    }

    @Override // defpackage.nyx
    protected final void c(SSLSocket sSLSocket, String str, List list) {
        boolean z;
        Constructor constructor;
        Method method;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((nzt) it.next()).e);
        }
        boolean z2 = false;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        if (str != null) {
            try {
                try {
                    if (!str.contains("_")) {
                        try {
                            if (nrh.e(str).getAuthority().indexOf(64) == -1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            hgz.af(z, "Userinfo must not be present on authority: '%s'", str);
                            Method method2 = j;
                            if (method2 != null && ((Boolean) method2.invoke(null, sSLSocket)).booleanValue()) {
                                k.invoke(null, sSLSocket, true);
                            } else {
                                d.c(sSLSocket, true);
                            }
                            Method method3 = o;
                            if (method3 != null && (constructor = p) != null) {
                                method3.invoke(sSLParameters, Collections.singletonList(constructor.newInstance(str)));
                            } else {
                                e.c(sSLSocket, str);
                            }
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (IllegalAccessException e3) {
                throw new RuntimeException(e3);
            } catch (InstantiationException e4) {
                throw new RuntimeException(e4);
            }
        }
        Method method4 = n;
        if (method4 != null) {
            try {
                method4.invoke(sSLSocket, null);
                l.invoke(sSLParameters, strArr);
                z2 = true;
            } catch (InvocationTargetException e5) {
                if (e5.getTargetException() instanceof UnsupportedOperationException) {
                    nyx.a.logp(Level.FINER, "io.grpc.okhttp.OkHttpProtocolNegotiator$AndroidNegotiator", "configureTlsExtensions", "setApplicationProtocol unsupported, will try old methods");
                } else {
                    throw e5;
                }
            }
        }
        sSLSocket.setSSLParameters(sSLParameters);
        if (z2 && (method = m) != null && Arrays.equals(strArr, (String[]) method.invoke(sSLSocket.getSSLParameters(), null))) {
            return;
        }
        Object[] objArr = {nzs.e(list)};
        if (this.c.c() == 1) {
            g.a(sSLSocket, objArr);
        }
        if (this.c.c() != 3) {
            i.a(sSLSocket, objArr);
            return;
        }
        throw new RuntimeException("We can not do TLS handshake on this Android version, please install the Google Play Services Dynamic Security Provider to use TLS");
    }
}
