package i8;
/* loaded from: classes.dex */
public enum l0 {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    /* loaded from: classes.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9733a;

        static {
            int[] iArr = new int[l0.values().length];
            try {
                iArr[l0.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l0.ATOMIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l0.UNDISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l0.LAZY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f9733a = iArr;
        }
    }

    public final <R, T> void i(y7.p<? super R, ? super q7.d<? super T>, ? extends Object> pVar, R r9, q7.d<? super T> dVar) {
        int i10 = a.f9733a[ordinal()];
        if (i10 == 1) {
            o8.a.d(pVar, r9, dVar, null, 4, null);
        } else if (i10 == 2) {
            q7.f.a(pVar, r9, dVar);
        } else if (i10 == 3) {
            o8.b.a(pVar, r9, dVar);
        } else if (i10 != 4) {
            throw new o7.i();
        }
    }

    public final boolean k() {
        return this == LAZY;
    }
}
