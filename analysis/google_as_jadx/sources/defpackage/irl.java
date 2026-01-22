package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: irl  reason: default package */
/* loaded from: classes.dex */
public abstract class irl {
    public abstract ikz a();

    public abstract ing b();

    public abstract inj c();

    public abstract iny d();

    public abstract lgy e();

    public abstract itd f();

    public inh g() {
        throw null;
    }

    public String toString() {
        kzh kzhVar = new kzh("");
        kzhVar.d();
        kzhVar.b("fetcher", hfc.p(c()));
        kzhVar.b("unpacker", hfc.p(f()));
        if (!e().isEmpty()) {
            lnq it = e().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String p = hfc.p((iqn) entry.getValue());
                kzhVar.b("validator", ((String) entry.getKey()) + ": " + p);
            }
        }
        kzhVar.f("size", d().f().d());
        kzhVar.f("compressed", b().a);
        kzhVar.b("scheme", b().b);
        kzhVar.b("params", g());
        return kzhVar.toString();
    }
}
