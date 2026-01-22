package s8;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import f7.j;
import f7.k;
import f7.m;
import f7.n;
import f7.p;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import k9.l;
import k9.o;
import x6.a;
/* loaded from: classes.dex */
public class b implements x6.a, k.c, n, y6.a {

    /* renamed from: e  reason: collision with root package name */
    private y6.c f15403e;

    /* renamed from: h  reason: collision with root package name */
    private k f15406h;

    /* renamed from: j  reason: collision with root package name */
    private t8.a f15408j;

    /* renamed from: f  reason: collision with root package name */
    private final p f15404f = new a();

    /* renamed from: g  reason: collision with root package name */
    private final m f15405g = new C0210b();

    /* renamed from: i  reason: collision with root package name */
    private final d9.b f15407i = new c();

    /* renamed from: k  reason: collision with root package name */
    private final o f15409k = o.c();

    /* loaded from: classes.dex */
    class a implements p {
        a() {
        }

        @Override // f7.p
        public boolean onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
            f9.o.e().l(i10, strArr, iArr);
            return true;
        }
    }

    /* renamed from: s8.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0210b implements m {
        C0210b() {
        }

        @Override // f7.m
        public boolean onActivityResult(int i10, int i11, Intent intent) {
            f9.o.e().k(i10, i11, intent);
            return true;
        }
    }

    /* loaded from: classes.dex */
    class c implements d9.b {
        c() {
        }

        @Override // d9.b
        public void a(String str, Map<String, Object> map) {
            if (b.this.f15406h != null) {
                if ("silentAction".equals(str)) {
                    try {
                        map.put("actionHandle", b.this.f15408j != null ? b.this.f15408j.B() : null);
                    } catch (b9.a unused) {
                    }
                }
                b.this.f15406h.c(str, map);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements y8.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k.d f15413a;

        d(k.d dVar) {
            this.f15413a = dVar;
        }

        @Override // y8.b
        public void a(byte[] bArr, b9.a aVar) {
            if (aVar != null) {
                this.f15413a.error(aVar.a(), aVar.getMessage(), aVar.b());
            } else {
                this.f15413a.success(bArr);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements y8.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k.d f15415a;

        e(k.d dVar) {
            this.f15415a = dVar;
        }

        @Override // y8.d
        public void a(List<String> list) {
            this.f15415a.success(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f implements y8.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k.d f15417a;

        f(k.d dVar) {
            this.f15417a = dVar;
        }

        @Override // y8.d
        public void a(List<String> list) {
            this.f15417a.success(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class g implements y8.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k.d f15419a;

        g(k.d dVar) {
            this.f15419a = dVar;
        }

        @Override // y8.d
        public void a(List<String> list) {
            this.f15419a.success(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h implements y8.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k.d f15421a;

        h(k.d dVar) {
            this.f15421a = dVar;
        }

        @Override // y8.d
        public void a(List<String> list) {
            this.f15421a.success(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class i implements y8.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k.d f15423a;

        i(k.d dVar) {
            this.f15423a = dVar;
        }

        @Override // y8.c
        public void a(boolean z9, b9.a aVar) {
            if (aVar != null) {
                this.f15423a.error(aVar.a(), aVar.getLocalizedMessage(), aVar.b());
            } else {
                this.f15423a.success(Boolean.valueOf(z9));
            }
        }
    }

    private void A(j jVar, k.d dVar) {
        dVar.success(this.f15408j.H());
    }

    private void B(j jVar, k.d dVar) {
        dVar.success(this.f15408j.I());
    }

    private void C(j jVar, k.d dVar) {
        Map map = (Map) l.a(jVar.b(), Map.class).e();
        if (map == null) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Schedule data is invalid", "arguments.invalid.schedule.data");
        }
        Map map2 = (Map) l.b(map, "schedule", Map.class).e();
        if (map2 == null) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Schedule data is invalid", "arguments.invalid.schedule.data");
        }
        g9.m T = g9.m.T(map2);
        if (T == null) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Schedule data is invalid", "arguments.invalid.schedule.data");
        }
        Calendar J = this.f15408j.J(T, (Calendar) l.b(map, "fixedDate", Calendar.class).d(k9.d.g().e()));
        dVar.success(J == null ? null : k9.d.g().d(J));
    }

    private void D(j jVar, k.d dVar) {
        dVar.success(this.f15408j.L());
    }

    private void E(j jVar, k.d dVar) {
        dVar.success(Integer.valueOf(this.f15408j.M()));
    }

    private void F(j jVar, k.d dVar) {
        Map map = (Map) jVar.b();
        if (map == null) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "MISSING_ARGUMENTS", "Arguments are missing", "arguments.required");
        }
        String str = (String) map.get("defaultIcon");
        List<Object> list = (List) map.get("initializeChannels");
        List<Object> list2 = (List) map.get("initializeChannelGroups");
        Boolean bool = (Boolean) map.get("debug");
        Boolean valueOf = Boolean.valueOf(bool != null && bool.booleanValue());
        Object obj = map.get("awesomeDartBGHandle");
        this.f15408j.O(str, list, list2, Long.valueOf(obj == null ? 0L : ((Number) obj).longValue()), valueOf.booleanValue());
        if (t8.a.f15586h.booleanValue()) {
            e9.a.a("AwesomeNotificationsPlugin", "Awesome Notifications Flutter plugin initialized");
        }
        dVar.success(Boolean.TRUE);
    }

    private void G(j jVar, k.d dVar) {
        Integer num = (Integer) jVar.b();
        if (num == null) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "MISSING_ARGUMENTS", "Id is required", "arguments.required");
        }
        dVar.success(Boolean.valueOf(this.f15408j.Q(num.intValue())));
    }

    private void H(j jVar, k.d dVar) {
        List<g9.l> R = this.f15408j.R();
        ArrayList arrayList = new ArrayList();
        if (R != null) {
            for (g9.l lVar : R) {
                arrayList.add(lVar.P());
            }
        }
        dVar.success(arrayList);
    }

    private void I(j jVar, k.d dVar) {
        String str;
        String str2 = (String) jVar.b();
        if (this.f15409k.e(str2).booleanValue()) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Empty channel key", "arguments.invalid.channel.key");
        }
        boolean W = this.f15408j.W(str2);
        if (t8.a.f15586h.booleanValue()) {
            if (W) {
                str = "Channel removed";
            } else {
                str = "Channel '" + str2 + "' not found";
            }
            e9.a.a("AwesomeNotificationsPlugin", str);
        }
        dVar.success(Boolean.valueOf(W));
    }

    private void J(j jVar, k.d dVar) {
        this.f15408j.Y();
        dVar.success(null);
    }

    private void K(j jVar, k.d dVar) {
        int intValue = ((Integer) l.a(jVar.b(), Integer.class).d(-1)).intValue();
        if (intValue < 0) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Invalid Badge value", "arguments.invalid.badge.value");
        }
        this.f15408j.d0(Integer.valueOf(intValue));
        dVar.success(Boolean.TRUE);
    }

    private void L(j jVar, k.d dVar) {
        Map<String, Object> map = (Map) l.a(jVar.b(), Map.class).e();
        if (map == null) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Channel data is missing", "arguments.invalid.channel.data");
        }
        g9.f d10 = new g9.f().d(map);
        if (d10 == null) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Channel data is invalid", "arguments.invalid.channel.data");
        }
        Object obj = map.get("forceUpdate");
        dVar.success(Boolean.valueOf(this.f15408j.Z(d10, obj != null && Boolean.parseBoolean(obj.toString()))));
    }

    private void M(j jVar, k.d dVar) {
        Map map = (Map) jVar.b();
        if (map == null) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "MISSING_ARGUMENTS", "Arguments are missing", "arguments.required");
        }
        Object obj = map.get("createdHandle");
        Object obj2 = map.get("displayedHandle");
        Object obj3 = map.get("actionHandle");
        Object obj4 = map.get("dismissedHandle");
        long longValue = obj == null ? 0L : ((Number) obj).longValue();
        long longValue2 = obj2 == null ? 0L : ((Number) obj2).longValue();
        long longValue3 = obj3 == null ? 0L : ((Number) obj3).longValue();
        long longValue4 = obj4 == null ? 0L : ((Number) obj4).longValue();
        this.f15408j.g(this.f15407i);
        this.f15408j.c0(Long.valueOf(longValue), Long.valueOf(longValue2), Long.valueOf(longValue3), Long.valueOf(longValue4));
        boolean z9 = longValue3 != 0;
        if (!z9) {
            e9.a.e("AwesomeNotificationsPlugin", "Attention: there is no valid static method to receive notification actions in background");
        }
        dVar.success(Boolean.valueOf(z9));
    }

    private void N(j jVar, k.d dVar) {
        dVar.success(Boolean.valueOf(this.f15408j.e0((String) jVar.b())));
    }

    private void O(j jVar, k.d dVar) {
        Map map = (Map) l.a(jVar.b(), Map.class).e();
        if (map == null) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "MISSING_ARGUMENTS", "Arguments are missing", "arguments.required");
        }
        String str = (String) map.get("channelKey");
        List<String> list = (List) map.get("permissions");
        if (list == null) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Permission list is required", "arguments.required.permissionList");
        }
        if (list.isEmpty()) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Permission list cannot be empty", "arguments.required.permissionList");
        }
        dVar.success(this.f15408j.f0(str, list));
    }

    private void P(j jVar, k.d dVar) {
        Map<String, Object> map = (Map) l.a(jVar.b(), Map.class).e();
        if (map == null) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "MISSING_ARGUMENTS", "Arguments are missing", "arguments.required");
        }
        g9.l d10 = new g9.l().d((Map) map.get("notificationModel"));
        if (d10 == null) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Foreground notification is invalid", "arguments.invalid.notificationModel");
        }
        me.carda.awesome_notifications.core.enumerators.d r9 = d10.r(map, "startMode", me.carda.awesome_notifications.core.enumerators.d.class, me.carda.awesome_notifications.core.enumerators.d.stick);
        me.carda.awesome_notifications.core.enumerators.c q10 = d10.q(map, "foregroundServiceType", me.carda.awesome_notifications.core.enumerators.c.class, me.carda.awesome_notifications.core.enumerators.c.none);
        if (r9 == null) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Foreground start type is required", "arguments.invalid.foreground.startType");
        }
        if (q10 == null) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "foregroundServiceType is required", "arguments.invalid.foreground.serviceType");
        }
        this.f15408j.j0(d10, r9, q10);
    }

    private void Q(j jVar, k.d dVar) {
        this.f15408j.k0((Integer) jVar.a("id"));
        dVar.success(null);
    }

    private void R(j jVar, k.d dVar) {
        Map map = (Map) l.a(jVar.b(), Map.class).e();
        if (map == null) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "MISSING_ARGUMENTS", "Arguments are missing", "arguments.required");
        }
        if (!map.containsKey("permissions")) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Permission list is required", "arguments.required.permissionList");
        }
        String str = (String) map.get("channelKey");
        List<String> list = (List) map.get("permissions");
        if (k9.k.a(list)) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Permission list is required", "arguments.required.permissionList");
        }
        this.f15408j.X(this.f15403e.getActivity(), str, list, new h(dVar));
    }

    private void S(j jVar, k.d dVar) {
        this.f15408j.i0(new f(dVar));
    }

    private void T(j jVar, k.d dVar) {
        this.f15408j.g0(new g(dVar));
    }

    private void U(j jVar, k.d dVar) {
        this.f15408j.h0((String) jVar.b(), new e(dVar));
    }

    private void V(Context context) {
        this.f15406h.e(null);
        this.f15406h = null;
        t8.a aVar = this.f15408j;
        if (aVar != null) {
            aVar.v(this.f15407i);
            this.f15408j.A();
            this.f15408j = null;
        }
        if (t8.a.f15586h.booleanValue()) {
            e9.a.a("AwesomeNotificationsPlugin", "Awesome Notifications plugin detached from Android " + Build.VERSION.SDK_INT);
        }
    }

    private void a(Context context, k kVar) {
        this.f15406h = kVar;
        kVar.e(this);
        try {
            s8.a.b();
            this.f15408j = new t8.a(context);
            if (t8.a.f15586h.booleanValue()) {
                e9.a.a("AwesomeNotificationsPlugin", "Awesome Notifications plugin attached to Android " + Build.VERSION.SDK_INT);
            }
        } catch (b9.a unused) {
        } catch (Exception e10) {
            b9.b.e().g("AwesomeNotificationsPlugin", "UNKNOWN_EXCEPTION", "An exception was found while attaching awesome notifications plugin", e10);
        }
    }

    private void e(j jVar, k.d dVar) {
        dVar.success(this.f15408j.e());
    }

    private void f(j jVar, k.d dVar) {
        this.f15408j.h();
        if (t8.a.f15586h.booleanValue()) {
            e9.a.a("AwesomeNotificationsPlugin", "All notifications was cancelled");
        }
        dVar.success(Boolean.TRUE);
    }

    private void g(j jVar, k.d dVar) {
        this.f15408j.i();
        if (t8.a.f15586h.booleanValue()) {
            e9.a.a("AwesomeNotificationsPlugin", "All notifications scheduled was cancelled");
        }
        dVar.success(Boolean.TRUE);
    }

    private void h(j jVar, k.d dVar) {
        StringBuilder sb;
        String str;
        Integer num = (Integer) jVar.b();
        if (num == null || num.intValue() < 0) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Invalid id value", "arguments.invalid.dismiss.id");
        }
        boolean j10 = this.f15408j.j(num);
        if (t8.a.f15586h.booleanValue()) {
            if (j10) {
                sb = new StringBuilder();
                sb.append("Notification ");
                sb.append(num);
                str = " cancelled";
            } else {
                sb = new StringBuilder();
                sb.append("Notification ");
                sb.append(num);
                str = " was not found";
            }
            sb.append(str);
            e9.a.a("AwesomeNotificationsPlugin", sb.toString());
        }
        dVar.success(Boolean.valueOf(j10));
    }

    private void i(j jVar, k.d dVar) {
        StringBuilder sb;
        String str;
        String str2 = (String) jVar.b();
        if (this.f15409k.e(str2).booleanValue()) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Invalid channel Key value", "arguments.invalid.dismiss.channelKey");
        }
        boolean k10 = this.f15408j.k(str2);
        if (t8.a.f15586h.booleanValue()) {
            if (k10) {
                sb = new StringBuilder();
                sb.append("Notifications and schedules from channel ");
                sb.append(str2);
                str = " canceled";
            } else {
                sb = new StringBuilder();
                sb.append("Notifications and schedules from channel ");
                sb.append(str2);
                str = " not found";
            }
            sb.append(str);
            e9.a.a("AwesomeNotificationsPlugin", sb.toString());
        }
        dVar.success(Boolean.valueOf(k10));
    }

    private void j(j jVar, k.d dVar) {
        StringBuilder sb;
        String str;
        String str2 = (String) jVar.b();
        if (this.f15409k.e(str2).booleanValue()) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Invalid groupKey value", "arguments.invalid.dismiss.groupKey");
        }
        boolean l10 = this.f15408j.l(str2);
        if (t8.a.f15586h.booleanValue()) {
            if (l10) {
                sb = new StringBuilder();
                sb.append("Notifications and schedules from group ");
                sb.append(str2);
                str = " canceled";
            } else {
                sb = new StringBuilder();
                sb.append("Notifications and schedules from group ");
                sb.append(str2);
                str = " not found to be";
            }
            sb.append(str);
            e9.a.a("AwesomeNotificationsPlugin", sb.toString());
        }
        dVar.success(Boolean.valueOf(l10));
    }

    private void k(j jVar, k.d dVar) {
        StringBuilder sb;
        String str;
        Integer num = (Integer) jVar.b();
        if (num == null || num.intValue() < 0) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Invalid id value", "arguments.invalid.dismiss.id");
        }
        boolean m10 = this.f15408j.m(num);
        if (t8.a.f15586h.booleanValue()) {
            if (m10) {
                sb = new StringBuilder();
                sb.append("Schedule ");
                sb.append(num);
                str = " cancelled";
            } else {
                sb = new StringBuilder();
                sb.append("Schedule ");
                sb.append(num);
                str = " was not found";
            }
            sb.append(str);
            e9.a.a("AwesomeNotificationsPlugin", sb.toString());
        }
        dVar.success(Boolean.valueOf(m10));
    }

    private void l(j jVar, k.d dVar) {
        StringBuilder sb;
        String str;
        String str2 = (String) jVar.b();
        if (this.f15409k.e(str2).booleanValue()) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Invalid channel Key value", "arguments.invalid.dismiss.channelKey");
        }
        boolean n10 = this.f15408j.n(str2);
        if (t8.a.f15586h.booleanValue()) {
            if (n10) {
                sb = new StringBuilder();
                sb.append("Scheduled Notifications from channel ");
                sb.append(str2);
                str = " canceled";
            } else {
                sb = new StringBuilder();
                sb.append("Scheduled Notifications from channel ");
                sb.append(str2);
                str = " not found";
            }
            sb.append(str);
            e9.a.a("AwesomeNotificationsPlugin", sb.toString());
        }
        dVar.success(Boolean.valueOf(n10));
    }

    private void m(j jVar, k.d dVar) {
        StringBuilder sb;
        String str;
        String str2 = (String) jVar.b();
        if (this.f15409k.e(str2).booleanValue()) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Invalid groupKey value", "arguments.invalid.dismiss.groupKey");
        }
        boolean o10 = this.f15408j.o(str2);
        if (t8.a.f15586h.booleanValue()) {
            if (o10) {
                sb = new StringBuilder();
                sb.append("Scheduled Notifications from group ");
                sb.append(str2);
                str = " canceled";
            } else {
                sb = new StringBuilder();
                sb.append("Scheduled Notifications from group ");
                sb.append(str2);
                str = " not found";
            }
            sb.append(str);
            e9.a.a("AwesomeNotificationsPlugin", sb.toString());
        }
        dVar.success(Boolean.valueOf(o10));
    }

    private void n(j jVar, k.d dVar) {
        Map map = (Map) l.a(jVar.b(), Map.class).e();
        if (map == null) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "MISSING_ARGUMENTS", "Arguments are missing", "arguments.required");
        }
        String str = (String) map.get("channelKey");
        List<String> list = (List) map.get("permissions");
        if (k9.k.a(list)) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Permission list is required", "arguments.required.permissionList");
        }
        dVar.success(this.f15408j.f(str, list));
    }

    private void o(j jVar, k.d dVar) {
        this.f15408j.s();
        dVar.success(null);
    }

    private void p(j jVar, k.d dVar) {
        Map<String, Object> map = (Map) jVar.b();
        if (map == null) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "MISSING_ARGUMENTS", "Arguments are missing", "arguments.required");
        }
        g9.l d10 = new g9.l().d(map);
        if (d10 == null) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Notification content is invalid", "arguments.required.notificationModel.data");
        }
        this.f15408j.t(d10, new i(dVar));
    }

    private void q(j jVar, k.d dVar) {
        dVar.success(Integer.valueOf(this.f15408j.u()));
    }

    private void r(j jVar, k.d dVar) {
        this.f15408j.w();
        if (t8.a.f15586h.booleanValue()) {
            e9.a.a("AwesomeNotificationsPlugin", "All notifications was dismissed");
        }
        dVar.success(Boolean.TRUE);
    }

    private void s(j jVar, k.d dVar) {
        StringBuilder sb;
        String str;
        Integer num = (Integer) jVar.b();
        if (num == null || num.intValue() < 0) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Invalid id value", "arguments.invalid.dismiss.id");
        }
        boolean x9 = this.f15408j.x(num);
        if (t8.a.f15586h.booleanValue()) {
            if (x9) {
                sb = new StringBuilder();
                sb.append("Notification ");
                sb.append(num);
                str = " dismissed";
            } else {
                sb = new StringBuilder();
                sb.append("Notification ");
                sb.append(num);
                str = " was not found";
            }
            sb.append(str);
            e9.a.a("AwesomeNotificationsPlugin", sb.toString());
        }
        dVar.success(Boolean.valueOf(x9));
    }

    private void t(j jVar, k.d dVar) {
        StringBuilder sb;
        String str;
        String str2 = (String) jVar.b();
        if (this.f15409k.e(str2).booleanValue()) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Invalid channel Key value", "arguments.invalid.dismiss.channelKey");
        }
        boolean y9 = this.f15408j.y(str2);
        if (t8.a.f15586h.booleanValue()) {
            if (y9) {
                sb = new StringBuilder();
                sb.append("Notifications from channel ");
                sb.append(str2);
                str = " dismissed";
            } else {
                sb = new StringBuilder();
                sb.append("Notifications from channel ");
                sb.append(str2);
                str = " not found";
            }
            sb.append(str);
            e9.a.a("AwesomeNotificationsPlugin", sb.toString());
        }
        dVar.success(Boolean.valueOf(y9));
    }

    private void u(j jVar, k.d dVar) {
        StringBuilder sb;
        String str;
        String str2 = (String) jVar.b();
        if (this.f15409k.e(str2).booleanValue()) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Invalid groupKey value", "arguments.invalid.dismiss.groupKey");
        }
        boolean z9 = this.f15408j.z(str2);
        if (t8.a.f15586h.booleanValue()) {
            if (z9) {
                sb = new StringBuilder();
                sb.append("Notifications from group ");
                sb.append(str2);
                str = " dismissed";
            } else {
                sb = new StringBuilder();
                sb.append("Notifications from group ");
                sb.append(str2);
                str = " not found";
            }
            sb.append(str);
            e9.a.a("AwesomeNotificationsPlugin", sb.toString());
        }
        dVar.success(Boolean.valueOf(z9));
    }

    private void v(j jVar, k.d dVar) {
        dVar.success(this.f15408j.C());
    }

    private void w(j jVar, k.d dVar) {
        dVar.success(Integer.valueOf(this.f15408j.F()));
    }

    private void x(j jVar, k.d dVar) {
        String str = (String) jVar.b();
        if (str == null) {
            throw b9.b.e().c("AwesomeNotificationsPlugin", "INVALID_ARGUMENTS", "Bitmap reference is required", "arguments.invalid.bitmapReference");
        }
        this.f15408j.E(str, new d(dVar));
    }

    private void y(j jVar, k.d dVar) {
        h9.a G = this.f15408j.G(!Boolean.FALSE.equals(jVar.b()));
        dVar.success(G == null ? null : G.P());
    }

    private void z(j jVar, k.d dVar) {
        dVar.success(t8.a.D().g());
    }

    @Override // f7.n
    public boolean d(Intent intent) {
        try {
            return this.f15408j.q(intent);
        } catch (Exception e10) {
            b9.b e11 = b9.b.e();
            e11.g("AwesomeNotificationsPlugin", "UNKNOWN_EXCEPTION", "unexpectedError.fcm." + e10.getClass().getSimpleName(), e10);
            return false;
        }
    }

    @Override // y6.a
    public void onAttachedToActivity(y6.c cVar) {
        try {
            this.f15403e = cVar;
            cVar.e(this.f15404f);
            this.f15403e.a(this.f15405g);
            t8.a aVar = this.f15408j;
            if (aVar != null) {
                aVar.p(cVar.getActivity());
            }
            this.f15403e.f(this);
        } catch (Exception e10) {
            b9.b e11 = b9.b.e();
            e11.g("AwesomeNotificationsPlugin", "UNKNOWN_EXCEPTION", "unexpectedError.fcm." + e10.getClass().getSimpleName(), e10);
        }
    }

    @Override // x6.a
    public void onAttachedToEngine(a.b bVar) {
        a(bVar.a(), new k(bVar.b(), "awesome_notifications"));
        if (t8.a.f15586h.booleanValue()) {
            e9.a.a("AwesomeNotificationsPlugin", "Awesome Notifications attached to engine for Android " + Build.VERSION.SDK_INT);
        }
    }

    @Override // y6.a
    public void onDetachedFromActivity() {
        this.f15403e.c(this.f15404f);
        this.f15403e.b(this.f15405g);
        this.f15403e.d(this);
        this.f15403e = null;
    }

    @Override // y6.a
    public void onDetachedFromActivityForConfigChanges() {
        this.f15403e.c(this.f15404f);
        this.f15403e.b(this.f15405g);
        this.f15403e.d(this);
        this.f15403e = null;
    }

    @Override // x6.a
    public void onDetachedFromEngine(a.b bVar) {
        V(bVar.a());
    }

    @Override // f7.k.c
    public void onMethodCall(j jVar, k.d dVar) {
        b9.a e10;
        if (this.f15408j == null) {
            b9.a c10 = b9.b.e().c("AwesomeNotificationsPlugin", "INITIALIZATION_EXCEPTION", "Awesome notifications is currently not available", "initialization.awesomeNotifications.core");
            dVar.error(c10.a(), c10.getMessage(), c10.b());
            return;
        }
        try {
            String str = jVar.f8863a;
            char c11 = 65535;
            switch (str.hashCode()) {
                case -2098038985:
                    if (str.equals("showNotificationPage")) {
                        c11 = 4;
                        break;
                    }
                    break;
                case -2042497058:
                    if (str.equals("getDrawableData")) {
                        c11 = 2;
                        break;
                    }
                    break;
                case -1965356877:
                    if (str.equals("isNotificationAllowed")) {
                        c11 = 3;
                        break;
                    }
                    break;
                case -1856810105:
                    if (str.equals("shouldShowRationale")) {
                        c11 = '\b';
                        break;
                    }
                    break;
                case -1801454876:
                    if (str.equals("getInitialAction")) {
                        c11 = 14;
                        break;
                    }
                    break;
                case -1741362751:
                    if (str.equals("cancelNotificationsByChannelKey")) {
                        c11 = '\"';
                        break;
                    }
                    break;
                case -1703770220:
                    if (str.equals("resetBadge")) {
                        c11 = 26;
                        break;
                    }
                    break;
                case -1365372413:
                    if (str.equals("showAlarmPage")) {
                        c11 = 5;
                        break;
                    }
                    break;
                case -1290009441:
                    if (str.equals("getAppLifeCycle")) {
                        c11 = 19;
                        break;
                    }
                    break;
                case -1180812839:
                    if (str.equals("cancelSchedulesByGroupKey")) {
                        c11 = '$';
                        break;
                    }
                    break;
                case -1178233329:
                    if (str.equals("createNewNotification")) {
                        c11 = '\f';
                        break;
                    }
                    break;
                case -805784615:
                    if (str.equals("listAllSchedules")) {
                        c11 = '\r';
                        break;
                    }
                    break;
                case -793150793:
                    if (str.equals("getNextDate")) {
                        c11 = 16;
                        break;
                    }
                    break;
                case -510652267:
                    if (str.equals("dismissNotification")) {
                        c11 = 29;
                        break;
                    }
                    break;
                case -500377545:
                    if (str.equals("getLocalTimeZoneIdentifier")) {
                        c11 = 17;
                        break;
                    }
                    break;
                case -410224827:
                    if (str.equals("startForeground")) {
                        c11 = ')';
                        break;
                    }
                    break;
                case -248532251:
                    if (str.equals("stopForeground")) {
                        c11 = '*';
                        break;
                    }
                    break;
                case -211723204:
                    if (str.equals("getAllActiveNotificationIds")) {
                        c11 = 11;
                        break;
                    }
                    break;
                case -202063268:
                    if (str.equals("checkPermissions")) {
                        c11 = 7;
                        break;
                    }
                    break;
                case -156645165:
                    if (str.equals("setEventHandles")) {
                        c11 = 1;
                        break;
                    }
                    break;
                case -6481999:
                    if (str.equals("dismissNotificationsByChannelKey")) {
                        c11 = ' ';
                        break;
                    }
                    break;
                case 88985229:
                    if (str.equals("clearStoredActions")) {
                        c11 = 15;
                        break;
                    }
                    break;
                case 210778773:
                    if (str.equals("cancelSchedulesByChannelKey")) {
                        c11 = '!';
                        break;
                    }
                    break;
                case 277436886:
                    if (str.equals("setNotificationChannel")) {
                        c11 = 20;
                        break;
                    }
                    break;
                case 314360837:
                    if (str.equals("cancelNotificationsByGroupKey")) {
                        c11 = '%';
                        break;
                    }
                    break;
                case 459085428:
                    if (str.equals("removeNotificationChannel")) {
                        c11 = 21;
                        break;
                    }
                    break;
                case 466410921:
                    if (str.equals("showGlobalDndPage")) {
                        c11 = 6;
                        break;
                    }
                    break;
                case 476295833:
                    if (str.equals("requestNotifications")) {
                        c11 = '\t';
                        break;
                    }
                    break;
                case 710681733:
                    if (str.equals("cancelNotification")) {
                        c11 = 30;
                        break;
                    }
                    break;
                case 757156642:
                    if (str.equals("getBadgeCount")) {
                        c11 = 22;
                        break;
                    }
                    break;
                case 758623733:
                    if (str.equals("dismissNotificationsByGroupKey")) {
                        c11 = '#';
                        break;
                    }
                    break;
                case 814504207:
                    if (str.equals("getLocalization")) {
                        c11 = 28;
                        break;
                    }
                    break;
                case 871091088:
                    if (str.equals("initialize")) {
                        c11 = 0;
                        break;
                    }
                    break;
                case 1048987573:
                    if (str.equals("cancelAllSchedules")) {
                        c11 = '\'';
                        break;
                    }
                    break;
                case 1175448219:
                    if (str.equals("isNotificationActive")) {
                        c11 = '\n';
                        break;
                    }
                    break;
                case 1228036977:
                    if (str.equals("dismissAllNotifications")) {
                        c11 = '&';
                        break;
                    }
                    break;
                case 1438018736:
                    if (str.equals("getUtcTimeZoneIdentifier")) {
                        c11 = 18;
                        break;
                    }
                    break;
                case 1531287854:
                    if (str.equals("setBadgeCount")) {
                        c11 = 23;
                        break;
                    }
                    break;
                case 1665796913:
                    if (str.equals("cancelSchedule")) {
                        c11 = 31;
                        break;
                    }
                    break;
                case 1693644641:
                    if (str.equals("cancelAllNotifications")) {
                        c11 = '(';
                        break;
                    }
                    break;
                case 1725256731:
                    if (str.equals("setLocalization")) {
                        c11 = 27;
                        break;
                    }
                    break;
                case 1815497130:
                    if (str.equals("incBadgeCount")) {
                        c11 = 24;
                        break;
                    }
                    break;
                case 2120767694:
                    if (str.equals("decBadgeCount")) {
                        c11 = 25;
                        break;
                    }
                    break;
            }
            switch (c11) {
                case 0:
                    F(jVar, dVar);
                    return;
                case 1:
                    M(jVar, dVar);
                    return;
                case 2:
                    x(jVar, dVar);
                    return;
                case 3:
                    e(jVar, dVar);
                    return;
                case 4:
                    U(jVar, dVar);
                    return;
                case 5:
                    S(jVar, dVar);
                    return;
                case 6:
                    T(jVar, dVar);
                    return;
                case 7:
                    n(jVar, dVar);
                    return;
                case '\b':
                    O(jVar, dVar);
                    return;
                case '\t':
                    R(jVar, dVar);
                    return;
                case '\n':
                    G(jVar, dVar);
                    return;
                case 11:
                    v(jVar, dVar);
                    return;
                case '\f':
                    p(jVar, dVar);
                    return;
                case '\r':
                    H(jVar, dVar);
                    return;
                case 14:
                    y(jVar, dVar);
                    return;
                case 15:
                    o(jVar, dVar);
                    return;
                case 16:
                    C(jVar, dVar);
                    return;
                case 17:
                    A(jVar, dVar);
                    return;
                case 18:
                    D(jVar, dVar);
                    return;
                case 19:
                    z(jVar, dVar);
                    return;
                case 20:
                    L(jVar, dVar);
                    return;
                case 21:
                    I(jVar, dVar);
                    return;
                case 22:
                    w(jVar, dVar);
                    return;
                case 23:
                    K(jVar, dVar);
                    return;
                case 24:
                    E(jVar, dVar);
                    return;
                case 25:
                    q(jVar, dVar);
                    return;
                case 26:
                    J(jVar, dVar);
                    return;
                case 27:
                    N(jVar, dVar);
                    return;
                case 28:
                    B(jVar, dVar);
                    return;
                case 29:
                    s(jVar, dVar);
                    return;
                case 30:
                    h(jVar, dVar);
                    return;
                case 31:
                    k(jVar, dVar);
                    return;
                case ' ':
                    t(jVar, dVar);
                    return;
                case '!':
                    l(jVar, dVar);
                    return;
                case '\"':
                    i(jVar, dVar);
                    return;
                case '#':
                    u(jVar, dVar);
                    return;
                case '$':
                    m(jVar, dVar);
                    return;
                case '%':
                    j(jVar, dVar);
                    return;
                case '&':
                    r(jVar, dVar);
                    return;
                case '\'':
                    g(jVar, dVar);
                    return;
                case '(':
                    f(jVar, dVar);
                    return;
                case ')':
                    P(jVar, dVar);
                    return;
                case '*':
                    Q(jVar, dVar);
                    return;
                default:
                    dVar.notImplemented();
                    return;
            }
        } catch (b9.a e11) {
            e10 = e11;
            dVar.error(e10.a(), e10.getMessage(), e10.b());
        } catch (Exception e12) {
            b9.b e13 = b9.b.e();
            e10 = e13.b("AwesomeNotificationsPlugin", "UNKNOWN_EXCEPTION", "unexpectedError." + e12.getClass().getSimpleName(), e12);
            dVar.error(e10.a(), e10.getMessage(), e10.b());
        }
    }

    @Override // y6.a
    public void onReattachedToActivityForConfigChanges(y6.c cVar) {
        this.f15403e = cVar;
        cVar.e(this.f15404f);
        this.f15403e.a(this.f15405g);
        this.f15403e.f(this);
    }
}
