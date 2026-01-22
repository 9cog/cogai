package defpackage;
/* compiled from: PG */
/* renamed from: iku  reason: default package */
/* loaded from: classes.dex */
public final class iku extends imh {
    public final imf a;
    private final boolean b;
    private volatile transient String c;

    public iku(imf imfVar, boolean z) {
        this.a = imfVar;
        this.b = z;
    }

    @Override // defpackage.imh
    public final imf a() {
        return this.a;
    }

    @Override // defpackage.imh
    public final boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof imh) {
            imh imhVar = (imh) obj;
            if (this.a.equals(imhVar.a()) && this.b == imhVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.a.hashCode() ^ 1000003;
        if (true != this.b) {
            i = 1237;
        } else {
            i = 1231;
        }
        return i ^ (hashCode * 1000003);
    }

    @Override // defpackage.imh
    public final String toString() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    String obj = this.a.toString();
                    String str = "fg";
                    if (true != this.b) {
                        str = "bg";
                    }
                    this.c = "{" + obj + ", " + str + "}";
                    if (this.c == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.c;
    }
}
