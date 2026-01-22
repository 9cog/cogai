package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.google.android.as.R;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
/* compiled from: PG */
/* renamed from: uc  reason: default package */
/* loaded from: classes.dex */
public final class uc {
    public static final /* synthetic */ int a = 0;
    private static final ThreadLocal b = new ThreadLocal();

    public static ColorStateList a(Resources resources, XmlPullParser xmlPullParser, Resources.Theme theme) {
        int next;
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                return b(resources, xmlPullParser, asAttributeSet, theme);
            }
        } while (next != 1);
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012e  */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.lang.Object[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        TypedArray obtainStyledAttributes;
        int color;
        float f;
        float f2;
        int attributeCount;
        int i;
        boolean z;
        int[] iArr;
        int i2;
        int[] iArr2;
        boolean z2;
        float min;
        float f3;
        float f4;
        float f5;
        float cbrt;
        float f6;
        int i3;
        int i4;
        Resources resources2 = resources;
        AttributeSet attributeSet2 = attributeSet;
        Resources.Theme theme2 = theme;
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            ?? r4 = 1;
            int depth2 = xmlPullParser.getDepth() + 1;
            int[][] iArr3 = new int[20];
            int[] iArr4 = new int[20];
            int i5 = 0;
            int i6 = 0;
            while (true) {
                int next = xmlPullParser.next();
                if (next == r4 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                    break;
                } else if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                    int[] iArr5 = tj.a;
                    if (theme2 == null) {
                        obtainStyledAttributes = resources2.obtainAttributes(attributeSet2, iArr5);
                    } else {
                        obtainStyledAttributes = theme2.obtainStyledAttributes(attributeSet2, iArr5, i5, i5);
                    }
                    int resourceId = obtainStyledAttributes.getResourceId(i5, -1);
                    if (resourceId != -1) {
                        ThreadLocal threadLocal = b;
                        TypedValue typedValue = (TypedValue) threadLocal.get();
                        if (typedValue == null) {
                            typedValue = new TypedValue();
                            threadLocal.set(typedValue);
                        }
                        resources2.getValue(resourceId, typedValue, r4);
                        if (typedValue.type < 28 || typedValue.type > 31) {
                            try {
                                color = a(resources2, resources2.getXml(resourceId), theme2).getDefaultColor();
                            } catch (Exception unused) {
                                color = obtainStyledAttributes.getColor(i5, -65281);
                            }
                            if (!obtainStyledAttributes.hasValue(r4)) {
                                f = obtainStyledAttributes.getFloat(r4, 1.0f);
                            } else if (obtainStyledAttributes.hasValue(3)) {
                                f = obtainStyledAttributes.getFloat(3, 1.0f);
                            } else {
                                f = 1.0f;
                            }
                            if (!obtainStyledAttributes.hasValue(2)) {
                                f2 = obtainStyledAttributes.getFloat(2, -1.0f);
                            } else {
                                f2 = obtainStyledAttributes.getFloat(4, -1.0f);
                            }
                            obtainStyledAttributes.recycle();
                            attributeCount = attributeSet.getAttributeCount();
                            int[] iArr6 = new int[attributeCount];
                            int i7 = i5;
                            for (i = i7; i < attributeCount; i++) {
                                int attributeNameResource = attributeSet2.getAttributeNameResource(i);
                                if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                                    int i8 = i7 + 1;
                                    if (!attributeSet2.getAttributeBooleanValue(i, false)) {
                                        attributeNameResource = -attributeNameResource;
                                    }
                                    iArr6[i7] = attributeNameResource;
                                    i7 = i8;
                                }
                            }
                            int[] trimStateSet = StateSet.trimStateSet(iArr6, i7);
                            float f7 = 100.0f;
                            if (f2 < 0.0f && f2 <= 100.0f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (f == 1.0f) {
                                if (!z) {
                                    iArr = trimStateSet;
                                    i2 = depth2;
                                    iArr2 = iArr4;
                                    z2 = true;
                                    i3 = i6 + 1;
                                    iArr4 = iArr2;
                                    if (i3 > iArr4.length) {
                                        int[] iArr7 = new int[ta.ad(i6)];
                                        i4 = 0;
                                        System.arraycopy(iArr4, 0, iArr7, 0, i6);
                                        iArr4 = iArr7;
                                    } else {
                                        i4 = 0;
                                    }
                                    iArr4[i6] = color;
                                    if (i3 > iArr3.length) {
                                        ?? r1 = (Object[]) Array.newInstance(iArr3.getClass().getComponentType(), ta.ad(i6));
                                        System.arraycopy(iArr3, i4, r1, i4, i6);
                                        iArr3 = r1;
                                    }
                                    iArr3[i6] = iArr;
                                    iArr3 = iArr3;
                                    attributeSet2 = attributeSet;
                                    theme2 = theme;
                                    i6 = i3;
                                    r4 = z2;
                                    depth2 = i2;
                                    i5 = 0;
                                    resources2 = resources;
                                } else {
                                    z = true;
                                }
                            }
                            int D = ta.D((int) ((Color.alpha(color) * f) + 0.5f), 0, 255);
                            if (!z) {
                                ua b2 = ua.b(color);
                                float f8 = b2.a;
                                float f9 = b2.b;
                                int i9 = (f9 > 1.0d ? 1 : (f9 == 1.0d ? 0 : -1));
                                uk ukVar = uk.a;
                                if (i9 >= 0) {
                                    int[] iArr8 = iArr4;
                                    if (Math.round(f2) > 0.0d && Math.round(f2) < 100.0d) {
                                        if (f8 < 0.0f) {
                                            min = 0.0f;
                                        } else {
                                            min = Math.min(360.0f, f8);
                                        }
                                        float f10 = f9;
                                        float f11 = f10;
                                        ua uaVar = null;
                                        float f12 = 0.0f;
                                        boolean z3 = true;
                                        while (true) {
                                            if (Math.abs(f12 - f10) >= 0.4f) {
                                                float f13 = f7;
                                                float f14 = 1000.0f;
                                                float f15 = 1000.0f;
                                                float f16 = 0.0f;
                                                ua uaVar2 = null;
                                                while (true) {
                                                    if (Math.abs(f16 - f13) > 0.01f) {
                                                        float f17 = f16 + ((f13 - f16) / 2.0f);
                                                        int a2 = ua.c(f17, f11, min).a(uk.a);
                                                        int i10 = ub.e;
                                                        float a3 = ub.a(Color.red(a2));
                                                        float a4 = ub.a(Color.green(a2));
                                                        float a5 = ub.a(Color.blue(a2));
                                                        z2 = true;
                                                        float[] fArr = ub.d[1];
                                                        float f18 = (a3 * fArr[0]) + (a4 * fArr[1]);
                                                        f4 = 100.0f;
                                                        float f19 = (f18 + (a5 * fArr[2])) / 100.0f;
                                                        if (f19 <= 0.008856452f) {
                                                            cbrt = f19 * 903.2963f;
                                                            i2 = depth2;
                                                        } else {
                                                            i2 = depth2;
                                                            cbrt = (((float) Math.cbrt(f19)) * 116.0f) - 16.0f;
                                                        }
                                                        float abs = Math.abs(f2 - cbrt);
                                                        if (abs < 0.2f) {
                                                            ua b3 = ua.b(a2);
                                                            f6 = f17;
                                                            ua c = ua.c(b3.c, b3.b, min);
                                                            float f20 = b3.d;
                                                            f3 = min;
                                                            float f21 = c.d;
                                                            f5 = f11;
                                                            float f22 = b3.e;
                                                            iArr2 = iArr8;
                                                            float f23 = c.e;
                                                            iArr = trimStateSet;
                                                            float f24 = b3.f - c.f;
                                                            float f25 = f22 - f23;
                                                            float f26 = f20 - f21;
                                                            float pow = (float) (Math.pow(Math.sqrt((f26 * f26) + (f25 * f25) + (f24 * f24)), 0.63d) * 1.41d);
                                                            if (pow <= 1.0f) {
                                                                f15 = pow;
                                                                uaVar2 = b3;
                                                                f14 = abs;
                                                            }
                                                        } else {
                                                            iArr = trimStateSet;
                                                            f3 = min;
                                                            f6 = f17;
                                                            f5 = f11;
                                                            iArr2 = iArr8;
                                                        }
                                                        if (f14 == 0.0f && f15 == 0.0f) {
                                                            break;
                                                        }
                                                        int i11 = (cbrt > f2 ? 1 : (cbrt == f2 ? 0 : -1));
                                                        if (i11 >= 0) {
                                                            f13 = f6;
                                                        }
                                                        if (i11 < 0) {
                                                            f7 = 100.0f;
                                                            depth2 = i2;
                                                            f16 = f6;
                                                        } else {
                                                            f7 = 100.0f;
                                                            depth2 = i2;
                                                        }
                                                        min = f3;
                                                        f11 = f5;
                                                        iArr8 = iArr2;
                                                        trimStateSet = iArr;
                                                    } else {
                                                        iArr = trimStateSet;
                                                        i2 = depth2;
                                                        f3 = min;
                                                        f4 = f7;
                                                        f5 = f11;
                                                        iArr2 = iArr8;
                                                        z2 = true;
                                                        break;
                                                    }
                                                }
                                                ua uaVar3 = uaVar2;
                                                if (z3) {
                                                    if (uaVar3 != null) {
                                                        color = uaVar3.a(ukVar);
                                                        break;
                                                    }
                                                    f11 = f12 + ((f10 - f12) / 2.0f);
                                                    f7 = f4;
                                                    depth2 = i2;
                                                    min = f3;
                                                    iArr8 = iArr2;
                                                    trimStateSet = iArr;
                                                    z3 = false;
                                                } else {
                                                    if (uaVar3 != null) {
                                                        uaVar = uaVar3;
                                                    }
                                                    if (uaVar3 != null) {
                                                        f12 = f5;
                                                    }
                                                    if (uaVar3 == null) {
                                                        f10 = f5;
                                                    }
                                                    f11 = f12 + ((f10 - f12) / 2.0f);
                                                    f7 = f4;
                                                    depth2 = i2;
                                                    min = f3;
                                                    iArr8 = iArr2;
                                                    trimStateSet = iArr;
                                                }
                                            } else {
                                                iArr = trimStateSet;
                                                i2 = depth2;
                                                iArr2 = iArr8;
                                                z2 = true;
                                                if (uaVar == null) {
                                                    color = ub.b(f2);
                                                } else {
                                                    color = uaVar.a(ukVar);
                                                }
                                            }
                                        }
                                    } else {
                                        iArr = trimStateSet;
                                        i2 = depth2;
                                        iArr2 = iArr8;
                                    }
                                } else {
                                    iArr = trimStateSet;
                                    i2 = depth2;
                                    iArr2 = iArr4;
                                }
                                z2 = true;
                                color = ub.b(f2);
                            } else {
                                iArr = trimStateSet;
                                i2 = depth2;
                                iArr2 = iArr4;
                                z2 = true;
                            }
                            color = (16777215 & color) | (D << 24);
                            i3 = i6 + 1;
                            iArr4 = iArr2;
                            if (i3 > iArr4.length) {
                            }
                            iArr4[i6] = color;
                            if (i3 > iArr3.length) {
                            }
                            iArr3[i6] = iArr;
                            iArr3 = iArr3;
                            attributeSet2 = attributeSet;
                            theme2 = theme;
                            i6 = i3;
                            r4 = z2;
                            depth2 = i2;
                            i5 = 0;
                            resources2 = resources;
                        }
                    }
                    color = obtainStyledAttributes.getColor(i5, -65281);
                    if (!obtainStyledAttributes.hasValue(r4)) {
                    }
                    if (!obtainStyledAttributes.hasValue(2)) {
                    }
                    obtainStyledAttributes.recycle();
                    attributeCount = attributeSet.getAttributeCount();
                    int[] iArr62 = new int[attributeCount];
                    int i72 = i5;
                    while (i < attributeCount) {
                    }
                    int[] trimStateSet2 = StateSet.trimStateSet(iArr62, i72);
                    float f72 = 100.0f;
                    if (f2 < 0.0f) {
                    }
                    z = false;
                    if (f == 1.0f) {
                    }
                    int D2 = ta.D((int) ((Color.alpha(color) * f) + 0.5f), 0, 255);
                    if (!z) {
                    }
                    color = (16777215 & color) | (D2 << 24);
                    i3 = i6 + 1;
                    iArr4 = iArr2;
                    if (i3 > iArr4.length) {
                    }
                    iArr4[i6] = color;
                    if (i3 > iArr3.length) {
                    }
                    iArr3[i6] = iArr;
                    iArr3 = iArr3;
                    attributeSet2 = attributeSet;
                    theme2 = theme;
                    i6 = i3;
                    r4 = z2;
                    depth2 = i2;
                    i5 = 0;
                    resources2 = resources;
                } else {
                    resources2 = resources;
                    attributeSet2 = attributeSet;
                    theme2 = theme;
                    r4 = r4;
                    depth2 = depth2;
                    i5 = 0;
                }
            }
            int[] iArr9 = new int[i6];
            int[][] iArr10 = new int[i6];
            System.arraycopy(iArr4, 0, iArr9, 0, i6);
            System.arraycopy(iArr3, 0, iArr10, 0, i6);
            return new ColorStateList(iArr10, iArr9);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }
}
