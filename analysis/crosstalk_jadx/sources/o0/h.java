package o0;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.Arrays;
import java.util.Comparator;
import o0.b;
/* loaded from: classes.dex */
public class h extends o0.b {

    /* renamed from: g  reason: collision with root package name */
    private int f12230g;

    /* renamed from: h  reason: collision with root package name */
    private i[] f12231h;

    /* renamed from: i  reason: collision with root package name */
    private i[] f12232i;

    /* renamed from: j  reason: collision with root package name */
    private int f12233j;

    /* renamed from: k  reason: collision with root package name */
    b f12234k;

    /* renamed from: l  reason: collision with root package name */
    c f12235l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Comparator<i> {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(i iVar, i iVar2) {
            return iVar.f12243c - iVar2.f12243c;
        }
    }

    /* loaded from: classes.dex */
    class b implements Comparable {

        /* renamed from: e  reason: collision with root package name */
        i f12237e;

        /* renamed from: f  reason: collision with root package name */
        h f12238f;

        public b(h hVar) {
            this.f12238f = hVar;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.f12237e.f12243c - ((i) obj).f12243c;
        }

        public boolean g(i iVar, float f10) {
            boolean z9 = true;
            if (!this.f12237e.f12241a) {
                for (int i10 = 0; i10 < 9; i10++) {
                    float f11 = iVar.f12249i[i10];
                    if (f11 != 0.0f) {
                        float f12 = f11 * f10;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        this.f12237e.f12249i[i10] = f12;
                    } else {
                        this.f12237e.f12249i[i10] = 0.0f;
                    }
                }
                return true;
            }
            for (int i11 = 0; i11 < 9; i11++) {
                float[] fArr = this.f12237e.f12249i;
                float f13 = fArr[i11] + (iVar.f12249i[i11] * f10);
                fArr[i11] = f13;
                if (Math.abs(f13) < 1.0E-4f) {
                    this.f12237e.f12249i[i11] = 0.0f;
                } else {
                    z9 = false;
                }
            }
            if (z9) {
                h.this.G(this.f12237e);
            }
            return false;
        }

        public void i(i iVar) {
            this.f12237e = iVar;
        }

        public final boolean k() {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = this.f12237e.f12249i[i10];
                if (f10 > 0.0f) {
                    return false;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean m(i iVar) {
            int i10 = 8;
            while (true) {
                if (i10 < 0) {
                    break;
                }
                float f10 = iVar.f12249i[i10];
                float f11 = this.f12237e.f12249i[i10];
                if (f11 == f10) {
                    i10--;
                } else if (f11 < f10) {
                    return true;
                }
            }
            return false;
        }

        public void n() {
            Arrays.fill(this.f12237e.f12249i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.f12237e != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    str = str + this.f12237e.f12249i[i10] + " ";
                }
            }
            return str + "] " + this.f12237e;
        }
    }

    public h(c cVar) {
        super(cVar);
        this.f12230g = RecognitionOptions.ITF;
        this.f12231h = new i[RecognitionOptions.ITF];
        this.f12232i = new i[RecognitionOptions.ITF];
        this.f12233j = 0;
        this.f12234k = new b(this);
        this.f12235l = cVar;
    }

    private final void F(i iVar) {
        int i10;
        int i11 = this.f12233j + 1;
        i[] iVarArr = this.f12231h;
        if (i11 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f12231h = iVarArr2;
            this.f12232i = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f12231h;
        int i12 = this.f12233j;
        iVarArr3[i12] = iVar;
        int i13 = i12 + 1;
        this.f12233j = i13;
        if (i13 > 1 && iVarArr3[i13 - 1].f12243c > iVar.f12243c) {
            int i14 = 0;
            while (true) {
                i10 = this.f12233j;
                if (i14 >= i10) {
                    break;
                }
                this.f12232i[i14] = this.f12231h[i14];
                i14++;
            }
            Arrays.sort(this.f12232i, 0, i10, new a());
            for (int i15 = 0; i15 < this.f12233j; i15++) {
                this.f12231h[i15] = this.f12232i[i15];
            }
        }
        iVar.f12241a = true;
        iVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(i iVar) {
        int i10 = 0;
        while (i10 < this.f12233j) {
            if (this.f12231h[i10] == iVar) {
                while (true) {
                    int i11 = this.f12233j;
                    if (i10 >= i11 - 1) {
                        this.f12233j = i11 - 1;
                        iVar.f12241a = false;
                        return;
                    }
                    i[] iVarArr = this.f12231h;
                    int i12 = i10 + 1;
                    iVarArr[i10] = iVarArr[i12];
                    i10 = i12;
                }
            } else {
                i10++;
            }
        }
    }

    @Override // o0.b
    public void C(o0.b bVar, boolean z9) {
        i iVar = bVar.f12197a;
        if (iVar == null) {
            return;
        }
        b.a aVar = bVar.f12201e;
        int b10 = aVar.b();
        for (int i10 = 0; i10 < b10; i10++) {
            i d10 = aVar.d(i10);
            float f10 = aVar.f(i10);
            this.f12234k.i(d10);
            if (this.f12234k.g(iVar, f10)) {
                F(d10);
            }
            this.f12198b += bVar.f12198b * f10;
        }
        G(iVar);
    }

    @Override // o0.b, o0.d.a
    public void a(i iVar) {
        this.f12234k.i(iVar);
        this.f12234k.n();
        iVar.f12249i[iVar.f12245e] = 1.0f;
        F(iVar);
    }

    @Override // o0.b, o0.d.a
    public i b(d dVar, boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f12233j; i11++) {
            i iVar = this.f12231h[i11];
            if (!zArr[iVar.f12243c]) {
                this.f12234k.i(iVar);
                b bVar = this.f12234k;
                if (i10 == -1) {
                    if (!bVar.k()) {
                    }
                    i10 = i11;
                } else {
                    if (!bVar.m(this.f12231h[i10])) {
                    }
                    i10 = i11;
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f12231h[i10];
    }

    @Override // o0.b, o0.d.a
    public void clear() {
        this.f12233j = 0;
        this.f12198b = 0.0f;
    }

    @Override // o0.b
    public String toString() {
        String str = " goal -> (" + this.f12198b + ") : ";
        for (int i10 = 0; i10 < this.f12233j; i10++) {
            this.f12234k.i(this.f12231h[i10]);
            str = str + this.f12234k + " ";
        }
        return str;
    }
}
