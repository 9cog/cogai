package defpackage;

import j$.util.Objects;
import java.math.RoundingMode;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ltv  reason: default package */
/* loaded from: classes.dex */
public class ltv extends ltw {
    final ltq b;
    final Character c;

    public ltv(ltq ltqVar, Character ch) {
        this.b = ltqVar;
        boolean z = true;
        if (ch != null) {
            ch.charValue();
            if (ltqVar.d('=')) {
                z = false;
            }
        }
        hgz.af(z, "Padding character %s was already in alphabet", ch);
        this.c = ch;
    }

    @Override // defpackage.ltw
    public int a(byte[] bArr, CharSequence charSequence) {
        ltq ltqVar;
        CharSequence f = f(charSequence);
        if (this.b.c(f.length())) {
            int i = 0;
            int i2 = 0;
            while (i < f.length()) {
                long j = 0;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    ltqVar = this.b;
                    if (i3 >= ltqVar.d) {
                        break;
                    }
                    j <<= ltqVar.c;
                    if (i + i3 < f.length()) {
                        j |= this.b.b(f.charAt(i4 + i));
                        i4++;
                    }
                    i3++;
                }
                int i5 = ltqVar.e;
                int i6 = i4 * ltqVar.c;
                int i7 = (i5 - 1) * 8;
                while (i7 >= (i5 * 8) - i6) {
                    bArr[i2] = (byte) ((j >>> i7) & 255);
                    i7 -= 8;
                    i2++;
                }
                i += this.b.d;
            }
            return i2;
        }
        throw new ltt("Invalid input length " + f.length());
    }

    @Override // defpackage.ltw
    public void b(Appendable appendable, byte[] bArr, int i) {
        int i2 = 0;
        hgz.al(0, i, bArr.length);
        while (i2 < i) {
            h(appendable, bArr, i2, Math.min(this.b.e, i - i2));
            i2 += this.b.e;
        }
    }

    public ltw c(ltq ltqVar) {
        return new ltv(ltqVar, null);
    }

    @Override // defpackage.ltw
    public final int d(int i) {
        ltq ltqVar = this.b;
        return ltqVar.d * mgb.aj(i, ltqVar.e, RoundingMode.CEILING);
    }

    @Override // defpackage.ltw
    public final ltw e() {
        if (this.c == null) {
            return this;
        }
        return c(this.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ltv) {
            ltv ltvVar = (ltv) obj;
            if (this.b.equals(ltvVar.b) && Objects.equals(this.c, ltvVar.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ltw
    public final CharSequence f(CharSequence charSequence) {
        hgz.at(charSequence);
        Character ch = this.c;
        if (ch == null) {
            return charSequence;
        }
        ch.charValue();
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
        } while (charSequence.charAt(length) == '=');
        return charSequence.subSequence(0, length + 1);
    }

    @Override // defpackage.ltw
    public final void g() {
        for (int i = 0; i <= 0; i++) {
            hgz.af(true ^ this.b.d("\n".charAt(i)), "Separator (%s) cannot contain alphabet characters", "\n");
        }
        Character ch = this.c;
        if (ch != null) {
            ch.charValue();
            hgz.af(true, "Separator (%s) cannot contain padding character", "\n");
        }
        new ltu(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void h(Appendable appendable, byte[] bArr, int i, int i2) {
        boolean z;
        hgz.al(i, i + i2, bArr.length);
        int i3 = 0;
        if (i2 <= this.b.e) {
            z = true;
        } else {
            z = false;
        }
        hgz.aa(z);
        long j = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            j = (j | (bArr[i + i4] & 255)) << 8;
        }
        int i5 = (i2 + 1) * 8;
        ltq ltqVar = this.b;
        while (i3 < i2 * 8) {
            long j2 = j >>> ((i5 - ltqVar.c) - i3);
            ltq ltqVar2 = this.b;
            appendable.append(ltqVar2.a(((int) j2) & ltqVar2.b));
            i3 += this.b.c;
        }
        if (this.c != null) {
            while (i3 < this.b.e * 8) {
                this.c.charValue();
                appendable.append('=');
                i3 += this.b.c;
            }
        }
    }

    public final int hashCode() {
        return this.b.hashCode() ^ Objects.hashCode(this.c);
    }

    @Override // defpackage.ltw
    public final int k(int i) {
        return (int) (((this.b.c * i) + 7) / 8);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        sb.append(this.b);
        if (8 % this.b.c != 0) {
            if (this.c == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(this.c);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public ltv(String str, String str2, Character ch) {
        this(new ltq(str, str2.toCharArray()), ch);
    }
}
