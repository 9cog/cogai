package androidx.core.graphics;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal<w0.d<Rect, Rect>> f3364a = new ThreadLocal<>();

    /* loaded from: classes.dex */
    static class a {
        static boolean a(Paint paint, String str) {
            boolean hasGlyph;
            hasGlyph = paint.hasGlyph(str);
            return hasGlyph;
        }
    }

    public static boolean a(Paint paint, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.a(paint, str);
        }
        int length = str.length();
        if (length == 1 && Character.isWhitespace(str.charAt(0))) {
            return true;
        }
        float measureText = paint.measureText("\udfffd");
        float measureText2 = paint.measureText("m");
        float measureText3 = paint.measureText(str);
        float f10 = 0.0f;
        if (measureText3 == 0.0f) {
            return false;
        }
        if (str.codePointCount(0, str.length()) > 1) {
            if (measureText3 > measureText2 * 2.0f) {
                return false;
            }
            int i10 = 0;
            while (i10 < length) {
                int charCount = Character.charCount(str.codePointAt(i10)) + i10;
                f10 += paint.measureText(str, i10, charCount);
                i10 = charCount;
            }
            if (measureText3 >= f10) {
                return false;
            }
        }
        if (measureText3 != measureText) {
            return true;
        }
        w0.d<Rect, Rect> b10 = b();
        paint.getTextBounds("\udfffd", 0, 2, b10.f15826a);
        paint.getTextBounds(str, 0, length, b10.f15827b);
        return !b10.f15826a.equals(b10.f15827b);
    }

    private static w0.d<Rect, Rect> b() {
        ThreadLocal<w0.d<Rect, Rect>> threadLocal = f3364a;
        w0.d<Rect, Rect> dVar = threadLocal.get();
        if (dVar == null) {
            w0.d<Rect, Rect> dVar2 = new w0.d<>(new Rect(), new Rect());
            threadLocal.set(dVar2);
            return dVar2;
        }
        dVar.f15826a.setEmpty();
        dVar.f15827b.setEmpty();
        return dVar;
    }
}
