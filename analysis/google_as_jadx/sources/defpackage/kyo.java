package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kyo  reason: default package */
/* loaded from: classes.dex */
public final class kyo extends kyl {
    private final char a;
    private final char b;

    public kyo(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // defpackage.kyt
    public final boolean b(char c) {
        if (c != this.a && c != this.b) {
            return false;
        }
        return true;
    }

    public final String toString() {
        String e = kyt.e(this.a);
        String e2 = kyt.e(this.b);
        return "CharMatcher.anyOf(\"" + e + e2 + "\")";
    }
}
