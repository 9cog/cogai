package o0;

import java.util.Arrays;
import o0.b;
/* loaded from: classes.dex */
public class a implements b.a {

    /* renamed from: l  reason: collision with root package name */
    private static float f12185l = 0.001f;

    /* renamed from: b  reason: collision with root package name */
    private final b f12187b;

    /* renamed from: c  reason: collision with root package name */
    protected final c f12188c;

    /* renamed from: a  reason: collision with root package name */
    int f12186a = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f12189d = 8;

    /* renamed from: e  reason: collision with root package name */
    private i f12190e = null;

    /* renamed from: f  reason: collision with root package name */
    private int[] f12191f = new int[8];

    /* renamed from: g  reason: collision with root package name */
    private int[] f12192g = new int[8];

    /* renamed from: h  reason: collision with root package name */
    private float[] f12193h = new float[8];

    /* renamed from: i  reason: collision with root package name */
    private int f12194i = -1;

    /* renamed from: j  reason: collision with root package name */
    private int f12195j = -1;

    /* renamed from: k  reason: collision with root package name */
    private boolean f12196k = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(b bVar, c cVar) {
        this.f12187b = bVar;
        this.f12188c = cVar;
    }

    @Override // o0.b.a
    public final float a(i iVar, boolean z9) {
        if (this.f12190e == iVar) {
            this.f12190e = null;
        }
        int i10 = this.f12194i;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f12186a) {
            if (this.f12191f[i10] == iVar.f12243c) {
                if (i10 == this.f12194i) {
                    this.f12194i = this.f12192g[i10];
                } else {
                    int[] iArr = this.f12192g;
                    iArr[i12] = iArr[i10];
                }
                if (z9) {
                    iVar.c(this.f12187b);
                }
                iVar.f12253m--;
                this.f12186a--;
                this.f12191f[i10] = -1;
                if (this.f12196k) {
                    this.f12195j = i10;
                }
                return this.f12193h[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f12192g[i10];
        }
        return 0.0f;
    }

    @Override // o0.b.a
    public int b() {
        return this.f12186a;
    }

    @Override // o0.b.a
    public float c(b bVar, boolean z9) {
        float j10 = j(bVar.f12197a);
        a(bVar.f12197a, z9);
        b.a aVar = bVar.f12201e;
        int b10 = aVar.b();
        for (int i10 = 0; i10 < b10; i10++) {
            i d10 = aVar.d(i10);
            g(d10, aVar.j(d10) * j10, z9);
        }
        return j10;
    }

    @Override // o0.b.a
    public final void clear() {
        int i10 = this.f12194i;
        for (int i11 = 0; i10 != -1 && i11 < this.f12186a; i11++) {
            i iVar = this.f12188c.f12206d[this.f12191f[i10]];
            if (iVar != null) {
                iVar.c(this.f12187b);
            }
            i10 = this.f12192g[i10];
        }
        this.f12194i = -1;
        this.f12195j = -1;
        this.f12196k = false;
        this.f12186a = 0;
    }

    @Override // o0.b.a
    public i d(int i10) {
        int i11 = this.f12194i;
        for (int i12 = 0; i11 != -1 && i12 < this.f12186a; i12++) {
            if (i12 == i10) {
                return this.f12188c.f12206d[this.f12191f[i11]];
            }
            i11 = this.f12192g[i11];
        }
        return null;
    }

    @Override // o0.b.a
    public void e() {
        int i10 = this.f12194i;
        for (int i11 = 0; i10 != -1 && i11 < this.f12186a; i11++) {
            float[] fArr = this.f12193h;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f12192g[i10];
        }
    }

    @Override // o0.b.a
    public float f(int i10) {
        int i11 = this.f12194i;
        for (int i12 = 0; i11 != -1 && i12 < this.f12186a; i12++) {
            if (i12 == i10) {
                return this.f12193h[i11];
            }
            i11 = this.f12192g[i11];
        }
        return 0.0f;
    }

    @Override // o0.b.a
    public void g(i iVar, float f10, boolean z9) {
        float f11 = f12185l;
        if (f10 <= (-f11) || f10 >= f11) {
            int i10 = this.f12194i;
            if (i10 == -1) {
                this.f12194i = 0;
                this.f12193h[0] = f10;
                this.f12191f[0] = iVar.f12243c;
                this.f12192g[0] = -1;
                iVar.f12253m++;
                iVar.a(this.f12187b);
                this.f12186a++;
                if (this.f12196k) {
                    return;
                }
                int i11 = this.f12195j + 1;
                this.f12195j = i11;
                int[] iArr = this.f12191f;
                if (i11 >= iArr.length) {
                    this.f12196k = true;
                    this.f12195j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f12186a; i13++) {
                int i14 = this.f12191f[i10];
                int i15 = iVar.f12243c;
                if (i14 == i15) {
                    float[] fArr = this.f12193h;
                    float f12 = fArr[i10] + f10;
                    float f13 = f12185l;
                    if (f12 > (-f13) && f12 < f13) {
                        f12 = 0.0f;
                    }
                    fArr[i10] = f12;
                    if (f12 == 0.0f) {
                        if (i10 == this.f12194i) {
                            this.f12194i = this.f12192g[i10];
                        } else {
                            int[] iArr2 = this.f12192g;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z9) {
                            iVar.c(this.f12187b);
                        }
                        if (this.f12196k) {
                            this.f12195j = i10;
                        }
                        iVar.f12253m--;
                        this.f12186a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f12192g[i10];
            }
            int i16 = this.f12195j;
            int i17 = i16 + 1;
            if (this.f12196k) {
                int[] iArr3 = this.f12191f;
                if (iArr3[i16] != -1) {
                    i16 = iArr3.length;
                }
            } else {
                i16 = i17;
            }
            int[] iArr4 = this.f12191f;
            if (i16 >= iArr4.length && this.f12186a < iArr4.length) {
                int i18 = 0;
                while (true) {
                    int[] iArr5 = this.f12191f;
                    if (i18 >= iArr5.length) {
                        break;
                    } else if (iArr5[i18] == -1) {
                        i16 = i18;
                        break;
                    } else {
                        i18++;
                    }
                }
            }
            int[] iArr6 = this.f12191f;
            if (i16 >= iArr6.length) {
                i16 = iArr6.length;
                int i19 = this.f12189d * 2;
                this.f12189d = i19;
                this.f12196k = false;
                this.f12195j = i16 - 1;
                this.f12193h = Arrays.copyOf(this.f12193h, i19);
                this.f12191f = Arrays.copyOf(this.f12191f, this.f12189d);
                this.f12192g = Arrays.copyOf(this.f12192g, this.f12189d);
            }
            this.f12191f[i16] = iVar.f12243c;
            this.f12193h[i16] = f10;
            int[] iArr7 = this.f12192g;
            if (i12 != -1) {
                iArr7[i16] = iArr7[i12];
                iArr7[i12] = i16;
            } else {
                iArr7[i16] = this.f12194i;
                this.f12194i = i16;
            }
            iVar.f12253m++;
            iVar.a(this.f12187b);
            this.f12186a++;
            if (!this.f12196k) {
                this.f12195j++;
            }
            int i20 = this.f12195j;
            int[] iArr8 = this.f12191f;
            if (i20 >= iArr8.length) {
                this.f12196k = true;
                this.f12195j = iArr8.length - 1;
            }
        }
    }

    @Override // o0.b.a
    public final void h(i iVar, float f10) {
        if (f10 == 0.0f) {
            a(iVar, true);
            return;
        }
        int i10 = this.f12194i;
        if (i10 == -1) {
            this.f12194i = 0;
            this.f12193h[0] = f10;
            this.f12191f[0] = iVar.f12243c;
            this.f12192g[0] = -1;
            iVar.f12253m++;
            iVar.a(this.f12187b);
            this.f12186a++;
            if (this.f12196k) {
                return;
            }
            int i11 = this.f12195j + 1;
            this.f12195j = i11;
            int[] iArr = this.f12191f;
            if (i11 >= iArr.length) {
                this.f12196k = true;
                this.f12195j = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f12186a; i13++) {
            int i14 = this.f12191f[i10];
            int i15 = iVar.f12243c;
            if (i14 == i15) {
                this.f12193h[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f12192g[i10];
        }
        int i16 = this.f12195j;
        int i17 = i16 + 1;
        if (this.f12196k) {
            int[] iArr2 = this.f12191f;
            if (iArr2[i16] != -1) {
                i16 = iArr2.length;
            }
        } else {
            i16 = i17;
        }
        int[] iArr3 = this.f12191f;
        if (i16 >= iArr3.length && this.f12186a < iArr3.length) {
            int i18 = 0;
            while (true) {
                int[] iArr4 = this.f12191f;
                if (i18 >= iArr4.length) {
                    break;
                } else if (iArr4[i18] == -1) {
                    i16 = i18;
                    break;
                } else {
                    i18++;
                }
            }
        }
        int[] iArr5 = this.f12191f;
        if (i16 >= iArr5.length) {
            i16 = iArr5.length;
            int i19 = this.f12189d * 2;
            this.f12189d = i19;
            this.f12196k = false;
            this.f12195j = i16 - 1;
            this.f12193h = Arrays.copyOf(this.f12193h, i19);
            this.f12191f = Arrays.copyOf(this.f12191f, this.f12189d);
            this.f12192g = Arrays.copyOf(this.f12192g, this.f12189d);
        }
        this.f12191f[i16] = iVar.f12243c;
        this.f12193h[i16] = f10;
        int[] iArr6 = this.f12192g;
        if (i12 != -1) {
            iArr6[i16] = iArr6[i12];
            iArr6[i12] = i16;
        } else {
            iArr6[i16] = this.f12194i;
            this.f12194i = i16;
        }
        iVar.f12253m++;
        iVar.a(this.f12187b);
        int i20 = this.f12186a + 1;
        this.f12186a = i20;
        if (!this.f12196k) {
            this.f12195j++;
        }
        int[] iArr7 = this.f12191f;
        if (i20 >= iArr7.length) {
            this.f12196k = true;
        }
        if (this.f12195j >= iArr7.length) {
            this.f12196k = true;
            this.f12195j = iArr7.length - 1;
        }
    }

    @Override // o0.b.a
    public boolean i(i iVar) {
        int i10 = this.f12194i;
        if (i10 == -1) {
            return false;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f12186a; i11++) {
            if (this.f12191f[i10] == iVar.f12243c) {
                return true;
            }
            i10 = this.f12192g[i10];
        }
        return false;
    }

    @Override // o0.b.a
    public final float j(i iVar) {
        int i10 = this.f12194i;
        for (int i11 = 0; i10 != -1 && i11 < this.f12186a; i11++) {
            if (this.f12191f[i10] == iVar.f12243c) {
                return this.f12193h[i10];
            }
            i10 = this.f12192g[i10];
        }
        return 0.0f;
    }

    @Override // o0.b.a
    public void k(float f10) {
        int i10 = this.f12194i;
        for (int i11 = 0; i10 != -1 && i11 < this.f12186a; i11++) {
            float[] fArr = this.f12193h;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f12192g[i10];
        }
    }

    public String toString() {
        int i10 = this.f12194i;
        String str = "";
        for (int i11 = 0; i10 != -1 && i11 < this.f12186a; i11++) {
            str = ((str + " -> ") + this.f12193h[i10] + " : ") + this.f12188c.f12206d[this.f12191f[i10]];
            i10 = this.f12192g[i10];
        }
        return str;
    }
}
