package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodManager;
import android.webkit.URLUtil;
import j$.util.DesugarTimeZone;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: kcu  reason: default package */
/* loaded from: classes.dex */
public final class kcu {
    public static final long a = TimeUnit.DAYS.toMillis(1);

    public static int a() {
        String g = g();
        if (g.contains(".")) {
            g = g.substring(g.lastIndexOf(".") + 1);
        }
        return Integer.parseInt(g);
    }

    public static Bundle b(mwr mwrVar) {
        mwq mwqVar = mwrVar.c;
        if (mwqVar == null) {
            mwqVar = mwq.a;
        }
        moo mooVar = mwqVar.b;
        int size = mooVar.size();
        Bundle bundle = new Bundle(size);
        for (int i = 0; i < size; i++) {
            mwp mwpVar = (mwp) mooVar.get(i);
            bundle.putString(mwpVar.b, mwpVar.c);
        }
        return bundle;
    }

    public static mpk c(mpk mpkVar, byte[] bArr) {
        try {
            return mpkVar.toBuilder().e(bArr, mnl.a()).m();
        } catch (mor e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mvr d(Context context) {
        PackageManager.NameNotFoundException e;
        String str;
        String str2;
        PackageInfo packageInfo;
        mns createBuilder;
        mnz mnzVar;
        mnz mnzVar2;
        mnz mnzVar3;
        mns createBuilder2;
        mns createBuilder3;
        mnz mnzVar4;
        mns createBuilder4;
        mnz mnzVar5;
        mof mofVar;
        mns createBuilder5;
        mnz mnzVar6;
        PackageManager packageManager = context.getPackageManager();
        String str3 = "Unknown";
        if (packageManager != null) {
            try {
                packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e2) {
                e = e2;
                str = "Unknown";
            }
            if (packageInfo != null) {
                CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                if (TextUtils.isEmpty(applicationLabel)) {
                    str = "Unknown";
                } else {
                    str = applicationLabel.toString();
                }
                try {
                    if (!TextUtils.isEmpty(packageInfo.versionName)) {
                        str2 = packageInfo.versionName;
                    } else {
                        str2 = Integer.toString(packageInfo.versionCode);
                    }
                } catch (PackageManager.NameNotFoundException e3) {
                    e = e3;
                    Log.e("SurveyUtils", "Exception while retrieving application information.", e);
                    str2 = "Unknown";
                    if (!TextUtils.isEmpty(context.getPackageName())) {
                    }
                    createBuilder = mvo.a.createBuilder();
                    if (!createBuilder.b.isMutable()) {
                    }
                    mnzVar = createBuilder.b;
                    str3.getClass();
                    ((mvo) mnzVar).g = str3;
                    if (!mnzVar.isMutable()) {
                    }
                    mnzVar2 = createBuilder.b;
                    str.getClass();
                    ((mvo) mnzVar2).f = str;
                    if (!mnzVar2.isMutable()) {
                    }
                    str2.getClass();
                    ((mvo) createBuilder.b).h = str2;
                    String str4 = Build.MODEL;
                    if (!createBuilder.b.isMutable()) {
                    }
                    str4.getClass();
                    ((mvo) createBuilder.b).b = str4;
                    String str5 = Build.VERSION.RELEASE;
                    if (!createBuilder.b.isMutable()) {
                    }
                    mnzVar3 = createBuilder.b;
                    str5.getClass();
                    ((mvo) mnzVar3).e = str5;
                    if (!mnzVar3.isMutable()) {
                    }
                    ((mvo) createBuilder.b).d = a.I(3);
                    mvo mvoVar = (mvo) createBuilder.m();
                    long seconds = TimeUnit.MILLISECONDS.toSeconds(DesugarTimeZone.getTimeZone(TimeZone.getDefault().getID()).getRawOffset());
                    createBuilder2 = mnj.a.createBuilder();
                    if (!createBuilder2.b.isMutable()) {
                    }
                    ((mnj) createBuilder2.b).b = seconds;
                    mnj mnjVar = (mnj) createBuilder2.m();
                    createBuilder3 = mvp.a.createBuilder();
                    if (!createBuilder3.b.isMutable()) {
                    }
                    mnzVar4 = createBuilder3.b;
                    mvp mvpVar = (mvp) mnzVar4;
                    mvoVar.getClass();
                    mvpVar.d = mvoVar;
                    mvpVar.b |= 2;
                    if (!mnzVar4.isMutable()) {
                    }
                    mvp mvpVar2 = (mvp) createBuilder3.b;
                    mnjVar.getClass();
                    mvpVar2.e = mnjVar;
                    mvpVar2.b |= 4;
                    mvp mvpVar3 = (mvp) createBuilder3.m();
                    createBuilder4 = mvq.a.createBuilder();
                    String g = g();
                    if (!createBuilder4.b.isMutable()) {
                    }
                    ((mvq) createBuilder4.b).c = g;
                    int a2 = a();
                    if (!createBuilder4.b.isMutable()) {
                    }
                    mnzVar5 = createBuilder4.b;
                    ((mvq) mnzVar5).e = a2;
                    if (!mnzVar5.isMutable()) {
                    }
                    mvq mvqVar = (mvq) createBuilder4.b;
                    mofVar = mvqVar.d;
                    if (!mofVar.c()) {
                    }
                    mvqVar.d.g(a.I(3));
                    if (!createBuilder4.b.isMutable()) {
                    }
                    ((mvq) createBuilder4.b).b = a.H(4);
                    mvq mvqVar2 = (mvq) createBuilder4.m();
                    createBuilder5 = mvr.a.createBuilder();
                    if (!createBuilder5.b.isMutable()) {
                    }
                    mnzVar6 = createBuilder5.b;
                    mvr mvrVar = (mvr) mnzVar6;
                    mvpVar3.getClass();
                    mvrVar.c = mvpVar3;
                    mvrVar.b |= 1;
                    if (!mnzVar6.isMutable()) {
                    }
                    mvr mvrVar2 = (mvr) createBuilder5.b;
                    mvqVar2.getClass();
                    mvrVar2.d = mvqVar2;
                    mvrVar2.b |= 2;
                    return (mvr) createBuilder5.m();
                }
                if (!TextUtils.isEmpty(context.getPackageName())) {
                    str3 = context.getPackageName();
                }
                createBuilder = mvo.a.createBuilder();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                mnzVar = createBuilder.b;
                str3.getClass();
                ((mvo) mnzVar).g = str3;
                if (!mnzVar.isMutable()) {
                    createBuilder.o();
                }
                mnzVar2 = createBuilder.b;
                str.getClass();
                ((mvo) mnzVar2).f = str;
                if (!mnzVar2.isMutable()) {
                    createBuilder.o();
                }
                str2.getClass();
                ((mvo) createBuilder.b).h = str2;
                String str42 = Build.MODEL;
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                str42.getClass();
                ((mvo) createBuilder.b).b = str42;
                String str52 = Build.VERSION.RELEASE;
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                mnzVar3 = createBuilder.b;
                str52.getClass();
                ((mvo) mnzVar3).e = str52;
                if (!mnzVar3.isMutable()) {
                    createBuilder.o();
                }
                ((mvo) createBuilder.b).d = a.I(3);
                mvo mvoVar2 = (mvo) createBuilder.m();
                long seconds2 = TimeUnit.MILLISECONDS.toSeconds(DesugarTimeZone.getTimeZone(TimeZone.getDefault().getID()).getRawOffset());
                createBuilder2 = mnj.a.createBuilder();
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                ((mnj) createBuilder2.b).b = seconds2;
                mnj mnjVar2 = (mnj) createBuilder2.m();
                createBuilder3 = mvp.a.createBuilder();
                if (!createBuilder3.b.isMutable()) {
                    createBuilder3.o();
                }
                mnzVar4 = createBuilder3.b;
                mvp mvpVar4 = (mvp) mnzVar4;
                mvoVar2.getClass();
                mvpVar4.d = mvoVar2;
                mvpVar4.b |= 2;
                if (!mnzVar4.isMutable()) {
                    createBuilder3.o();
                }
                mvp mvpVar22 = (mvp) createBuilder3.b;
                mnjVar2.getClass();
                mvpVar22.e = mnjVar2;
                mvpVar22.b |= 4;
                mvp mvpVar32 = (mvp) createBuilder3.m();
                createBuilder4 = mvq.a.createBuilder();
                String g2 = g();
                if (!createBuilder4.b.isMutable()) {
                    createBuilder4.o();
                }
                ((mvq) createBuilder4.b).c = g2;
                int a22 = a();
                if (!createBuilder4.b.isMutable()) {
                    createBuilder4.o();
                }
                mnzVar5 = createBuilder4.b;
                ((mvq) mnzVar5).e = a22;
                if (!mnzVar5.isMutable()) {
                    createBuilder4.o();
                }
                mvq mvqVar3 = (mvq) createBuilder4.b;
                mofVar = mvqVar3.d;
                if (!mofVar.c()) {
                    mvqVar3.d = mnz.mutableCopy(mofVar);
                }
                mvqVar3.d.g(a.I(3));
                if (!createBuilder4.b.isMutable()) {
                    createBuilder4.o();
                }
                ((mvq) createBuilder4.b).b = a.H(4);
                mvq mvqVar22 = (mvq) createBuilder4.m();
                createBuilder5 = mvr.a.createBuilder();
                if (!createBuilder5.b.isMutable()) {
                    createBuilder5.o();
                }
                mnzVar6 = createBuilder5.b;
                mvr mvrVar3 = (mvr) mnzVar6;
                mvpVar32.getClass();
                mvrVar3.c = mvpVar32;
                mvrVar3.b |= 1;
                if (!mnzVar6.isMutable()) {
                    createBuilder5.o();
                }
                mvr mvrVar22 = (mvr) createBuilder5.b;
                mvqVar22.getClass();
                mvrVar22.d = mvqVar22;
                mvrVar22.b |= 2;
                return (mvr) createBuilder5.m();
            }
        }
        str = "Unknown";
        str2 = str;
        if (!TextUtils.isEmpty(context.getPackageName())) {
        }
        createBuilder = mvo.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
        }
        mnzVar = createBuilder.b;
        str3.getClass();
        ((mvo) mnzVar).g = str3;
        if (!mnzVar.isMutable()) {
        }
        mnzVar2 = createBuilder.b;
        str.getClass();
        ((mvo) mnzVar2).f = str;
        if (!mnzVar2.isMutable()) {
        }
        str2.getClass();
        ((mvo) createBuilder.b).h = str2;
        String str422 = Build.MODEL;
        if (!createBuilder.b.isMutable()) {
        }
        str422.getClass();
        ((mvo) createBuilder.b).b = str422;
        String str522 = Build.VERSION.RELEASE;
        if (!createBuilder.b.isMutable()) {
        }
        mnzVar3 = createBuilder.b;
        str522.getClass();
        ((mvo) mnzVar3).e = str522;
        if (!mnzVar3.isMutable()) {
        }
        ((mvo) createBuilder.b).d = a.I(3);
        mvo mvoVar22 = (mvo) createBuilder.m();
        long seconds22 = TimeUnit.MILLISECONDS.toSeconds(DesugarTimeZone.getTimeZone(TimeZone.getDefault().getID()).getRawOffset());
        createBuilder2 = mnj.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
        }
        ((mnj) createBuilder2.b).b = seconds22;
        mnj mnjVar22 = (mnj) createBuilder2.m();
        createBuilder3 = mvp.a.createBuilder();
        if (!createBuilder3.b.isMutable()) {
        }
        mnzVar4 = createBuilder3.b;
        mvp mvpVar42 = (mvp) mnzVar4;
        mvoVar22.getClass();
        mvpVar42.d = mvoVar22;
        mvpVar42.b |= 2;
        if (!mnzVar4.isMutable()) {
        }
        mvp mvpVar222 = (mvp) createBuilder3.b;
        mnjVar22.getClass();
        mvpVar222.e = mnjVar22;
        mvpVar222.b |= 4;
        mvp mvpVar322 = (mvp) createBuilder3.m();
        createBuilder4 = mvq.a.createBuilder();
        String g22 = g();
        if (!createBuilder4.b.isMutable()) {
        }
        ((mvq) createBuilder4.b).c = g22;
        int a222 = a();
        if (!createBuilder4.b.isMutable()) {
        }
        mnzVar5 = createBuilder4.b;
        ((mvq) mnzVar5).e = a222;
        if (!mnzVar5.isMutable()) {
        }
        mvq mvqVar32 = (mvq) createBuilder4.b;
        mofVar = mvqVar32.d;
        if (!mofVar.c()) {
        }
        mvqVar32.d.g(a.I(3));
        if (!createBuilder4.b.isMutable()) {
        }
        ((mvq) createBuilder4.b).b = a.H(4);
        mvq mvqVar222 = (mvq) createBuilder4.m();
        createBuilder5 = mvr.a.createBuilder();
        if (!createBuilder5.b.isMutable()) {
        }
        mnzVar6 = createBuilder5.b;
        mvr mvrVar32 = (mvr) mnzVar6;
        mvpVar322.getClass();
        mvrVar32.c = mvpVar322;
        mvrVar32.b |= 1;
        if (!mnzVar6.isMutable()) {
        }
        mvr mvrVar222 = (mvr) createBuilder5.b;
        mvqVar222.getClass();
        mvrVar222.d = mvqVar222;
        mvrVar222.b |= 2;
        return (mvr) createBuilder5.m();
    }

