package defpackage;
/* compiled from: PG */
/* renamed from: kyn  reason: default package */
/* loaded from: classes.dex */
public final class kyn extends kyl {
    private final char a;

    public kyn(char c) {
        this.a = c;
    }

    @Override // defpackage.kyt
    public final boolean b(char c) {
        if (c == this.a) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String e = kyt.e(this.a);
        return "CharMatcher.is('" + e + "')";
    }
}
