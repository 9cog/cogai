package defpackage;

import android.text.Spannable;
/* compiled from: PG */
/* renamed from: fjb  reason: default package */
/* loaded from: classes.dex */
public final class fjb {
    public final fje a;
    public final String b;
    public final boolean c;
    public final ehc d;
    public final boolean e;
    private final fjd f;
    private final String g;
    private final String h;
    private final Spannable i;
    private final int j;

    public /* synthetic */ fjb(fjd fjdVar, String str, String str2, Spannable spannable, fje fjeVar, int i, String str3, boolean z, ehc ehcVar, int i2) {
        boolean z2;
        ogo.e(fjdVar, "switch");
        ogo.e(str, "title");
        ogo.e(str2, "subtitle");
        ogo.e(fjeVar, "owner");
        ogo.e(str3, "key");
        ogo.e(ehcVar, "loggingFeatureId");
        this.f = fjdVar;
        this.g = str;
        this.h = str2;
        this.i = (i2 & 8) != 0 ? null : spannable;
        this.a = fjeVar;
        this.j = i;
        this.b = str3;
        this.c = z;
        this.d = ehcVar;
        if ((i2 & 512) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fjb)) {
            return false;
        }
        fjb fjbVar = (fjb) obj;
        if (this.f == fjbVar.f && ogo.i(this.g, fjbVar.g) && ogo.i(this.h, fjbVar.h) && ogo.i(this.i, fjbVar.i) && this.a == fjbVar.a && this.j == fjbVar.j && ogo.i(this.b, fjbVar.b) && this.c == fjbVar.c && this.d == fjbVar.d && this.e == fjbVar.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (((this.f.hashCode() * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
        Spannable spannable = this.i;
        if (spannable == null) {
            hashCode = 0;
        } else {
            hashCode = spannable.hashCode();
        }
        return (((((((((((((hashCode2 * 31) + hashCode) * 31) + this.a.hashCode()) * 31) + this.j) * 31) + this.b.hashCode()) * 31) + a.g(this.c)) * 31) + this.d.hashCode()) * 31) + a.g(this.e);
    }

    public final String toString() {
        return "SettingsConfig(switch=" + this.f + ", title=" + this.g + ", subtitle=" + this.h + ", spannableSubtitle=" + ((Object) this.i) + ", owner=" + this.a + ", drawable=" + this.j + ", key=" + this.b + ", isEnabled=" + this.c + ", loggingFeatureId=" + this.d + ", default=" + this.e + ")";
    }
}
