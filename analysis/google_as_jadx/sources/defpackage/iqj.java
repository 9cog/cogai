package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: iqj  reason: default package */
/* loaded from: classes.dex */
final class iqj extends irl {
    private final iny a;
    private final inj b;
    private final ing c;
    private final lgy d;
    private final ikz e;
    private final itd f;
    private volatile transient inh g;
    private volatile transient String h;

    public iqj(iny inyVar, inj injVar, ing ingVar, itd itdVar, lgy lgyVar, ikz ikzVar) {
        if (inyVar != null) {
            this.a = inyVar;
            this.b = injVar;
            if (ingVar != null) {
                this.c = ingVar;
                this.f = itdVar;
                this.d = lgyVar;
                this.e = ikzVar;
                return;
            }
            throw new NullPointerException("Null fetchInfo");
        }
        throw new NullPointerException("Null slice");
    }

    @Override // defpackage.irl
    public final ikz a() {
        return this.e;
    }

    @Override // defpackage.irl
    public final ing b() {
        return this.c;
    }

    @Override // defpackage.irl
    public final inj c() {
        return this.b;
    }

    @Override // defpackage.irl
    public final iny d() {
        return this.a;
    }

    @Override // defpackage.irl
    public final lgy e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        itd itdVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof irl) {
            irl irlVar = (irl) obj;
            if (this.a.equals(irlVar.d()) && this.b.equals(irlVar.c()) && this.c.equals(irlVar.b()) && ((itdVar = this.f) != null ? itdVar.equals(irlVar.f()) : irlVar.f() == null) && hie.L(this.d, irlVar.e()) && this.e.equals(irlVar.a())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.irl
    public final itd f() {
        return this.f;
    }

    @Override // defpackage.irl
    public final inh g() {
        if (this.g == null) {
            synchronized (this) {
                if (this.g == null) {
                    ikz ikzVar = this.e;
                    iny inyVar = this.a;
                    this.g = new ind(ikzVar, inyVar.c(), inyVar.b(), inyVar.d(), inyVar.a(), inyVar.e());
                    if (this.g == null) {
                        throw new NullPointerException("fetchParams() cannot return null");
                    }
                }
            }
        }
        return this.g;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
        itd itdVar = this.f;
        if (itdVar == null) {
            hashCode = 0;
        } else {
            hashCode = itdVar.hashCode();
        }
        return this.e.hashCode() ^ (((((hashCode2 * 1000003) ^ hashCode) * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    @Override // defpackage.irl
    public final String toString() {
        if (this.h == null) {
            synchronized (this) {
                if (this.h == null) {
                    kzh kzhVar = new kzh("");
                    kzhVar.d();
                    kzhVar.b("fetcher", hfc.p(this.b));
                    kzhVar.b("unpacker", hfc.p(this.f));
                    lgy lgyVar = this.d;
                    if (!lgyVar.isEmpty()) {
                        lnq it = lgyVar.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            String p = hfc.p((iqn) entry.getValue());
                            kzhVar.b("validator", ((String) entry.getKey()) + ": " + p);
                        }
                    }
                    kzhVar.f("size", this.a.f().d());
                    kzhVar.f("compressed", this.c.a);
                    kzhVar.b("scheme", this.c.b);
                    kzhVar.b("params", g());
                    this.h = kzhVar.toString();
                    if (this.h == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.h;
    }
}
