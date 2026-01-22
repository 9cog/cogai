package defpackage;

import android.os.Build;
import android.os.ext.SdkExtensions;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: us  reason: default package */
/* loaded from: classes.dex */
public final class us {
    public static final /* synthetic */ int a = 0;

    static {
        SdkExtensions.getExtensionVersion(30);
        SdkExtensions.getExtensionVersion(31);
        SdkExtensions.getExtensionVersion(33);
        SdkExtensions.getExtensionVersion(1000000);
    }

    public static final boolean a() {
        if (Build.VERSION.SDK_INT < 35) {
            String str = Build.VERSION.CODENAME;
            ogo.d(str, "CODENAME");
            ogo.e(str, "buildCodename");
            if (!ogo.i("REL", str)) {
                String upperCase = str.toUpperCase(Locale.ROOT);
                ogo.d(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                String upperCase2 = "VanillaIceCream".toUpperCase(Locale.ROOT);
                ogo.d(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                if (upperCase.compareTo(upperCase2) < 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }
}
