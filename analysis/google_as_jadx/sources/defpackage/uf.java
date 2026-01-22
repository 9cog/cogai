package defpackage;

import android.content.res.Resources;
import j$.util.Objects;
/* compiled from: PG */
/* renamed from: uf  reason: default package */
/* loaded from: classes.dex */
public final class uf {
    public final Resources a;
    public final Resources.Theme b;

    public uf(Resources resources, Resources.Theme theme) {
        this.a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            uf ufVar = (uf) obj;
            if (this.a.equals(ufVar.a) && Objects.equals(this.b, ufVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
