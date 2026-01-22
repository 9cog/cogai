package defpackage;

import android.view.DisplayCutout;
import j$.util.Objects;
/* compiled from: PG */
/* renamed from: vx  reason: default package */
/* loaded from: classes.dex */
public final class vx {
    public final DisplayCutout a;

    public vx(DisplayCutout displayCutout) {
        this.a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return Objects.equals(this.a, ((vx) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.a + "}";
    }
}
