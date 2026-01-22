package n5;

import k5.r;
import k5.u;
import k5.v;
import k5.w;
import k5.x;
/* loaded from: classes.dex */
public final class i extends w<Number> {

    /* renamed from: b  reason: collision with root package name */
    private static final x f11922b = f(u.LAZILY_PARSED_NUMBER);

    /* renamed from: a  reason: collision with root package name */
    private final v f11923a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements x {
        a() {
        }

        @Override // k5.x
        public <T> w<T> c(k5.e eVar, r5.a<T> aVar) {
            if (aVar.c() == Number.class) {
                return i.this;
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f11925a;

        static {
            int[] iArr = new int[s5.b.values().length];
            f11925a = iArr;
            try {
                iArr[s5.b.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11925a[s5.b.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11925a[s5.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private i(v vVar) {
        this.f11923a = vVar;
    }

    public static x e(v vVar) {
        return vVar == u.LAZILY_PARSED_NUMBER ? f11922b : f(vVar);
    }

    private static x f(v vVar) {
        return new a();
    }

    @Override // k5.w
    /* renamed from: g */
    public Number b(s5.a aVar) {
        s5.b Q = aVar.Q();
        int i10 = b.f11925a[Q.ordinal()];
        if (i10 == 1) {
            aVar.K();
            return null;
        } else if (i10 == 2 || i10 == 3) {
            return this.f11923a.g(aVar);
        } else {
            throw new r("Expecting number, got: " + Q + "; at path " + aVar.p());
        }
    }

    @Override // k5.w
    /* renamed from: h */
    public void d(s5.c cVar, Number number) {
        cVar.R(number);
    }
}
