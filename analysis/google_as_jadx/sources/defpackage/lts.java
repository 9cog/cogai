package defpackage;
/* compiled from: PG */
/* renamed from: lts  reason: default package */
/* loaded from: classes.dex */
final class lts extends ltv {
    private lts(ltq ltqVar, Character ch) {
        super(ltqVar, ch);
        hgz.aa(ltqVar.a.length == 64);
    }

    @Override // defpackage.ltv, defpackage.ltw
    public final int a(byte[] bArr, CharSequence charSequence) {
        CharSequence f = f(charSequence);
        if (this.b.c(f.length())) {
            int i = 0;
            int i2 = 0;
            while (i < f.length()) {
                int i3 = i2 + 1;
                int b = (this.b.b(f.charAt(i)) << 18) | (this.b.b(f.charAt(i + 1)) << 12);
                bArr[i2] = (byte) (b >>> 16);
                int i4 = i + 2;
                if (i4 < f.length()) {
                    int i5 = i + 3;
                    int b2 = b | (this.b.b(f.charAt(i4)) << 6);
                    int i6 = i2 + 2;
                    bArr[i3] = (byte) ((b2 >>> 8) & 255);
                    if (i5 < f.length()) {
                        i += 4;
                        i2 += 3;
                        bArr[i6] = (byte) ((b2 | this.b.b(f.charAt(i5))) & 255);
                    } else {
                        i2 = i6;
                        i = i5;
                    }
                } else {
                    i = i4;
                    i2 = i3;
                }
            }
            return i2;
        }
        throw new ltt("Invalid input length " + f.length());
    }

    @Override // defpackage.ltv, defpackage.ltw
    public final void b(Appendable appendable, byte[] bArr, int i) {
        int i2 = 0;
        hgz.al(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2] & 255) << 16) | (bArr[i2 + 2] & 255);
            appendable.append(this.b.a(i4 >>> 18));
            appendable.append(this.b.a((i4 >>> 12) & 63));
            appendable.append(this.b.a((i4 >>> 6) & 63));
            appendable.append(this.b.a(i4 & 63));
            i2 += 3;
        }
        if (i2 < i) {
            h(appendable, bArr, i2, i - i2);
        }
    }

    @Override // defpackage.ltv
    public final ltw c(ltq ltqVar) {
        return new lts(ltqVar, null);
    }

    public lts(String str, String str2, Character ch) {
        this(new ltq(str, str2.toCharArray()), ch);
    }
}
