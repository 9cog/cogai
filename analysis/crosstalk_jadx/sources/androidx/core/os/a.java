package androidx.core.os;

import android.os.Build;
import android.os.ext.SdkExtensions;
import java.util.Locale;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f3468a = new a();

    /* renamed from: b  reason: collision with root package name */
    public static final int f3469b;

    /* renamed from: c  reason: collision with root package name */
    public static final int f3470c;

    /* renamed from: d  reason: collision with root package name */
    public static final int f3471d;

    /* renamed from: e  reason: collision with root package name */
    public static final int f3472e;

    /* renamed from: androidx.core.os.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0034a {

        /* renamed from: a  reason: collision with root package name */
        public static final C0034a f3473a = new C0034a();

        private C0034a() {
        }

        public final int a(int i10) {
            return SdkExtensions.getExtensionVersion(i10);
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        f3469b = i10 >= 30 ? C0034a.f3473a.a(30) : 0;
        f3470c = i10 >= 30 ? C0034a.f3473a.a(31) : 0;
        f3471d = i10 >= 30 ? C0034a.f3473a.a(33) : 0;
        f3472e = i10 >= 30 ? C0034a.f3473a.a(1000000) : 0;
    }

    private a() {
    }

    public static final boolean a(String codename, String buildCodename) {
        kotlin.jvm.internal.k.e(codename, "codename");
        kotlin.jvm.internal.k.e(buildCodename, "buildCodename");
        if (kotlin.jvm.internal.k.a("REL", buildCodename)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = buildCodename.toUpperCase(locale);
        kotlin.jvm.internal.k.d(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String upperCase2 = codename.toUpperCase(locale);
        kotlin.jvm.internal.k.d(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase.compareTo(upperCase2) >= 0;
    }

    public static final boolean b() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 33) {
            if (i10 >= 32) {
                String CODENAME = Build.VERSION.CODENAME;
                kotlin.jvm.internal.k.d(CODENAME, "CODENAME");
                if (a("Tiramisu", CODENAME)) {
                }
            }
            return false;
        }
        return true;
    }
}
