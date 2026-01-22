package defpackage;
/* compiled from: PG */
/* renamed from: kyr  reason: default package */
/* loaded from: classes.dex */
public final class kyr extends kyt {
    final kyt a;
    final kyt b;

    public kyr(kyt kytVar, kyt kytVar2) {
        this.a = kytVar;
        this.b = kytVar2;
    }

    @Override // defpackage.kyt
    public final boolean b(char c) {
        if (!this.a.b(c) && !this.b.b(c)) {
            return false;
        }
        return true;
    }

    public final String toString() {
        kyt kytVar = this.b;
        String obj = this.a.toString();
        String obj2 = kytVar.toString();
        return "CharMatcher.or(" + obj + ", " + obj2 + ")";
    }
}
