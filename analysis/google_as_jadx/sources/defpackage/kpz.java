package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.ContentObserver;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.as.R;
import j$.util.Objects;
import java.util.EnumMap;
/* compiled from: PG */
/* renamed from: kpz  reason: default package */
/* loaded from: classes.dex */
public final class kpz {
    public static final String a = "kpz";
    static Bundle b = null;
    public static Bundle c = null;
    public static Bundle d = null;
    public static Bundle e = null;
    public static Bundle f = null;
    public static Bundle g = null;
    public static Bundle h = null;
    public static Bundle i = null;
    public static Bundle j = null;
    public static Bundle k = null;
    public static int l = 1;
    public static int m;
    public static int n;
    private static kpz q;
    private static ContentObserver r;
    private static int s;
    private static boolean t;
    Bundle o;
    final EnumMap p;

    private kpz(Context context) {
        Object obj;
        this.o = null;
        EnumMap enumMap = new EnumMap(kpx.class);
        this.p = enumMap;
        Bundle bundle = this.o;
        if (bundle == null || bundle.isEmpty()) {
            try {
                this.o = context.getContentResolver().call(g(), "getOverlayConfig", (String) null, (Bundle) null);
                enumMap.clear();
                String str = a;
                Bundle bundle2 = this.o;
                if (bundle2 != null) {
                    obj = Integer.valueOf(bundle2.size());
                } else {
                    obj = "(null)";
                }
                String obj2 = obj.toString();
                Log.i(str, "PartnerConfigsBundle=" + obj2);
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w(a, "Fail to get config from suw provider");
            }
        }
        if (t(context)) {
            if (r != null) {
                try {
                    context.getContentResolver().unregisterContentObserver(r);
                    r = null;
                } catch (IllegalArgumentException | NullPointerException | SecurityException e2) {
                    Log.w(a, "Failed to unregister content observer: ".concat(e2.toString()));
                }
            }
            Uri g2 = g();
            try {
                r = new kpy();
                context.getContentResolver().registerContentObserver(g2, true, r);
            } catch (IllegalArgumentException | NullPointerException | SecurityException e3) {
                String str2 = a;
                String valueOf = String.valueOf(g2);
                String obj3 = e3.toString();
                Log.w(str2, "Failed to register content observer for " + valueOf + ": " + obj3);
            }
        }
    }

    private static float B(Context context, TypedValue typedValue) {
        return typedValue.getDimension(context.getResources().getDisplayMetrics());
    }

