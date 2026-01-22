package e7;

import e7.m;
import f7.k;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private final f7.k f8455a;

    /* renamed from: b  reason: collision with root package name */
    private g f8456b;

    /* renamed from: c  reason: collision with root package name */
    private final k.c f8457c;

    /* loaded from: classes.dex */
    class a implements k.c {
        a() {
        }

        private void b(f7.j jVar, k.d dVar) {
            try {
                m.this.f8456b.h(((Integer) jVar.b()).intValue());
                dVar.success(null);
            } catch (IllegalStateException e10) {
                dVar.error("error", m.c(e10), null);
            }
        }

        private void c(f7.j jVar, k.d dVar) {
            Map map = (Map) jVar.b();
            boolean z9 = true;
            boolean z10 = map.containsKey("hybrid") && ((Boolean) map.get("hybrid")).booleanValue();
            ByteBuffer wrap = map.containsKey("params") ? ByteBuffer.wrap((byte[]) map.get("params")) : null;
            try {
                if (z10) {
                    m.this.f8456b.g(new d(((Integer) map.get("id")).intValue(), (String) map.get("viewType"), 0.0d, 0.0d, 0.0d, 0.0d, ((Integer) map.get("direction")).intValue(), d.a.HYBRID_ONLY, wrap));
                } else {
                    if (!map.containsKey("hybridFallback") || !((Boolean) map.get("hybridFallback")).booleanValue()) {
                        z9 = false;
                    }
                    long f10 = m.this.f8456b.f(new d(((Integer) map.get("id")).intValue(), (String) map.get("viewType"), map.containsKey("top") ? ((Double) map.get("top")).doubleValue() : 0.0d, map.containsKey("left") ? ((Double) map.get("left")).doubleValue() : 0.0d, ((Double) map.get("width")).doubleValue(), ((Double) map.get("height")).doubleValue(), ((Integer) map.get("direction")).intValue(), z9 ? d.a.TEXTURE_WITH_HYBRID_FALLBACK : d.a.TEXTURE_WITH_VIRTUAL_FALLBACK, wrap));
                    if (f10 != -2) {
                        dVar.success(Long.valueOf(f10));
                        return;
                    } else if (!z9) {
                        throw new AssertionError("Platform view attempted to fall back to hybrid mode when not requested.");
                    }
                }
                dVar.success(null);
            } catch (IllegalStateException e10) {
                dVar.error("error", m.c(e10), null);
            }
        }

        private void d(f7.j jVar, k.d dVar) {
            try {
                m.this.f8456b.i(((Integer) ((Map) jVar.b()).get("id")).intValue());
                dVar.success(null);
            } catch (IllegalStateException e10) {
                dVar.error("error", m.c(e10), null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void e(k.d dVar, c cVar) {
            if (cVar == null) {
                dVar.error("error", "Failed to resize the platform view", null);
                return;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("width", Double.valueOf(cVar.f8459a));
            hashMap.put("height", Double.valueOf(cVar.f8460b));
            dVar.success(hashMap);
        }

        private void f(f7.j jVar, k.d dVar) {
            Map map = (Map) jVar.b();
            try {
                m.this.f8456b.e(((Integer) map.get("id")).intValue(), ((Double) map.get("top")).doubleValue(), ((Double) map.get("left")).doubleValue());
                dVar.success(null);
            } catch (IllegalStateException e10) {
                dVar.error("error", m.c(e10), null);
            }
        }

        private void g(f7.j jVar, final k.d dVar) {
            Map map = (Map) jVar.b();
            try {
                m.this.f8456b.d(new e(((Integer) map.get("id")).intValue(), ((Double) map.get("width")).doubleValue(), ((Double) map.get("height")).doubleValue()), new b() { // from class: e7.l
                    @Override // e7.m.b
                    public final void a(m.c cVar) {
                        m.a.e(k.d.this, cVar);
                    }
                });
            } catch (IllegalStateException e10) {
                dVar.error("error", m.c(e10), null);
            }
        }

        private void h(f7.j jVar, k.d dVar) {
            Map map = (Map) jVar.b();
            try {
                m.this.f8456b.b(((Integer) map.get("id")).intValue(), ((Integer) map.get("direction")).intValue());
                dVar.success(null);
            } catch (IllegalStateException e10) {
                dVar.error("error", m.c(e10), null);
            }
        }

        private void i(f7.j jVar, k.d dVar) {
            try {
                m.this.f8456b.a(((Boolean) jVar.b()).booleanValue());
                dVar.success(null);
            } catch (IllegalStateException e10) {
                dVar.error("error", m.c(e10), null);
            }
        }

        private void j(f7.j jVar, k.d dVar) {
            k.d dVar2;
            List list = (List) jVar.b();
            try {
                m.this.f8456b.c(new f(((Integer) list.get(0)).intValue(), (Number) list.get(1), (Number) list.get(2), ((Integer) list.get(3)).intValue(), ((Integer) list.get(4)).intValue(), list.get(5), list.get(6), ((Integer) list.get(7)).intValue(), ((Integer) list.get(8)).intValue(), (float) ((Double) list.get(9)).doubleValue(), (float) ((Double) list.get(10)).doubleValue(), ((Integer) list.get(11)).intValue(), ((Integer) list.get(12)).intValue(), ((Integer) list.get(13)).intValue(), ((Integer) list.get(14)).intValue(), ((Number) list.get(15)).longValue()));
                dVar2 = dVar;
            } catch (IllegalStateException e10) {
                e = e10;
                dVar2 = dVar;
            }
            try {
                dVar2.success(null);
            } catch (IllegalStateException e11) {
                e = e11;
                dVar2.error("error", m.c(e), null);
            }
        }

        @Override // f7.k.c
        public void onMethodCall(f7.j jVar, k.d dVar) {
            if (m.this.f8456b == null) {
                return;
            }
            r6.b.f("PlatformViewsChannel", "Received '" + jVar.f8863a + "' message.");
            String str = jVar.f8863a;
            str.hashCode();
            char c10 = 65535;
            switch (str.hashCode()) {
                case -1352294148:
                    if (str.equals("create")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1019779949:
                    if (str.equals("offset")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -934437708:
                    if (str.equals("resize")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case -756050293:
                    if (str.equals("clearFocus")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case -308988850:
                    if (str.equals("synchronizeToNativeViewHierarchy")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 110550847:
                    if (str.equals("touch")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 576796989:
                    if (str.equals("setDirection")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case 1671767583:
                    if (str.equals("dispose")) {
                        c10 = 7;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    c(jVar, dVar);
                    return;
                case 1:
                    f(jVar, dVar);
                    return;
                case 2:
                    g(jVar, dVar);
                    return;
                case 3:
                    b(jVar, dVar);
                    return;
                case 4:
                    i(jVar, dVar);
                    return;
                case 5:
                    j(jVar, dVar);
                    return;
                case 6:
                    h(jVar, dVar);
                    return;
                case 7:
                    d(jVar, dVar);
                    return;
                default:
                    dVar.notImplemented();
                    return;
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(c cVar);
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public final int f8459a;

        /* renamed from: b  reason: collision with root package name */
        public final int f8460b;

        public c(int i10, int i11) {
            this.f8459a = i10;
            this.f8460b = i11;
        }
    }

    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final int f8461a;

        /* renamed from: b  reason: collision with root package name */
        public final String f8462b;

        /* renamed from: c  reason: collision with root package name */
        public final double f8463c;

        /* renamed from: d  reason: collision with root package name */
        public final double f8464d;

        /* renamed from: e  reason: collision with root package name */
        public final double f8465e;

        /* renamed from: f  reason: collision with root package name */
        public final double f8466f;

        /* renamed from: g  reason: collision with root package name */
        public final int f8467g;

        /* renamed from: h  reason: collision with root package name */
        public final a f8468h;

        /* renamed from: i  reason: collision with root package name */
        public final ByteBuffer f8469i;

        /* loaded from: classes.dex */
        public enum a {
            TEXTURE_WITH_VIRTUAL_FALLBACK,
            TEXTURE_WITH_HYBRID_FALLBACK,
            HYBRID_ONLY
        }

        public d(int i10, String str, double d10, double d11, double d12, double d13, int i11, a aVar, ByteBuffer byteBuffer) {
            this.f8461a = i10;
            this.f8462b = str;
            this.f8465e = d10;
            this.f8466f = d11;
            this.f8463c = d12;
            this.f8464d = d13;
            this.f8467g = i11;
            this.f8468h = aVar;
            this.f8469i = byteBuffer;
        }
    }

    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public final int f8470a;

        /* renamed from: b  reason: collision with root package name */
        public final double f8471b;

        /* renamed from: c  reason: collision with root package name */
        public final double f8472c;

        public e(int i10, double d10, double d11) {
            this.f8470a = i10;
            this.f8471b = d10;
            this.f8472c = d11;
        }
    }

    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public final int f8473a;

        /* renamed from: b  reason: collision with root package name */
        public final Number f8474b;

        /* renamed from: c  reason: collision with root package name */
        public final Number f8475c;

        /* renamed from: d  reason: collision with root package name */
        public final int f8476d;

        /* renamed from: e  reason: collision with root package name */
        public final int f8477e;

        /* renamed from: f  reason: collision with root package name */
        public final Object f8478f;

        /* renamed from: g  reason: collision with root package name */
        public final Object f8479g;

        /* renamed from: h  reason: collision with root package name */
        public final int f8480h;

        /* renamed from: i  reason: collision with root package name */
        public final int f8481i;

        /* renamed from: j  reason: collision with root package name */
        public final float f8482j;

        /* renamed from: k  reason: collision with root package name */
        public final float f8483k;

        /* renamed from: l  reason: collision with root package name */
        public final int f8484l;

        /* renamed from: m  reason: collision with root package name */
        public final int f8485m;

        /* renamed from: n  reason: collision with root package name */
        public final int f8486n;

        /* renamed from: o  reason: collision with root package name */
        public final int f8487o;

        /* renamed from: p  reason: collision with root package name */
        public final long f8488p;

        public f(int i10, Number number, Number number2, int i11, int i12, Object obj, Object obj2, int i13, int i14, float f10, float f11, int i15, int i16, int i17, int i18, long j10) {
            this.f8473a = i10;
            this.f8474b = number;
            this.f8475c = number2;
            this.f8476d = i11;
            this.f8477e = i12;
            this.f8478f = obj;
            this.f8479g = obj2;
            this.f8480h = i13;
            this.f8481i = i14;
            this.f8482j = f10;
            this.f8483k = f11;
            this.f8484l = i15;
            this.f8485m = i16;
            this.f8486n = i17;
            this.f8487o = i18;
            this.f8488p = j10;
        }
    }

    /* loaded from: classes.dex */
    public interface g {
        void a(boolean z9);

        void b(int i10, int i11);

        void c(f fVar);

        void d(e eVar, b bVar);

        void e(int i10, double d10, double d11);

        long f(d dVar);

        void g(d dVar);

        void h(int i10);

        void i(int i10);
    }

    public m(t6.a aVar) {
        a aVar2 = new a();
        this.f8457c = aVar2;
        f7.k kVar = new f7.k(aVar, "flutter/platform_views", f7.s.f8878b);
        this.f8455a = kVar;
        kVar.e(aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String c(Exception exc) {
        return r6.b.d(exc);
    }

    public void d(int i10) {
        f7.k kVar = this.f8455a;
        if (kVar == null) {
            return;
        }
        kVar.c("viewFocused", Integer.valueOf(i10));
    }

    public void e(g gVar) {
        this.f8456b = gVar;
    }
}
