package o0;

import java.util.Arrays;
import o0.b;
/* loaded from: classes.dex */
public class j implements b.a {

    /* renamed from: n  reason: collision with root package name */
    private static float f12255n = 0.001f;

    /* renamed from: a  reason: collision with root package name */
    private final int f12256a = -1;

    /* renamed from: b  reason: collision with root package name */
    private int f12257b = 16;

    /* renamed from: c  reason: collision with root package name */
    private int f12258c = 16;

    /* renamed from: d  reason: collision with root package name */
    int[] f12259d = new int[16];

    /* renamed from: e  reason: collision with root package name */
    int[] f12260e = new int[16];

    /* renamed from: f  reason: collision with root package name */
    int[] f12261f = new int[16];

    /* renamed from: g  reason: collision with root package name */
    float[] f12262g = new float[16];

    /* renamed from: h  reason: collision with root package name */
    int[] f12263h = new int[16];

    /* renamed from: i  reason: collision with root package name */
    int[] f12264i = new int[16];

    /* renamed from: j  reason: collision with root package name */
    int f12265j = 0;

    /* renamed from: k  reason: collision with root package name */
    int f12266k = -1;

    /* renamed from: l  reason: collision with root package name */
    private final b f12267l;

    /* renamed from: m  reason: collision with root package name */
    protected final c f12268m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(b bVar, c cVar) {
        this.f12267l = bVar;
        this.f12268m = cVar;
        clear();
    }

