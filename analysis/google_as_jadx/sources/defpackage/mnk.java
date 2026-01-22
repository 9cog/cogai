package defpackage;
/* compiled from: PG */
/* renamed from: mnk  reason: default package */
/* loaded from: classes.dex */
final class mnk {
    private final Object a;
    private final int b;

    public mnk(Object obj, int i) {
        this.a = obj;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mnk)) {
            return false;
        }
        mnk mnkVar = (mnk) obj;
        if (this.a != mnkVar.a || this.b != mnkVar.b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.a) * 65535) + this.b;
    }
}
