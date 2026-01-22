package defpackage;

import android.graphics.Path;
import android.util.Log;
/* compiled from: PG */
/* renamed from: un  reason: default package */
/* loaded from: classes.dex */
public final class un {
    public char a;
    public final float[] b;

    public un(char c, float[] fArr) {
        this.a = c;
        this.b = fArr;
    }

    public static void a(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, boolean z2) {
        double d;
        double d2;
        boolean z3;
        double d3;
        double radians = Math.toRadians(f7);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double d4 = f;
        double d5 = f2;
        double d6 = d5;
        double d7 = f4;
        double d8 = d7 * sin;
        double d9 = ((-f3) * sin) + (d7 * cos);
        double d10 = f6;
        double d11 = (((-f) * sin) + (d5 * cos)) / d10;
        double d12 = d9 / d10;
        double d13 = d11 - d12;
        double d14 = f5;
        double d15 = ((d4 * cos) + (d5 * sin)) / d14;
        double d16 = ((f3 * cos) + d8) / d14;
        double d17 = d15 - d16;
        double d18 = (d17 * d17) + (d13 * d13);
        if (d18 == 0.0d) {
            Log.w("PathParser", " Points are coincident");
            return;
        }
        double d19 = (1.0d / d18) - 0.25d;
        if (d19 < 0.0d) {
            Log.w("PathParser", "Points are too far apart " + d18);
            float sqrt = (float) (Math.sqrt(d18) / 1.99999d);
            a(path, f, f2, f3, f4, f5 * sqrt, f6 * sqrt, f7, z, z2);
            return;
        }
        double sqrt2 = Math.sqrt(d19);
        double d20 = (d11 + d12) / 2.0d;
        double d21 = d17 * sqrt2;
        double d22 = (d15 + d16) / 2.0d;
        double d23 = sqrt2 * d13;
        if (z == z2) {
            d = d22 - d23;
            d2 = d20 + d21;
        } else {
            d = d22 + d23;
            d2 = d20 - d21;
        }
        double atan2 = Math.atan2(d11 - d2, d15 - d);
        double atan22 = Math.atan2(d12 - d2, d16 - d) - atan2;
        int i = (atan22 > 0.0d ? 1 : (atan22 == 0.0d ? 0 : -1));
        if (i < 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z2 != z3) {
            if (i > 0) {
                d3 = -6.283185307179586d;
            } else {
                d3 = 6.283185307179586d;
            }
            atan22 += d3;
        }
        double d24 = d * d14;
        double d25 = d2 * d10;
        double d26 = d24 * cos;
        double d27 = d25 * sin;
        double d28 = d24 * sin;
        double d29 = d25 * cos;
        int ceil = (int) Math.ceil(Math.abs((atan22 * 4.0d) / 3.141592653589793d));
        double cos2 = Math.cos(radians);
        double sin2 = Math.sin(radians);
        double cos3 = Math.cos(atan2);
        double sin3 = Math.sin(atan2);
        double d30 = -d14;
        double d31 = d30 * cos2;
        double d32 = d10 * sin2;
        double d33 = d30 * sin2;
        double d34 = d10 * cos2;
        double d35 = (sin3 * d33) + (cos3 * d34);
        double d36 = (d31 * sin3) - (d32 * cos3);
        double d37 = d4;
        int i2 = 0;
        double d38 = atan2;
        while (i2 < ceil) {
            double d39 = d33;
            double d40 = d38 + (atan22 / ceil);
            double sin4 = Math.sin(d40);
            double cos4 = Math.cos(d40);
            double d41 = d40 - d38;
            double tan = Math.tan(d41 / 2.0d);
            double sin5 = (Math.sin(d41) * (Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d)) / 3.0d;
            double d42 = d29;
            double d43 = d37 + (d36 * sin5);
            double d44 = d28;
            double d45 = d6 + (d35 * sin5);
            double d46 = d26;
            path.rLineTo(0.0f, 0.0f);
            double d47 = d28 + d29 + (d14 * sin2 * cos4) + (d34 * sin4);
            double d48 = atan22;
            double d49 = ((d26 - d27) + ((d14 * cos2) * cos4)) - (d32 * sin4);
            d35 = (sin4 * d39) + (cos4 * d34);
            double d50 = (d31 * sin4) - (d32 * cos4);
            path.cubicTo((float) d43, (float) d45, (float) (d49 - (sin5 * d50)), (float) (d47 - (sin5 * d35)), (float) d49, (float) d47);
            i2++;
            d29 = d42;
            d28 = d44;
            ceil = ceil;
            d38 = d40;
            d14 = d14;
            d33 = d39;
            d37 = d49;
            d36 = d50;
            atan22 = d48;
            d6 = d47;
            d26 = d46;
        }
    }

    public un(un unVar) {
        this.a = unVar.a;
        float[] fArr = unVar.b;
        this.b = ta.P(fArr, fArr.length);
    }
}
