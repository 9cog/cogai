package defpackage;
/* compiled from: PG */
/* renamed from: fas  reason: default package */
/* loaded from: classes.dex */
public final class fas {
    public final bgf a;
    public final String b;

    public fas(bgf bgfVar, String str) {
        ogo.e(bgfVar, "source");
        ogo.e(str, "uiSurface");
        this.a = bgfVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fas)) {
            return false;
        }
        fas fasVar = (fas) obj;
        if (this.a == fasVar.a && ogo.i(this.b, fasVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "SourceKey(source=" + this.a + ", uiSurface=" + this.b + ")";
    }
}