    public static String e(PackageInfo packageInfo) {
        if (packageInfo.signatures != null && packageInfo.signatures.length > 0) {
            try {
                byte[] digest = MessageDigest.getInstance("SHA1").digest(packageInfo.signatures[0].toByteArray());
                if (digest == null) {
                    return null;
                }
                int length = digest.length;
                StringBuilder sb = new StringBuilder(length + length);
                for (byte b : digest) {
                    sb.append(String.format("%02x", Byte.valueOf(b)));
                }
                return sb.toString();
            } catch (NoSuchAlgorithmException e) {
                Log.e("SurveyUtils", "Can't find SHA1.", e);
            }
        }
        return null;
    }

    public static String f(String str) {
        if (!TextUtils.isEmpty(str) && Patterns.WEB_URL.matcher(knj.s(str)).matches()) {
            if (URLUtil.isHttpUrl(str) || URLUtil.isHttpsUrl(str)) {
                Uri parse = Uri.parse(str);
                try {
                    kgj kgjVar = kcr.c;
                    Context context = kcr.b;
                    kcr.b();
                    return new URI(parse.getScheme(), parse.getAuthority(), parse.getPath(), parse.getQuery(), null).toString();
                } catch (UnsupportedEncodingException | URISyntaxException e) {
                    Log.e("SurveyUtils", e.getMessage());
                }
            }
            Log.e("SurveyUtils", "Follow up URL is not http or https.");
            return "";
        }
        Log.e("SurveyUtils", "Follow up URL was empty or invalid.");
        return "";
    }

