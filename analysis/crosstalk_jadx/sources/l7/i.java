package l7;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.e;
import io.flutter.plugins.urllauncher.WebViewActivity;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import l7.a;
/* loaded from: classes.dex */
final class i implements a.c {

    /* renamed from: a  reason: collision with root package name */
    private final Context f11592a;

    /* renamed from: b  reason: collision with root package name */
    private final a f11593b;

    /* renamed from: c  reason: collision with root package name */
    private Activity f11594c;

    /* loaded from: classes.dex */
    interface a {
        String a(Intent intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(final Context context) {
        this(context, new a() { // from class: l7.h
            @Override // l7.i.a
            public final String a(Intent intent) {
                String j10;
                j10 = i.j(context, intent);
                return j10;
            }
        });
    }

    i(Context context, a aVar) {
        this.f11592a = context;
        this.f11593b = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0056 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean g(Map<String, String> map) {
        Iterator<String> it = map.keySet().iterator();
        while (true) {
            char c10 = 0;
            if (it.hasNext()) {
                String lowerCase = it.next().toLowerCase(Locale.US);
                lowerCase.hashCode();
                switch (lowerCase.hashCode()) {
                    case -1423461112:
                        if (lowerCase.equals("accept")) {
                            continue;
                            switch (c10) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                    break;
                                default:
                                    return true;
                            }
                        }
                        break;
                    case -1229727188:
                        if (lowerCase.equals("content-language")) {
                            c10 = 1;
                            continue;
                            switch (c10) {
                            }
                        }
                        break;
                    case 785670158:
                        if (lowerCase.equals("content-type")) {
                            c10 = 2;
                            continue;
                            switch (c10) {
                            }
                        }
                        break;
                    case 802785917:
                        if (lowerCase.equals("accept-language")) {
                            c10 = 3;
                            continue;
                            switch (c10) {
                            }
                        }
                        break;
                }
                c10 = 65535;
                continue;
                switch (c10) {
                }
            } else {
                return false;
            }
        }
    }

    private void h() {
        if (this.f11594c == null) {
            throw new a.b("NO_ACTIVITY", "Launching a URL requires a foreground activity.", null);
        }
    }

    private static Bundle i(Map<String, String> map) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            bundle.putString(str, map.get(str));
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String j(Context context, Intent intent) {
        ComponentName resolveActivity = intent.resolveActivity(context.getPackageManager());
        if (resolveActivity == null) {
            return null;
        }
        return resolveActivity.toShortString();
    }

    private static boolean k(Context context, Uri uri, Bundle bundle, a.C0177a c0177a) {
        androidx.browser.customtabs.e b10 = new e.d().m(c0177a.b().booleanValue()).b();
        b10.f1575a.putExtra("com.android.browser.headers", bundle);
        try {
            b10.b(context, uri);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    @Override // l7.a.c
    public Boolean a(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        String a10 = this.f11593b.a(intent);
        return a10 == null ? Boolean.FALSE : Boolean.valueOf(!"{com.android.fallback/com.android.fallback.Fallback}".equals(a10));
    }

    @Override // l7.a.c
    public Boolean b(String str, Boolean bool, a.e eVar, a.C0177a c0177a) {
        h();
        Bundle i10 = i(eVar.d());
        if (bool.booleanValue() && !g(eVar.d())) {
            if (k(this.f11594c, Uri.parse(str), i10, c0177a)) {
                return Boolean.TRUE;
            }
        }
        try {
            this.f11594c.startActivity(WebViewActivity.a(this.f11594c, str, eVar.c().booleanValue(), eVar.b().booleanValue(), i10));
            return Boolean.TRUE;
        } catch (ActivityNotFoundException unused) {
            return Boolean.FALSE;
        }
    }

    @Override // l7.a.c
    public Boolean c() {
        return Boolean.valueOf(androidx.browser.customtabs.c.c(this.f11592a, Collections.emptyList()) != null);
    }

    @Override // l7.a.c
    public void d() {
        this.f11592a.sendBroadcast(new Intent("close action"));
    }

    @Override // l7.a.c
    public Boolean e(String str, Map<String, String> map) {
        h();
        try {
            this.f11594c.startActivity(new Intent("android.intent.action.VIEW").setData(Uri.parse(str)).putExtra("com.android.browser.headers", i(map)));
            return Boolean.TRUE;
        } catch (ActivityNotFoundException unused) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(Activity activity) {
        this.f11594c = activity;
    }
}
