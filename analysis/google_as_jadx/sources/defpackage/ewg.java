package defpackage;
/* compiled from: PG */
/* renamed from: ewg  reason: default package */
/* loaded from: classes.dex */
public final class ewg {
    private final int a;
    private final int b;

    public ewg(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ewg)) {
            return false;
        }
        ewg ewgVar = (ewg) obj;
        if (this.a == ewgVar.a && this.b == ewgVar.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return "Coordinates(xCoordinate=" + this.a + ", yCoordinate=" + this.b + ")";
    }
}
