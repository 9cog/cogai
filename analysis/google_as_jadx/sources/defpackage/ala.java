package defpackage;

import android.graphics.Paint;
/* compiled from: PG */
/* renamed from: ala  reason: default package */
/* loaded from: classes.dex */
final class ala extends alc {
    public int[] a;
    ud b;
    float c;
    ud d;
    float e;
    float f;
    float g;
    float h;
    float i;
    Paint.Cap j;
    Paint.Join k;
    float l;

    public ala() {
        this.c = 0.0f;
        this.e = 1.0f;
        this.f = 1.0f;
        this.g = 0.0f;
        this.h = 1.0f;
        this.i = 0.0f;
        this.j = Paint.Cap.BUTT;
        this.k = Paint.Join.MITER;
        this.l = 4.0f;
    }

    float getFillAlpha() {
        return this.f;
    }

    int getFillColor() {
        return this.d.a;
    }

    float getStrokeAlpha() {
        return this.e;
    }

    int getStrokeColor() {
        return this.b.a;
    }

    float getStrokeWidth() {
        return this.c;
    }

    float getTrimPathEnd() {
        return this.h;
    }

    float getTrimPathOffset() {
        return this.i;
    }

    float getTrimPathStart() {
        return this.g;
    }

    @Override // defpackage.wr
    public final boolean i() {
        if (!this.d.b() && !this.b.b()) {
            return false;
        }
        return true;
    }

    @Override // defpackage.wr
    public final boolean j(int[] iArr) {
        return this.b.c(iArr) | this.d.c(iArr);
    }

    void setFillAlpha(float f) {
        this.f = f;
    }

    void setFillColor(int i) {
        this.d.a = i;
    }

    void setStrokeAlpha(float f) {
        this.e = f;
    }

    void setStrokeColor(int i) {
        this.b.a = i;
    }

    void setStrokeWidth(float f) {
        this.c = f;
    }

    void setTrimPathEnd(float f) {
        this.h = f;
    }

    void setTrimPathOffset(float f) {
        this.i = f;
    }

    void setTrimPathStart(float f) {
        this.g = f;
    }

    public ala(ala alaVar) {
        super(alaVar);
        this.c = 0.0f;
        this.e = 1.0f;
        this.f = 1.0f;
        this.g = 0.0f;
        this.h = 1.0f;
        this.i = 0.0f;
        this.j = Paint.Cap.BUTT;
        this.k = Paint.Join.MITER;
        this.l = 4.0f;
        int[] iArr = alaVar.a;
        this.a = null;
        this.b = alaVar.b;
        this.c = alaVar.c;
        this.e = alaVar.e;
        this.d = alaVar.d;
        this.o = alaVar.o;
        this.f = alaVar.f;
        this.g = alaVar.g;
        this.h = alaVar.h;
        this.i = alaVar.i;
        this.j = alaVar.j;
        this.k = alaVar.k;
        this.l = alaVar.l;
    }
}
