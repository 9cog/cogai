package k9;

import java.util.Calendar;
import java.util.TimeZone;
/* loaded from: classes.dex */
public class n {

    /* renamed from: e  reason: collision with root package name */
    protected static n f11437e;

    /* renamed from: a  reason: collision with root package name */
    protected final g f11438a;

    /* renamed from: b  reason: collision with root package name */
    protected final o f11439b;

    /* renamed from: c  reason: collision with root package name */
    protected final d f11440c;

    /* renamed from: d  reason: collision with root package name */
    protected final p f11441d;

    protected n(g gVar, o oVar, d dVar, p pVar) {
        this.f11438a = gVar;
        this.f11439b = oVar;
        this.f11440c = dVar;
        this.f11441d = pVar;
    }

    public static n c() {
        if (f11437e == null) {
            f11437e = new n(g.a(), o.c(), d.g(), p.a());
        }
        return f11437e;
    }

    public Calendar a(String str) {
        return this.f11440c.a(str);
    }

    public TimeZone b(String str) {
        return this.f11441d.b(str);
    }

    public <T extends Calendar> Object d(T t9) {
        return this.f11440c.d(t9);
    }

    public <T extends TimeZone> Object e(T t9) {
        return this.f11441d.c(t9);
    }
}