    public static String g() {
        kgj kgjVar = kcr.c;
        Context context = kcr.b;
        return "1.15.531108431";
    }

    public static void h(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static void i(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
    }

    public static boolean j(String str, String str2) {
        String[] split = TextUtils.split(str2, ",");
        int i = 0;
        while (true) {
            if (i >= split.length) {
                break;
            }
            split[i] = split[i].trim();
            i++;
        }
        for (String str3 : split) {
            if (TextUtils.equals(str3, str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean k(Context context) {
        return ((AccessibilityManager) context.getSystemService("accessibility")).isEnabled();
    }

    public static boolean l(mwn mwnVar) {
        mwo mwoVar = mwnVar.f;
        if (mwoVar == null) {
            mwoVar = mwo.a;
        }
        return mwoVar.b;
    }

    public static boolean m(Context context) {
        if ((context.getResources().getConfiguration().uiMode & 15) == 6) {
            return true;
        }
        return false;
    }

    public static boolean n(mwn mwnVar) {
        mxd mxdVar;
        if (mwnVar.g.size() <= 1) {
            mwt mwtVar = (mwt) mwnVar.g.get(0);
            int i = mwtVar.i;
            int J = mic.J(i);
            if (J != 0 && J == 3) {
                if (mwtVar.c == 4) {
                    mxdVar = (mxd) mwtVar.d;
                } else {
                    mxdVar = mxd.a;
                }
                mvl mvlVar = mxdVar.c;
                if (mvlVar == null) {
                    mvlVar = mvl.a;
                }
                for (mvk mvkVar : mvlVar.b) {
                    int C = dor.C(mvkVar.c);
                    if (C != 0 && C == 4) {
                        return true;
                    }
                }
                return false;
            }
            int J2 = mic.J(i);
            if (J2 != 0 && J2 == 5) {
                return false;
            }
        }
        return true;
    }
}
