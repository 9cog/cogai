package androidx.core.content.res;
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final float f3302a;

    /* renamed from: b  reason: collision with root package name */
    private final float f3303b;

    /* renamed from: c  reason: collision with root package name */
    private final float f3304c;

    /* renamed from: d  reason: collision with root package name */
    private final float f3305d;

    /* renamed from: e  reason: collision with root package name */
    private final float f3306e;

    /* renamed from: f  reason: collision with root package name */
    private final float f3307f;

    /* renamed from: g  reason: collision with root package name */
    private final float f3308g;

    /* renamed from: h  reason: collision with root package name */
    private final float f3309h;

    /* renamed from: i  reason: collision with root package name */
    private final float f3310i;

    a(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        this.f3302a = f10;
        this.f3303b = f11;
        this.f3304c = f12;
        this.f3305d = f13;
        this.f3306e = f14;
        this.f3307f = f15;
        this.f3308g = f16;
        this.f3309h = f17;
        this.f3310i = f18;
    }

    private static a b(float f10, float f11, float f12) {
        float f13 = 1000.0f;
        a aVar = null;
        float f14 = 1000.0f;
        float f15 = 100.0f;
        float f16 = 0.0f;
        while (Math.abs(f16 - f15) > 0.01f) {
            float f17 = ((f15 - f16) / 2.0f) + f16;
            int p10 = e(f17, f11, f10).p();
            float b10 = b.b(p10);
            float abs = Math.abs(f12 - b10);
            if (abs < 0.2f) {
                a c10 = c(p10);
                float a10 = c10.a(e(c10.k(), c10.i(), f10));
                if (a10 <= 1.0f) {
                    aVar = c10;
                    f13 = abs;
                    f14 = a10;
                }
            }
            if (f13 == 0.0f && f14 == 0.0f) {
                break;
            } else if (b10 < f12) {
                f16 = f17;
            } else {
                f15 = f17;
            }
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a c(int i10) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        d(i10, o.f3347k, fArr, fArr2);
        return new a(fArr2[0], fArr2[1], fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6]);
    }

    static void d(int i10, o oVar, float[] fArr, float[] fArr2) {
        float pow;
        b.f(i10, fArr2);
        float[][] fArr3 = b.f3311a;
        float f10 = fArr2[0];
        float[] fArr4 = fArr3[0];
        float f11 = fArr2[1];
        float f12 = fArr2[2];
        float f13 = (fArr4[0] * f10) + (fArr4[1] * f11) + (fArr4[2] * f12);
        float[] fArr5 = fArr3[1];
        float f14 = (fArr5[0] * f10) + (fArr5[1] * f11) + (fArr5[2] * f12);
        float[] fArr6 = fArr3[2];
        float f15 = oVar.i()[0] * f13;
        float f16 = oVar.i()[1] * f14;
        float f17 = oVar.i()[2] * ((f10 * fArr6[0]) + (f11 * fArr6[1]) + (f12 * fArr6[2]));
        float pow2 = (float) Math.pow((oVar.c() * Math.abs(f15)) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow((oVar.c() * Math.abs(f16)) / 100.0d, 0.42d);
        float pow4 = (float) Math.pow((oVar.c() * Math.abs(f17)) / 100.0d, 0.42d);
        float signum = ((Math.signum(f15) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum2 = ((Math.signum(f16) * 400.0f) * pow3) / (pow3 + 27.13f);
        float signum3 = ((Math.signum(f17) * 400.0f) * pow4) / (pow4 + 27.13f);
        double d10 = signum3;
        float f18 = ((float) (((signum * 11.0d) + (signum2 * (-12.0d))) + d10)) / 11.0f;
        float f19 = ((float) ((signum + signum2) - (d10 * 2.0d))) / 9.0f;
        float f20 = signum2 * 20.0f;
        float f21 = (((signum * 20.0f) + f20) + (21.0f * signum3)) / 20.0f;
        float f22 = (((signum * 40.0f) + f20) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2(f19, f18)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f23 = (3.1415927f * atan2) / 180.0f;
        float pow5 = ((float) Math.pow((f22 * oVar.f()) / oVar.a(), oVar.b() * oVar.j())) * 100.0f;
        float b10 = (4.0f / oVar.b()) * ((float) Math.sqrt(pow5 / 100.0f)) * (oVar.a() + 4.0f) * oVar.d();
        float f24 = atan2;
        float sqrt = ((float) Math.sqrt(pow5 / 100.0d)) * ((float) Math.pow(1.64d - Math.pow(0.29d, oVar.e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos((((((double) atan2) < 20.14d ? 360.0f + atan2 : atan2) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * oVar.g()) * oVar.h()) * ((float) Math.sqrt((f18 * f18) + (f19 * f19)))) / (f21 + 0.305f), 0.9d));
        float d11 = oVar.d() * sqrt;
        float sqrt2 = ((float) Math.sqrt((pow * oVar.b()) / (oVar.a() + 4.0f))) * 50.0f;
        float f25 = (1.7f * pow5) / ((0.007f * pow5) + 1.0f);
        float log = ((float) Math.log((0.0228f * d11) + 1.0f)) * 43.85965f;
        double d12 = f23;
        float cos = ((float) Math.cos(d12)) * log;
        float sin = log * ((float) Math.sin(d12));
        fArr2[0] = f24;
        fArr2[1] = sqrt;
        if (fArr != null) {
            fArr[0] = pow5;
            fArr[1] = b10;
            fArr[2] = d11;
            fArr[3] = sqrt2;
            fArr[4] = f25;
            fArr[5] = cos;
            fArr[6] = sin;
        }
    }

    private static a e(float f10, float f11, float f12) {
        return f(f10, f11, f12, o.f3347k);
    }

    private static a f(float f10, float f11, float f12, o oVar) {
        double d10;
        float b10 = (4.0f / oVar.b()) * ((float) Math.sqrt(f10 / 100.0d)) * (oVar.a() + 4.0f) * oVar.d();
        float d11 = f11 * oVar.d();
        float sqrt = ((float) Math.sqrt(((f11 / ((float) Math.sqrt(d10))) * oVar.b()) / (oVar.a() + 4.0f))) * 50.0f;
        float f13 = (1.7f * f10) / ((0.007f * f10) + 1.0f);
        float log = ((float) Math.log((d11 * 0.0228d) + 1.0d)) * 43.85965f;
        double d12 = (3.1415927f * f12) / 180.0f;
        return new a(f12, f11, f10, b10, d11, sqrt, f13, log * ((float) Math.cos(d12)), log * ((float) Math.sin(d12)));
    }

    public static int m(float f10, float f11, float f12) {
        return n(f10, f11, f12, o.f3347k);
    }

    static int n(float f10, float f11, float f12, o oVar) {
        if (f11 < 1.0d || Math.round(f12) <= 0.0d || Math.round(f12) >= 100.0d) {
            return b.a(f12);
        }
        float min = f10 < 0.0f ? 0.0f : Math.min(360.0f, f10);
        float f13 = f11;
        a aVar = null;
        float f14 = 0.0f;
        boolean z9 = true;
        while (Math.abs(f14 - f11) >= 0.4f) {
            a b10 = b(min, f13, f12);
            if (z9) {
                if (b10 != null) {
                    return b10.o(oVar);
                }
                z9 = false;
            } else if (b10 == null) {
                f11 = f13;
            } else {
                f14 = f13;
                aVar = b10;
            }
            f13 = ((f11 - f14) / 2.0f) + f14;
        }
        return aVar == null ? b.a(f12) : aVar.o(oVar);
    }

    float a(a aVar) {
        float l10 = l() - aVar.l();
        float g10 = g() - aVar.g();
        float h10 = h() - aVar.h();
        return (float) (Math.pow(Math.sqrt((l10 * l10) + (g10 * g10) + (h10 * h10)), 0.63d) * 1.41d);
    }

    float g() {
        return this.f3309h;
    }

    float h() {
        return this.f3310i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float i() {
        return this.f3303b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float j() {
        return this.f3302a;
    }

    float k() {
        return this.f3304c;
    }

    float l() {
        return this.f3308g;
    }

    int o(o oVar) {
        float f10;
        float pow = (float) Math.pow(((((double) i()) == 0.0d || ((double) k()) == 0.0d) ? 0.0f : i() / ((float) Math.sqrt(k() / 100.0d))) / Math.pow(1.64d - Math.pow(0.29d, oVar.e()), 0.73d), 1.1111111111111112d);
        double j10 = (j() * 3.1415927f) / 180.0f;
        float a10 = oVar.a() * ((float) Math.pow(k() / 100.0d, (1.0d / oVar.b()) / oVar.j()));
        float cos = ((float) (Math.cos(2.0d + j10) + 3.8d)) * 0.25f * 3846.1538f * oVar.g() * oVar.h();
        float f11 = a10 / oVar.f();
        float sin = (float) Math.sin(j10);
        float cos2 = (float) Math.cos(j10);
        float f12 = (((0.305f + f11) * 23.0f) * pow) / (((cos * 23.0f) + ((11.0f * pow) * cos2)) + ((pow * 108.0f) * sin));
        float f13 = cos2 * f12;
        float f14 = f12 * sin;
        float f15 = f11 * 460.0f;
        float f16 = (((451.0f * f13) + f15) + (288.0f * f14)) / 1403.0f;
        float f17 = ((f15 - (891.0f * f13)) - (261.0f * f14)) / 1403.0f;
        float signum = Math.signum(f16) * (100.0f / oVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f16) * 27.13d) / (400.0d - Math.abs(f16))), 2.380952380952381d));
        float signum2 = Math.signum(f17) * (100.0f / oVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f17) * 27.13d) / (400.0d - Math.abs(f17))), 2.380952380952381d));
        float signum3 = Math.signum(((f15 - (f13 * 220.0f)) - (f14 * 6300.0f)) / 1403.0f) * (100.0f / oVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f10) * 27.13d) / (400.0d - Math.abs(f10))), 2.380952380952381d));
        float f18 = signum / oVar.i()[0];
        float f19 = signum2 / oVar.i()[1];
        float f20 = signum3 / oVar.i()[2];
        float[][] fArr = b.f3312b;
        float[] fArr2 = fArr[0];
        float f21 = (fArr2[0] * f18) + (fArr2[1] * f19) + (fArr2[2] * f20);
        float[] fArr3 = fArr[1];
        float[] fArr4 = fArr[2];
        return androidx.core.graphics.a.b(f21, (fArr3[0] * f18) + (fArr3[1] * f19) + (fArr3[2] * f20), (f18 * fArr4[0]) + (f19 * fArr4[1]) + (f20 * fArr4[2]));
    }

    int p() {
        return o(o.f3347k);
    }
}
