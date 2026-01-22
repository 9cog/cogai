package o0;

import java.util.ArrayList;
import java.util.Iterator;
import o0.d;
import o0.i;
/* loaded from: classes.dex */
public class b implements d.a {

    /* renamed from: e  reason: collision with root package name */
    public a f12201e;

    /* renamed from: a  reason: collision with root package name */
    i f12197a = null;

    /* renamed from: b  reason: collision with root package name */
    float f12198b = 0.0f;

    /* renamed from: c  reason: collision with root package name */
    boolean f12199c = false;

    /* renamed from: d  reason: collision with root package name */
    ArrayList<i> f12200d = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    boolean f12202f = false;

    /* loaded from: classes.dex */
    public interface a {
        float a(i iVar, boolean z9);

        int b();

        float c(b bVar, boolean z9);

        void clear();

        i d(int i10);

        void e();

        float f(int i10);

        void g(i iVar, float f10, boolean z9);

        void h(i iVar, float f10);

        boolean i(i iVar);

        float j(i iVar);

        void k(float f10);
    }

    public b() {
    }

    public b(c cVar) {
        this.f12201e = new o0.a(this, cVar);
    }

    private boolean v(i iVar, d dVar) {
        return iVar.f12253m <= 1;
    }

    private i x(boolean[] zArr, i iVar) {
        i.a aVar;
        int b10 = this.f12201e.b();
        i iVar2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < b10; i10++) {
            float f11 = this.f12201e.f(i10);
            if (f11 < 0.0f) {
                i d10 = this.f12201e.d(i10);
                if ((zArr == null || !zArr[d10.f12243c]) && d10 != iVar && (((aVar = d10.f12250j) == i.a.SLACK || aVar == i.a.ERROR) && f11 < f10)) {
                    f10 = f11;
                    iVar2 = d10;
                }
            }
        }
        return iVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    String A() {
        StringBuilder sb;
        boolean z9;
        float f10;
        int i10;
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        if (this.f12197a == null) {
            sb = new StringBuilder();
            sb.append("");
            sb.append("0");
        } else {
            sb = new StringBuilder();
            sb.append("");
            sb.append(this.f12197a);
        }
        String str2 = sb.toString() + " = ";
        if (this.f12198b != 0.0f) {
            str2 = str2 + this.f12198b;
            z9 = true;
        } else {
            z9 = false;
        }
        int b10 = this.f12201e.b();
        for (int i11 = 0; i11 < b10; i11++) {
            i d10 = this.f12201e.d(i11);
            if (d10 != null && (this.f12201e.f(i11)) != 0.0f) {
                String iVar = d10.toString();
                if (!z9) {
                    if (f10 < 0.0f) {
                        sb2 = new StringBuilder();
                        sb2.append(str2);
                        str = "- ";
                        sb2.append(str);
                        str2 = sb2.toString();
                        f10 *= -1.0f;
                    }
                    if (f10 == 1.0f) {
                        sb3 = new StringBuilder();
                    } else {
                        sb3 = new StringBuilder();
                        sb3.append(str2);
                        sb3.append(f10);
                        str2 = " ";
                    }
                    sb3.append(str2);
                    sb3.append(iVar);
                    str2 = sb3.toString();
                    z9 = true;
                } else if (i10 > 0) {
                    str2 = str2 + " + ";
                    if (f10 == 1.0f) {
                    }
                    sb3.append(str2);
                    sb3.append(iVar);
                    str2 = sb3.toString();
                    z9 = true;
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(str2);
                    str = " - ";
                    sb2.append(str);
                    str2 = sb2.toString();
                    f10 *= -1.0f;
                    if (f10 == 1.0f) {
                    }
                    sb3.append(str2);
                    sb3.append(iVar);
                    str2 = sb3.toString();
                    z9 = true;
                }
            }
        }
        if (z9) {
            return str2;
        }
        return str2 + "0.0";
    }

    public void B(d dVar, i iVar, boolean z9) {
        if (iVar.f12247g) {
            this.f12198b += iVar.f12246f * this.f12201e.j(iVar);
            this.f12201e.a(iVar, z9);
            if (z9) {
                iVar.c(this);
            }
        }
    }

    public void C(b bVar, boolean z9) {
        this.f12198b += bVar.f12198b * this.f12201e.c(bVar, z9);
        if (z9) {
            bVar.f12197a.c(this);
        }
    }

    public void D(d dVar) {
        if (dVar.f12216f.length == 0) {
            return;
        }
        boolean z9 = false;
        while (!z9) {
            int b10 = this.f12201e.b();
            for (int i10 = 0; i10 < b10; i10++) {
                i d10 = this.f12201e.d(i10);
                if (d10.f12244d != -1 || d10.f12247g) {
                    this.f12200d.add(d10);
                }
            }
            if (this.f12200d.size() > 0) {
                Iterator<i> it = this.f12200d.iterator();
                while (it.hasNext()) {
                    i next = it.next();
                    if (next.f12247g) {
                        B(dVar, next, true);
                    } else {
                        C(dVar.f12216f[next.f12244d], true);
                    }
                }
                this.f12200d.clear();
            } else {
                z9 = true;
            }
        }
    }

