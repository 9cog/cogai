package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
/* compiled from: PG */
/* renamed from: kbx  reason: default package */
/* loaded from: classes.dex */
public abstract class kbx extends kby {
    /* JADX INFO: Access modifiers changed from: protected */
    public kbx(Context context, String str) {
        super(context, str);
    }

    protected abstract byte[] b();

    public final kbb c() {
        return new kbb(Uri.parse(a()), this.b, b());
    }

    public final void d() {
        String str;
        this.b.add(new kba("User-Agent", kby.a));
        long j = kcu.a;
        Context context = this.c;
        try {
            str = kcu.e(context.getPackageManager().getPackageInfo(context.getPackageName(), 64));
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("SurveyUtils", "Package not found.", e);
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            this.b.add(new kba("X-Android-Cert", str));
        }
        String packageName = this.c.getPackageName();
        if (!TextUtils.isEmpty(packageName)) {
            this.b.add(new kba("X-Android-Package", packageName));
        }
        if (!TextUtils.isEmpty("")) {
            this.b.add(new kba("Cookie", ""));
        }
        if (!TextUtils.isEmpty(this.d)) {
            this.b.add(new kba("X-Goog-Api-Key", this.d));
        }
        this.b.add(new kba("Content-Type", "application/x-protobuf"));
    }
}
