package j$.time.format;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class l implements InterfaceC0044f {
    private final InterfaceC0044f a;
    private final int b;
    private final char c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(InterfaceC0044f interfaceC0044f, int i, char c) {
        this.a = interfaceC0044f;
        this.b = i;
        this.c = c;
    }

    @Override // j$.time.format.InterfaceC0044f
    public final boolean o(z zVar, StringBuilder sb) {
        int length = sb.length();
        if (!this.a.o(zVar, sb)) {
            return false;
        }
        int length2 = sb.length() - length;
        int i = this.b;
        if (length2 <= i) {
            for (int i2 = 0; i2 < i - length2; i2++) {
                sb.insert(length, this.c);
            }
            return true;
        }
        throw new RuntimeException("Cannot print as output of " + length2 + " characters exceeds pad width of " + i);
    }

    @Override // j$.time.format.InterfaceC0044f
    public final int r(w wVar, CharSequence charSequence, int i) {
        boolean l = wVar.l();
        if (i <= charSequence.length()) {
            if (i == charSequence.length()) {
                return ~i;
            }
            int i2 = this.b + i;
            if (i2 > charSequence.length()) {
                if (l) {
                    return ~i;
                }
                i2 = charSequence.length();
            }
            int i3 = i;
            while (i3 < i2 && wVar.b(charSequence.charAt(i3), this.c)) {
                i3++;
            }
            int r = this.a.r(wVar, charSequence.subSequence(0, i2), i3);
            if (r != i2 && l) {
                return ~(i + i3);
            }
            return r;
        }
        throw new IndexOutOfBoundsException();
    }

    public final String toString() {
        String str;
        String valueOf = String.valueOf(this.a);
        char c = this.c;
        if (c == ' ') {
            str = ")";
        } else {
            str = ",'" + c + "')";
        }
        return "Pad(" + valueOf + "," + this.b + str;
    }
}
