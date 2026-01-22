package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.util.DisplayMetrics;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: hty  reason: default package */
/* loaded from: classes.dex */
public final class hty {
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final htx e;

    public hty() {
        throw null;
    }

    public static hty a(Context context) {
        String upperCase;
        htx htxVar;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (b(context.getResources().getConfiguration())) {
            upperCase = "PIPIT_UNFOLDED";
        } else {
            upperCase = Build.DEVICE.toUpperCase(Locale.ENGLISH);
        }
        try {
            htx htxVar2 = htx.ROBOLECTRIC;
            htxVar = (htx) Enum.valueOf(htx.class, upperCase);
        } catch (IllegalArgumentException unused) {
            htxVar = htx.DEFAULT;
        }
        return new hty(displayMetrics.widthPixels, displayMetrics.heightPixels, displayMetrics.xdpi, displayMetrics.ydpi, htxVar);
    }

    public static boolean b(Configuration configuration) {
        float f = configuration.screenWidthDp;
        float f2 = configuration.screenHeightDp;
        if (Build.DEVICE.equals("pipit") && Math.min(f, f2) / Math.max(f, f2) > 0.75f) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hty) {
            hty htyVar = (hty) obj;
            if (this.a == htyVar.a && this.b == htyVar.b) {
                if (Float.floatToIntBits(this.c) == Float.floatToIntBits(htyVar.c)) {
                    if (Float.floatToIntBits(this.d) == Float.floatToIntBits(htyVar.d) && this.e.equals(htyVar.e)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int floatToIntBits = ((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ Float.floatToIntBits(this.c);
        return this.e.hashCode() ^ (((floatToIntBits * 1000003) ^ Float.floatToIntBits(this.d)) * 1000003);
    }

    public final String toString() {
        String obj = this.e.toString();
        return "DisplayInfo{widthPx=" + this.a + ", heightPx=" + this.b + ", xdpi=" + this.c + ", ydpi=" + this.d + ", cameraPosition=" + obj + "}";
    }

    public hty(int i, int i2, float f, float f2, htx htxVar) {
        this.a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
        if (htxVar == null) {
            throw new NullPointerException("Null cameraPosition");
        }
        this.e = htxVar;
    }
}
