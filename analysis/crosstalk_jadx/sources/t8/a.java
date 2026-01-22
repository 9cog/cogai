package t8;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.support.v4.media.session.MediaSessionCompat;
import d9.d;
import d9.e;
import f9.r;
import g9.f;
import g9.l;
import g9.m;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import k9.j;
import k9.o;
import me.carda.awesome_notifications.core.enumerators.k;
import me.carda.awesome_notifications.core.managers.LifeCycleManager;
import me.carda.awesome_notifications.core.managers.StatusBarManager;
import me.carda.awesome_notifications.core.services.ForegroundService;
import v8.g;
/* loaded from: classes.dex */
public class a implements e, d9.a, d {

    /* renamed from: l  reason: collision with root package name */
    public static Class f15590l;

    /* renamed from: m  reason: collision with root package name */
    private static String f15591m;

    /* renamed from: n  reason: collision with root package name */
    public static b f15592n;

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<Context> f15597a;

    /* renamed from: b  reason: collision with root package name */
    private final o f15598b;

    /* renamed from: c  reason: collision with root package name */
    private Long f15599c = 0L;

    /* renamed from: d  reason: collision with root package name */
    private Long f15600d = 0L;

    /* renamed from: e  reason: collision with root package name */
    private Long f15601e = 0L;

    /* renamed from: f  reason: collision with root package name */
    private Long f15602f = 0L;

    /* renamed from: g  reason: collision with root package name */
    private boolean f15603g = false;

    /* renamed from: h  reason: collision with root package name */
    public static Boolean f15586h = Boolean.FALSE;

    /* renamed from: i  reason: collision with root package name */
    public static Class f15587i = v8.e.class;

    /* renamed from: j  reason: collision with root package name */
    public static Class f15588j = v8.d.class;

    /* renamed from: k  reason: collision with root package name */
    public static Class f15589k = g.class;

    /* renamed from: o  reason: collision with root package name */
    public static boolean f15593o = false;

    /* renamed from: p  reason: collision with root package name */
    static List<e> f15594p = new ArrayList();

    /* renamed from: q  reason: collision with root package name */
    static List<d9.a> f15595q = new ArrayList();

    /* renamed from: r  reason: collision with root package name */
    static List<d9.b> f15596r = new ArrayList();

