package y2;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
import com.google.errorprone.annotations.RestrictedInheritance;
@RestrictedInheritance(allowedOnPath = ".*java.*/com/google/android/gms/common/testing/.*", explanation = "Sub classing of GMS Core's APIs are restricted to testing fakes.", link = "go/gmscore-restrictedinheritance")
/* loaded from: classes.dex */
public class h {

    /* renamed from: b  reason: collision with root package name */
    private static h f16456b;

    /* renamed from: a  reason: collision with root package name */
    private final Context f16457a;

    public h(Context context) {
        this.f16457a = context.getApplicationContext();
    }

    public static h a(Context context) {
        b3.r.k(context);
        synchronized (h.class) {
            if (f16456b == null) {
                v.a(context);
                f16456b = new h(context);
            }
        }
        return f16456b;
    }

    static final r b(PackageInfo packageInfo, r... rVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            s sVar = new s(packageInfo.signatures[0].toByteArray());
            for (int i10 = 0; i10 < rVarArr.length; i10++) {
                if (rVarArr[i10].equals(sVar)) {
                    return rVarArr[i10];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0048 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean c(PackageInfo packageInfo, boolean z9) {
        PackageInfo packageInfo2;
        if (z9) {
            if (packageInfo == null) {
                packageInfo2 = null;
                if (packageInfo != null && packageInfo2.signatures != null) {
                    if ((!z9 ? b(packageInfo2, u.f16467a) : b(packageInfo2, u.f16467a[0])) == null) {
                        return true;
                    }
                }
                return false;
            } else if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z9 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
        }
        packageInfo2 = packageInfo;
        if (packageInfo != null) {
            if ((!z9 ? b(packageInfo2, u.f16467a) : b(packageInfo2, u.f16467a[0])) == null) {
            }
        }
        return false;
    }
}
