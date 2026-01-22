package defpackage;

import android.hardware.display.DisplayManager;
/* compiled from: PG */
/* renamed from: din  reason: default package */
/* loaded from: classes.dex */
public final class din {
    public final DisplayManager a;
    public final dil b;
    public final int c;
    public final int d;

    public din() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof din) {
            din dinVar = (din) obj;
            if (this.a.equals(dinVar.a) && this.b.equals(dinVar.b) && this.c == dinVar.c && this.d == dinVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c) * 1000003);
    }

    public final String toString() {
        dil dilVar = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(dilVar);
        return "DisplayInfo{displayManager=" + valueOf + ", captionsDisplayChangeListener=" + valueOf2 + ", displayId=" + this.c + ", nextDisplayId=" + this.d + "}";
    }

    public din(DisplayManager displayManager, dil dilVar, int i, int i2) {
        this.a = displayManager;
        this.b = dilVar;
        this.c = i;
        this.d = i2;
    }
}