    private void l(i iVar, int i10) {
        int[] iArr;
        int i11 = iVar.f12243c % this.f12258c;
        int[] iArr2 = this.f12259d;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f12260e;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                }
                i12 = i13;
            }
            iArr[i12] = i10;
        }
        this.f12260e[i10] = -1;
    }

    private void m(int i10, i iVar, float f10) {
        this.f12261f[i10] = iVar.f12243c;
        this.f12262g[i10] = f10;
        this.f12263h[i10] = -1;
        this.f12264i[i10] = -1;
        iVar.a(this.f12267l);
        iVar.f12253m++;
        this.f12265j++;
    }

    private int n() {
        for (int i10 = 0; i10 < this.f12257b; i10++) {
            if (this.f12261f[i10] == -1) {
                return i10;
            }
        }
        return -1;
    }

    private void o() {
        int i10 = this.f12257b * 2;
        this.f12261f = Arrays.copyOf(this.f12261f, i10);
        this.f12262g = Arrays.copyOf(this.f12262g, i10);
        this.f12263h = Arrays.copyOf(this.f12263h, i10);
        this.f12264i = Arrays.copyOf(this.f12264i, i10);
        this.f12260e = Arrays.copyOf(this.f12260e, i10);
        for (int i11 = this.f12257b; i11 < i10; i11++) {
            this.f12261f[i11] = -1;
            this.f12260e[i11] = -1;
        }
        this.f12257b = i10;
    }

    private void q(int i10, i iVar, float f10) {
        int n10 = n();
        m(n10, iVar, f10);
        if (i10 != -1) {
            this.f12263h[n10] = i10;
            int[] iArr = this.f12264i;
            iArr[n10] = iArr[i10];
            iArr[i10] = n10;
        } else {
            this.f12263h[n10] = -1;
            if (this.f12265j > 0) {
                this.f12264i[n10] = this.f12266k;
                this.f12266k = n10;
            } else {
                this.f12264i[n10] = -1;
            }
        }
        int i11 = this.f12264i[n10];
        if (i11 != -1) {
            this.f12263h[i11] = n10;
        }
        l(iVar, n10);
    }

    private void r(i iVar) {
        int[] iArr;
        int i10;
        int i11 = iVar.f12243c;
        int i12 = i11 % this.f12258c;
        int[] iArr2 = this.f12259d;
        int i13 = iArr2[i12];
        if (i13 == -1) {
            return;
        }
        if (this.f12261f[i13] == i11) {
            int[] iArr3 = this.f12260e;
            iArr2[i12] = iArr3[i13];
            iArr3[i13] = -1;
            return;
        }
        while (true) {
            iArr = this.f12260e;
            i10 = iArr[i13];
            if (i10 == -1 || this.f12261f[i10] == i11) {
                break;
            }
            i13 = i10;
        }
        if (i10 == -1 || this.f12261f[i10] != i11) {
            return;
        }
        iArr[i13] = iArr[i10];
        iArr[i10] = -1;
    }

    @Override // o0.b.a
    public float a(i iVar, boolean z9) {
        int p10 = p(iVar);
        if (p10 == -1) {
            return 0.0f;
        }
        r(iVar);
        float f10 = this.f12262g[p10];
        if (this.f12266k == p10) {
            this.f12266k = this.f12264i[p10];
        }
        this.f12261f[p10] = -1;
        int[] iArr = this.f12263h;
        int i10 = iArr[p10];
        if (i10 != -1) {
            int[] iArr2 = this.f12264i;
            iArr2[i10] = iArr2[p10];
        }
        int i11 = this.f12264i[p10];
        if (i11 != -1) {
            iArr[i11] = iArr[p10];
        }
        this.f12265j--;
        iVar.f12253m--;
        if (z9) {
            iVar.c(this.f12267l);
        }
        return f10;
    }

    @Override // o0.b.a
    public int b() {
        return this.f12265j;
    }

    @Override // o0.b.a
    public float c(b bVar, boolean z9) {
        float j10 = j(bVar.f12197a);
        a(bVar.f12197a, z9);
        j jVar = (j) bVar.f12201e;
        int b10 = jVar.b();
        int i10 = 0;
        int i11 = 0;
        while (i10 < b10) {
            int i12 = jVar.f12261f[i11];
            if (i12 != -1) {
                g(this.f12268m.f12206d[i12], jVar.f12262g[i11] * j10, z9);
                i10++;
            }
            i11++;
        }
        return j10;
    }

    @Override // o0.b.a
    public void clear() {
        int i10 = this.f12265j;
        for (int i11 = 0; i11 < i10; i11++) {
            i d10 = d(i11);
            if (d10 != null) {
                d10.c(this.f12267l);
            }
        }
        for (int i12 = 0; i12 < this.f12257b; i12++) {
            this.f12261f[i12] = -1;
            this.f12260e[i12] = -1;
        }
        for (int i13 = 0; i13 < this.f12258c; i13++) {
            this.f12259d[i13] = -1;
        }
        this.f12265j = 0;
        this.f12266k = -1;
    }

    @Override // o0.b.a
    public i d(int i10) {
        int i11 = this.f12265j;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f12266k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return this.f12268m.f12206d[this.f12261f[i12]];
            }
            i12 = this.f12264i[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // o0.b.a
    public void e() {
        int i10 = this.f12265j;
        int i11 = this.f12266k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f12262g;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f12264i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // o0.b.a
    public float f(int i10) {
        int i11 = this.f12265j;
        int i12 = this.f12266k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f12262g[i12];
            }
            i12 = this.f12264i[i12];
            if (i12 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // o0.b.a
    public void g(i iVar, float f10, boolean z9) {
        float f11 = f12255n;
        if (f10 <= (-f11) || f10 >= f11) {
            int p10 = p(iVar);
            if (p10 == -1) {
                h(iVar, f10);
                return;
            }
            float[] fArr = this.f12262g;
            float f12 = fArr[p10] + f10;
            fArr[p10] = f12;
            float f13 = f12255n;
            if (f12 <= (-f13) || f12 >= f13) {
                return;
            }
            fArr[p10] = 0.0f;
            a(iVar, z9);
        }
    }

    @Override // o0.b.a
    public void h(i iVar, float f10) {
        float f11 = f12255n;
        if (f10 > (-f11) && f10 < f11) {
            a(iVar, true);
            return;
        }
        if (this.f12265j == 0) {
            m(0, iVar, f10);
            l(iVar, 0);
            this.f12266k = 0;
            return;
        }
        int p10 = p(iVar);
        if (p10 != -1) {
            this.f12262g[p10] = f10;
            return;
        }
        if (this.f12265j + 1 >= this.f12257b) {
            o();
        }
        int i10 = this.f12265j;
        int i11 = this.f12266k;
        int i12 = -1;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = this.f12261f[i11];
            int i15 = iVar.f12243c;
            if (i14 == i15) {
                this.f12262g[i11] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i11;
            }
            i11 = this.f12264i[i11];
            if (i11 == -1) {
                break;
            }
        }
        q(i12, iVar, f10);
    }

    @Override // o0.b.a
    public boolean i(i iVar) {
        return p(iVar) != -1;
    }

    @Override // o0.b.a
    public float j(i iVar) {
        int p10 = p(iVar);
        if (p10 != -1) {
            return this.f12262g[p10];
        }
        return 0.0f;
    }

    @Override // o0.b.a
    public void k(float f10) {
        int i10 = this.f12265j;
        int i11 = this.f12266k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f12262g;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.f12264i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    public int p(i iVar) {
        if (this.f12265j == 0) {
            return -1;
        }
        int i10 = iVar.f12243c;
        int i11 = this.f12259d[i10 % this.f12258c];
        if (i11 == -1) {
            return -1;
        }
        if (this.f12261f[i11] == i10) {
            return i11;
        }
        do {
            i11 = this.f12260e[i11];
            if (i11 == -1) {
                break;
            }
        } while (this.f12261f[i11] != i10);
        if (i11 != -1 && this.f12261f[i11] == i10) {
            return i11;
        }
        return -1;
    }

    public String toString() {
        StringBuilder sb;
        String str = hashCode() + " { ";
        int i10 = this.f12265j;
        for (int i11 = 0; i11 < i10; i11++) {
            i d10 = d(i11);
            if (d10 != null) {
                String str2 = str + d10 + " = " + f(i11) + " ";
                int p10 = p(d10);
                String str3 = str2 + "[p: ";
                if (this.f12263h[p10] != -1) {
                    sb = new StringBuilder();
                    sb.append(str3);
                    sb.append(this.f12268m.f12206d[this.f12261f[this.f12263h[p10]]]);
                } else {
                    sb = new StringBuilder();
                    sb.append(str3);
                    sb.append("none");
                }
                String str4 = sb.toString() + ", n: ";
                str = (this.f12264i[p10] != -1 ? str4 + this.f12268m.f12206d[this.f12261f[this.f12264i[p10]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}
