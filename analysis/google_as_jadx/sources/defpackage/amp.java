package defpackage;
/* compiled from: PG */
/* renamed from: amp  reason: default package */
/* loaded from: classes.dex */
public final class amp extends ams {
    private final amo d;
    private final boolean e;

    public amp(int i, int i2, amo amoVar, boolean z) {
        super(i, i2);
        this.d = amoVar;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof amp) {
            amp ampVar = (amp) obj;
            if (this.b == ampVar.b && this.c == ampVar.c && ogo.i(this.d, ampVar.d) && this.e == ampVar.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.b * 31) + this.c) * 31) + this.d.hashCode()) * 31) + a.g(this.e);
    }

    @Override // defpackage.ams
    public final String toString() {
        return "amp{width=" + this.b + ", color=" + this.c + ", primaryContainerDragRange=" + this.d + ", isDraggingToFullscreenAllowed=" + this.e + '}';
    }
}
