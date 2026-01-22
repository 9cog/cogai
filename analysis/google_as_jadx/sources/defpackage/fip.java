package defpackage;

import android.graphics.drawable.Drawable;
/* compiled from: PG */
/* renamed from: fip  reason: default package */
/* loaded from: classes.dex */
public final class fip {
    public final CharSequence a;
    public final String b;
    public final String c;
    public final int d;
    public final Drawable e;
    public boolean f;

    public fip(CharSequence charSequence, String str, String str2, int i, Drawable drawable, boolean z) {
        ogo.e(charSequence, "labelRes");
        ogo.e(str, "packageName");
        ogo.e(str2, "className");
        this.a = charSequence;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = drawable;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!ogo.i(cls2, cls)) {
            return false;
        }
        ogo.c(obj, "null cannot be cast to non-null type com.google.android.apps.miphone.aiai.echo.settings.ui.helpers.DataItem");
        fip fipVar = (fip) obj;
        if (ogo.i(this.b, fipVar.b) && this.d == fipVar.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.d;
    }

    public final String toString() {
        boolean z = this.f;
        return "DataItem(labelRes=" + ((Object) this.a) + ", packageName=" + this.b + ", className=" + this.c + ", userId=" + this.d + ", iconRes=" + this.e + ", isChecked=" + z + ")";
    }
}
