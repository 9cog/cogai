package j$.util.stream;

import j$.util.Map;
import j$.util.Spliterator;
import java.util.EnumMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum DISTINCT uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:391)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:320)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* renamed from: j$.util.stream.s3  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC0165s3 {
    public static final EnumC0165s3 DISTINCT;
    public static final EnumC0165s3 ORDERED;
    public static final EnumC0165s3 SHORT_CIRCUIT;
    public static final EnumC0165s3 SIZED;
    public static final EnumC0165s3 SORTED;
    static final int f;
    static final int g;
    static final int h;
    private static final int i;
    private static final int j;
    private static final int k;
    static final int l;
    static final int m;
    static final int n;
    static final int o;
    static final int p;
    static final int q;
    static final int r;
    static final int s;
    static final int t;
    static final int u;
    private static final /* synthetic */ EnumC0165s3[] v;
    private final EnumMap a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;

    static {
        EnumC0160r3 enumC0160r3 = EnumC0160r3.SPLITERATOR;
        C0156q3 G = G(enumC0160r3);
        EnumC0160r3 enumC0160r32 = EnumC0160r3.STREAM;
        G.a(enumC0160r32);
        EnumC0160r3 enumC0160r33 = EnumC0160r3.OP;
        G.a.put((EnumMap) enumC0160r33, (EnumC0160r3) 3);
        EnumC0165s3 enumC0165s3 = new EnumC0165s3("DISTINCT", 0, 0, G);
        DISTINCT = enumC0165s3;
        C0156q3 G2 = G(enumC0160r3);
        G2.a(enumC0160r32);
        G2.a.put((EnumMap) enumC0160r33, (EnumC0160r3) 3);
        EnumC0165s3 enumC0165s32 = new EnumC0165s3("SORTED", 1, 1, G2);
        SORTED = enumC0165s32;
        C0156q3 G3 = G(enumC0160r3);
        G3.a(enumC0160r32);
        EnumMap enumMap = G3.a;
        enumMap.put((EnumMap) enumC0160r33, (EnumC0160r3) 3);
        EnumC0160r3 enumC0160r34 = EnumC0160r3.TERMINAL_OP;
        enumMap.put((EnumMap) enumC0160r34, (EnumC0160r3) 2);
        EnumC0160r3 enumC0160r35 = EnumC0160r3.UPSTREAM_TERMINAL_OP;
        enumMap.put((EnumMap) enumC0160r35, (EnumC0160r3) 2);
        EnumC0165s3 enumC0165s33 = new EnumC0165s3("ORDERED", 2, 2, G3);
        ORDERED = enumC0165s33;
        C0156q3 G4 = G(enumC0160r3);
        G4.a(enumC0160r32);
        G4.a.put((EnumMap) enumC0160r33, (EnumC0160r3) 2);
        EnumC0165s3 enumC0165s34 = new EnumC0165s3("SIZED", 3, 3, G4);
        SIZED = enumC0165s34;
        C0156q3 G5 = G(enumC0160r33);
        G5.a(enumC0160r34);
        EnumC0165s3 enumC0165s35 = new EnumC0165s3("SHORT_CIRCUIT", 4, 12, G5);
        SHORT_CIRCUIT = enumC0165s35;
        v = new EnumC0165s3[]{enumC0165s3, enumC0165s32, enumC0165s33, enumC0165s34, enumC0165s35};
        f = r(enumC0160r3);
        g = r(enumC0160r32);
        h = r(enumC0160r33);
        r(enumC0160r34);
        r(enumC0160r35);
        int i2 = 0;
        for (EnumC0165s3 enumC0165s36 : values()) {
            i2 |= enumC0165s36.e;
        }
        i = i2;
        int i3 = g;
        j = i3;
        int i4 = i3 << 1;
        k = i4;
        l = i3 | i4;
        EnumC0165s3 enumC0165s37 = DISTINCT;
        m = enumC0165s37.c;
        n = enumC0165s37.d;
        EnumC0165s3 enumC0165s38 = SORTED;
        o = enumC0165s38.c;
        p = enumC0165s38.d;
        EnumC0165s3 enumC0165s39 = ORDERED;
        q = enumC0165s39.c;
        r = enumC0165s39.d;
        EnumC0165s3 enumC0165s310 = SIZED;
        s = enumC0165s310.c;
        t = enumC0165s310.d;
        u = SHORT_CIRCUIT.c;
    }

    private EnumC0165s3(String str, int i2, int i3, C0156q3 c0156q3) {
        EnumC0160r3[] values = EnumC0160r3.values();
        int length = values.length;
        int i4 = 0;
        while (true) {
            EnumMap enumMap = c0156q3.a;
            if (i4 < length) {
                Map.EL.putIfAbsent(enumMap, values[i4], 0);
                i4++;
            } else {
                this.a = enumMap;
                int i5 = i3 * 2;
                this.b = i5;
                this.c = 1 << i5;
                this.d = 2 << i5;
                this.e = 3 << i5;
                return;
            }
        }
    }

    private static C0156q3 G(EnumC0160r3 enumC0160r3) {
        C0156q3 c0156q3 = new C0156q3(new EnumMap(EnumC0160r3.class));
        c0156q3.a(enumC0160r3);
        return c0156q3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int J(int i2) {
        return i2 & ((~i2) >> 1) & j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int o(int i2, int i3) {
        int i4;
        if (i2 == 0) {
            i4 = i;
        } else {
            i4 = ~(((j & i2) << 1) | i2 | ((k & i2) >> 1));
        }
        return i2 | (i3 & i4);
    }

    private static int r(EnumC0160r3 enumC0160r3) {
        EnumC0165s3[] values;
        int i2 = 0;
        for (EnumC0165s3 enumC0165s3 : values()) {
            i2 |= ((Integer) enumC0165s3.a.get(enumC0160r3)).intValue() << enumC0165s3.b;
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int v(Spliterator spliterator) {
        int characteristics = spliterator.characteristics();
        int i2 = characteristics & 4;
        int i3 = f;
        if (i2 != 0 && spliterator.getComparator() != null) {
            return characteristics & i3 & (-5);
        }
        return characteristics & i3;
    }

    public static EnumC0165s3 valueOf(String str) {
        return (EnumC0165s3) Enum.valueOf(EnumC0165s3.class, str);
    }

    public static EnumC0165s3[] values() {
        return (EnumC0165s3[]) v.clone();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean A(int i2) {
        int i3 = this.e;
        if ((i2 & i3) == i3) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean w(int i2) {
        if ((i2 & this.e) == this.c) {
            return true;
        }
        return false;
    }
}
