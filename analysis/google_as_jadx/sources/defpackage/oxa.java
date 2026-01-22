package defpackage;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.net.ssl.SSLSocket;
/* compiled from: PG */
/* renamed from: oxa  reason: default package */
/* loaded from: classes.dex */
public final class oxa extends oxc {
    public static final /* synthetic */ int a = 0;
    private final Method c;
    private final Method d;
    private final Method e;
    private final Class f;
    private final Class g;

    public oxa(Method method, Method method2, Method method3, Class cls, Class cls2) {
        ogo.e(method, "putMethod");
        ogo.e(method2, "getMethod");
        ogo.e(method3, "removeMethod");
        ogo.e(cls, "clientProviderClass");
        ogo.e(cls2, "serverProviderClass");
        this.c = method;
        this.d = method2;
        this.e = method3;
        this.f = cls;
        this.g = cls2;
    }

    @Override // defpackage.oxc
    public final String a(SSLSocket sSLSocket) {
        ogo.e(sSLSocket, "sslSocket");
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.d.invoke(null, sSLSocket));
            ogo.c(invocationHandler, "null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            owz owzVar = (owz) invocationHandler;
            if (owzVar.a) {
                return null;
            }
            String str = owzVar.b;
            if (str == null) {
                l("ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 4, null);
                return null;
            }
            return str;
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to get ALPN selected protocol", e);
        } catch (InvocationTargetException e2) {
            throw new AssertionError("failed to get ALPN selected protocol", e2);
        }
    }

    @Override // defpackage.oxc
    public final void d(SSLSocket sSLSocket, String str, List list) {
        ogo.e(sSLSocket, "sslSocket");
        ogo.e(list, "protocols");
        try {
            this.c.invoke(null, sSLSocket, Proxy.newProxyInstance(oxc.class.getClassLoader(), new Class[]{this.f, this.g}, new owz(nxl.z(list))));
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to set ALPN", e);
        } catch (InvocationTargetException e2) {
            throw new AssertionError("failed to set ALPN", e2);
        }
    }

    @Override // defpackage.oxc
    public final void j(SSLSocket sSLSocket) {
        ogo.e(sSLSocket, "sslSocket");
        try {
            this.e.invoke(null, sSLSocket);
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to remove ALPN", e);
        } catch (InvocationTargetException e2) {
            throw new AssertionError("failed to remove ALPN", e2);
        }
    }
}
