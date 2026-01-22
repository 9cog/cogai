package k7;

import f7.a;
import java.util.List;
import java.util.Map;
import k7.z;
/* loaded from: classes.dex */
public interface z {

    /* renamed from: c  reason: collision with root package name */
    public static final a f11368c = a.f11369a;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f11369a = new a();

        /* renamed from: b  reason: collision with root package name */
        private static final o7.e<a0> f11370b;

        /* renamed from: k7.z$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static final class C0173a extends kotlin.jvm.internal.l implements y7.a<a0> {

            /* renamed from: e  reason: collision with root package name */
            public static final C0173a f11371e = new C0173a();

            C0173a() {
                super(0);
            }

            @Override // y7.a
            /* renamed from: a */
            public final a0 invoke() {
                return a0.f11217d;
            }
        }

        static {
            o7.e<a0> a10;
            a10 = o7.g.a(C0173a.f11371e);
            f11370b = a10;
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void A(z zVar, Object obj, a.e reply) {
            long longValue;
            List b10;
            kotlin.jvm.internal.k.e(reply, "reply");
            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.k.c(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Object obj3 = list.get(1);
            if (obj3 instanceof Integer) {
                longValue = ((Number) obj3).intValue();
            } else {
                kotlin.jvm.internal.k.c(obj3, "null cannot be cast to non-null type kotlin.Long");
                longValue = ((Long) obj3).longValue();
            }
            Object obj4 = list.get(2);
            kotlin.jvm.internal.k.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
            try {
                zVar.m(str, longValue, (d0) obj4);
                b10 = p7.m.b(null);
            } catch (Throwable th) {
                b10 = l.b(th);
            }
            reply.a(b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void B(z zVar, Object obj, a.e reply) {
            List b10;
            kotlin.jvm.internal.k.e(reply, "reply");
            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.k.c(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Object obj3 = list.get(1);
            kotlin.jvm.internal.k.c(obj3, "null cannot be cast to non-null type kotlin.Double");
            double doubleValue = ((Double) obj3).doubleValue();
            Object obj4 = list.get(2);
            kotlin.jvm.internal.k.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
            try {
                zVar.l(str, doubleValue, (d0) obj4);
                b10 = p7.m.b(null);
            } catch (Throwable th) {
                b10 = l.b(th);
            }
            reply.a(b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void p(z zVar, Object obj, a.e reply) {
            List b10;
            kotlin.jvm.internal.k.e(reply, "reply");
            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.k.c(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Object obj3 = list.get(1);
            kotlin.jvm.internal.k.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue = ((Boolean) obj3).booleanValue();
            Object obj4 = list.get(2);
            kotlin.jvm.internal.k.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
            try {
                zVar.c(str, booleanValue, (d0) obj4);
                b10 = p7.m.b(null);
            } catch (Throwable th) {
                b10 = l.b(th);
            }
            reply.a(b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(z zVar, Object obj, a.e reply) {
            List b10;
            kotlin.jvm.internal.k.e(reply, "reply");
            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.k.c(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Object obj3 = list.get(1);
            kotlin.jvm.internal.k.c(obj3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            List<String> list2 = (List) obj3;
            Object obj4 = list.get(2);
            kotlin.jvm.internal.k.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
            try {
                zVar.g(str, list2, (d0) obj4);
                b10 = p7.m.b(null);
            } catch (Throwable th) {
                b10 = l.b(th);
            }
            reply.a(b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r(z zVar, Object obj, a.e reply) {
            List b10;
            kotlin.jvm.internal.k.e(reply, "reply");
            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.k.c(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Object obj3 = list.get(1);
            kotlin.jvm.internal.k.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
            try {
                b10 = p7.m.b(zVar.i(str, (d0) obj3));
            } catch (Throwable th) {
                b10 = l.b(th);
            }
            reply.a(b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void s(z zVar, Object obj, a.e reply) {
            List b10;
            kotlin.jvm.internal.k.e(reply, "reply");
            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.k.c(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Object obj3 = list.get(1);
            kotlin.jvm.internal.k.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
            try {
                b10 = p7.m.b(zVar.d(str, (d0) obj3));
            } catch (Throwable th) {
                b10 = l.b(th);
            }
            reply.a(b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void t(z zVar, Object obj, a.e reply) {
            List b10;
            kotlin.jvm.internal.k.e(reply, "reply");
            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.k.c(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Object obj3 = list.get(1);
            kotlin.jvm.internal.k.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
            try {
                b10 = p7.m.b(zVar.b(str, (d0) obj3));
            } catch (Throwable th) {
                b10 = l.b(th);
            }
            reply.a(b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void u(z zVar, Object obj, a.e reply) {
            List b10;
            kotlin.jvm.internal.k.e(reply, "reply");
            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.k.c(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Object obj3 = list.get(1);
            kotlin.jvm.internal.k.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
            try {
                b10 = p7.m.b(zVar.k(str, (d0) obj3));
            } catch (Throwable th) {
                b10 = l.b(th);
            }
            reply.a(b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void v(z zVar, Object obj, a.e reply) {
            List b10;
            kotlin.jvm.internal.k.e(reply, "reply");
            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.k.c(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Object obj3 = list.get(1);
            kotlin.jvm.internal.k.c(obj3, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
            try {
                b10 = p7.m.b(zVar.e(str, (d0) obj3));
            } catch (Throwable th) {
                b10 = l.b(th);
            }
            reply.a(b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void w(z zVar, Object obj, a.e reply) {
            List b10;
            kotlin.jvm.internal.k.e(reply, "reply");
            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            List<String> list2 = (List) list.get(0);
            Object obj2 = list.get(1);
            kotlin.jvm.internal.k.c(obj2, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
            try {
                zVar.j(list2, (d0) obj2);
                b10 = p7.m.b(null);
            } catch (Throwable th) {
                b10 = l.b(th);
            }
            reply.a(b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void x(z zVar, Object obj, a.e reply) {
            List b10;
            kotlin.jvm.internal.k.e(reply, "reply");
            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            List<String> list2 = (List) list.get(0);
            Object obj2 = list.get(1);
            kotlin.jvm.internal.k.c(obj2, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
            try {
                b10 = p7.m.b(zVar.f(list2, (d0) obj2));
            } catch (Throwable th) {
                b10 = l.b(th);
            }
            reply.a(b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void y(z zVar, Object obj, a.e reply) {
            List b10;
            kotlin.jvm.internal.k.e(reply, "reply");
            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            List<String> list2 = (List) list.get(0);
            Object obj2 = list.get(1);
            kotlin.jvm.internal.k.c(obj2, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
            try {
                b10 = p7.m.b(zVar.a(list2, (d0) obj2));
            } catch (Throwable th) {
                b10 = l.b(th);
            }
            reply.a(b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void z(z zVar, Object obj, a.e reply) {
            List b10;
            kotlin.jvm.internal.k.e(reply, "reply");
            kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.k.c(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Object obj3 = list.get(1);
            kotlin.jvm.internal.k.c(obj3, "null cannot be cast to non-null type kotlin.String");
            String str2 = (String) obj3;
            Object obj4 = list.get(2);
            kotlin.jvm.internal.k.c(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
            try {
                zVar.h(str, str2, (d0) obj4);
                b10 = p7.m.b(null);
            } catch (Throwable th) {
                b10 = l.b(th);
            }
            reply.a(b10);
        }

        public final f7.i<Object> n() {
            return f11370b.getValue();
        }

        public final void o(f7.c binaryMessenger, final z zVar) {
            kotlin.jvm.internal.k.e(binaryMessenger, "binaryMessenger");
            f7.a aVar = new f7.a(binaryMessenger, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setBool", n(), binaryMessenger.b());
            if (zVar != null) {
                aVar.e(new a.d() { // from class: k7.m
                    @Override // f7.a.d
                    public final void a(Object obj, a.e eVar) {
                        z.a.p(z.this, obj, eVar);
                    }
                });
            } else {
                aVar.e(null);
            }
            f7.a aVar2 = new f7.a(binaryMessenger, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setString", n(), binaryMessenger.b());
            if (zVar != null) {
                aVar2.e(new a.d() { // from class: k7.t
                    @Override // f7.a.d
                    public final void a(Object obj, a.e eVar) {
                        z.a.z(z.this, obj, eVar);
                    }
                });
            } else {
                aVar2.e(null);
            }
            f7.a aVar3 = new f7.a(binaryMessenger, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setInt", n(), binaryMessenger.b());
            if (zVar != null) {
                aVar3.e(new a.d() { // from class: k7.u
                    @Override // f7.a.d
                    public final void a(Object obj, a.e eVar) {
                        z.a.A(z.this, obj, eVar);
                    }
                });
            } else {
                aVar3.e(null);
            }
            f7.a aVar4 = new f7.a(binaryMessenger, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setDouble", n(), binaryMessenger.b());
            if (zVar != null) {
                aVar4.e(new a.d() { // from class: k7.v
                    @Override // f7.a.d
                    public final void a(Object obj, a.e eVar) {
                        z.a.B(z.this, obj, eVar);
                    }
                });
            } else {
                aVar4.e(null);
            }
            f7.a aVar5 = new f7.a(binaryMessenger, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setStringList", n(), binaryMessenger.b());
            if (zVar != null) {
                aVar5.e(new a.d() { // from class: k7.w
                    @Override // f7.a.d
                    public final void a(Object obj, a.e eVar) {
                        z.a.q(z.this, obj, eVar);
                    }
                });
            } else {
                aVar5.e(null);
            }
            f7.a aVar6 = new f7.a(binaryMessenger, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getString", n());
            if (zVar != null) {
                aVar6.e(new a.d() { // from class: k7.x
                    @Override // f7.a.d
                    public final void a(Object obj, a.e eVar) {
                        z.a.r(z.this, obj, eVar);
                    }
                });
            } else {
                aVar6.e(null);
            }
            f7.a aVar7 = new f7.a(binaryMessenger, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getBool", n());
            if (zVar != null) {
                aVar7.e(new a.d() { // from class: k7.y
                    @Override // f7.a.d
                    public final void a(Object obj, a.e eVar) {
                        z.a.s(z.this, obj, eVar);
                    }
                });
            } else {
                aVar7.e(null);
            }
            f7.a aVar8 = new f7.a(binaryMessenger, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getDouble", n());
            if (zVar != null) {
                aVar8.e(new a.d() { // from class: k7.n
                    @Override // f7.a.d
                    public final void a(Object obj, a.e eVar) {
                        z.a.t(z.this, obj, eVar);
                    }
                });
            } else {
                aVar8.e(null);
            }
            f7.a aVar9 = new f7.a(binaryMessenger, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getInt", n());
            if (zVar != null) {
                aVar9.e(new a.d() { // from class: k7.o
                    @Override // f7.a.d
                    public final void a(Object obj, a.e eVar) {
                        z.a.u(z.this, obj, eVar);
                    }
                });
            } else {
                aVar9.e(null);
            }
            f7.a aVar10 = new f7.a(binaryMessenger, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getStringList", n());
            if (zVar != null) {
                aVar10.e(new a.d() { // from class: k7.p
                    @Override // f7.a.d
                    public final void a(Object obj, a.e eVar) {
                        z.a.v(z.this, obj, eVar);
                    }
                });
            } else {
                aVar10.e(null);
            }
            f7.a aVar11 = new f7.a(binaryMessenger, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.clear", n(), binaryMessenger.b());
            if (zVar != null) {
                aVar11.e(new a.d() { // from class: k7.q
                    @Override // f7.a.d
                    public final void a(Object obj, a.e eVar) {
                        z.a.w(z.this, obj, eVar);
                    }
                });
            } else {
                aVar11.e(null);
            }
            f7.a aVar12 = new f7.a(binaryMessenger, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getAll", n(), binaryMessenger.b());
            if (zVar != null) {
                aVar12.e(new a.d() { // from class: k7.r
                    @Override // f7.a.d
                    public final void a(Object obj, a.e eVar) {
                        z.a.x(z.this, obj, eVar);
                    }
                });
            } else {
                aVar12.e(null);
            }
            f7.a aVar13 = new f7.a(binaryMessenger, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getKeys", n(), binaryMessenger.b());
            if (zVar != null) {
                aVar13.e(new a.d() { // from class: k7.s
                    @Override // f7.a.d
                    public final void a(Object obj, a.e eVar) {
                        z.a.y(z.this, obj, eVar);
                    }
                });
            } else {
                aVar13.e(null);
            }
        }
    }

    List<String> a(List<String> list, d0 d0Var);

    Double b(String str, d0 d0Var);

    void c(String str, boolean z9, d0 d0Var);

    Boolean d(String str, d0 d0Var);

    List<String> e(String str, d0 d0Var);

    Map<String, Object> f(List<String> list, d0 d0Var);

    void g(String str, List<String> list, d0 d0Var);

    void h(String str, String str2, d0 d0Var);

    String i(String str, d0 d0Var);

    void j(List<String> list, d0 d0Var);

    Long k(String str, d0 d0Var);

    void l(String str, double d10, d0 d0Var);

    void m(String str, long j10, d0 d0Var);
}
