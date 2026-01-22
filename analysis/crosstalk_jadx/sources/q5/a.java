package q5;

import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import k5.e;
import k5.r;
import k5.w;
import k5.x;
/* loaded from: classes.dex */
final class a extends w<Date> {

    /* renamed from: b  reason: collision with root package name */
    static final x f14041b = new C0197a();

    /* renamed from: a  reason: collision with root package name */
    private final DateFormat f14042a;

    /* renamed from: q5.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0197a implements x {
        C0197a() {
        }

        @Override // k5.x
        public <T> w<T> c(e eVar, r5.a<T> aVar) {
            if (aVar.c() == Date.class) {
                return new a(null);
            }
            return null;
        }
    }

    private a() {
        this.f14042a = new SimpleDateFormat("MMM d, yyyy");
    }

    /* synthetic */ a(C0197a c0197a) {
        this();
    }

    @Override // k5.w
    /* renamed from: e */
    public Date b(s5.a aVar) {
        java.util.Date parse;
        if (aVar.Q() == s5.b.NULL) {
            aVar.K();
            return null;
        }
        String O = aVar.O();
        try {
            synchronized (this) {
                parse = this.f14042a.parse(O);
            }
            return new Date(parse.getTime());
        } catch (ParseException e10) {
            throw new r("Failed parsing '" + O + "' as SQL Date; at path " + aVar.t(), e10);
        }
    }

    @Override // k5.w
    /* renamed from: f */
    public void d(s5.c cVar, Date date) {
        String format;
        if (date == null) {
            cVar.y();
            return;
        }
        synchronized (this) {
            format = this.f14042a.format((java.util.Date) date);
        }
        cVar.S(format);
    }
}
