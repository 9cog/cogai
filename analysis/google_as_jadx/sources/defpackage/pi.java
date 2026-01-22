package defpackage;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
/* compiled from: PG */
/* renamed from: pi  reason: default package */
/* loaded from: classes.dex */
public final class pi {
    public Bundle a;
    private ActivityOptions d;
    private final Intent c = new Intent("android.intent.action.VIEW");
    public final ndp b = new ndp();

    public final csx a() {
        String str;
        Bundle bundle;
        Bundle bundle2 = null;
        if (!this.c.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle3 = new Bundle();
            bundle3.putBinder("android.support.customtabs.extra.SESSION", null);
            this.c.putExtras(bundle3);
        }
        this.c.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
        this.c.putExtras(this.b.h().E());
        Bundle bundle4 = this.a;
        if (bundle4 != null) {
            this.c.putExtras(bundle4);
        }
        this.c.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
        LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
        if (adjustedDefault.size() > 0) {
            str = adjustedDefault.get(0).toLanguageTag();
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            if (this.c.hasExtra("com.android.browser.headers")) {
                bundle = this.c.getBundleExtra("com.android.browser.headers");
            } else {
                bundle = new Bundle();
            }
            if (!bundle.containsKey("Accept-Language")) {
                bundle.putString("Accept-Language", str);
                this.c.putExtra("com.android.browser.headers", bundle);
            }
        }
        if (this.d == null) {
            this.d = ActivityOptions.makeBasic();
        }
        this.d.setShareIdentityEnabled(false);
        ActivityOptions activityOptions = this.d;
        if (activityOptions != null) {
            bundle2 = activityOptions.toBundle();
        }
        return new csx(this.c, bundle2);
    }
}
