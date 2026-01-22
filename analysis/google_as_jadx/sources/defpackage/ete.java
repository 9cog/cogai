package defpackage;
/* compiled from: PG */
/* renamed from: ete  reason: default package */
/* loaded from: classes.dex */
public final class ete {
    public final Integer a;
    public final String b;
    public final String c;
    public final int d;
    public final evf e;
    public final int f;

    public ete() {
        this((String) null, (String) null, 0, (evf) null, 0, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ete)) {
            return false;
        }
        ete eteVar = (ete) obj;
        if (ogo.i(this.a, eteVar.a) && ogo.i(this.b, eteVar.b) && ogo.i(this.c, eteVar.c) && this.d == eteVar.d && ogo.i(this.e, eteVar.e) && this.f == eteVar.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        Integer num = this.a;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int hashCode2 = (hashCode * 31) + this.b.hashCode();
        return (((((((hashCode2 * 31) + this.c.hashCode()) * 31) + this.d) * 31) + this.e.hashCode()) * 31) + this.f;
    }

    public final String toString() {
        return "EchoAppTargetEntity(id=" + this.a + ", packageName=" + this.b + ", className=" + this.c + ", userId=" + this.d + ", shortcutInfo=" + this.e + ", appTargetType=" + this.f + ")";
    }

    public ete(Integer num, String str, String str2, int i, evf evfVar, int i2) {
        ogo.e(str, "packageName");
        ogo.e(str2, "className");
        ogo.e(evfVar, "shortcutInfo");
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = evfVar;
        this.f = i2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ ete(String str, String str2, int i, evf evfVar, int i2, int i3) {
        this((Integer) null, r1 != 0 ? "" : str, r0 != 0 ? "" : str2, r6, r7, (i3 & 32) != 0 ? -1 : i2);
        evf evfVar2 = (i3 & 16) != 0 ? new evf((String) null, (String) null, (String) null, 15) : evfVar;
        int i4 = i3 & 4;
        int i5 = i3 & 2;
        int i6 = (i3 & 8) != 0 ? 0 : i;
    }
}
