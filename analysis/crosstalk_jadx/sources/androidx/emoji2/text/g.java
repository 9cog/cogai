package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
/* loaded from: classes.dex */
public class g {

    /* renamed from: d  reason: collision with root package name */
    private static final ThreadLocal<j1.a> f4077d = new ThreadLocal<>();

    /* renamed from: a  reason: collision with root package name */
    private final int f4078a;

    /* renamed from: b  reason: collision with root package name */
    private final m f4079b;

    /* renamed from: c  reason: collision with root package name */
    private volatile int f4080c = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(m mVar, int i10) {
        this.f4079b = mVar;
        this.f4078a = i10;
    }

    private j1.a g() {
        ThreadLocal<j1.a> threadLocal = f4077d;
        j1.a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new j1.a();
            threadLocal.set(aVar);
        }
        this.f4079b.d().j(aVar, this.f4078a);
        return aVar;
    }

    public void a(Canvas canvas, float f10, float f11, Paint paint) {
        Typeface g10 = this.f4079b.g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(g10);
        canvas.drawText(this.f4079b.c(), this.f4078a * 2, 2, f10, f11, paint);
        paint.setTypeface(typeface);
    }

    public int b(int i10) {
        return g().h(i10);
    }

    public int c() {
        return g().i();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int d() {
        return this.f4080c;
    }

    public short e() {
        return g().k();
    }

    public int f() {
        return g().l();
    }

    public short h() {
        return g().m();
    }

    public short i() {
        return g().n();
    }

    public boolean j() {
        return g().j();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void k(boolean z9) {
        this.f4080c = z9 ? 2 : 1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        sb.append(Integer.toHexString(f()));
        sb.append(", codepoints:");
        int c10 = c();
        for (int i10 = 0; i10 < c10; i10++) {
            sb.append(Integer.toHexString(b(i10)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
