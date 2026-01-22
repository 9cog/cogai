package q4;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
/* loaded from: classes.dex */
public class a {

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f14029i = new int[3];

    /* renamed from: j  reason: collision with root package name */
    private static final float[] f14030j = {0.0f, 0.5f, 1.0f};

    /* renamed from: k  reason: collision with root package name */
    private static final int[] f14031k = new int[4];

    /* renamed from: l  reason: collision with root package name */
    private static final float[] f14032l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: a  reason: collision with root package name */
    private final Paint f14033a;

    /* renamed from: b  reason: collision with root package name */
    private final Paint f14034b;

    /* renamed from: c  reason: collision with root package name */
    private final Paint f14035c;

    /* renamed from: d  reason: collision with root package name */
    private int f14036d;

    /* renamed from: e  reason: collision with root package name */
    private int f14037e;

    /* renamed from: f  reason: collision with root package name */
    private int f14038f;

    /* renamed from: g  reason: collision with root package name */
    private final Path f14039g;

    /* renamed from: h  reason: collision with root package name */
    private final Paint f14040h;

    public a() {
        this(-16777216);
    }

    public a(int i10) {
        this.f14039g = new Path();
        Paint paint = new Paint();
        this.f14040h = paint;
        this.f14033a = new Paint();
        d(i10);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f14034b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f14035c = new Paint(paint2);
    }

    public void a(Canvas canvas, Matrix matrix, RectF rectF, int i10, float f10, float f11) {
        boolean z9 = f11 < 0.0f;
        Path path = this.f14039g;
        if (z9) {
            int[] iArr = f14031k;
            iArr[0] = 0;
            iArr[1] = this.f14038f;
            iArr[2] = this.f14037e;
            iArr[3] = this.f14036d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f10, f11);
            path.close();
            float f12 = -i10;
            rectF.inset(f12, f12);
            int[] iArr2 = f14031k;
            iArr2[0] = 0;
            iArr2[1] = this.f14036d;
            iArr2[2] = this.f14037e;
            iArr2[3] = this.f14038f;
        }
        float width = rectF.width() / 2.0f;
        if (width <= 0.0f) {
            return;
        }
        float f13 = 1.0f - (i10 / width);
        float[] fArr = f14032l;
        fArr[1] = f13;
        fArr[2] = ((1.0f - f13) / 2.0f) + f13;
        this.f14034b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), width, f14031k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z9) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f14040h);
        }
        canvas.drawArc(rectF, f10, f11, true, this.f14034b);
        canvas.restore();
    }

    public void b(Canvas canvas, Matrix matrix, RectF rectF, int i10) {
        rectF.bottom += i10;
        rectF.offset(0.0f, -i10);
        int[] iArr = f14029i;
        iArr[0] = this.f14038f;
        iArr[1] = this.f14037e;
        iArr[2] = this.f14036d;
        Paint paint = this.f14035c;
        float f10 = rectF.left;
        paint.setShader(new LinearGradient(f10, rectF.top, f10, rectF.bottom, iArr, f14030j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f14035c);
        canvas.restore();
    }

    public Paint c() {
        return this.f14033a;
    }

    public void d(int i10) {
        this.f14036d = androidx.core.graphics.a.k(i10, 68);
        this.f14037e = androidx.core.graphics.a.k(i10, 20);
        this.f14038f = androidx.core.graphics.a.k(i10, 0);
        this.f14033a.setColor(this.f14036d);
    }
}
