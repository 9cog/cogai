package defpackage;

import java.math.RoundingMode;
/* compiled from: PG */
/* renamed from: ltu  reason: default package */
/* loaded from: classes.dex */
final class ltu extends ltw {
    private final ltw a;
    private final String b = "\n";

    public ltu(ltw ltwVar) {
        this.a = ltwVar;
        hgz.ad(true, "Cannot add a separator after every %s chars", 64);
    }

    @Override // defpackage.ltw
    public final int a(byte[] bArr, CharSequence charSequence) {
        StringBuilder sb = new StringBuilder(charSequence.length());
        for (int i = 0; i < charSequence.length(); i++) {
            char charAt = charSequence.charAt(i);
            if (this.b.indexOf(charAt) < 0) {
                sb.append(charAt);
            }
        }
        return this.a.a(bArr, sb);
    }

    @Override // defpackage.ltw
    public final void b(Appendable appendable, byte[] bArr, int i) {
        hgz.aa(true);
        this.a.b(new ltp(appendable), bArr, i);
    }

    @Override // defpackage.ltw
    public final int d(int i) {
        int d = this.a.d(i);
        return d + (this.b.length() * mgb.aj(Math.max(0, d - 1), 64, RoundingMode.FLOOR));
    }

    @Override // defpackage.ltw
    public final ltw e() {
        throw null;
    }

    @Override // defpackage.ltw
    public final CharSequence f(CharSequence charSequence) {
        return this.a.f(charSequence);
    }

    @Override // defpackage.ltw
    public final void g() {
        throw null;
    }

    @Override // defpackage.ltw
    public final int k(int i) {
        return this.a.k(i);
    }

    public final String toString() {
        String obj = this.a.toString();
        return obj + ".withSeparator(\"" + this.b + "\", 64)";
    }
}
