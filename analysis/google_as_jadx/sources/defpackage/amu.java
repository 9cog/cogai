package defpackage;

import android.graphics.Color;
/* compiled from: PG */
/* renamed from: amu  reason: default package */
/* loaded from: classes.dex */
public final class amu extends amw {
    private final int b;

    public amu(int i) {
        this.b = i;
        if (Color.alpha(i) == 255) {
            return;
        }
        throw new IllegalArgumentException("Background color must be opaque");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof amu) && this.b == ((amu) obj).b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        return "ColorBackground{color:" + Integer.toHexString(this.b) + '}';
    }
}
