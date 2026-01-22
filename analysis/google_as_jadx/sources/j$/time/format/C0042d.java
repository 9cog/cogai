package j$.time.format;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: j$.time.format.d  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0042d implements InterfaceC0044f {
    private final char a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0042d(char c) {
        this.a = c;
    }

    @Override // j$.time.format.InterfaceC0044f
    public final boolean o(z zVar, StringBuilder sb) {
        sb.append(this.a);
        return true;
    }

    @Override // j$.time.format.InterfaceC0044f
    public final int r(w wVar, CharSequence charSequence, int i) {
        if (i == charSequence.length()) {
            return ~i;
        }
        char charAt = charSequence.charAt(i);
        char c = this.a;
        if (charAt != c && (wVar.k() || (Character.toUpperCase(charAt) != Character.toUpperCase(c) && Character.toLowerCase(charAt) != Character.toLowerCase(c)))) {
            return ~i;
        }
        return i + 1;
    }

    public final String toString() {
        char c = this.a;
        if (c == '\'') {
            return "''";
        }
        return "'" + c + "'";
    }
}
