package o0;

import java.util.Arrays;
import java.util.HashSet;
/* loaded from: classes.dex */
public class i {

    /* renamed from: o  reason: collision with root package name */
    private static int f12240o = 1;

    /* renamed from: a  reason: collision with root package name */
    public boolean f12241a;

    /* renamed from: b  reason: collision with root package name */
    private String f12242b;

    /* renamed from: f  reason: collision with root package name */
    public float f12246f;

    /* renamed from: j  reason: collision with root package name */
    a f12250j;

    /* renamed from: c  reason: collision with root package name */
    public int f12243c = -1;

    /* renamed from: d  reason: collision with root package name */
    int f12244d = -1;

    /* renamed from: e  reason: collision with root package name */
    public int f12245e = 0;

    /* renamed from: g  reason: collision with root package name */
    public boolean f12247g = false;

    /* renamed from: h  reason: collision with root package name */
    float[] f12248h = new float[9];

    /* renamed from: i  reason: collision with root package name */
    float[] f12249i = new float[9];

    /* renamed from: k  reason: collision with root package name */
    b[] f12251k = new b[16];

    /* renamed from: l  reason: collision with root package name */
    int f12252l = 0;

    /* renamed from: m  reason: collision with root package name */
    public int f12253m = 0;

    /* renamed from: n  reason: collision with root package name */
    HashSet<b> f12254n = null;

    /* loaded from: classes.dex */
    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(a aVar, String str) {
        this.f12250j = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b() {
        f12240o++;
    }

    public final void a(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.f12252l;
            if (i10 >= i11) {
                b[] bVarArr = this.f12251k;
                if (i11 >= bVarArr.length) {
                    this.f12251k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f12251k;
                int i12 = this.f12252l;
                bVarArr2[i12] = bVar;
                this.f12252l = i12 + 1;
                return;
            } else if (this.f12251k[i10] == bVar) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void c(b bVar) {
        int i10 = this.f12252l;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f12251k[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f12251k;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.f12252l--;
                return;
            }
            i11++;
        }
    }

    public void d() {
        this.f12242b = null;
        this.f12250j = a.UNKNOWN;
        this.f12245e = 0;
        this.f12243c = -1;
        this.f12244d = -1;
        this.f12246f = 0.0f;
        this.f12247g = false;
        int i10 = this.f12252l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f12251k[i11] = null;
        }
        this.f12252l = 0;
        this.f12253m = 0;
        this.f12241a = false;
        Arrays.fill(this.f12249i, 0.0f);
    }

    public void e(d dVar, float f10) {
        this.f12246f = f10;
        this.f12247g = true;
        int i10 = this.f12252l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f12251k[i11].B(dVar, this, false);
        }
        this.f12252l = 0;
    }

    public void f(a aVar, String str) {
        this.f12250j = aVar;
    }

    public final void g(b bVar) {
        int i10 = this.f12252l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f12251k[i11].C(bVar, false);
        }
        this.f12252l = 0;
    }

    public String toString() {
        StringBuilder sb;
        if (this.f12242b != null) {
            sb = new StringBuilder();
            sb.append("");
            sb.append(this.f12242b);
        } else {
            sb = new StringBuilder();
            sb.append("");
            sb.append(this.f12243c);
        }
        return sb.toString();
    }
}
