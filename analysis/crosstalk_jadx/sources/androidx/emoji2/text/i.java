package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
/* loaded from: classes.dex */
public abstract class i extends ReplacementSpan {

    /* renamed from: f  reason: collision with root package name */
    private final g f4095f;

    /* renamed from: e  reason: collision with root package name */
    private final Paint.FontMetricsInt f4094e = new Paint.FontMetricsInt();

    /* renamed from: g  reason: collision with root package name */
    private short f4096g = -1;

    /* renamed from: h  reason: collision with root package name */
    private short f4097h = -1;

    /* renamed from: i  reason: collision with root package name */
    private float f4098i = 1.0f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(g gVar) {
        w0.h.l(gVar, "metadata cannot be null");
        this.f4095f = gVar;
    }

    public final g a() {
        return this.f4095f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int b() {
        return this.f4096g;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f4094e);
        Paint.FontMetricsInt fontMetricsInt2 = this.f4094e;
        this.f4098i = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f4095f.e();
        this.f4097h = (short) (this.f4095f.e() * this.f4098i);
        short i12 = (short) (this.f4095f.i() * this.f4098i);
        this.f4096g = i12;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f4094e;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return i12;
    }
}
