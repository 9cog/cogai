package androidx.browser.customtabs;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.browser.customtabs.a;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final Intent f1575a;

    /* renamed from: b  reason: collision with root package name */
    public final Bundle f1576b;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {
        static ActivityOptions a() {
            ActivityOptions makeBasic;
            makeBasic = ActivityOptions.makeBasic();
            return makeBasic;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {
        static String a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {
        static void a(ActivityOptions activityOptions, boolean z9) {
            activityOptions.setShareIdentityEnabled(z9);
        }
    }

    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: c  reason: collision with root package name */
        private ArrayList<Bundle> f1579c;

        /* renamed from: d  reason: collision with root package name */
        private ActivityOptions f1580d;

        /* renamed from: e  reason: collision with root package name */
        private ArrayList<Bundle> f1581e;

        /* renamed from: f  reason: collision with root package name */
        private SparseArray<Bundle> f1582f;

        /* renamed from: g  reason: collision with root package name */
        private Bundle f1583g;

        /* renamed from: j  reason: collision with root package name */
        private boolean f1586j;

        /* renamed from: a  reason: collision with root package name */
        private final Intent f1577a = new Intent("android.intent.action.VIEW");

        /* renamed from: b  reason: collision with root package name */
        private final a.C0016a f1578b = new a.C0016a();

        /* renamed from: h  reason: collision with root package name */
        private int f1584h = 0;

        /* renamed from: i  reason: collision with root package name */
        private boolean f1585i = true;

        public d() {
        }

        public d(j jVar) {
            if (jVar != null) {
                i(jVar);
            }
        }

        private void d() {
            String a10 = b.a();
            if (TextUtils.isEmpty(a10)) {
                return;
            }
            Bundle bundleExtra = this.f1577a.hasExtra("com.android.browser.headers") ? this.f1577a.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (bundleExtra.containsKey("Accept-Language")) {
                return;
            }
            bundleExtra.putString("Accept-Language", a10);
            this.f1577a.putExtra("com.android.browser.headers", bundleExtra);
        }

        private void j(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.f1577a.putExtras(bundle);
        }

        private void k() {
            if (this.f1580d == null) {
                this.f1580d = a.a();
            }
            c.a(this.f1580d, this.f1586j);
        }

        public d a(String str, PendingIntent pendingIntent) {
            if (this.f1579c == null) {
                this.f1579c = new ArrayList<>();
            }
            Bundle bundle = new Bundle();
            bundle.putString("android.support.customtabs.customaction.MENU_ITEM_TITLE", str);
            bundle.putParcelable("android.support.customtabs.customaction.PENDING_INTENT", pendingIntent);
            this.f1579c.add(bundle);
            return this;
        }

        public e b() {
            if (!this.f1577a.hasExtra("android.support.customtabs.extra.SESSION")) {
                j(null, null);
            }
            ArrayList<Bundle> arrayList = this.f1579c;
            if (arrayList != null) {
                this.f1577a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<Bundle> arrayList2 = this.f1581e;
            if (arrayList2 != null) {
                this.f1577a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f1577a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f1585i);
            this.f1577a.putExtras(this.f1578b.a().a());
            Bundle bundle = this.f1583g;
            if (bundle != null) {
                this.f1577a.putExtras(bundle);
            }
            if (this.f1582f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f1582f);
                this.f1577a.putExtras(bundle2);
            }
            this.f1577a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f1584h);
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 24) {
                d();
            }
            if (i10 >= 34) {
                k();
            }
            ActivityOptions activityOptions = this.f1580d;
            return new e(this.f1577a, activityOptions != null ? activityOptions.toBundle() : null);
        }

        public d c(Bitmap bitmap, String str, PendingIntent pendingIntent, boolean z9) {
            Bundle bundle = new Bundle();
            bundle.putInt("android.support.customtabs.customaction.ID", 0);
            bundle.putParcelable("android.support.customtabs.customaction.ICON", bitmap);
            bundle.putString("android.support.customtabs.customaction.DESCRIPTION", str);
            bundle.putParcelable("android.support.customtabs.customaction.PENDING_INTENT", pendingIntent);
            this.f1577a.putExtra("android.support.customtabs.extra.ACTION_BUTTON_BUNDLE", bundle);
            this.f1577a.putExtra("android.support.customtabs.extra.TINT_ACTION_BUTTON", z9);
            return this;
        }

        public d e(androidx.browser.customtabs.a aVar) {
            this.f1583g = aVar.a();
            return this;
        }

        public d f(Context context, int i10, int i11) {
            this.f1577a.putExtra("android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE", androidx.core.app.g.a(context, i10, i11).b());
            return this;
        }

        public d g(boolean z9) {
            this.f1585i = z9;
            return this;
        }

        public d h(RemoteViews remoteViews, int[] iArr, PendingIntent pendingIntent) {
            this.f1577a.putExtra("android.support.customtabs.extra.EXTRA_REMOTEVIEWS", remoteViews);
            this.f1577a.putExtra("android.support.customtabs.extra.EXTRA_REMOTEVIEWS_VIEW_IDS", iArr);
            this.f1577a.putExtra("android.support.customtabs.extra.EXTRA_REMOTEVIEWS_PENDINGINTENT", pendingIntent);
            return this;
        }

        public d i(j jVar) {
            this.f1577a.setPackage(jVar.f().getPackageName());
            j(jVar.e(), jVar.g());
            return this;
        }

        public d l(int i10) {
            if (i10 < 0 || i10 > 2) {
                throw new IllegalArgumentException("Invalid value for the shareState argument");
            }
            this.f1584h = i10;
            if (i10 == 1) {
                this.f1577a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
            } else if (i10 == 2) {
                this.f1577a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
            } else {
                this.f1577a.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
            }
            return this;
        }

        public d m(boolean z9) {
            this.f1577a.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", z9 ? 1 : 0);
            return this;
        }

        public d n(Context context, int i10, int i11) {
            this.f1580d = ActivityOptions.makeCustomAnimation(context, i10, i11);
            return this;
        }

        public d o(boolean z9) {
            this.f1577a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", z9);
            return this;
        }
    }

    e(Intent intent, Bundle bundle) {
        this.f1575a = intent;
        this.f1576b = bundle;
    }

    public static int a() {
        return 5;
    }

    public static Intent c(Intent intent) {
        if (intent == null) {
            intent = new Intent("android.intent.action.VIEW");
        }
        intent.addFlags(268435456);
        intent.putExtra("android.support.customtabs.extra.user_opt_out", true);
        return intent;
    }

    public void b(Context context, Uri uri) {
        this.f1575a.setData(uri);
        androidx.core.content.a.n(context, this.f1575a, this.f1576b);
    }
}
