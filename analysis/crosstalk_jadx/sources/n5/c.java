package n5;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import k5.r;
import k5.w;
import k5.x;
/* loaded from: classes.dex */
public final class c extends w<Date> {

    /* renamed from: b  reason: collision with root package name */
    public static final x f11899b = new a();

    /* renamed from: a  reason: collision with root package name */
    private final List<DateFormat> f11900a;

    /* loaded from: classes.dex */
    class a implements x {
        a() {
        }

        @Override // k5.x
        public <T> w<T> c(k5.e eVar, r5.a<T> aVar) {
            if (aVar.c() == Date.class) {
                return new c();
            }
            return null;
        }
    }

    public c() {
        ArrayList arrayList = new ArrayList();
        this.f11900a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (m5.e.d()) {
            arrayList.add(m5.j.c(2, 2));
        }
    }

    private Date e(s5.a aVar) {
        String O = aVar.O();
        synchronized (this.f11900a) {
            for (DateFormat dateFormat : this.f11900a) {
                try {
                    return dateFormat.parse(O);
                } catch (ParseException unused) {
                }
            }
            try {
                return o5.a.c(O, new ParsePosition(0));
            } catch (ParseException e10) {
                throw new r("Failed parsing '" + O + "' as Date; at path " + aVar.t(), e10);
            }
        }
    }

    @Override // k5.w
    /* renamed from: f */
    public Date b(s5.a aVar) {
        if (aVar.Q() == s5.b.NULL) {
            aVar.K();
            return null;
        }
        return e(aVar);
    }

    @Override // k5.w
    /* renamed from: g */
    public void d(s5.c cVar, Date date) {
        String format;
        if (date == null) {
            cVar.y();
            return;
        }
        DateFormat dateFormat = this.f11900a.get(0);
        synchronized (this.f11900a) {
            format = dateFormat.format(date);
        }
        cVar.S(format);
    }
}
