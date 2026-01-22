package defpackage;
/* compiled from: PG */
/* renamed from: ltr  reason: default package */
/* loaded from: classes.dex */
final class ltr extends ltv {
    final char[] a;

    public ltr(ltq ltqVar) {
        super(ltqVar, null);
        boolean z;
        this.a = new char[512];
        if (ltqVar.a.length == 16) {
            z = true;
        } else {
            z = false;
        }
        hgz.aa(z);
        for (int i = 0; i < 256; i++) {
            this.a[i] = ltqVar.a(i >>> 4);
            this.a[i | 256] = ltqVar.a(i & 15);
        }
    }

    @Override // defpackage.ltv, defpackage.ltw
    public final int a(byte[] bArr, CharSequence charSequence) {
        if (charSequence.length() % 2 != 1) {
            int i = 0;
            int i2 = 0;
            while (i < charSequence.length()) {
                bArr[i2] = (byte) ((this.b.b(charSequence.charAt(i)) << 4) | this.b.b(charSequence.charAt(i + 1)));
                i += 2;
                i2++;
            }
            return i2;
        }
        throw new ltt("Invalid input length " + charSequence.length());
    }

    @Override // defpackage.ltv, defpackage.ltw
    public final void b(Appendable appendable, byte[] bArr, int i) {
        hgz.al(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            appendable.append(this.a[i3]);
            appendable.append(this.a[i3 | 256]);
        }
    }

    @Override // defpackage.ltv
    public final ltw c(ltq ltqVar) {
        return new ltr(ltqVar);
    }
}
