package q5;

import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import k5.e;
import k5.r;
import k5.w;
import k5.x;
/* loaded from: classes.dex */
final class b extends w<Time> {

    /* renamed from: b  reason: collision with root package name */
    static final x f14043b = new a();

    /* renamed from: a  reason: collision with root package name */
    private final DateFormat f14044a;

    /* loaded from: classes.dex */
    class a implements x {
        a() {
        }

        @Override // k5.x
        public <T> w<T> c(e eVar, r5.a<T> aVar) {
            if (aVar.c() == Time.class) {
                return new b(null);
            }
            return null;
        }
    }

    private b() {
        this.f14044a = new SimpleDateFormat("hh:mm:ss a");
    }

    /* synthetic */ b(a aVar) {
        this();
    }

    @Override // k5.w
    /* renamed from: e */
    public Time b(s5.a aVar) {
        Time time;
        if (aVar.Q() == s5.b.NULL) {
            aVar.K();
            return null;
        }
        String O = aVar.O();
        try {
            synchronized (this) {
                time = new Time(this.f14044a.parse(O).getTime());
            }
            return time;
        } catch (ParseException e10) {
            throw new r("Failed parsing '" + O + "' as SQL Time; at path " + aVar.t(), e10);
        }
    }

    @Override // k5.w
    /* renamed from: f */
    public void d(s5.c cVar, Time time) {
        String format;
        if (time == null) {
            cVar.y();
            return;
        }
        synchronized (this) {
            format = this.f14044a.format((Date) time);
        }
        cVar.S(format);
    }
}
