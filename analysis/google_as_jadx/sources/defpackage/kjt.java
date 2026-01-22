package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.ColorStateListDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.as.R;
import com.google.android.setupcompat.internal.TemplateLayout;
import com.google.android.setupdesign.GlifLayout;
import com.google.android.setupdesign.view.RichTextView;
import j$.lang.Iterable$EL;
import j$.util.function.Consumer$CC;
import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: kjt  reason: default package */
/* loaded from: classes.dex */
public final class kjt {
    public kjt() {
        throw null;
    }

    private static boolean A(String str, String str2) {
        if (str.startsWith(str2.concat("(")) && str.endsWith(")")) {
            return true;
        }
        return false;
    }

    private static IllegalArgumentException B(Exception exc, Class cls) {
        StringBuilder sb = new StringBuilder("unable to create new instance of class ");
        sb.append(cls.getName());
        ArrayList arrayList = new ArrayList();
        if (cls.isArray()) {
            arrayList.add("because it is an array");
        } else if (cls.isPrimitive()) {
            arrayList.add("because it is primitive");
        } else if (cls == Void.class) {
            arrayList.add("because it is void");
        } else {
            if (Modifier.isInterface(cls.getModifiers())) {
                arrayList.add("because it is an interface");
            } else if (Modifier.isAbstract(cls.getModifiers())) {
                arrayList.add("because it is abstract");
            }
            if (cls.getEnclosingClass() != null && !Modifier.isStatic(cls.getModifiers())) {
                arrayList.add("because it is not static");
            }
            if (!Modifier.isPublic(cls.getModifiers())) {
                arrayList.add("possibly because it is not public");
            } else {
                try {
                    cls.getConstructor(null);
                } catch (NoSuchMethodException unused) {
                    arrayList.add("because it has no accessible default constructor");
                }
            }
        }
        int size = arrayList.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            String str = (String) arrayList.get(i);
            if (z) {
                sb.append(" and");
            }
            sb.append(" ");
            sb.append(str);
            i++;
            z = true;
        }
        return new IllegalArgumentException(sb.toString(), exc);
    }

    public static void a(Outline outline, Path path) {
        outline.setPath(path);
    }

    public static ColorStateList b(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (drawable instanceof ColorStateListDrawable) {
            return ((ColorStateListDrawable) drawable).getColorStateList();
        }
        return null;
    }

    public static Drawable c(Drawable drawable, Drawable drawable2, int i, int i2) {
        if (drawable == null) {
            return drawable2;
        }
        if (drawable2 == null) {
            return drawable;
        }
        if (i != -1 && i2 == -1) {
            i2 = -1;
        }
        if (i == -1 && (i = drawable2.getIntrinsicWidth()) == -1) {
            i = drawable.getIntrinsicWidth();
        }
        if (i2 == -1 && (i2 = drawable2.getIntrinsicHeight()) == -1) {
            i2 = drawable.getIntrinsicHeight();
        }
        if (i > drawable.getIntrinsicWidth() || i2 > drawable.getIntrinsicHeight()) {
            float f = i / i2;
            if (f >= drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                i2 = (int) (intrinsicWidth / f);
                i = intrinsicWidth;
            } else {
                i2 = drawable.getIntrinsicHeight();
                i = (int) (f * i2);
            }
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable, drawable2});
        layerDrawable.setLayerSize(1, i, i2);
        layerDrawable.setLayerGravity(1, 17);
        return layerDrawable;
    }

    public static int[] d(int[] iArr) {
        int i = 0;
        while (true) {
            int length = iArr.length;
            if (i < length) {
                int i2 = iArr[i];
                if (i2 == 16842912) {
                    return iArr;
                }
                if (i2 == 0) {
                    int[] iArr2 = (int[]) iArr.clone();
                    iArr2[i] = 16842912;
                    return iArr2;
                }
                i++;
            } else {
                int[] copyOf = Arrays.copyOf(iArr, length + 1);
                copyOf[length] = 16842912;
                return copyOf;
            }
        }
    }

    public static Drawable e(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (drawable == null) {
            return null;
        }
        if (colorStateList != null) {
            drawable = drawable.mutate();
            if (mode != null) {
                drawable.setTintMode(mode);
            }
        }
        return drawable;
    }

    public static int f(int i, int i2) {
        return ul.c(i, (Color.alpha(i) * i2) / 255);
    }

    public static int g(View view, int i) {
        return j(view.getContext(), knj.p(view.getContext(), i, view.getClass().getCanonicalName()));
    }

    public static int h(Context context, int i, int i2) {
        Integer k = k(context, i);
        if (k != null) {
            return k.intValue();
        }
        return i2;
    }

    public static int i(int i, int i2, float f) {
        return ul.b(ul.c(i2, Math.round(Color.alpha(i2) * f)), i);
    }

    public static int j(Context context, TypedValue typedValue) {
        if (typedValue.resourceId != 0) {
            return context.getColor(typedValue.resourceId);
        }
        return typedValue.data;
    }

    public static Integer k(Context context, int i) {
        TypedValue o = knj.o(context, i);
        if (o != null) {
            return Integer.valueOf(j(context, o));
        }
        return null;
    }

    public static TimeInterpolator l(Context context, int i, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type == 3) {
            String valueOf = String.valueOf(typedValue.string);
            if (!A(valueOf, "cubic-bezier") && !A(valueOf, "path")) {
                return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
            }
            if (A(valueOf, "cubic-bezier")) {
                String[] split = z(valueOf, "cubic-bezier").split(",");
                int length = split.length;
                if (length == 4) {
                    return new PathInterpolator(y(split, 0), y(split, 1), y(split, 2), y(split, 3));
                }
                throw new IllegalArgumentException(a.ak(length, "Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: "));
            } else if (A(valueOf, "path")) {
                String z = z(valueOf, "path");
                Path path = new Path();
                try {
                    ta.M(ta.N(z), path);
                    return new PathInterpolator(path);
                } catch (RuntimeException e) {
                    throw new RuntimeException("Error in parsing ".concat(String.valueOf(z)), e);
                }
            } else {
                throw new IllegalArgumentException("Invalid motion easing type: ".concat(String.valueOf(valueOf)));
            }
        }
        throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
    }

    public static float m(float f, float f2, float f3) {
        return ((1.0f - f3) * f) + (f3 * f2);
    }

    public static boolean n(float[] fArr) {
        float f = fArr[0];
        for (int i = 1; i < 4; i++) {
            if (fArr[i] != f) {
                return false;
            }
        }
        return true;
    }

    public static boolean o(View view) {
        if (view.getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kwl] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public static kwc p(String str, kxa kxaVar) {
        boolean z;
        ?? r0;
        kwl l;
        kwg kwgVar = kwf.a;
        hgz.at(kxaVar);
        nvp e = kvr.e();
        Object obj = e.c;
        if (obj == kwa.a) {
            r0 = 0;
            kvr.f(e, null);
            z = true;
        } else {
            z = false;
            r0 = obj;
        }
        if (r0 == 0) {
            UUID b = kvs.a.b();
            kvh kvhVar = kvu.a;
            lhz c = kvr.c();
            if (!c.isEmpty()) {
                Iterable$EL.forEach(c, new Consumer() { // from class: kvv
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj2) {
                        ((kwo) obj2).a();
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
            l = new kvw(b, str, kwgVar, kvhVar, e);
        } else if (r0 instanceof kvj) {
            l = ((kvj) r0).f(str, kwgVar, false, e);
        } else {
            l = r0.l(str, kwgVar, e);
        }
        kvr.f(e, l);
        return new kwc(l, z);
    }

    public static Iterable q(Object obj) {
        if (obj instanceof Iterable) {
            return (Iterable) obj;
        }
        Class<?> cls = obj.getClass();
        hgz.ag(cls.isArray(), "not an array or Iterable: %s", cls);
        if (!cls.getComponentType().isPrimitive()) {
            return Arrays.asList((Object[]) obj);
        }
        return new kst(obj);
    }

    public static Object r(Class cls) {
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e) {
            throw B(e, cls);
        } catch (InstantiationException e2) {
            throw B(e2, cls);
        }
    }

    public static final byte[] s(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        krs krsVar = new krs(new mcy(new OutputStreamWriter(byteArrayOutputStream, StandardCharsets.UTF_8)));
        krsVar.a(false, obj);
        krsVar.flush();
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
        if (r0 == false) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void t(TextView textView, krj krjVar) {
        Typeface create;
        float b;
        boolean u;
        int c;
        kpx kpxVar = krjVar.a;
        Context context = textView.getContext();
        if (kpxVar != null && kpz.h(context).s(krjVar.a) && (c = kpz.h(context).c(context, krjVar.a)) != 0) {
            textView.setTextColor(c);
        }
        if (krjVar.b != null && kpz.h(context).s(krjVar.b)) {
            Context context2 = textView.getContext();
            try {
                int i = kpf.c;
                Activity e = kpz.e(context2);
                TemplateLayout w = w(e);
                if (w instanceof GlifLayout) {
                    u = ((GlifLayout) w).d();
                } else {
                    u = kpz.u(e);
                }
            } catch (ClassCastException | IllegalArgumentException unused) {
            }
        }
        if (krjVar.c != null && kpz.h(context).s(krjVar.c)) {
            b = kpz.h(context).b(context, krjVar.c, 0.0f);
            if (b > 0.0f) {
                textView.setTextSize(0, b);
            }
        }
        Typeface typeface = null;
        if (krjVar.d != null && kpz.h(context).s(krjVar.d)) {
            typeface = Typeface.create(kpz.h(context).j(context, krjVar.d), 0);
        }
        if (kpz.o(context) && krjVar.e != null && kpz.h(context).s(krjVar.e)) {
            int d = kpz.h(context).d(context, krjVar.e, 400);
            if (typeface == null) {
                typeface = textView.getTypeface();
            }
            typeface = Typeface.create(typeface, d, false);
        }
        if (typeface != null) {
            textView.setTypeface(typeface);
        }
        if ((textView instanceof RichTextView) && krjVar.f != null && kpz.h(context).s(krjVar.f) && (create = Typeface.create(kpz.h(context).j(context, krjVar.f), 0)) != null) {
            RichTextView richTextView = (RichTextView) textView;
            RichTextView.a = create;
        }
        u(textView, krjVar);
        textView.setGravity(krjVar.i);
        int c2 = kpz.h(context).c(context, krjVar.b);
        if (c2 != 0) {
            textView.setLinkTextColor(c2);
        }
        if (krjVar.c != null) {
            b = kpz.h(context).b(context, krjVar.c, 0.0f);
            if (b > 0.0f) {
            }
        }
        Typeface typeface2 = null;
        if (krjVar.d != null) {
            typeface2 = Typeface.create(kpz.h(context).j(context, krjVar.d), 0);
        }
        if (kpz.o(context)) {
            int d2 = kpz.h(context).d(context, krjVar.e, 400);
            if (typeface2 == null) {
            }
            typeface2 = Typeface.create(typeface2, d2, false);
        }
        if (typeface2 != null) {
        }
        if (textView instanceof RichTextView) {
            RichTextView richTextView2 = (RichTextView) textView;
            RichTextView.a = create;
        }
        u(textView, krjVar);
        textView.setGravity(krjVar.i);
    }

    public static void u(TextView textView, krj krjVar) {
        int i;
        int i2;
        if (krjVar.g != null || krjVar.h != null) {
            Context context = textView.getContext();
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                if (krjVar.g != null && kpz.h(context).s(krjVar.g)) {
                    i = (int) kpz.h(context).a(context, krjVar.g);
                } else {
                    i = layoutParams2.topMargin;
                }
                if (krjVar.h != null && kpz.h(context).s(krjVar.h)) {
                    i2 = (int) kpz.h(context).a(context, krjVar.h);
                } else {
                    i2 = layoutParams2.bottomMargin;
                }
                layoutParams2.setMargins(layoutParams2.leftMargin, i, layoutParams2.rightMargin, i2);
                textView.setLayoutParams(layoutParams);
            }
        }
    }

    public static int v(Context context) {
        char c;
        String j = kpz.h(context).j(context, kpx.CONFIG_LAYOUT_GRAVITY);
        if (j == null) {
            return 0;
        }
        String lowerCase = j.toLowerCase(Locale.ROOT);
        int hashCode = lowerCase.hashCode();
        if (hashCode != -1364013995) {
            if (hashCode == 109757538 && lowerCase.equals("start")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (lowerCase.equals("center")) {
                c = 0;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c != 1) {
                return 0;
            }
            return 8388611;
        }
        return 17;
    }

    public static TemplateLayout w(Activity activity) {
        View findViewById;
        if (activity != null && (findViewById = activity.findViewById(R.id.suc_layout_status)) != null) {
            return (TemplateLayout) findViewById.getParent();
        }
        return null;
    }

    public static boolean x(View view) {
        Activity activity;
        boolean z;
        if (view instanceof kpf) {
            return ((kpf) view).e();
        }
        Context context = view.getContext();
        if (!kpz.h(context).m()) {
            return false;
        }
        try {
            int i = kpf.c;
            activity = kpz.e(context);
            if (activity != null) {
                try {
                    TemplateLayout w = w(activity);
                    if (w instanceof kpf) {
                        return ((kpf) w).e();
                    }
                } catch (ClassCastException | IllegalArgumentException unused) {
                }
            }
        } catch (ClassCastException | IllegalArgumentException unused2) {
            activity = null;
        }
        if (activity != null) {
            z = kgj.u(activity.getIntent());
        } else {
            z = false;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.sucUsePartnerResource});
        boolean z2 = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    private static float y(String[] strArr, int i) {
        float parseFloat = Float.parseFloat(strArr[i]);
        if (parseFloat >= 0.0f && parseFloat <= 1.0f) {
            return parseFloat;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + parseFloat);
    }

    private static String z(String str, String str2) {
        return str.substring(str2.length() + 1, str.length() - 1);
    }

    public kjt(byte[] bArr) {
    }

    public kjt(pac pacVar) {
        new HashMap();
        kzi kziVar = (kzi) pacVar.a;
        if (kziVar.e()) {
            kziVar.b();
        }
    }

    public kjt(short[] sArr) {
        new HashMap();
    }

    public kjt(kzi kziVar) {
        Boolean bool = false;
        kziVar.c(bool);
        bool.getClass();
    }
}
