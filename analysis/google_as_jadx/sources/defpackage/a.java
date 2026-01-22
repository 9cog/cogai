package defpackage;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.app.Person;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.AudioFormat;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.as.R;
import com.google.android.libraries.barhopper.Barcode;
import j$.util.Optional;
import java.util.ConcurrentModificationException;
import java.util.LinkedHashSet;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* compiled from: PG */
/* renamed from: a */
/* loaded from: classes.dex */
public class a {
    public a() {
    }

    public static /* synthetic */ int A(int i) {
        if (i == 0) {
            return 1;
        }
        if (i != 1) {
            return 0;
        }
        return 2;
    }

    public static /* synthetic */ int B(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i == 4) {
            return 5;
        }
        if (i != 5) {
            return 0;
        }
        return 6;
    }

    public static /* synthetic */ int C(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return 0;
        }
        return 3;
    }

    public static /* synthetic */ int D(int i) {
        if (i != 0) {
            int i2 = 1;
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                    return 0;
                }
            }
            return i2;
        }
        return 3;
    }

    public static /* synthetic */ int E(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 4;
        }
        if (i != 4) {
            return 0;
        }
        return 5;
    }

    public static /* synthetic */ int F(int i) {
        if (i == 0) {
            return 5;
        }
        if (i != 2) {
            if (i == 3) {
                return 2;
            }
            if (i == 4) {
                return 3;
            }
            if (i == 5) {
                return 4;
            }
            return 0;
        }
        return 1;
    }

    public static /* synthetic */ int G(int i) {
        if (i != 1) {
            return i - 2;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static /* synthetic */ int H(int i) {
        if (i != 1) {
            return i - 2;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static /* synthetic */ int I(int i) {
        if (i != 1) {
            return i - 2;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    public static /* synthetic */ void J(int i) {
        if (i != 0) {
            return;
        }
        throw null;
    }

    public static /* synthetic */ boolean K(int i) {
        if (A(i) != 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean L(int i) {
        if (B(i) != 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean M(int i) {
        if (C(i) != 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean N(int i) {
        if (E(i) != 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean O(int i) {
        if (dor.B(i) != 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean P(int i) {
        if (dor.D(i) != 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ void Q(int i) {
        if (i != 0) {
            return;
        }
        throw null;
    }

    public static int R(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp <= 600 && i <= 600) {
            if (i < 500) {
                if (i <= 480 || i2 <= 640) {
                    if (i >= 360) {
                        return 3;
                    }
                    return 2;
                }
                return 4;
            }
            return 4;
        }
        return 5;
    }

    public static void S(Context context) {
        context.getResources().getBoolean(R.bool.abc_action_bar_embed_tabs);
    }

    public static Drawable T(Context context, int i) {
        return ln.e().c(context, i);
    }

    public static cd U(int i) {
        if (i != 0) {
            if (i != 4) {
                if (i == 8) {
                    return cd.GONE;
                }
                throw new IllegalArgumentException(ak(i, "Unknown visibility "));
            }
            return cd.INVISIBLE;
        }
        return cd.VISIBLE;
    }

    public static cd V(View view) {
        ogo.e(view, "<this>");
        if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
            return cd.INVISIBLE;
        }
        return U(view.getVisibility());
    }

    public static cf W(ViewGroup viewGroup, a aVar) {
        ogo.e(viewGroup, "container");
        ogo.e(aVar, "factory");
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof cf) {
            return (cf) tag;
        }
        ogo.e(viewGroup, "container");
        cf cfVar = new cf(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, cfVar);
        return cfVar;
    }

    public static int X(pv pvVar, int i) {
        try {
            return qd.a(pvVar.a, pvVar.c, i);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static int Y(pv pvVar, Object obj, int i) {
        int i2 = pvVar.c;
        if (i2 == 0) {
            return -1;
        }
        int X = X(pvVar, i);
        if (X < 0) {
            return X;
        }
        if (ogo.i(obj, pvVar.b[X])) {
            return X;
        }
        int i3 = X + 1;
        while (i3 < i2 && pvVar.a[i3] == i) {
            if (ogo.i(obj, pvVar.b[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = X - 1; i4 >= 0 && pvVar.a[i4] == i; i4--) {
            if (ogo.i(obj, pvVar.b[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    public static int Z(pv pvVar) {
        return Y(pvVar, null, 0);
    }

    public static void aa(pv pvVar, int i) {
        pvVar.a = new int[i];
        pvVar.b = new Object[i];
    }

    public static float ab(yx yxVar) {
        return ((pl) yxVar.a).b;
    }

    public static float ac(yx yxVar) {
        return ((pl) yxVar.a).a;
    }

    public static void ad(yx yxVar) {
        if (!yxVar.c()) {
            yxVar.a(0, 0, 0, 0);
            return;
        }
        float ab = ab(yxVar);
        float ac = ac(yxVar);
        int ceil = (int) Math.ceil(pm.a(ab, ac, yxVar.b()));
        int ceil2 = (int) Math.ceil(pm.b(ab, ac, yxVar.b()));
        yxVar.a(ceil, ceil2, ceil, ceil2);
    }

    public static void ae(LinkedHashSet linkedHashSet) {
        wl.q(true, "The specified lens facing is invalid.");
        linkedHashSet.add(new a());
    }

    public static void af(View view, ny nyVar) {
        ogo.e(view, "<this>");
        view.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, nyVar);
    }

    public static boolean ai(View view) {
        if (view.getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public static csx aj(Context context, ac acVar, boolean z, boolean z2) {
        int i;
        int r;
        boolean z3;
        aa aaVar = acVar.S;
        int i2 = 0;
        if (aaVar == null) {
            i = 0;
        } else {
            i = aaVar.f;
        }
        if (z2) {
            if (z) {
                r = acVar.s();
                z3 = true;
            } else {
                r = acVar.t();
                z3 = false;
            }
        } else if (z) {
            r = acVar.q();
            z3 = true;
        } else {
            r = acVar.r();
            z3 = false;
        }
        boolean z4 = z3;
        acVar.Z(0, 0, 0, 0);
        ViewGroup viewGroup = acVar.O;
        if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
            acVar.O.setTag(R.id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = acVar.O;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        if (r == 0) {
            if (i != 0) {
                if (i != 4097) {
                    if (i != 8194) {
                        if (i != 8197) {
                            if (i != 4099) {
                                if (i != 4100) {
                                    i2 = -1;
                                } else if (z4) {
                                    i2 = au(context, 16842936);
                                } else {
                                    i2 = au(context, 16842937);
                                }
                            } else if (true != z3) {
                                i2 = R.animator.fragment_fade_exit;
                            } else {
                                i2 = R.animator.fragment_fade_enter;
                            }
                        } else if (z4) {
                            i2 = au(context, 16842938);
                        } else {
                            i2 = au(context, 16842939);
                        }
                    } else if (true != z3) {
                        i2 = R.animator.fragment_close_exit;
                    } else {
                        i2 = R.animator.fragment_close_enter;
                    }
                } else if (true != z3) {
                    i2 = R.animator.fragment_open_exit;
                } else {
                    i2 = R.animator.fragment_open_enter;
                }
            }
        } else {
            i2 = r;
        }
        if (i2 != 0) {
            boolean equals = "anim".equals(context.getResources().getResourceTypeName(i2));
            if (equals) {
                try {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, i2);
                    if (loadAnimation != null) {
                        return new csx(loadAnimation);
                    }
                } catch (Resources.NotFoundException e) {
                    throw e;
                } catch (RuntimeException unused) {
                }
            }
            try {
                Animator loadAnimator = AnimatorInflater.loadAnimator(context, i2);
                if (loadAnimator != null) {
                    return new csx(loadAnimator);
                }
            } catch (RuntimeException e2) {
                if (!equals) {
                    Animation loadAnimation2 = AnimationUtils.loadAnimation(context, i2);
                    if (loadAnimation2 != null) {
                        return new csx(loadAnimation2);
                    }
                } else {
                    throw e2;
                }
            }
        }
        return null;
    }

    public static /* synthetic */ String ak(int i, String str) {
        return str + i;
    }

    public static /* synthetic */ String al(Object obj, String str, String str2) {
        return str + obj + str2;
    }

    public static /* synthetic */ String am(String str, String str2, String str3) {
        return str2 + str + str3;
    }

    public static /* synthetic */ String an(String str, AttributeSet attributeSet, String str2) {
        return attributeSet.getPositionDescription() + str2 + str;
    }

    public static /* synthetic */ String ao(Object obj, Object obj2, String str, String str2) {
        return str + obj2 + str2 + obj;
    }

    public static /* synthetic */ String ap(String str, String str2, String str3) {
        return str2 + str3 + str;
    }

    public static /* synthetic */ String aq(String str, String str2) {
        return str2 + str;
    }

    public static /* synthetic */ String ar(int i, String str, String str2) {
        return str + i + str2;
    }

    public static /* synthetic */ String as(long j, String str) {
        return str + j;
    }

    private static int au(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(16973825, new int[]{i});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    public static /* synthetic */ void b() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public static /* synthetic */ boolean c() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public static /* synthetic */ boolean d() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public static /* synthetic */ void e() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public static /* synthetic */ PorterDuff.Mode f(int i, PorterDuff.Mode mode) {
        if (i != 3) {
            if (i != 5) {
                if (i != 9) {
                    switch (i) {
                        case 14:
                            return PorterDuff.Mode.MULTIPLY;
                        case 15:
                            return PorterDuff.Mode.SCREEN;
                        case 16:
                            return PorterDuff.Mode.ADD;
                        default:
                            return mode;
                    }
                }
                return PorterDuff.Mode.SRC_ATOP;
            }
            return PorterDuff.Mode.SRC_IN;
        }
        return PorterDuff.Mode.SRC_OVER;
    }

    public static /* synthetic */ int g(boolean z) {
        if (z) {
            return 1231;
        }
        return 1237;
    }

    public static /* synthetic */ boolean h(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Object obj, Object obj2, Object obj3) {
        while (!atomicReferenceFieldUpdater.compareAndSet(obj, obj2, obj3)) {
            if (atomicReferenceFieldUpdater.get(obj) != obj2) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ Object i(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static /* synthetic */ boolean j(int i) {
        if (i == 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ Person k(tv tvVar) {
        Icon icon;
        Person.Builder name = new Person.Builder().setName(tvVar.a);
        IconCompat iconCompat = tvVar.b;
        if (iconCompat != null) {
            icon = iconCompat.b();
        } else {
            icon = null;
        }
        return name.setIcon(icon).setUri(tvVar.c).setKey(tvVar.d).setBot(tvVar.e).setImportant(tvVar.f).build();
    }

    public static /* synthetic */ int l(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static /* synthetic */ boolean m(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj.equals(obj2)) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ String n(int i) {
        switch (i) {
            case 1:
                return "BEGIN_ARRAY";
            case 2:
                return "END_ARRAY";
            case 3:
                return "BEGIN_OBJECT";
            case 4:
                return "END_OBJECT";
            case Barcode.PRODUCT /* 5 */:
                return "NAME";
            case Barcode.SMS /* 6 */:
                return "STRING";
            case Barcode.TEXT /* 7 */:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case Barcode.WIFI /* 9 */:
                return "NULL";
            default:
                return "END_DOCUMENT";
        }
    }

    public static /* synthetic */ Optional p(byte[] bArr, boolean z) {
        if (!z) {
            return Optional.empty();
        }
        return Optional.of(new cdk(mmy.q(bArr), new AudioFormat.Builder().setChannelMask(16).setSampleRate(16000).setEncoding(2).build()));
    }

    public static /* synthetic */ float[] q(byte[] bArr) {
        int length = bArr.length >> 1;
        float[] fArr = new float[length];
        for (int i = 0; i < length; i++) {
            int i2 = i + i;
            fArr[i] = ((short) ((bArr[i2] & 255) | (bArr[i2 + 1] << 8))) * 3.0517578E-5f;
        }
        return fArr;
    }

    public static /* synthetic */ boolean r(AtomicReference atomicReference, Object obj) {
        while (!atomicReference.compareAndSet(null, obj)) {
            if (atomicReference.get() != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean s(AtomicReference atomicReference, Object obj, Object obj2) {
        while (!atomicReference.compareAndSet(obj, obj2)) {
            if (atomicReference.get() != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean t(byte[] bArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (bArr[i2] != 0) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ void u(izc izcVar) {
        ogo.e(izcVar, "$this$dataTypeDescriptor");
        izcVar.l("entityText", izx.c);
        izcVar.l("entityClass", izx.c);
        izcVar.l("score", izn.c);
        izcVar.l("mid", izx.c);
        izcVar.l("collections", new izq(izx.c));
    }

    public static /* synthetic */ void v(izc izcVar) {
        ogo.e(izcVar, "$this$dataTypeDescriptor");
        izcVar.l("name", izx.c);
    }

    public static /* synthetic */ int w(SparseArray sparseArray, boolean z, Integer num, Integer num2) {
        Rect rect = (Rect) sparseArray.valueAt(num.intValue());
        Rect rect2 = (Rect) sparseArray.valueAt(num2.intValue());
        if (!dor.Z(rect.top, rect2.top, rect2.bottom - 1) && !dor.Z(rect2.top, rect.top, rect.bottom - 1)) {
            return Integer.compare(rect.top, rect2.top);
        }
        if (z) {
            return Integer.compare(rect2.left, rect.left);
        }
        return Integer.compare(rect.left, rect2.left);
    }

    public static /* synthetic */ void x(Object obj, Object obj2) {
        if (obj != null) {
            return;
        }
        throw new NullPointerException((String) obj2);
    }

    public static /* synthetic */ int[] y() {
        return new int[]{1, 2, 3};
    }

    public static /* synthetic */ int z(int i) {
        return i - 1;
    }

    public void ag(Window window) {
        throw null;
    }

    public void ah(oa oaVar, oa oaVar2, Window window, View view, boolean z, boolean z2) {
        throw null;
    }

    public a(char[] cArr, byte[] bArr) {
    }
}
