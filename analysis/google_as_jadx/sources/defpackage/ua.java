package defpackage;

import android.graphics.Color;
/* compiled from: PG */
/* renamed from: ua  reason: default package */
/* loaded from: classes.dex */
public final class ua {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public ua(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ua b(int i) {
        float f;
        float f2;
        float f3;
        float f4;
        float pow;
        uk ukVar = uk.a;
        int i2 = ub.e;
        float a = ub.a(Color.red(i));
        float a2 = ub.a(Color.green(i));
        float a3 = ub.a(Color.blue(i));
        float[][] fArr = ub.d;
        float[] fArr2 = fArr[0];
        float f5 = (fArr2[0] * a) + (fArr2[1] * a2);
        float[] fArr3 = fArr[1];
        float f6 = (fArr3[0] * a) + (fArr3[1] * a2);
        float[] fArr4 = fArr[2];
        float f7 = (a * fArr4[0]) + (a2 * fArr4[1]) + (a3 * fArr4[2]);
        float[] fArr5 = {f5 + (fArr2[2] * a3), f6 + (fArr3[2] * a3), f7};
        float[][] fArr6 = ub.a;
        float f8 = fArr5[0];
        float[] fArr7 = fArr6[0];
        float f9 = fArr7[0] * f8;
        float f10 = fArr5[1];
        float f11 = fArr7[1] * f10;
        float f12 = fArr7[2] * f7;
        float[] fArr8 = fArr6[1];
        float f13 = fArr8[0] * f8;
        float f14 = fArr8[1] * f10;
        float f15 = fArr8[2] * f7;
        float[] fArr9 = fArr6[2];
        float f16 = f8 * fArr9[0];
        float f17 = f10 * fArr9[1];
        float f18 = f7 * fArr9[2];
        float[] fArr10 = ukVar.g;
        float f19 = fArr10[0] * (f9 + f11 + f12);
        float f20 = fArr10[1] * (f13 + f14 + f15);
        float f21 = fArr10[2] * (f16 + f17 + f18);
        float pow2 = (float) Math.pow((ukVar.h * Math.abs(f19)) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow((ukVar.h * Math.abs(f20)) / 100.0d, 0.42d);
        float pow4 = (float) Math.pow((ukVar.h * Math.abs(f21)) / 100.0d, 0.42d);
        float signum = ((Math.signum(f19) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum2 = ((Math.signum(f20) * 400.0f) * pow3) / (pow3 + 27.13f);
        float signum3 = ((Math.signum(f21) * 400.0f) * pow4) / (pow4 + 27.13f);
        double d = signum3;
        float atan2 = (((float) Math.atan2(((float) ((signum + signum2) - (d + d))) / 9.0f, ((float) (((signum * 11.0d) + (signum2 * (-12.0d))) + d)) / 11.0f)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f22 = (3.1415927f * atan2) / 180.0f;
        float f23 = (((((40.0f * signum) + (signum2 * 20.0f)) + signum3) / 20.0f) * ukVar.c) / ukVar.b;
        float f24 = ukVar.e;
        float f25 = ukVar.e;
        float pow5 = ((float) Math.pow(f23, ukVar.j * 0.69f)) * 100.0f;
        float sqrt = ((float) Math.sqrt(pow5 / 100.0f)) * 5.7971015f * (ukVar.b + 4.0f) * ukVar.i;
        if (atan2 < 20.14d) {
            f4 = 360.0f + atan2;
        } else {
            f4 = atan2;
        }
        float pow6 = ((float) Math.pow(1.64d - Math.pow(0.29d, ukVar.f), 0.73d)) * ((float) Math.pow(((((((float) (Math.cos(((f4 * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * ukVar.d) * ((float) Math.sqrt((f2 * f2) + (f * f)))) / (((((signum * 20.0f) + f3) + (21.0f * signum3)) / 20.0f) + 0.305f), 0.9d)) * ((float) Math.sqrt(pow5 / 100.0d));
        float f26 = ukVar.i * pow6;
        float f27 = ukVar.e;
        double d2 = f22;
        float log = ((float) Math.log((0.0228f * f26) + 1.0f)) * 43.85965f;
        fArr5[0] = atan2;
        fArr5[1] = pow6;
        float sin = log * ((float) Math.sin(d2));
        float[] fArr11 = {pow5, sqrt, f26, ((float) Math.sqrt((pow * 0.69f) / (ukVar.b + 4.0f))) * 50.0f, (1.7f * pow5) / ((0.007f * pow5) + 1.0f), ((float) Math.cos(d2)) * log, sin};
        return new ua(atan2, pow6, fArr11[0], fArr11[4], fArr11[5], sin);
    }

    public static ua c(float f, float f2, float f3) {
        double d;
        uk ukVar = uk.a;
        float f4 = ukVar.e;
        Math.sqrt(f / 100.0d);
        float f5 = ukVar.b;
        float f6 = ukVar.e;
        Math.sqrt(((f2 / ((float) Math.sqrt(d))) * 0.69f) / (ukVar.b + 4.0f));
        double d2 = (3.1415927f * f3) / 180.0f;
        float log = ((float) Math.log((ukVar.i * f2 * 0.0228d) + 1.0d)) * 43.85965f;
        return new ua(f3, f2, f, (1.7f * f) / ((0.007f * f) + 1.0f), log * ((float) Math.cos(d2)), log * ((float) Math.sin(d2)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int a(uk ukVar) {
        float f;
        float f2 = this.b;
        float f3 = 0.0f;
        if (f2 != 0.0d) {
            double d = this.c;
            if (d != 0.0d) {
                f3 = f2 / ((float) Math.sqrt(d / 100.0d));
            }
        }
        float pow = (float) Math.pow(f3 / Math.pow(1.64d - Math.pow(0.29d, ukVar.f), 0.73d), 1.1111111111111112d);
        double d2 = (this.a * 3.1415927f) / 180.0f;
        float f4 = ukVar.b;
        float f5 = ukVar.e;
        float pow2 = f4 * ((float) Math.pow(this.c / 100.0d, 1.4492753673265821d / ukVar.j));
        float cos = ((float) (Math.cos(2.0d + d2) + 3.8d)) * 0.25f * 3846.1538f * ukVar.d;
        float f6 = pow2 / ukVar.c;
        float sin = (float) Math.sin(d2);
        float cos2 = (float) Math.cos(d2);
        float f7 = (((0.305f + f6) * 23.0f) * pow) / (((cos * 23.0f) + ((11.0f * pow) * cos2)) + ((108.0f * pow) * sin));
        float f8 = cos2 * f7;
        float f9 = f7 * sin;
        float f10 = f6 * 460.0f;
        float max = (float) Math.max(0.0d, (Math.abs(f) * 27.13d) / (400.0d - Math.abs(f)));
        float signum = Math.signum((((451.0f * f8) + f10) + (288.0f * f9)) / 1403.0f) * (100.0f / ukVar.h);
        float pow3 = (float) Math.pow(max, 2.380952380952381d);
        float f11 = ((f10 - (891.0f * f8)) - (261.0f * f9)) / 1403.0f;
        double abs = Math.abs(f11);
        float signum2 = Math.signum(f11);
        float f12 = ((f10 - (220.0f * f8)) - (f9 * 6300.0f)) / 1403.0f;
        double abs2 = Math.abs(f12);
        float[] fArr = ukVar.g;
        float f13 = (signum * pow3) / fArr[0];
        float pow4 = ((signum2 * (100.0f / ukVar.h)) * ((float) Math.pow((float) Math.max(0.0d, (abs * 27.13d) / (400.0d - Math.abs(f11))), 2.380952380952381d))) / fArr[1];
        float signum3 = ((Math.signum(f12) * (100.0f / ukVar.h)) * ((float) Math.pow((float) Math.max(0.0d, (abs2 * 27.13d) / (400.0d - Math.abs(f12))), 2.380952380952381d))) / fArr[2];
        float[][] fArr2 = ub.b;
        float[] fArr3 = fArr2[0];
        float f14 = fArr3[0] * f13;
        float f15 = fArr3[1] * pow4;
        float f16 = fArr3[2] * signum3;
        float[] fArr4 = fArr2[1];
        float f17 = fArr4[0] * f13;
        float f18 = fArr4[1] * pow4;
        float f19 = fArr4[2] * signum3;
        float[] fArr5 = fArr2[2];
        return ul.a(f14 + f15 + f16, f17 + f18 + f19, (f13 * fArr5[0]) + (pow4 * fArr5[1]) + (signum3 * fArr5[2]));
    }
}
