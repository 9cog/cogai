package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
/* compiled from: PG */
/* renamed from: oxh  reason: default package */
/* loaded from: classes.dex */
public final class oxh implements oxj {
    public static final pac a = new pac();
    private final Class b;
    private final Method c;
    private final Method d;
    private final Method e;
    private final Method f;

    public oxh(Class cls) {
        ogo.e(cls, "sslSocketClass");
        this.b = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        ogo.d(declaredMethod, "getDeclaredMethod(...)");
        this.c = declaredMethod;
        this.d = cls.getMethod("setHostname", String.class);
        this.e = cls.getMethod("getAlpnSelectedProtocol", null);
        this.f = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // defpackage.oxj
    public final String a(SSLSocket sSLSocket) {
        ogo.e(sSLSocket, "sslSocket");
        if (!d(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.e.invoke(sSLSocket, null);
            if (bArr == null) {
                return null;
            }
            return new String(bArr, oin.a);
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if ((cause instanceof NullPointerException) && ogo.i(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            throw new AssertionError(e2);
        }
    }

    @Override // defpackage.oxj
    public final void b(SSLSocket sSLSocket, String str, List list) {
        ogo.e(sSLSocket, "sslSocket");
        ogo.e(list, "protocols");
        if (d(sSLSocket)) {
            try {
                this.c.invoke(sSLSocket, true);
                this.d.invoke(sSLSocket, str);
                Method method = this.f;
                oxc oxcVar = oxc.b;
                ogo.e(list, "protocols");
                oyj oyjVar = new oyj();
                for (String str2 : nxl.z(list)) {
                    oyjVar.I(str2.length());
                    oyjVar.R(str2);
                }
                method.invoke(sSLSocket, oyjVar.B());
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                throw new AssertionError(e2);
            }
        }
    }

    @Override // defpackage.oxj
    public final boolean c() {
        int i = owy.a;
        return false;
    }

    @Override // defpackage.oxj
    public final boolean d(SSLSocket sSLSocket) {
        ogo.e(sSLSocket, "sslSocket");
        return this.b.isInstance(sSLSocket);
    }

    @Override // defpackage.oxj
    public final /* synthetic */ void e() {
    }
}
