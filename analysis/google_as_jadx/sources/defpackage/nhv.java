package defpackage;

import android.graphics.Matrix;
import j$.util.DesugarCollections;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* compiled from: PG */
/* renamed from: nhv  reason: default package */
/* loaded from: classes.dex */
public final class nhv {
    public Object a;
    public Object b;
    private final Object c;

    public nhv(byte[] bArr) {
        this.a = new float[2];
        this.b = r3;
        float[] fArr = {1.0f};
        this.c = new Matrix();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List, java.lang.Object] */
    public final nhx a() {
        return new nhx(this.a, (nfs) this.c, (Object[][]) this.b);
    }

    public final void b(nhw nhwVar, Object obj) {
        int i = 0;
        while (true) {
            Object[][] objArr = (Object[][]) this.b;
            if (i < objArr.length) {
                if (nhwVar.equals(objArr[i][0])) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1) {
            Object obj2 = this.b;
            int length = ((Object[][]) obj2).length;
            Object[][] objArr2 = (Object[][]) Array.newInstance(Object.class, length + 1, 2);
            System.arraycopy(obj2, 0, objArr2, 0, length);
            this.b = objArr2;
            i = objArr2.length - 1;
        }
        ((Object[][]) this.b)[i] = new Object[]{nhwVar, obj};
    }

    public final void c(List list) {
        hgz.ab(!list.isEmpty(), "addrs is empty");
        this.a = DesugarCollections.unmodifiableList(new ArrayList(list));
    }

    public final void d(float f) {
        float[] fArr;
        float[] fArr2 = (float[]) this.b;
        float[] fArr3 = (float[]) this.a;
        double atan2 = (float) (Math.atan2(fArr2[1], fArr2[0]) + 1.5707963267948966d);
        double d = f;
        fArr3[0] = (float) (fArr3[0] + (Math.cos(atan2) * d));
        ((float[]) this.a)[1] = (float) (fArr[1] + (d * Math.sin(atan2)));
    }

    public final void e(float f) {
        float[] fArr;
        float[] fArr2;
        float[] fArr3 = (float[]) this.b;
        float atan2 = (float) Math.atan2(fArr3[1], fArr3[0]);
        double d = atan2;
        double d2 = f;
        ((float[]) this.a)[0] = (float) (fArr[0] + (Math.cos(d) * d2));
        ((float[]) this.a)[1] = (float) (fArr2[1] + (d2 * Math.sin(d)));
    }

    public final void f() {
        Arrays.fill((float[]) this.a, 0.0f);
        Arrays.fill((float[]) this.b, 0.0f);
        ((float[]) this.b)[0] = 1.0f;
        ((Matrix) this.c).reset();
    }

    public final void g(float f) {
        ((Matrix) this.c).reset();
        ((Matrix) this.c).setRotate(f);
        ((Matrix) this.c).mapPoints((float[]) this.a);
        ((Matrix) this.c).mapPoints((float[]) this.b);
    }

    public final void h(float f) {
        float[] fArr = (float[]) this.a;
        float f2 = fArr[0];
        fArr[1] = fArr[1] * f;
        float[] fArr2 = (float[]) this.b;
        float f3 = fArr2[0];
        fArr2[1] = fArr2[1] * f;
    }

    public final void i(float f) {
        float[] fArr = (float[]) this.a;
        fArr[0] = fArr[0] + f;
        fArr[1] = fArr[1] + 0.0f;
    }

    public nhv(nhv nhvVar) {
        this((float[]) nhvVar.a, (float[]) nhvVar.b);
    }

    public nhv(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[2];
        this.a = fArr3;
        this.b = new float[2];
        System.arraycopy(fArr, 0, fArr3, 0, 2);
        System.arraycopy(fArr2, 0, this.b, 0, 2);
        this.c = new Matrix();
    }

    public nhv() {
        this.c = nfs.a;
        this.b = (Object[][]) Array.newInstance(Object.class, 0, 2);
    }
}
