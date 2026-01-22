package defpackage;
/* compiled from: PG */
/* renamed from: evf  reason: default package */
/* loaded from: classes.dex */
public final class evf {
    public final Integer a;
    public final String b;
    public final String c;
    public final String d;

    public evf() {
        this((String) null, (String) null, (String) null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof evf)) {
            return false;
        }
        evf evfVar = (evf) obj;
        if (ogo.i(this.a, evfVar.a) && ogo.i(this.b, evfVar.b) && ogo.i(this.c, evfVar.c) && ogo.i(this.d, evfVar.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        Integer num = this.a;
        int i = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        String str = this.b;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i2 = hashCode * 31;
        String str2 = this.c;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i3 = (((i2 + hashCode2) * 31) + hashCode3) * 31;
        String str3 = this.d;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return i3 + i;
    }

    public final String toString() {
        return "ShortcutMetadataEntity(id=" + this.a + ", shortcutId=" + this.b + ", componentName=" + this.c + ", shortLabel=" + this.d + ")";
    }

    public evf(Integer num, String str, String str2, String str3) {
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public /* synthetic */ evf(String str, String str2, String str3, int i) {
        this((Integer) null, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
    }
}
