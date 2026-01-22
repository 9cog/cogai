package defpackage;

import j$.util.Optional;
import java.util.Set;
/* compiled from: PG */
/* renamed from: jjy  reason: default package */
/* loaded from: classes.dex */
public final class jjy {
    public boolean a;
    public byte b;
    public Object c;
    public Object d;
    public Object e;
    public lgh f;

    public jjy() {
    }

    public final void a(lgq lgqVar) {
        if (lgqVar != null) {
            this.f = lgqVar;
            return;
        }
        throw new NullPointerException("Null globalMetadata");
    }

    public final void b(Set set) {
        this.d = lhz.G(set);
    }

    public final boh c() {
        boolean z;
        boolean z2 = true;
        if (this.b == 1 && this.f != null && this.e != null) {
            boolean z3 = this.a;
            Object obj = this.c;
            lgh lghVar = this.f;
            lhz lhzVar = (lhz) lghVar;
            boh bohVar = new boh(z3, (Optional) obj, lhzVar, (lhz) this.e, (Optional) this.d);
            if (bohVar.c && !bohVar.e.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            hgz.am(z);
            if (bohVar.c && !bohVar.d.isPresent()) {
                z2 = false;
            }
            hgz.am(z2);
            return bohVar;
        }
        StringBuilder sb = new StringBuilder();
        if (this.b == 0) {
            sb.append(" recommended");
        }
        if (this.f == null) {
            sb.append(" suppressionReasons");
        }
        if (this.e == null) {
            sb.append(" scenarios");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void d(int i) {
        this.c = Optional.of(Integer.valueOf(i));
    }

    public final void e(Optional optional) {
        if (optional != null) {
            this.c = optional;
            return;
        }
        throw new NullPointerException("Null rank");
    }

    public final void f(boolean z) {
        this.a = z;
        this.b = (byte) 1;
    }

    public final void g(Set set) {
        this.e = lhz.G(set);
    }

    public final void h(Set set) {
        this.f = lhz.G(set);
    }

    public jjy(byte[] bArr, byte[] bArr2) {
        this.c = Optional.empty();
        this.d = Optional.empty();
    }

    public jjy(boh bohVar) {
        this.c = Optional.empty();
        this.d = Optional.empty();
        this.a = bohVar.c;
        this.c = bohVar.d;
        this.f = bohVar.e;
        this.e = bohVar.f;
        this.d = bohVar.g;
        this.b = (byte) 1;
    }
}
