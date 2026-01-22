package b3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
/* loaded from: classes.dex */
public final class g1 {

    /* renamed from: f  reason: collision with root package name */
    private static final Uri f5615f = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* renamed from: a  reason: collision with root package name */
    private final String f5616a;

    /* renamed from: b  reason: collision with root package name */
    private final String f5617b;

    /* renamed from: c  reason: collision with root package name */
    private final ComponentName f5618c;

    /* renamed from: d  reason: collision with root package name */
    private final int f5619d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f5620e;

    public g1(String str, String str2, int i10, boolean z9) {
        r.e(str);
        this.f5616a = str;
        r.e(str2);
        this.f5617b = str2;
        this.f5618c = null;
        this.f5619d = 4225;
        this.f5620e = z9;
    }

    public final ComponentName a() {
        return this.f5618c;
    }

    public final Intent b(Context context) {
        Bundle bundle;
        if (this.f5616a != null) {
            if (this.f5620e) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("serviceActionBundleKey", this.f5616a);
                try {
                    bundle = context.getContentResolver().call(f5615f, "serviceIntentCall", (String) null, bundle2);
                } catch (IllegalArgumentException e10) {
                    Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e10.toString()));
                    bundle = null;
                }
                r2 = bundle != null ? (Intent) bundle.getParcelable("serviceResponseIntentKey") : null;
                if (r2 == null) {
                    Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(this.f5616a)));
                }
            }
            return r2 == null ? new Intent(this.f5616a).setPackage(this.f5617b) : r2;
        }
        return new Intent().setComponent(this.f5618c);
    }

    public final String c() {
        return this.f5617b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g1) {
            g1 g1Var = (g1) obj;
            return q.a(this.f5616a, g1Var.f5616a) && q.a(this.f5617b, g1Var.f5617b) && q.a(this.f5618c, g1Var.f5618c) && this.f5620e == g1Var.f5620e;
        }
        return false;
    }

    public final int hashCode() {
        return q.b(this.f5616a, this.f5617b, this.f5618c, 4225, Boolean.valueOf(this.f5620e));
    }

    public final String toString() {
        String str = this.f5616a;
        if (str == null) {
            r.k(this.f5618c);
            return this.f5618c.flattenToString();
        }
        return str;
    }
}
