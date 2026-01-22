package defpackage;
/* compiled from: PG */
/* renamed from: kym  reason: default package */
/* loaded from: classes.dex */
public final class kym extends kyl {
    private final char a;
    private final char b;

    public kym(char c, char c2) {
        boolean z;
        if (c2 >= c) {
            z = true;
        } else {
            z = false;
        }
        hgz.aa(z);
        this.a = c;
        this.b = c2;
    }

    @Override // defpackage.kyt
    public final boolean b(char c) {
        if (this.a <= c && c <= this.b) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String e = kyt.e(this.a);
        String e2 = kyt.e(this.b);
        return "CharMatcher.inRange('" + e + "', '" + e2 + "')";
    }
}
