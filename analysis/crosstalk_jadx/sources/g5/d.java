package g5;

import e5.f;
import e5.g;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
/* loaded from: classes.dex */
public final class d implements f5.b<d> {

    /* renamed from: e  reason: collision with root package name */
    private static final e5.d<Object> f8970e = new e5.d() { // from class: g5.a
        @Override // e5.d
        public final void a(Object obj, Object obj2) {
            d.l(obj, (e5.e) obj2);
        }
    };

    /* renamed from: f  reason: collision with root package name */
    private static final f<String> f8971f = new f() { // from class: g5.b
        @Override // e5.f
        public final void a(Object obj, Object obj2) {
            ((g) obj2).c((String) obj);
        }
    };

    /* renamed from: g  reason: collision with root package name */
    private static final f<Boolean> f8972g = new f() { // from class: g5.c
        @Override // e5.f
        public final void a(Object obj, Object obj2) {
            d.n((Boolean) obj, (g) obj2);
        }
    };

    /* renamed from: h  reason: collision with root package name */
    private static final b f8973h = new b(null);

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, e5.d<?>> f8974a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<Class<?>, f<?>> f8975b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private e5.d<Object> f8976c = f8970e;

    /* renamed from: d  reason: collision with root package name */
    private boolean f8977d = false;

    /* loaded from: classes.dex */
    class a implements e5.a {
        a() {
        }

        @Override // e5.a
        public void a(Object obj, Writer writer) {
            e eVar = new e(writer, d.this.f8974a, d.this.f8975b, d.this.f8976c, d.this.f8977d);
            eVar.f(obj, false);
            eVar.m();
        }

        @Override // e5.a
        public String b(Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                a(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    /* loaded from: classes.dex */
    private static final class b implements f<Date> {

        /* renamed from: a  reason: collision with root package name */
        private static final DateFormat f8979a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f8979a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // e5.f
        /* renamed from: b */
        public void a(Date date, g gVar) {
            gVar.c(f8979a.format(date));
        }
    }

    public d() {
        p(String.class, f8971f);
        p(Boolean.class, f8972g);
        p(Date.class, f8973h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(Object obj, e5.e eVar) {
        throw new e5.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(Boolean bool, g gVar) {
        gVar.d(bool.booleanValue());
    }

    public e5.a i() {
        return new a();
    }

    public d j(f5.a aVar) {
        aVar.a(this);
        return this;
    }

    public d k(boolean z9) {
        this.f8977d = z9;
        return this;
    }

    @Override // f5.b
    /* renamed from: o */
    public <T> d a(Class<T> cls, e5.d<? super T> dVar) {
        this.f8974a.put(cls, dVar);
        this.f8975b.remove(cls);
        return this;
    }

    public <T> d p(Class<T> cls, f<? super T> fVar) {
        this.f8975b.put(cls, fVar);
        this.f8974a.remove(cls);
        return this;
    }
}
