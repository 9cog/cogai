package defpackage;

import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: ouu  reason: default package */
/* loaded from: classes.dex */
public final class ouu {
    public final osn a;
    public List b;
    public int c;
    public List d;
    public final List e;
    public final ftc f;

    public ouu(osn osnVar, ftc ftcVar) {
        List n;
        this.a = osnVar;
        this.f = ftcVar;
        odc odcVar = odc.a;
        this.b = odcVar;
        this.d = odcVar;
        this.e = new ArrayList();
        otj otjVar = osnVar.i;
        Proxy proxy = osnVar.g;
        if (proxy != null) {
            n = obr.N(proxy);
        } else {
            URI f = otjVar.f();
            if (f.getHost() == null) {
                n = oty.n(Proxy.NO_PROXY);
            } else {
                List<Proxy> select = osnVar.h.select(f);
                if (select != null && !select.isEmpty()) {
                    n = oty.o(select);
                } else {
                    n = oty.n(Proxy.NO_PROXY);
                }
            }
        }
        this.b = n;
        this.c = 0;
        ogo.e(n, "proxies");
    }

    public final boolean a() {
        if (!b() && this.e.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean b() {
        if (this.c < this.b.size()) {
            return true;
        }
        return false;
    }
}
