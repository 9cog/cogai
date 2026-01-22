package defpackage;

import j$.time.Instant;
import j$.util.Objects;
/* compiled from: PG */
/* renamed from: erf  reason: default package */
/* loaded from: classes.dex */
public final class erf {
    public final String a;
    public final int b;
    private final String c;
    private final int d;
    private final Instant e;

    public erf(String str, String str2, int i, int i2, Instant instant) {
        ogo.e(str, "packageName");
        ogo.e(str2, "className");
        ogo.e(instant, "installationTime");
        this.a = str;
        this.c = str2;
        this.b = i;
        this.d = i2;
        this.e = instant;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof erf)) {
            return false;
        }
        erf erfVar = (erf) obj;
        if (!ogo.i(erfVar.a, this.a) || !ogo.i(erfVar.c, this.c) || erfVar.b != this.b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.c, Integer.valueOf(this.b));
    }

    public final String toString() {
        return "InstalledWidget(packageName=" + this.a + ", className=" + this.c + ", userId=" + this.b + ", widgetCategory=" + this.d + ", installationTime=" + this.e + ")";
    }
}
