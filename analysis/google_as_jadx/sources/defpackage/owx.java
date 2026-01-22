package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
/* compiled from: PG */
/* renamed from: owx  reason: default package */
/* loaded from: classes.dex */
public final class owx extends oxc {
    public static final boolean a = nxl.A();
    private final List c;

    public owx() {
        oxd oxdVar;
        oxj[] oxjVarArr = new oxj[2];
        if (nxl.y()) {
            oxdVar = new oxd();
        } else {
            oxdVar = null;
        }
        oxjVarArr[0] = oxdVar;
        oxjVarArr[1] = new oxi(oxh.a);
        List aT = obr.aT(oxjVarArr);
        ArrayList arrayList = new ArrayList();
        for (Object obj : aT) {
            if (((oxj) obj).c()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
    }

    @Override // defpackage.oxc
    public final String a(SSLSocket sSLSocket) {
        Object obj;
        ogo.e(sSLSocket, "sslSocket");
        Iterator it = this.c.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (((oxj) obj).d(sSLSocket)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        oxj oxjVar = (oxj) obj;
        if (oxjVar == null) {
            return null;
        }
        return oxjVar.a(sSLSocket);
    }

    @Override // defpackage.oxc
    public final X509TrustManager b(SSLSocketFactory sSLSocketFactory) {
        for (oxj oxjVar : this.c) {
            oxjVar.e();
        }
        return null;
    }

    @Override // defpackage.oxc
    public final oxo c(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        ogo.e(x509TrustManager, "trustManager");
        ogo.e(x509TrustManager, "trustManager");
        oxe oxeVar = null;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        if (x509TrustManagerExtensions != null) {
            oxeVar = new oxe(x509TrustManager, x509TrustManagerExtensions);
        }
        if (oxeVar != null) {
            return oxeVar;
        }
        return super.c(x509TrustManager);
    }

    @Override // defpackage.oxc
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        ogo.e(sSLSocket, "sslSocket");
        ogo.e(list, "protocols");
        Iterator it = this.c.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (((oxj) obj).d(sSLSocket)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        oxj oxjVar = (oxj) obj;
        if (oxjVar != null) {
            oxjVar.b(sSLSocket, str, list);
        }
    }

    @Override // defpackage.oxc
    public final boolean e(String str) {
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