    /* renamed from: t8.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class C0217a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15604a;

        static {
            int[] iArr = new int[k.values().length];
            f15604a = iArr;
            try {
                iArr[k.Foreground.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15604a[k.Background.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15604a[k.Terminated.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public a(Context context) {
        K(context);
        f15586h = Boolean.valueOf(P(context));
        this.f15597a = new WeakReference<>(context);
        this.f15598b = o.c();
        LifeCycleManager.c().f(this).e();
        N(context);
        x8.d.n().h0(context).O(new MediaSessionCompat(context, "PUSH_MEDIA"));
    }

    public static k D() {
        return LifeCycleManager.a();
    }

    public static String K(Context context) {
        if (f15591m == null) {
            f15591m = context.getPackageName();
        }
        return f15591m;
    }

    public static void N(Context context) {
        if (f15593o) {
            return;
        }
        if (g9.a.f9012h.isEmpty()) {
            g9.a.f9012h.putAll(c.f15605a);
        }
        b bVar = f15592n;
        if (bVar == null) {
            throw b9.b.e().c("AwesomeNotifications", "CLASS_NOT_FOUND", "Awesome's plugin extension reference was not found.", "initialization.awesomeNotifications.extensions");
        }
        bVar.a(context);
        f15593o = true;
    }

    private void S(String str, h9.a aVar) {
        T(str, aVar);
        for (d9.a aVar2 : f15595q) {
            aVar2.d(str, aVar);
        }
    }

    private void T(String str, h9.a aVar) {
        for (d9.b bVar : f15596r) {
            bVar.a(str, aVar.P());
        }
    }

    private void U(String str, h9.b bVar) {
        for (d9.b bVar2 : f15596r) {
            bVar2.a(str, bVar.P());
        }
    }

    private void V(String str, h9.b bVar) {
        U(str, bVar);
        for (e eVar : f15594p) {
            eVar.c(str, bVar);
        }
    }

    private void a0(Context context, List<Object> list) {
        ArrayList<g9.e> arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof Map) {
                Map<String, Object> map = (Map) obj;
                g9.e d10 = new g9.e().d(map);
                if (d10 == null) {
                    b9.b e10 = b9.b.e();
                    throw e10.c("AwesomeNotifications", "INITIALIZATION_EXCEPTION", "Invalid channel group: " + j.g(map), "arguments.invalid.channelGroup.data");
                }
                arrayList.add(d10);
            }
        }
        for (g9.e eVar : arrayList) {
            f9.d.b(context, eVar);
        }
        f9.e.h().c(context);
    }

    private void b0(Context context, List<Object> list) {
        ArrayList<f> arrayList = new ArrayList();
        boolean z9 = false;
        for (Object obj : list) {
            if (obj instanceof Map) {
                Map<String, Object> map = (Map) obj;
                f d10 = new f().d(map);
                Object obj2 = map.get("forceUpdate");
                boolean z10 = obj2 != null && Boolean.parseBoolean(obj2.toString());
                if (d10 == null) {
                    b9.b e10 = b9.b.e();
                    throw e10.c("AwesomeNotifications", "INVALID_ARGUMENTS", "Invalid channel: " + j.g(map), "arguments.invalid.channel.data");
                }
                arrayList.add(d10);
                z9 = z10;
            }
            if (obj instanceof f) {
                arrayList.add((f) obj);
            }
        }
        f9.e h10 = f9.e.h();
        for (f fVar : arrayList) {
            h10.o(context, fVar, Boolean.TRUE, Boolean.valueOf(z9));
        }
        h10.c(context);
    }

    public void A() {
        LifeCycleManager.c().h(this);
    }

    public Long B() {
        return f9.g.f(this.f15597a.get()).b(this.f15597a.get());
    }

    public Collection<Integer> C() {
        return StatusBarManager.k(this.f15597a.get()).h();
    }

    public void E(String str, y8.b bVar) {
        new a9.a(this.f15597a.get(), str, bVar).b();
    }

    public int F() {
        return f9.b.c().b(this.f15597a.get());
    }

    public h9.a G(boolean z9) {
        h9.a e10 = f9.a.f().e();
        if (z9) {
            if (e10 == null) {
                return null;
            }
            Context context = this.f15597a.get();
            f9.a.f().h(context, e10.f9071k);
            f9.a.f().d(context);
            return e10;
        }
        return e10;
    }

    public String H() {
        return k9.d.g().h().getID();
    }

    public String I() {
        return f9.k.a().b(this.f15597a.get());
    }

    public Calendar J(m mVar, Calendar calendar) {
        return mVar.S(calendar);
    }

    public Object L() {
        return k9.d.g().k().getID();
    }

    public int M() {
        return f9.b.c().d(this.f15597a.get());
    }

    public void O(String str, List<Object> list, List<Object> list2, Long l10, boolean z9) {
        Context context = this.f15597a.get();
        f9.g.f(context).k(context, str);
        f9.g.f(context).j(context, l10);
        f9.g.f(context).a(context);
        if (!k9.k.a(list2)) {
            a0(this.f15597a.get(), list2);
        }
        if (k9.k.a(list)) {
            throw b9.b.e().c("AwesomeNotifications", "INITIALIZATION_EXCEPTION", "At least one channel is required", "arguments.required.channelList");
        }
        b0(context, list);
        f15586h = Boolean.valueOf(z9 && P(context));
        j9.e.s(context);
        if (f15586h.booleanValue()) {
            e9.a.a("AwesomeNotifications", "Awesome Notifications initialized");
        }
    }

    public boolean P(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    public boolean Q(int i10) {
        return StatusBarManager.k(this.f15597a.get()).p(i10);
    }

    public List<l> R() {
        j9.e.s(this.f15597a.get());
        return r.n(this.f15597a.get());
    }

    public boolean W(String str) {
        boolean booleanValue = f9.e.h().k(this.f15597a.get(), str).booleanValue();
        f9.e.h().c(this.f15597a.get());
        return booleanValue;
    }

    public void X(Activity activity, String str, List<String> list, y8.d dVar) {
        f9.o.e().s(activity, this.f15597a.get(), str, list, dVar);
    }

    public void Y() {
        f9.b.c().h(this.f15597a.get());
    }

    public boolean Z(f fVar, boolean z9) {
        f9.e.h().o(this.f15597a.get(), fVar, Boolean.FALSE, Boolean.valueOf(z9)).c(this.f15597a.get());
        return true;
    }

    @Override // d9.a
    public boolean a(String str, h9.a aVar) {
        return false;
    }

    @Override // d9.d
    public void b(k kVar) {
        if (this.f15603g && C0217a.f15604a[kVar.ordinal()] == 1) {
            f9.o.e().l(101, null, null);
        }
    }

    @Override // d9.e
    public void c(String str, h9.b bVar) {
        V(str, bVar);
    }

    public void c0(Long l10, Long l11, Long l12, Long l13) {
        Context context = this.f15597a.get();
        f9.g f10 = f9.g.f(this.f15597a.get());
        this.f15599c = l10;
        this.f15600d = l11;
        this.f15601e = l12;
        this.f15602f = l13;
        f10.i(context, l10);
        f10.m(context, l11);
        f10.h(context, l12);
        f10.l(context, l13);
        f10.a(context);
        f9.l.b().c(context, l10.longValue() != 0, l11.longValue() != 0, l12.longValue() != 0, l13.longValue() != 0);
    }

    @Override // d9.a
    public void d(String str, h9.a aVar) {
        S(str, aVar);
    }

    public void d0(Integer num) {
        f9.b.c().i(this.f15597a.get(), num.intValue());
    }

    public Object e() {
        return f9.o.e().b(this.f15597a.get());
    }

    public boolean e0(String str) {
        return f9.k.a().c(this.f15597a.get(), str);
    }

    public List<String> f(String str, List<String> list) {
        return f9.o.e().c(this.f15597a.get(), str, list);
    }

    public List<String> f0(String str, List<String> list) {
        return f9.o.e().v(this.f15597a.get(), str, list);
    }

    public void g(d9.b bVar) {
        if (this.f15603g) {
            return;
        }
        this.f15603g = true;
        l0(bVar);
        v8.b.c().n(this).o(this);
        e9.a.a("AwesomeNotifications", "Awesome notifications (" + hashCode() + ") attached to activity");
    }

    public void g0(y8.d dVar) {
        f9.o.e().y(this.f15597a.get(), dVar);
    }

    public void h() {
        f9.c.m().a(this.f15597a.get());
    }

    public void h0(String str, y8.d dVar) {
        if (this.f15598b.e(str).booleanValue()) {
            f9.o.e().z(this.f15597a.get(), dVar);
        } else {
            f9.o.e().x(this.f15597a.get(), str, dVar);
        }
    }

    public void i() {
        f9.c.m().b(this.f15597a.get());
    }

    public void i0(y8.d dVar) {
        f9.o.e().A(this.f15597a.get(), dVar);
    }

    public boolean j(Integer num) {
        return f9.c.m().c(this.f15597a.get(), num);
    }

    public void j0(l lVar, me.carda.awesome_notifications.core.enumerators.d dVar, me.carda.awesome_notifications.core.enumerators.c cVar) {
        ForegroundService.b(this.f15597a.get(), lVar, dVar, cVar);
    }

    public boolean k(String str) {
        return f9.c.m().d(this.f15597a.get(), str);
    }

    public void k0(Integer num) {
        ForegroundService.c(num);
    }

    public boolean l(String str) {
        return f9.c.m().e(this.f15597a.get(), str);
    }

    public a l0(d9.b bVar) {
        f15596r.add(bVar);
        return this;
    }

    public boolean m(Integer num) {
        return f9.c.m().f(this.f15597a.get(), num);
    }

    public a m0(d9.b bVar) {
        f15596r.remove(bVar);
        return this;
    }

    public boolean n(String str) {
        return f9.c.m().g(this.f15597a.get(), str);
    }

    public boolean o(String str) {
        return f9.c.m().h(this.f15597a.get(), str);
    }

    public boolean p(Activity activity) {
        if (activity == null) {
            return false;
        }
        return r(activity.getIntent(), true);
    }

    public boolean q(Intent intent) {
        return r(intent, false);
    }

    public boolean r(Intent intent, boolean z9) {
        String action;
        boolean z10 = false;
        if (intent == null || (action = intent.getAction()) == null) {
            return false;
        }
        z10 = (Boolean.valueOf("SELECT_NOTIFICATION".equals(action)).booleanValue() || Boolean.valueOf(action.startsWith("ACTION_NOTIFICATION")).booleanValue()) ? true : true;
        if (z10) {
            v8.e.d(this.f15597a.get(), intent, z9);
        }
        return z10;
    }

    public void s() {
        f9.a.f().i(this.f15597a.get());
    }

    public void t(l lVar, y8.c cVar) {
        if (!f9.o.e().b(this.f15597a.get()).booleanValue()) {
            throw b9.b.e().c("AwesomeNotifications", "INSUFFICIENT_PERMISSIONS", "Notifications are disabled", "insufficientPermissions.global");
        }
        if (lVar.f9106l == null) {
            j9.f.m(this.f15597a.get(), x8.d.n(), me.carda.awesome_notifications.core.enumerators.o.Local, D(), lVar, null, cVar);
        } else {
            j9.e.u(this.f15597a.get(), me.carda.awesome_notifications.core.enumerators.o.Schedule, lVar, cVar);
        }
    }

    public int u() {
        return f9.b.c().a(this.f15597a.get());
    }

    public void v(d9.b bVar) {
        if (this.f15603g) {
            this.f15603g = false;
            m0(bVar);
            v8.b.c().q(this).p(this);
            e9.a.a("AwesomeNotifications", "Awesome notifications (" + hashCode() + ") detached from activity");
        }
    }

    public void w() {
        f9.c.m().i(this.f15597a.get());
    }

    public boolean x(Integer num) {
        return f9.c.m().j(this.f15597a.get(), num);
    }

    public boolean y(String str) {
        return f9.c.m().k(this.f15597a.get(), str);
    }

    public boolean z(String str) {
        return f9.c.m().l(this.f15597a.get(), str);
    }
}
