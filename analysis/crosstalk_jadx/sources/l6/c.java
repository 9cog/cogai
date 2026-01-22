package l6;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import f7.k;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import kotlin.jvm.internal.g;
import p7.j;
import x6.a;
/* loaded from: classes.dex */
public final class c implements k.c, x6.a {

    /* renamed from: g  reason: collision with root package name */
    public static final a f11576g = new a(null);

    /* renamed from: e  reason: collision with root package name */
    private Context f11577e;

    /* renamed from: f  reason: collision with root package name */
    private k f11578f;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    private final String a(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[bArr.length * 2];
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = bArr[i10] & 255;
            int i12 = i10 * 2;
            cArr2[i12] = cArr[i11 >>> 4];
            cArr2[i12 + 1] = cArr[i11 & 15];
        }
        return new String(cArr2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0074, code lost:
        if ((r6.length == 0) != false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String b(PackageManager packageManager) {
        Object l10;
        Object l11;
        String e10;
        Object l12;
        Object l13;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                Context context = this.f11577e;
                kotlin.jvm.internal.k.b(context);
                SigningInfo signingInfo = packageManager.getPackageInfo(context.getPackageName(), 134217728).signingInfo;
                if (signingInfo == null) {
                    return null;
                }
                if (signingInfo.hasMultipleSigners()) {
                    Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                    kotlin.jvm.internal.k.d(apkContentsSigners, "getApkContentsSigners(...)");
                    l13 = j.l(apkContentsSigners);
                    byte[] byteArray = ((Signature) l13).toByteArray();
                    kotlin.jvm.internal.k.d(byteArray, "toByteArray(...)");
                    e10 = e(byteArray);
                } else {
                    Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                    kotlin.jvm.internal.k.d(signingCertificateHistory, "getSigningCertificateHistory(...)");
                    l12 = j.l(signingCertificateHistory);
                    byte[] byteArray2 = ((Signature) l12).toByteArray();
                    kotlin.jvm.internal.k.d(byteArray2, "toByteArray(...)");
                    e10 = e(byteArray2);
                }
            } else {
                Context context2 = this.f11577e;
                kotlin.jvm.internal.k.b(context2);
                Signature[] signatureArr = packageManager.getPackageInfo(context2.getPackageName(), 64).signatures;
                boolean z9 = false;
                if (signatureArr != null) {
                }
                z9 = true;
                if (z9) {
                    return null;
                }
                kotlin.jvm.internal.k.b(signatureArr);
                l10 = j.l(signatureArr);
                if (l10 == null) {
                    return null;
                }
                l11 = j.l(signatureArr);
                byte[] byteArray3 = ((Signature) l11).toByteArray();
                kotlin.jvm.internal.k.d(byteArray3, "toByteArray(...)");
                e10 = e(byteArray3);
            }
            return e10;
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    private final String c() {
        InstallSourceInfo installSourceInfo;
        Context context = this.f11577e;
        kotlin.jvm.internal.k.b(context);
        PackageManager packageManager = context.getPackageManager();
        Context context2 = this.f11577e;
        kotlin.jvm.internal.k.b(context2);
        String packageName = context2.getPackageName();
        if (Build.VERSION.SDK_INT >= 30) {
            installSourceInfo = packageManager.getInstallSourceInfo(packageName);
            return installSourceInfo.getInitiatingPackageName();
        }
        return packageManager.getInstallerPackageName(packageName);
    }

    private final long d(PackageInfo packageInfo) {
        long longVersionCode;
        if (Build.VERSION.SDK_INT >= 28) {
            longVersionCode = packageInfo.getLongVersionCode();
            return longVersionCode;
        }
        return packageInfo.versionCode;
    }

    private final String e(byte[] bArr) {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(bArr);
        byte[] digest = messageDigest.digest();
        kotlin.jvm.internal.k.b(digest);
        return a(digest);
    }

    @Override // x6.a
    public void onAttachedToEngine(a.b binding) {
        kotlin.jvm.internal.k.e(binding, "binding");
        this.f11577e = binding.a();
        k kVar = new k(binding.b(), "dev.fluttercommunity.plus/package_info");
        this.f11578f = kVar;
        kotlin.jvm.internal.k.b(kVar);
        kVar.e(this);
    }

    @Override // x6.a
    public void onDetachedFromEngine(a.b binding) {
        kotlin.jvm.internal.k.e(binding, "binding");
        this.f11577e = null;
        k kVar = this.f11578f;
        kotlin.jvm.internal.k.b(kVar);
        kVar.e(null);
        this.f11578f = null;
    }

    @Override // f7.k.c
    public void onMethodCall(f7.j call, k.d result) {
        CharSequence loadLabel;
        kotlin.jvm.internal.k.e(call, "call");
        kotlin.jvm.internal.k.e(result, "result");
        try {
            if (!kotlin.jvm.internal.k.a(call.f8863a, "getAll")) {
                result.notImplemented();
                return;
            }
            Context context = this.f11577e;
            kotlin.jvm.internal.k.b(context);
            PackageManager packageManager = context.getPackageManager();
            Context context2 = this.f11577e;
            kotlin.jvm.internal.k.b(context2);
            PackageInfo packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
            kotlin.jvm.internal.k.b(packageManager);
            String b10 = b(packageManager);
            String c10 = c();
            HashMap hashMap = new HashMap();
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            String str = "";
            hashMap.put("appName", (applicationInfo == null || (loadLabel = applicationInfo.loadLabel(packageManager)) == null || (r8 = loadLabel.toString()) == null) ? "" : "");
            Context context3 = this.f11577e;
            kotlin.jvm.internal.k.b(context3);
            hashMap.put("packageName", context3.getPackageName());
            String str2 = packageInfo.versionName;
            if (str2 != null) {
                kotlin.jvm.internal.k.b(str2);
                str = str2;
            }
            hashMap.put("version", str);
            kotlin.jvm.internal.k.b(packageInfo);
            hashMap.put("buildNumber", String.valueOf(d(packageInfo)));
            if (b10 != null) {
                hashMap.put("buildSignature", b10);
            }
            if (c10 != null) {
                hashMap.put("installerStore", c10);
            }
            result.success(hashMap);
        } catch (PackageManager.NameNotFoundException e10) {
            result.error("Name not found", e10.getMessage(), null);
        }
    }
}
