package q5;

import java.sql.Timestamp;
import java.util.Date;
import k5.e;
import k5.w;
import k5.x;
/* loaded from: classes.dex */
class c extends w<Timestamp> {

    /* renamed from: b  reason: collision with root package name */
    static final x f14045b = new a();

    /* renamed from: a  reason: collision with root package name */
    private final w<Date> f14046a;

    /* loaded from: classes.dex */
    class a implements x {
        a() {
        }

        @Override // k5.x
        public <T> w<T> c(e eVar, r5.a<T> aVar) {
            if (aVar.c() == Timestamp.class) {
                return new c(eVar.k(Date.class), null);
            }
            return null;
        }
    }

    private c(w<Date> wVar) {
        this.f14046a = wVar;
    }

    /* synthetic */ c(w wVar, a aVar) {
        this(wVar);
    }

    @Override // k5.w
    /* renamed from: e */
    public Timestamp b(s5.a aVar) {
        Date b10 = this.f14046a.b(aVar);
        if (b10 != null) {
            return new Timestamp(b10.getTime());
        }
        return null;
    }

    @Override // k5.w
    /* renamed from: f */
    public void d(s5.c cVar, Timestamp timestamp) {
        this.f14046a.d(cVar, timestamp);
    }
}
