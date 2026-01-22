package p;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.e;
import androidx.browser.customtabs.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p.a;
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final Uri f12384a;

    /* renamed from: c  reason: collision with root package name */
    private List<String> f12386c;

    /* renamed from: d  reason: collision with root package name */
    private Bundle f12387d;

    /* renamed from: b  reason: collision with root package name */
    private final e.d f12385b = new e.d();

    /* renamed from: e  reason: collision with root package name */
    private a f12388e = new a.C0188a();

    /* renamed from: f  reason: collision with root package name */
    private int f12389f = 0;

    public c(Uri uri) {
        this.f12384a = uri;
    }

    public b a(j jVar) {
        if (jVar != null) {
            this.f12385b.i(jVar);
            Intent intent = this.f12385b.b().f1575a;
            intent.setData(this.f12384a);
            intent.putExtra("android.support.customtabs.extra.LAUNCH_AS_TRUSTED_WEB_ACTIVITY", true);
            if (this.f12386c != null) {
                intent.putExtra("android.support.customtabs.extra.ADDITIONAL_TRUSTED_ORIGINS", new ArrayList(this.f12386c));
            }
            Bundle bundle = this.f12387d;
            if (bundle != null) {
                intent.putExtra("androidx.browser.trusted.EXTRA_SPLASH_SCREEN_PARAMS", bundle);
            }
            List emptyList = Collections.emptyList();
            intent.putExtra("androidx.browser.trusted.extra.DISPLAY_MODE", this.f12388e.a());
            intent.putExtra("androidx.browser.trusted.extra.SCREEN_ORIENTATION", this.f12389f);
            return new b(intent, emptyList);
        }
        throw new NullPointerException("CustomTabsSession is required for launching a TWA");
    }

    public c b(List<String> list) {
        this.f12386c = list;
        return this;
    }

    public c c(androidx.browser.customtabs.a aVar) {
        this.f12385b.e(aVar);
        return this;
    }

    public c d(a aVar) {
        this.f12388e = aVar;
        return this;
    }

    public c e(int i10) {
        this.f12389f = i10;
        return this;
    }
}