    public static Activity e(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return e(((ContextWrapper) context).getBaseContext());
        }
        throw new IllegalArgumentException("Cannot find instance of Activity in parent tree");
    }

    public static Uri g() {
        return new Uri.Builder().scheme("content").authority("com.google.android.setupwizard.partner").build();
    }

    public static synchronized kpz h(Context context) {
        kpz kpzVar;
        synchronized (kpz.class) {
            Configuration configuration = context.getResources().getConfiguration();
            if (q == null) {
                t = n(context);
                s = configuration.uiMode & 48;
                l = configuration.orientation;
                n = configuration.screenWidthDp;
                m = configuration.screenHeightDp;
            } else {
                boolean z = false;
                if (t(context) && (configuration.uiMode & 48) != s) {
                    z = true;
                }
                boolean n2 = n(context);
                if (z || n2 != t || configuration.orientation != l || configuration.screenWidthDp != n || configuration.screenHeightDp != m) {
                    s = configuration.uiMode & 48;
                    l = configuration.orientation;
                    m = configuration.screenHeightDp;
                    n = configuration.screenWidthDp;
                    k();
                }
                kpzVar = q;
            }
            q = new kpz(context);
            kpzVar = q;
        }
        return kpzVar;
    }

    public static synchronized void k() {
        synchronized (kpz.class) {
            q = null;
            b = null;
            c = null;
            d = null;
            e = null;
            f = null;
            h = null;
            j = null;
            k = null;
            i = null;
        }
    }

    public static boolean n(Context context) {
        if (h == null) {
            try {
                h = context.getContentResolver().call(g(), "isEmbeddedActivityOnePaneEnabled", (String) null, (Bundle) null);
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w(a, "SetupWizard one-pane support in embedded activity status unknown; return as false.");
                h = null;
                return false;
            }
        }
        Bundle bundle = h;
        if (bundle == null || !bundle.getBoolean("isEmbeddedActivityOnePaneEnabled", false)) {
            return false;
        }
        return true;
    }

    public static boolean o(Context context) {
        if (g == null) {
            try {
                g = context.getContentResolver().call(g(), "isFontWeightEnabled", (String) null, (Bundle) null);
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w(a, "Font weight supporting status unknown; return as false.");
                g = null;
                return false;
            }
        }
        Bundle bundle = g;
        if (bundle == null || !bundle.getBoolean("isFontWeightEnabled", true)) {
            return false;
        }
        return true;
    }

    public static boolean p(Context context) {
        Bundle bundle = j;
        if (bundle == null || bundle.isEmpty()) {
            try {
                j = context.getContentResolver().call(g(), "isForceTwoPaneEnabled", (String) null, (Bundle) null);
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w(a, "isForceTwoPaneEnabled status is unknown; return as false.");
            }
        }
        Bundle bundle2 = j;
        if (bundle2 == null || bundle2.isEmpty()) {
            return false;
        }
        return j.getBoolean("isForceTwoPaneEnabled", false);
    }

    public static boolean q(Context context) {
        Bundle bundle = k;
        if (bundle == null || bundle.isEmpty()) {
            try {
                Activity e2 = e(context);
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("isSetupFlow", kgj.u(e2.getIntent()));
                k = context.getContentResolver().call(g(), "isGlifExpressiveEnabled", (String) null, bundle2);
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w(a, "isGlifExpressiveEnabled status is unknown; return as false.");
            }
        }
        Bundle bundle3 = k;
        if (bundle3 != null && !bundle3.isEmpty()) {
            return k.getBoolean("isGlifExpressiveEnabled", false);
        }
        if (context.getTheme() != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.sucGlifExpressiveStyleEnabled});
            boolean z = obtainStyledAttributes.getBoolean(0, false);
            obtainStyledAttributes.recycle();
            String str = a;
            Log.i(str, "isGlifExpressiveStyleEnabled is " + z);
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean r(Context context) {
        Bundle bundle = i;
        if (bundle == null || bundle.isEmpty()) {
            try {
                i = context.getContentResolver().call(g(), "isKeyboardFocusEnhancementEnabled", (String) null, (Bundle) null);
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w(a, "SetupWizard keyboard focus enhancement status unknown; return as false.");
                i = null;
                return false;
            }
        }
        Bundle bundle2 = i;
        if (bundle2 == null || bundle2.isEmpty()) {
            return false;
        }
        return i.getBoolean("isKeyboardFocusEnhancementEnabled");
    }

    public static boolean t(Context context) {
        if (b == null) {
            try {
                b = context.getContentResolver().call(g(), "isSuwDayNightEnabled", (String) null, (Bundle) null);
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w(a, "SetupWizard DayNight supporting status unknown; return as false.");
                b = null;
                return false;
            }
        }
        Bundle bundle = b;
        if (bundle == null || !bundle.getBoolean("isSuwDayNightEnabled", false)) {
            return false;
        }
        return true;
    }

    public static boolean u(Context context) {
        if (f == null) {
            try {
                f = context.getContentResolver().call(g(), "isFullDynamicColorEnabled", (String) null, (Bundle) null);
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w(a, "SetupWizard full dynamic color supporting status unknown; return as false.");
                f = null;
                return false;
            }
        }
        Bundle bundle = f;
        if (bundle == null || !bundle.getBoolean("isFullDynamicColorEnabled", false)) {
            return false;
        }
        return true;
    }

    public static boolean v(Context context) {
        if (c == null) {
            try {
                c = context.getContentResolver().call(g(), "isExtendedPartnerConfigEnabled", (String) null, (Bundle) null);
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w(a, "SetupWizard extended partner configs supporting status unknown; return as false.");
                c = null;
                return false;
            }
        }
        Bundle bundle = c;
        if (bundle == null || !bundle.getBoolean("isExtendedPartnerConfigEnabled", false)) {
            return false;
        }
        return true;
    }

    static final kqa w(Context context, kqa kqaVar) {
        String resourceTypeName;
        String concat;
        int identifier;
        try {
            resourceTypeName = kqaVar.d.getResourceTypeName(kqaVar.c);
            concat = kqaVar.b.concat("_embedded_activity");
            identifier = kqaVar.d.getIdentifier(concat, resourceTypeName, kqaVar.a);
        } catch (PackageManager.NameNotFoundException | Resources.NotFoundException unused) {
        }
        if (identifier != 0) {
            Log.i(a, a.aq(concat, "use embedded activity resource:"));
            return new kqa(kqaVar.a, concat, identifier, kqaVar.d);
        }
        Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication("com.google.android.setupwizard");
        int identifier2 = resourcesForApplication.getIdentifier(concat, resourceTypeName, "com.google.android.setupwizard");
        if (identifier2 != 0) {
            return new kqa("com.google.android.setupwizard", concat, identifier2, resourcesForApplication);
        }
        return kqaVar;
    }

    static final kqa x(Context context, kqa kqaVar) {
        if (context != null) {
            try {
                String resourceTypeName = kqaVar.d.getResourceTypeName(kqaVar.c);
                String concat = kqaVar.b.concat("_two_pane");
                int identifier = kqaVar.d.getIdentifier(concat, resourceTypeName, kqaVar.a);
                if (identifier != 0) {
                    Log.i(a, a.aq(concat, "two pane resource="));
                    return new kqa(kqaVar.a, concat, identifier, kqaVar.d);
                }
                Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication("com.google.android.setupwizard");
                int identifier2 = resourcesForApplication.getIdentifier(concat, resourceTypeName, "com.google.android.setupwizard");
                if (identifier2 != 0) {
                    return new kqa("com.google.android.setupwizard", concat, identifier2, resourcesForApplication);
                }
            } catch (PackageManager.NameNotFoundException | Resources.NotFoundException unused) {
            }
        }
        return kqaVar;
    }

    static final kqa y(kqa kqaVar) {
        try {
            if (Objects.equals(kqaVar.a, "com.google.android.setupwizard")) {
                String resourceTypeName = kqaVar.d.getResourceTypeName(kqaVar.c);
                String concat = kqaVar.b.concat("_expressive");
                int identifier = kqaVar.d.getIdentifier(concat, resourceTypeName, kqaVar.a);
                if (identifier != 0) {
                    Log.i(a, a.aq(concat, "use expressive resource:"));
                    return new kqa(kqaVar.a, concat, identifier, kqaVar.d);
                }
            }
        } catch (Resources.NotFoundException unused) {
        }
        return kqaVar;
    }

    static final kqa z(kqa kqaVar) {
        try {
            if (Objects.equals(kqaVar.a, "com.google.android.setupwizard")) {
                String resourceTypeName = kqaVar.d.getResourceTypeName(kqaVar.c);
                String concat = kqaVar.b.concat("_material_you");
                int identifier = kqaVar.d.getIdentifier(concat, resourceTypeName, kqaVar.a);
                if (identifier != 0) {
                    Log.i(a, a.aq(concat, "use material you resource:"));
                    return new kqa(kqaVar.a, concat, identifier, kqaVar.d);
                }
            }
        } catch (Resources.NotFoundException unused) {
        }
        return kqaVar;
    }

    public final float A(Context context, kpx kpxVar) {
        if (kpxVar.bz == 7) {
            if (!this.p.containsKey(kpxVar)) {
                try {
                    kqa i2 = i(context, kpxVar.by);
                    float fraction = i2.d.getFraction(i2.c, 1, 1);
                    try {
                        this.p.put((EnumMap) kpxVar, (kpx) Float.valueOf(fraction));
                        return fraction;
                    } catch (Resources.NotFoundException | NullPointerException unused) {
                        return fraction;
                    }
                } catch (Resources.NotFoundException | NullPointerException unused2) {
                    return 0.0f;
                }
            }
            return ((Float) this.p.get(kpxVar)).floatValue();
        }
        throw new IllegalArgumentException("Not a fraction resource");
    }

    public final float a(Context context, kpx kpxVar) {
        return b(context, kpxVar, 0.0f);
    }

    public final float b(Context context, kpx kpxVar, float f2) {
        if (kpxVar.bz == 6) {
            if (!this.p.containsKey(kpxVar)) {
                try {
                    kqa i2 = i(context, kpxVar.by);
                    Resources resources = i2.d;
                    int i3 = i2.c;
                    resources.getDimension(i3);
                    TypedValue typedValue = new TypedValue();
                    resources.getValue(i3, typedValue, true);
                    if (typedValue.type == 5) {
                        this.p.put((EnumMap) kpxVar, (kpx) typedValue);
                        return B(context, (TypedValue) this.p.get(kpxVar));
                    }
                    String hexString = Integer.toHexString(i3);
                    String hexString2 = Integer.toHexString(typedValue.type);
                    throw new Resources.NotFoundException("Resource ID #0x" + hexString + " type #0x" + hexString2 + " is not valid");
                } catch (Resources.NotFoundException | NullPointerException unused) {
                    return f2;
                }
            }
            return B(context, (TypedValue) this.p.get(kpxVar));
        }
        throw new IllegalArgumentException("Not a dimension resource");
    }

    public final int c(Context context, kpx kpxVar) {
        if (kpxVar.bz == 3) {
            if (!this.p.containsKey(kpxVar)) {
                int i2 = 0;
                try {
                    kqa i3 = i(context, kpxVar.by);
                    Resources resources = i3.d;
                    int i4 = i3.c;
                    TypedValue typedValue = new TypedValue();
                    resources.getValue(i4, typedValue, true);
                    if (typedValue.type == 1 && typedValue.data == 0) {
                        return 0;
                    }
                    i2 = resources.getColor(i4, null);
                    this.p.put((EnumMap) kpxVar, (kpx) Integer.valueOf(i2));
                    return i2;
                } catch (NullPointerException unused) {
                    return i2;
                }
            }
            return ((Integer) this.p.get(kpxVar)).intValue();
        }
        throw new IllegalArgumentException("Not a color resource");
    }

    public final int d(Context context, kpx kpxVar, int i2) {
        if (kpxVar.bz == 1) {
            if (!this.p.containsKey(kpxVar)) {
                try {
                    kqa i3 = i(context, kpxVar.by);
                    i2 = i3.d.getInteger(i3.c);
                    this.p.put((EnumMap) kpxVar, (kpx) Integer.valueOf(i2));
                    return i2;
                } catch (Resources.NotFoundException | NullPointerException unused) {
                    return i2;
                }
            }
            return ((Integer) this.p.get(kpxVar)).intValue();
        }
        throw new IllegalArgumentException("Not a integer resource");
    }

    public final Drawable f(Context context, kpx kpxVar) {
        if (kpxVar.bz == 4) {
            if (!this.p.containsKey(kpxVar)) {
                Drawable drawable = null;
                try {
                    kqa i2 = i(context, kpxVar.by);
                    Resources resources = i2.d;
                    int i3 = i2.c;
                    TypedValue typedValue = new TypedValue();
                    resources.getValue(i3, typedValue, true);
                    if (typedValue.type == 1 && typedValue.data == 0) {
                        return null;
                    }
                    drawable = resources.getDrawable(i3, null);
                    this.p.put((EnumMap) kpxVar, (kpx) drawable);
                    return drawable;
                } catch (Resources.NotFoundException | NullPointerException unused) {
                    return drawable;
                }
            }
            return (Drawable) this.p.get(kpxVar);
        }
        throw new IllegalArgumentException("Not a drawable resource");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final kqa i(Context context, String str) {
        Activity e2;
        Bundle bundle = this.o.getBundle(str);
        Bundle bundle2 = this.o.getBundle("fallbackConfig");
        if (bundle2 != null) {
            bundle.putBundle("fallbackConfig", bundle2.getBundle(str));
        }
        kqa a2 = kqa.a(context, bundle);
        try {
            e2 = e(context);
        } catch (IllegalArgumentException unused) {
            Log.w(a, "Not a Activity instance in parent tree");
        }
        if (n(context) && bdx.o(e2).j(e2)) {
            a2 = w(context, a2);
            Resources resources = a2.d;
            Configuration configuration = resources.getConfiguration();
            if (!t(context) && (configuration.uiMode & 48) == 32) {
                if (a2 != null) {
                    Log.w(a, "resourceEntry is null, skip to force day mode.");
                } else {
                    configuration.uiMode = (configuration.uiMode & (-49)) | 16;
                    resources.updateConfiguration(configuration, resources.getDisplayMetrics());
                }
            }
            return a2;
        }
        if (p(context)) {
            a2 = x(context, a2);
        } else if (Build.VERSION.SDK_INT >= 35 && q(context)) {
            a2 = y(a2);
        } else {
            Bundle bundle3 = d;
            if (bundle3 == null || bundle3.isEmpty()) {
                try {
                    Bundle call = context.getContentResolver().call(g(), "IsMaterialYouStyleEnabled", (String) null, (Bundle) null);
                    d = call;
                    if (call != null) {
                        call.isEmpty();
                    }
                } catch (IllegalArgumentException | SecurityException unused2) {
                    Log.w(a, "SetupWizard Material You configs supporting status unknown; return as false.");
                    d = null;
                }
            }
            Bundle bundle4 = d;
            if ((bundle4 != null && bundle4.getBoolean("IsMaterialYouStyleEnabled", false)) || q(context)) {
                a2 = z(a2);
            }
        }
        Resources resources2 = a2.d;
        Configuration configuration2 = resources2.getConfiguration();
        if (!t(context)) {
            if (a2 != null) {
            }
        }
        return a2;
    }

    public final String j(Context context, kpx kpxVar) {
        if (kpxVar.bz == 5) {
            if (!this.p.containsKey(kpxVar)) {
                try {
                    kqa i2 = i(context, kpxVar.by);
                    String string = i2.d.getString(i2.c);
                    try {
                        this.p.put((EnumMap) kpxVar, (kpx) string);
                        return string;
                    } catch (NullPointerException unused) {
                        return string;
                    }
                } catch (NullPointerException unused2) {
                    return null;
                }
            }
            return (String) this.p.get(kpxVar);
        }
        throw new IllegalArgumentException("Not a string resource");
    }

    public final boolean l(Context context, kpx kpxVar, boolean z) {
        if (kpxVar.bz == 2) {
            if (!this.p.containsKey(kpxVar)) {
                try {
                    kqa i2 = i(context, kpxVar.by);
                    z = i2.d.getBoolean(i2.c);
                    this.p.put((EnumMap) kpxVar, (kpx) Boolean.valueOf(z));
                    return z;
                } catch (Resources.NotFoundException | NullPointerException unused) {
                    return z;
                }
            }
            return ((Boolean) this.p.get(kpxVar)).booleanValue();
        }
        throw new IllegalArgumentException("Not a bool resource");
    }

    public final boolean m() {
        Bundle bundle = this.o;
        if (bundle != null && !bundle.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean s(kpx kpxVar) {
        if (m() && this.o.containsKey(kpxVar.by)) {
            return true;
        }
        return false;
    }
}