    @Override // o0.d.a
    public void a(i iVar) {
        int i10 = iVar.f12245e;
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                f10 = 1000.0f;
            } else if (i10 == 3) {
                f10 = 1000000.0f;
            } else if (i10 == 4) {
                f10 = 1.0E9f;
            } else if (i10 == 5) {
                f10 = 1.0E12f;
            }
        }
        this.f12201e.h(iVar, f10);
    }

    @Override // o0.d.a
    public i b(d dVar, boolean[] zArr) {
        return x(zArr, null);
    }

    @Override // o0.d.a
    public void c(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f12197a = null;
            this.f12201e.clear();
            for (int i10 = 0; i10 < bVar.f12201e.b(); i10++) {
                this.f12201e.g(bVar.f12201e.d(i10), bVar.f12201e.f(i10), true);
            }
        }
    }

    @Override // o0.d.a
    public void clear() {
        this.f12201e.clear();
        this.f12197a = null;
        this.f12198b = 0.0f;
    }

    public b d(d dVar, int i10) {
        this.f12201e.h(dVar.o(i10, "ep"), 1.0f);
        this.f12201e.h(dVar.o(i10, "em"), -1.0f);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b e(i iVar, int i10) {
        this.f12201e.h(iVar, i10);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f(d dVar) {
        boolean z9;
        i g10 = g(dVar);
        if (g10 == null) {
            z9 = true;
        } else {
            y(g10);
            z9 = false;
        }
        if (this.f12201e.b() == 0) {
            this.f12202f = true;
        }
        return z9;
    }

    i g(d dVar) {
        int b10 = this.f12201e.b();
        i iVar = null;
        i iVar2 = null;
        boolean z9 = false;
        boolean z10 = false;
        float f10 = 0.0f;
        float f11 = 0.0f;
        for (int i10 = 0; i10 < b10; i10++) {
            float f12 = this.f12201e.f(i10);
            i d10 = this.f12201e.d(i10);
            if (d10.f12250j == i.a.UNRESTRICTED) {
                if (iVar == null || f10 > f12) {
                    z9 = v(d10, dVar);
                    f10 = f12;
                    iVar = d10;
                } else if (!z9 && v(d10, dVar)) {
                    f10 = f12;
                    iVar = d10;
                    z9 = true;
                }
            } else if (iVar == null && f12 < 0.0f) {
                if (iVar2 == null || f11 > f12) {
                    z10 = v(d10, dVar);
                    f11 = f12;
                    iVar2 = d10;
                } else if (!z10 && v(d10, dVar)) {
                    f11 = f12;
                    iVar2 = d10;
                    z10 = true;
                }
            }
        }
        return iVar != null ? iVar : iVar2;
    }

    @Override // o0.d.a
    public i getKey() {
        return this.f12197a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b h(i iVar, i iVar2, int i10, float f10, i iVar3, i iVar4, int i11) {
        float f11;
        int i12;
        if (iVar2 == iVar3) {
            this.f12201e.h(iVar, 1.0f);
            this.f12201e.h(iVar4, 1.0f);
            this.f12201e.h(iVar2, -2.0f);
            return this;
        }
        if (f10 == 0.5f) {
            this.f12201e.h(iVar, 1.0f);
            this.f12201e.h(iVar2, -1.0f);
            this.f12201e.h(iVar3, -1.0f);
            this.f12201e.h(iVar4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                i12 = (-i10) + i11;
                f11 = i12;
            }
            return this;
        } else if (f10 <= 0.0f) {
            this.f12201e.h(iVar, -1.0f);
            this.f12201e.h(iVar2, 1.0f);
            f11 = i10;
        } else if (f10 < 1.0f) {
            float f12 = 1.0f - f10;
            this.f12201e.h(iVar, f12 * 1.0f);
            this.f12201e.h(iVar2, f12 * (-1.0f));
            this.f12201e.h(iVar3, (-1.0f) * f10);
            this.f12201e.h(iVar4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                f11 = ((-i10) * f12) + (i11 * f10);
            }
            return this;
        } else {
            this.f12201e.h(iVar4, -1.0f);
            this.f12201e.h(iVar3, 1.0f);
            i12 = -i11;
            f11 = i12;
        }
        this.f12198b = f11;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b i(i iVar, int i10) {
        this.f12197a = iVar;
        float f10 = i10;
        iVar.f12246f = f10;
        this.f12198b = f10;
        this.f12202f = true;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b j(i iVar, i iVar2, float f10) {
        this.f12201e.h(iVar, -1.0f);
        this.f12201e.h(iVar2, f10);
        return this;
    }

    public b k(i iVar, i iVar2, i iVar3, i iVar4, float f10) {
        this.f12201e.h(iVar, -1.0f);
        this.f12201e.h(iVar2, 1.0f);
        this.f12201e.h(iVar3, f10);
        this.f12201e.h(iVar4, -f10);
        return this;
    }

    public b l(float f10, float f11, float f12, i iVar, i iVar2, i iVar3, i iVar4) {
        this.f12198b = 0.0f;
        if (f11 == 0.0f || f10 == f12) {
            this.f12201e.h(iVar, 1.0f);
            this.f12201e.h(iVar2, -1.0f);
            this.f12201e.h(iVar4, 1.0f);
            this.f12201e.h(iVar3, -1.0f);
        } else if (f10 == 0.0f) {
            this.f12201e.h(iVar, 1.0f);
            this.f12201e.h(iVar2, -1.0f);
        } else if (f12 == 0.0f) {
            this.f12201e.h(iVar3, 1.0f);
            this.f12201e.h(iVar4, -1.0f);
        } else {
            float f13 = (f10 / f11) / (f12 / f11);
            this.f12201e.h(iVar, 1.0f);
            this.f12201e.h(iVar2, -1.0f);
            this.f12201e.h(iVar4, f13);
            this.f12201e.h(iVar3, -f13);
        }
        return this;
    }

    public b m(i iVar, int i10) {
        a aVar;
        float f10;
        if (i10 < 0) {
            this.f12198b = i10 * (-1);
            aVar = this.f12201e;
            f10 = 1.0f;
        } else {
            this.f12198b = i10;
            aVar = this.f12201e;
            f10 = -1.0f;
        }
        aVar.h(iVar, f10);
        return this;
    }

    public b n(i iVar, i iVar2, int i10) {
        boolean z9 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z9 = true;
            }
            this.f12198b = i10;
        }
        if (z9) {
            this.f12201e.h(iVar, 1.0f);
            this.f12201e.h(iVar2, -1.0f);
        } else {
            this.f12201e.h(iVar, -1.0f);
            this.f12201e.h(iVar2, 1.0f);
        }
        return this;
    }

    public b o(i iVar, i iVar2, i iVar3, int i10) {
        boolean z9 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z9 = true;
            }
            this.f12198b = i10;
        }
        if (z9) {
            this.f12201e.h(iVar, 1.0f);
            this.f12201e.h(iVar2, -1.0f);
            this.f12201e.h(iVar3, -1.0f);
        } else {
            this.f12201e.h(iVar, -1.0f);
            this.f12201e.h(iVar2, 1.0f);
            this.f12201e.h(iVar3, 1.0f);
        }
        return this;
    }

    public b p(i iVar, i iVar2, i iVar3, int i10) {
        boolean z9 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z9 = true;
            }
            this.f12198b = i10;
        }
        if (z9) {
            this.f12201e.h(iVar, 1.0f);
            this.f12201e.h(iVar2, -1.0f);
            this.f12201e.h(iVar3, 1.0f);
        } else {
            this.f12201e.h(iVar, -1.0f);
            this.f12201e.h(iVar2, 1.0f);
            this.f12201e.h(iVar3, -1.0f);
        }
        return this;
    }

    public b q(i iVar, i iVar2, i iVar3, i iVar4, float f10) {
        this.f12201e.h(iVar3, 0.5f);
        this.f12201e.h(iVar4, 0.5f);
        this.f12201e.h(iVar, -0.5f);
        this.f12201e.h(iVar2, -0.5f);
        this.f12198b = -f10;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r() {
        float f10 = this.f12198b;
        if (f10 < 0.0f) {
            this.f12198b = f10 * (-1.0f);
            this.f12201e.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean s() {
        i iVar = this.f12197a;
        return iVar != null && (iVar.f12250j == i.a.UNRESTRICTED || this.f12198b >= 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean t(i iVar) {
        return this.f12201e.i(iVar);
    }

    public String toString() {
        return A();
    }

    public boolean u() {
        return this.f12197a == null && this.f12198b == 0.0f && this.f12201e.b() == 0;
    }

    public i w(i iVar) {
        return x(null, iVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y(i iVar) {
        i iVar2 = this.f12197a;
        if (iVar2 != null) {
            this.f12201e.h(iVar2, -1.0f);
            this.f12197a = null;
        }
        float a10 = this.f12201e.a(iVar, true) * (-1.0f);
        this.f12197a = iVar;
        if (a10 == 1.0f) {
            return;
        }
        this.f12198b /= a10;
        this.f12201e.k(a10);
    }

    public void z() {
        this.f12197a = null;
        this.f12201e.clear();
        this.f12198b = 0.0f;
        this.f12202f = false;
    }
}
