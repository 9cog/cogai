package k5;

import java.math.BigDecimal;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public abstract class u implements v {
    private static final /* synthetic */ u[] $VALUES;
    public static final u BIG_DECIMAL;
    public static final u DOUBLE;
    public static final u LAZILY_PARSED_NUMBER;
    public static final u LONG_OR_DOUBLE;

    /* loaded from: classes.dex */
    enum a extends u {
        a(String str, int i10) {
            super(str, i10, null);
        }

        @Override // k5.v
        /* renamed from: i */
        public Double g(s5.a aVar) {
            return Double.valueOf(aVar.D());
        }
    }

    static {
        a aVar = new a("DOUBLE", 0);
        DOUBLE = aVar;
        u uVar = new u("LAZILY_PARSED_NUMBER", 1) { // from class: k5.u.b
            @Override // k5.v
            public Number g(s5.a aVar2) {
                return new m5.g(aVar2.O());
            }
        };
        LAZILY_PARSED_NUMBER = uVar;
        u uVar2 = new u("LONG_OR_DOUBLE", 2) { // from class: k5.u.c
            @Override // k5.v
            public Number g(s5.a aVar2) {
                String O = aVar2.O();
                try {
                    try {
                        return Long.valueOf(Long.parseLong(O));
                    } catch (NumberFormatException e10) {
                        throw new n("Cannot parse " + O + "; at path " + aVar2.t(), e10);
                    }
                } catch (NumberFormatException unused) {
                    Double valueOf = Double.valueOf(O);
                    if ((valueOf.isInfinite() || valueOf.isNaN()) && !aVar2.v()) {
                        throw new s5.d("JSON forbids NaN and infinities: " + valueOf + "; at path " + aVar2.t());
                    }
                    return valueOf;
                }
            }
        };
        LONG_OR_DOUBLE = uVar2;
        u uVar3 = new u("BIG_DECIMAL", 3) { // from class: k5.u.d
            @Override // k5.v
            /* renamed from: i */
            public BigDecimal g(s5.a aVar2) {
                String O = aVar2.O();
                try {
                    return new BigDecimal(O);
                } catch (NumberFormatException e10) {
                    throw new n("Cannot parse " + O + "; at path " + aVar2.t(), e10);
                }
            }
        };
        BIG_DECIMAL = uVar3;
        $VALUES = new u[]{aVar, uVar, uVar2, uVar3};
    }

    private u(String str, int i10) {
    }

    /* synthetic */ u(String str, int i10, a aVar) {
        this(str, i10);
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) $VALUES.clone();
    }
}
