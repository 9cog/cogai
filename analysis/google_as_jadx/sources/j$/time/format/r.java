package j$.time.format;

import java.util.Iterator;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class r implements InterfaceC0044f {
    private final j$.time.temporal.o a;
    private final H b;
    private final C c;
    private volatile j d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(j$.time.temporal.o oVar, H h, C c) {
        this.a = oVar;
        this.b = h;
        this.c = c;
    }

    @Override // j$.time.format.InterfaceC0044f
    public final boolean o(z zVar, StringBuilder sb) {
        String f;
        Long e = zVar.e(this.a);
        if (e == null) {
            return false;
        }
        j$.time.chrono.m mVar = (j$.time.chrono.m) zVar.d().G(j$.time.temporal.k.e());
        if (mVar != null && mVar != j$.time.chrono.t.d) {
            f = this.c.e(mVar, this.a, e.longValue(), this.b, zVar.c());
        } else {
            f = this.c.f(this.a, e.longValue(), this.b, zVar.c());
        }
        if (f == null) {
            if (this.d == null) {
                this.d = new j(this.a, 1, 19, G.NORMAL);
            }
            return this.d.o(zVar, sb);
        }
        sb.append(f);
        return true;
    }

    @Override // j$.time.format.InterfaceC0044f
    public final int r(w wVar, CharSequence charSequence, int i) {
        H h;
        Iterator h2;
        int length = charSequence.length();
        if (i >= 0 && i <= length) {
            if (wVar.l()) {
                h = this.b;
            } else {
                h = null;
            }
            j$.time.chrono.m h3 = wVar.h();
            C c = this.c;
            j$.time.temporal.o oVar = this.a;
            if (h3 != null && h3 != j$.time.chrono.t.d) {
                h2 = c.g(h3, oVar, h, wVar.i());
            } else {
                h2 = c.h(oVar, h, wVar.i());
            }
            if (h2 != null) {
                while (h2.hasNext()) {
                    Map.Entry entry = (Map.Entry) h2.next();
                    String str = (String) entry.getKey();
                    if (wVar.s(str, 0, charSequence, i, str.length())) {
                        return wVar.o(this.a, ((Long) entry.getValue()).longValue(), i, str.length() + i);
                    }
                }
                if (oVar == j$.time.temporal.a.ERA && !wVar.l()) {
                    for (j$.time.chrono.n nVar : h3.W()) {
                        String obj = nVar.toString();
                        if (wVar.s(obj, 0, charSequence, i, obj.length())) {
                            return wVar.o(this.a, nVar.getValue(), i, obj.length() + i);
                        }
                    }
                }
                if (wVar.l()) {
                    return ~i;
                }
            }
            if (this.d == null) {
                this.d = new j(this.a, 1, 19, G.NORMAL);
            }
            return this.d.r(wVar, charSequence, i);
        }
        throw new IndexOutOfBoundsException();
    }

    public final String toString() {
        H h = H.FULL;
        j$.time.temporal.o oVar = this.a;
        H h2 = this.b;
        if (h2 == h) {
            String valueOf = String.valueOf(oVar);
            return "Text(" + valueOf + ")";
        }
        String valueOf2 = String.valueOf(oVar);
        String valueOf3 = String.valueOf(h2);
        return "Text(" + valueOf2 + "," + valueOf3 + ")";
    }
}
