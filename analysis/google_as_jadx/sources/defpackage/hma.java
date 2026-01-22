package defpackage;

import android.content.ComponentName;
import android.net.Uri;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: hma  reason: default package */
/* loaded from: classes.dex */
public final class hma {
    public static final Uri a = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();
    public final String b;
    public final String c;
    public final int d;
    public final boolean e;
    private final ComponentName f;

    public hma(String str, boolean z) {
        grx.m(str);
        this.b = str;
        grx.m("com.google.android.gms");
        this.c = "com.google.android.gms";
        this.f = null;
        this.d = 4225;
        this.e = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hma)) {
            return false;
        }
        hma hmaVar = (hma) obj;
        if (a.m(this.b, hmaVar.b) && a.m(this.c, hmaVar.c)) {
            ComponentName componentName = hmaVar.f;
            if (a.m(null, null)) {
                int i = hmaVar.d;
                boolean z = hmaVar.e;
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, this.c, null, 4225, false});
    }

    public final String toString() {
        return this.b;
    }
}
