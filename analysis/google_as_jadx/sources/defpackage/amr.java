package defpackage;
/* compiled from: PG */
/* renamed from: amr  reason: default package */
/* loaded from: classes.dex */
public final class amr extends ams {
    public amr(int i, int i2) {
        super(i, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof amr) {
            amr amrVar = (amr) obj;
            if (this.b == amrVar.b && this.c == amrVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b * 31) + this.c;
    }
}
