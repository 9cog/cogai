package defpackage;
/* compiled from: PG */
/* renamed from: lpk  reason: default package */
/* loaded from: classes.dex */
public enum lpk {
    STRING('s', lpm.GENERAL, "-#", true),
    BOOLEAN('b', lpm.BOOLEAN, "-", true),
    CHAR('c', lpm.CHARACTER, "-", true),
    DECIMAL('d', lpm.INTEGRAL, "-0+ ,(", false),
    OCTAL('o', lpm.INTEGRAL, "-#0(", false),
    HEX('x', lpm.INTEGRAL, "-#0(", true),
    FLOAT('f', lpm.FLOAT, "-#0+ ,(", false),
    EXPONENT('e', lpm.FLOAT, "-#0+ (", true),
    GENERAL('g', lpm.FLOAT, "-0+ ,(", true),
    EXPONENT_HEX('a', lpm.FLOAT, "-#0+ ", true);
    
    public static final lpk[] k = new lpk[26];
    public final char l;
    public final lpm m;
    public final int n;
    public final String o;

    static {
        lpk[] values;
        for (lpk lpkVar : values()) {
            k[a(lpkVar.l)] = lpkVar;
        }
    }

    lpk(char c, lpm lpmVar, String str, boolean z) {
        int i;
        this.l = c;
        this.m = lpmVar;
        lpl lplVar = lpl.a;
        if (true != z) {
            i = 0;
        } else {
            i = 128;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            int a = lpl.a(str.charAt(i2));
            if (a >= 0) {
                i |= 1 << a;
            } else {
                throw new IllegalArgumentException("invalid flags: ".concat(str));
            }
        }
        this.n = i;
        this.o = "%" + c;
    }

    public static int a(char c) {
        return (c | ' ') - 97;
    }
}
