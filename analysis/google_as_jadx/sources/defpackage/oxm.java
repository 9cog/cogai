package defpackage;

import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
/* compiled from: PG */
/* renamed from: oxm  reason: default package */
/* loaded from: classes.dex */
public final class oxm extends oxo {
    private final oxn a;

    public oxm(oxn oxnVar) {
        this.a = oxnVar;
    }

    private static final boolean b(X509Certificate x509Certificate, X509Certificate x509Certificate2) {
        if (!ogo.i(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN())) {
            return false;
        }
        try {
            x509Certificate.verify(x509Certificate2.getPublicKey());
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oxo
    public final List a(List list, String str) {
        ogo.e(list, "chain");
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        Object removeFirst = arrayDeque.removeFirst();
        ogo.d(removeFirst, "removeFirst(...)");
        arrayList.add(removeFirst);
        boolean z = false;
        for (int i = 0; i < 9; i++) {
            Object obj = arrayList.get(arrayList.size() - 1);
            ogo.c(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) obj;
            oxn oxnVar = this.a;
            ogo.e(x509Certificate, "cert");
            Set set = (Set) oxnVar.a.get(x509Certificate.getIssuerX500Principal());
            X509Certificate x509Certificate2 = null;
            if (set != null) {
                Iterator it = set.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    try {
                        x509Certificate.verify(((X509Certificate) next).getPublicKey());
                        x509Certificate2 = next;
                        break;
                    } catch (Exception unused) {
                    }
                }
                x509Certificate2 = x509Certificate2;
            }
            if (x509Certificate2 != null) {
                if (arrayList.size() > 1 || !ogo.i(x509Certificate, x509Certificate2)) {
                    arrayList.add(x509Certificate2);
                }
                if (!b(x509Certificate2, x509Certificate2)) {
                    z = true;
                } else {
                    return arrayList;
                }
            } else {
                Iterator it2 = arrayDeque.iterator();
                ogo.d(it2, "iterator(...)");
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    ogo.c(next2, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    X509Certificate x509Certificate3 = (X509Certificate) next2;
                    if (b(x509Certificate, x509Certificate3)) {
                        it2.remove();
                        arrayList.add(x509Certificate3);
                    }
                }
                if (!z) {
                    Objects.toString(x509Certificate);
                    throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed ".concat(String.valueOf(x509Certificate)));
                }
                return arrayList;
            }
        }
        arrayList.toString();
        throw new SSLPeerUnverifiedException("Certificate chain too long: ".concat(arrayList.toString()));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof oxm) && ogo.i(((oxm) obj).a, this.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
