package defpackage;
/* compiled from: PG */
/* renamed from: htb  reason: default package */
/* loaded from: classes.dex */
public final class htb {
    public final int a;
    public final int b;

    public htb() {
        throw null;
    }

    public static htb a(int i, int i2) {
        if (i >= 0 && i <= 10000 && i2 >= 0 && i2 <= 10000) {
            return new htb(i, i2);
        }
        ((lpe) ((lpe) hte.a.g()).j("com/google/android/libraries/gaze/GazeEstimator$Margin", "create", 203, "GazeEstimator.java")).x("A tolerance margin must be between 0 and 10_000 pixels. Applying the default value %s, %s instead.", 100, 100);
        return new htb(100, 100);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof htb) {
            htb htbVar = (htb) obj;
            if (this.a == htbVar.a && this.b == htbVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b ^ ((this.a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "Margin{horizontalPx=" + this.a + ", verticalPx=" + this.b + "}";
    }

    public htb(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
