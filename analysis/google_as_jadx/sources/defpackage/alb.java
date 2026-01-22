package defpackage;

import android.graphics.Matrix;
import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: alb  reason: default package */
/* loaded from: classes.dex */
public final class alb extends wr {
    final Matrix a;
    final ArrayList b;
    float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    final Matrix j;
    int k;
    public int[] l;
    public String m;

    public alb() {
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new Matrix();
        this.m = null;
    }

    public String getGroupName() {
        return this.m;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    @Override // defpackage.wr
    public final boolean i() {
        for (int i = 0; i < this.b.size(); i++) {
            if (((wr) this.b.get(i)).i()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.wr
    public final boolean j(int[] iArr) {
        boolean z = false;
        for (int i = 0; i < this.b.size(); i++) {
            z |= ((wr) this.b.get(i)).j(iArr);
        }
        return z;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            x();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            x();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            x();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            x();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            x();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.h) {
            this.h = f;
            x();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.i) {
            this.i = f;
            x();
        }
    }

    public final void x() {
        this.j.reset();
        this.j.postTranslate(-this.d, -this.e);
        this.j.postScale(this.f, this.g);
        this.j.postRotate(this.c, 0.0f, 0.0f);
        this.j.postTranslate(this.h + this.d, this.i + this.e);
    }

    public alb(alb albVar, pt ptVar) {
        alc akzVar;
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.m = null;
        this.c = albVar.c;
        this.d = albVar.d;
        this.e = albVar.e;
        this.f = albVar.f;
        this.g = albVar.g;
        this.h = albVar.h;
        this.i = albVar.i;
        int[] iArr = albVar.l;
        this.l = null;
        String str = albVar.m;
        this.m = str;
        int i = albVar.k;
        this.k = 0;
        if (str != null) {
            ptVar.put(str, this);
        }
        matrix.set(albVar.j);
        ArrayList arrayList = albVar.b;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = arrayList.get(i2);
            if (obj instanceof alb) {
                this.b.add(new alb((alb) obj, ptVar));
            } else {
                if (obj instanceof ala) {
                    akzVar = new ala((ala) obj);
                } else if (obj instanceof akz) {
                    akzVar = new akz((akz) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.b.add(akzVar);
                Object obj2 = akzVar.n;
                if (obj2 != null) {
                    ptVar.put(obj2, akzVar);
                }
            }
        }
    }
}
