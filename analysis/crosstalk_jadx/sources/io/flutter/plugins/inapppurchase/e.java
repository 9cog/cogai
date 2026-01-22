package io.flutter.plugins.inapppurchase;

import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;
import f7.a;
import io.flutter.plugins.inapppurchase.e;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public class e {

    /* loaded from: classes.dex */
    public static class a extends RuntimeException {

        /* renamed from: e  reason: collision with root package name */
        public final String f10354e;

        /* renamed from: f  reason: collision with root package name */
        public final Object f10355f;

        public a(String str, String str2, Object obj) {
            super(str2);
            this.f10354e = str;
            this.f10355f = obj;
        }
    }

    /* loaded from: classes.dex */
    public interface a0<T> {
        void a(Throwable th);

        void success(T t9);
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(p pVar, a0<s> a0Var);

        Boolean b(String str);

        void c(a0<g> a0Var);

        Boolean d();

        void e(a0<i> a0Var);

        void f(String str, a0<k> a0Var);

        void g(List<v> list, a0<o> a0Var);

        k h(j jVar);

        void i(Long l10, h hVar, a0<k> a0Var);

        void j(a0<k> a0Var);

        void k(String str, a0<k> a0Var);

        void l(a0<k> a0Var);

        void m();

        void n(p pVar, a0<u> a0Var);
    }

    /* loaded from: classes.dex */
    public interface b0 {
        void a(Throwable th);

        void b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c extends f7.r {

        /* renamed from: d  reason: collision with root package name */
        public static final c f10356d = new c();

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // f7.r
        public Object g(byte b10, ByteBuffer byteBuffer) {
            switch (b10) {
                case Byte.MIN_VALUE:
                    return f.a((ArrayList) f(byteBuffer));
                case -127:
                    return g.a((ArrayList) f(byteBuffer));
                case -126:
                    return i.a((ArrayList) f(byteBuffer));
                case -125:
                    return j.a((ArrayList) f(byteBuffer));
                case -124:
                    return k.a((ArrayList) f(byteBuffer));
                case -123:
                    return l.a((ArrayList) f(byteBuffer));
                case -122:
                    return m.a((ArrayList) f(byteBuffer));
                case -121:
                    return n.a((ArrayList) f(byteBuffer));
                case -120:
                    return o.a((ArrayList) f(byteBuffer));
                case -119:
                    return q.a((ArrayList) f(byteBuffer));
                case -118:
                    return r.a((ArrayList) f(byteBuffer));
                case -117:
                    return s.a((ArrayList) f(byteBuffer));
                case -116:
                    return u.a((ArrayList) f(byteBuffer));
                case -115:
                    return v.a((ArrayList) f(byteBuffer));
                case -114:
                    return x.a((ArrayList) f(byteBuffer));
                default:
                    return super.g(b10, byteBuffer);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // f7.r
        public void p(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
            ArrayList<Object> f10;
            if (obj instanceof f) {
                byteArrayOutputStream.write(RecognitionOptions.ITF);
                f10 = ((f) obj).d();
            } else if (obj instanceof g) {
                byteArrayOutputStream.write(129);
                f10 = ((g) obj).d();
            } else if (obj instanceof i) {
                byteArrayOutputStream.write(130);
                f10 = ((i) obj).d();
            } else if (obj instanceof j) {
                byteArrayOutputStream.write(131);
                f10 = ((j) obj).r();
            } else if (obj instanceof k) {
                byteArrayOutputStream.write(132);
                f10 = ((k) obj).d();
            } else if (obj instanceof l) {
                byteArrayOutputStream.write(133);
                f10 = ((l) obj).e();
            } else if (obj instanceof m) {
                byteArrayOutputStream.write(134);
                f10 = ((m) obj).h();
            } else if (obj instanceof n) {
                byteArrayOutputStream.write(135);
                f10 = ((n) obj).i();
            } else if (obj instanceof o) {
                byteArrayOutputStream.write(136);
                f10 = ((o) obj).d();
            } else if (obj instanceof q) {
                byteArrayOutputStream.write(137);
                f10 = ((q) obj).o();
            } else if (obj instanceof r) {
                byteArrayOutputStream.write(138);
                f10 = ((r) obj).i();
            } else if (obj instanceof s) {
                byteArrayOutputStream.write(139);
                f10 = ((s) obj).d();
            } else if (obj instanceof u) {
                byteArrayOutputStream.write(140);
                f10 = ((u) obj).d();
            } else if (!(obj instanceof v)) {
                if (!(obj instanceof x)) {
                    super.p(byteArrayOutputStream, obj);
                    return;
                }
                byteArrayOutputStream.write(142);
                p(byteArrayOutputStream, ((x) obj).g());
                return;
            } else {
                byteArrayOutputStream.write(141);
                f10 = ((v) obj).f();
            }
            p(byteArrayOutputStream, f10);
        }
    }

    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private final f7.c f10357a;

        public d(f7.c cVar) {
            this.f10357a = cVar;
        }

        static f7.i<Object> d() {
            return C0144e.f10358d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void e(b0 b0Var, Object obj) {
            if (!(obj instanceof List)) {
                b0Var.a(e.a("dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.onBillingServiceDisconnected"));
                return;
            }
            List list = (List) obj;
            if (list.size() > 1) {
                b0Var.a(new a((String) list.get(0), (String) list.get(1), (String) list.get(2)));
            } else {
                b0Var.b();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void f(b0 b0Var, Object obj) {
            if (!(obj instanceof List)) {
                b0Var.a(e.a("dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.onPurchasesUpdated"));
                return;
            }
            List list = (List) obj;
            if (list.size() > 1) {
                b0Var.a(new a((String) list.get(0), (String) list.get(1), (String) list.get(2)));
            } else {
                b0Var.b();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void g(b0 b0Var, Object obj) {
            if (!(obj instanceof List)) {
                b0Var.a(e.a("dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.userSelectedalternativeBilling"));
                return;
            }
            List list = (List) obj;
            if (list.size() > 1) {
                b0Var.a(new a((String) list.get(0), (String) list.get(1), (String) list.get(2)));
            } else {
                b0Var.b();
            }
        }

        public void h(Long l10, final b0 b0Var) {
            new f7.a(this.f10357a, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.onBillingServiceDisconnected", d()).d(new ArrayList(Collections.singletonList(l10)), new a.e() { // from class: io.flutter.plugins.inapppurchase.v
                @Override // f7.a.e
                public final void a(Object obj) {
                    e.d.e(e.b0.this, obj);
                }
            });
        }

        public void i(u uVar, final b0 b0Var) {
            new f7.a(this.f10357a, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.onPurchasesUpdated", d()).d(new ArrayList(Collections.singletonList(uVar)), new a.e() { // from class: io.flutter.plugins.inapppurchase.u
                @Override // f7.a.e
                public final void a(Object obj) {
                    e.d.f(e.b0.this, obj);
                }
            });
        }

        public void j(y yVar, final b0 b0Var) {
            new f7.a(this.f10357a, "dev.flutter.pigeon.in_app_purchase_android.InAppPurchaseCallbackApi.userSelectedalternativeBilling", d()).d(new ArrayList(Collections.singletonList(yVar)), new a.e() { // from class: io.flutter.plugins.inapppurchase.w
                @Override // f7.a.e
                public final void a(Object obj) {
                    e.d.g(e.b0.this, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: io.flutter.plugins.inapppurchase.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0144e extends f7.r {

        /* renamed from: d  reason: collision with root package name */
        public static final C0144e f10358d = new C0144e();

        private C0144e() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // f7.r
        public Object g(byte b10, ByteBuffer byteBuffer) {
            switch (b10) {
                case Byte.MIN_VALUE:
                    return f.a((ArrayList) f(byteBuffer));
                case -127:
                    return k.a((ArrayList) f(byteBuffer));
                case -126:
                    return q.a((ArrayList) f(byteBuffer));
                case -125:
                    return u.a((ArrayList) f(byteBuffer));
                case -124:
                    return y.a((ArrayList) f(byteBuffer));
                case -123:
                    return z.a((ArrayList) f(byteBuffer));
                default:
                    return super.g(b10, byteBuffer);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // f7.r
        public void p(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
            ArrayList<Object> e10;
            if (obj instanceof f) {
                byteArrayOutputStream.write(RecognitionOptions.ITF);
                e10 = ((f) obj).d();
            } else if (obj instanceof k) {
                byteArrayOutputStream.write(129);
                e10 = ((k) obj).d();
            } else if (obj instanceof q) {
                byteArrayOutputStream.write(130);
                e10 = ((q) obj).o();
            } else if (obj instanceof u) {
                byteArrayOutputStream.write(131);
                e10 = ((u) obj).d();
            } else if (!(obj instanceof y)) {
                if (!(obj instanceof z)) {
                    super.p(byteArrayOutputStream, obj);
                    return;
                }
                byteArrayOutputStream.write(133);
                p(byteArrayOutputStream, ((z) obj).e());
                return;
            } else {
                byteArrayOutputStream.write(132);
                e10 = ((y) obj).e();
            }
            p(byteArrayOutputStream, e10);
        }
    }

    /* loaded from: classes.dex */
    public static final class f {

        /* renamed from: a  reason: collision with root package name */
        private String f10359a;

        /* renamed from: b  reason: collision with root package name */
        private String f10360b;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private String f10361a;

            /* renamed from: b  reason: collision with root package name */
            private String f10362b;

            public f a() {
                f fVar = new f();
                fVar.b(this.f10361a);
                fVar.c(this.f10362b);
                return fVar;
            }

            public a b(String str) {
                this.f10361a = str;
                return this;
            }

            public a c(String str) {
                this.f10362b = str;
                return this;
            }
        }

        static f a(ArrayList<Object> arrayList) {
            f fVar = new f();
            fVar.b((String) arrayList.get(0));
            fVar.c((String) arrayList.get(1));
            return fVar;
        }

        public void b(String str) {
            this.f10359a = str;
        }

        public void c(String str) {
            this.f10360b = str;
        }

        ArrayList<Object> d() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            arrayList.add(this.f10359a);
            arrayList.add(this.f10360b);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        private k f10363a;

        /* renamed from: b  reason: collision with root package name */
        private String f10364b;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private k f10365a;

            /* renamed from: b  reason: collision with root package name */
            private String f10366b;

            public g a() {
                g gVar = new g();
                gVar.b(this.f10365a);
                gVar.c(this.f10366b);
                return gVar;
            }

            public a b(k kVar) {
                this.f10365a = kVar;
                return this;
            }

            public a c(String str) {
                this.f10366b = str;
                return this;
            }
        }

        g() {
        }

        static g a(ArrayList<Object> arrayList) {
            g gVar = new g();
            Object obj = arrayList.get(0);
            gVar.b(obj == null ? null : k.a((ArrayList) obj));
            gVar.c((String) arrayList.get(1));
            return gVar;
        }

        public void b(k kVar) {
            if (kVar == null) {
                throw new IllegalStateException("Nonnull field \"billingResult\" is null.");
            }
            this.f10363a = kVar;
        }

        public void c(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"externalTransactionToken\" is null.");
            }
            this.f10364b = str;
        }

        ArrayList<Object> d() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            k kVar = this.f10363a;
            arrayList.add(kVar == null ? null : kVar.d());
            arrayList.add(this.f10364b);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public enum h {
        PLAY_BILLING_ONLY(0),
        ALTERNATIVE_BILLING_ONLY(1),
        USER_CHOICE_BILLING(2);
        
        final int index;

        h(int i10) {
            this.index = i10;
        }
    }

    /* loaded from: classes.dex */
    public static final class i {

        /* renamed from: a  reason: collision with root package name */
        private k f10367a;

        /* renamed from: b  reason: collision with root package name */
        private String f10368b;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private k f10369a;

            /* renamed from: b  reason: collision with root package name */
            private String f10370b;

            public i a() {
                i iVar = new i();
                iVar.b(this.f10369a);
                iVar.c(this.f10370b);
                return iVar;
            }

            public a b(k kVar) {
                this.f10369a = kVar;
                return this;
            }

            public a c(String str) {
                this.f10370b = str;
                return this;
            }
        }

        i() {
        }

        static i a(ArrayList<Object> arrayList) {
            i iVar = new i();
            Object obj = arrayList.get(0);
            iVar.b(obj == null ? null : k.a((ArrayList) obj));
            iVar.c((String) arrayList.get(1));
            return iVar;
        }

        public void b(k kVar) {
            if (kVar == null) {
                throw new IllegalStateException("Nonnull field \"billingResult\" is null.");
            }
            this.f10367a = kVar;
        }

        public void c(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"countryCode\" is null.");
            }
            this.f10368b = str;
        }

        ArrayList<Object> d() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            k kVar = this.f10367a;
            arrayList.add(kVar == null ? null : kVar.d());
            arrayList.add(this.f10368b);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public static final class j {

        /* renamed from: a  reason: collision with root package name */
        private String f10371a;

        /* renamed from: b  reason: collision with root package name */
        private Long f10372b;

        /* renamed from: c  reason: collision with root package name */
        private Long f10373c;

        /* renamed from: d  reason: collision with root package name */
        private String f10374d;

        /* renamed from: e  reason: collision with root package name */
        private String f10375e;

        /* renamed from: f  reason: collision with root package name */
        private String f10376f;

        /* renamed from: g  reason: collision with root package name */
        private String f10377g;

        /* renamed from: h  reason: collision with root package name */
        private String f10378h;

        j() {
        }

        static j a(ArrayList<Object> arrayList) {
            Long valueOf;
            j jVar = new j();
            jVar.n((String) arrayList.get(0));
            Object obj = arrayList.get(1);
            Long l10 = null;
            if (obj == null) {
                valueOf = null;
            } else {
                valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            jVar.o(valueOf);
            Object obj2 = arrayList.get(2);
            if (obj2 != null) {
                l10 = Long.valueOf(obj2 instanceof Integer ? ((Integer) obj2).intValue() : ((Long) obj2).longValue());
            }
            jVar.q(l10);
            jVar.l((String) arrayList.get(3));
            jVar.j((String) arrayList.get(4));
            jVar.k((String) arrayList.get(5));
            jVar.m((String) arrayList.get(6));
            jVar.p((String) arrayList.get(7));
            return jVar;
        }

        public String b() {
            return this.f10375e;
        }

        public String c() {
            return this.f10376f;
        }

        public String d() {
            return this.f10374d;
        }

        public String e() {
            return this.f10377g;
        }

        public String f() {
            return this.f10371a;
        }

        public Long g() {
            return this.f10372b;
        }

        public String h() {
            return this.f10378h;
        }

        public Long i() {
            return this.f10373c;
        }

        public void j(String str) {
            this.f10375e = str;
        }

        public void k(String str) {
            this.f10376f = str;
        }

        public void l(String str) {
            this.f10374d = str;
        }

        public void m(String str) {
            this.f10377g = str;
        }

        public void n(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"product\" is null.");
            }
            this.f10371a = str;
        }

        public void o(Long l10) {
            if (l10 == null) {
                throw new IllegalStateException("Nonnull field \"prorationMode\" is null.");
            }
            this.f10372b = l10;
        }

        public void p(String str) {
            this.f10378h = str;
        }

        public void q(Long l10) {
            if (l10 == null) {
                throw new IllegalStateException("Nonnull field \"replacementMode\" is null.");
            }
            this.f10373c = l10;
        }

        ArrayList<Object> r() {
            ArrayList<Object> arrayList = new ArrayList<>(8);
            arrayList.add(this.f10371a);
            arrayList.add(this.f10372b);
            arrayList.add(this.f10373c);
            arrayList.add(this.f10374d);
            arrayList.add(this.f10375e);
            arrayList.add(this.f10376f);
            arrayList.add(this.f10377g);
            arrayList.add(this.f10378h);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public static final class k {

        /* renamed from: a  reason: collision with root package name */
        private Long f10379a;

        /* renamed from: b  reason: collision with root package name */
        private String f10380b;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private Long f10381a;

            /* renamed from: b  reason: collision with root package name */
            private String f10382b;

            public k a() {
                k kVar = new k();
                kVar.c(this.f10381a);
                kVar.b(this.f10382b);
                return kVar;
            }

            public a b(String str) {
                this.f10382b = str;
                return this;
            }

            public a c(Long l10) {
                this.f10381a = l10;
                return this;
            }
        }

        k() {
        }

        static k a(ArrayList<Object> arrayList) {
            Long valueOf;
            k kVar = new k();
            Object obj = arrayList.get(0);
            if (obj == null) {
                valueOf = null;
            } else {
                valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            kVar.c(valueOf);
            kVar.b((String) arrayList.get(1));
            return kVar;
        }

        public void b(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"debugMessage\" is null.");
            }
            this.f10380b = str;
        }

        public void c(Long l10) {
            if (l10 == null) {
                throw new IllegalStateException("Nonnull field \"responseCode\" is null.");
            }
            this.f10379a = l10;
        }

        ArrayList<Object> d() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            arrayList.add(this.f10379a);
            arrayList.add(this.f10380b);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public static final class l {

        /* renamed from: a  reason: collision with root package name */
        private Long f10383a;

        /* renamed from: b  reason: collision with root package name */
        private String f10384b;

        /* renamed from: c  reason: collision with root package name */
        private String f10385c;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private Long f10386a;

            /* renamed from: b  reason: collision with root package name */
            private String f10387b;

            /* renamed from: c  reason: collision with root package name */
            private String f10388c;

            public l a() {
                l lVar = new l();
                lVar.c(this.f10386a);
                lVar.b(this.f10387b);
                lVar.d(this.f10388c);
                return lVar;
            }

            public a b(String str) {
                this.f10387b = str;
                return this;
            }

            public a c(Long l10) {
                this.f10386a = l10;
                return this;
            }

            public a d(String str) {
                this.f10388c = str;
                return this;
            }
        }

        l() {
        }

        static l a(ArrayList<Object> arrayList) {
            Long valueOf;
            l lVar = new l();
            Object obj = arrayList.get(0);
            if (obj == null) {
                valueOf = null;
            } else {
                valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            lVar.c(valueOf);
            lVar.b((String) arrayList.get(1));
            lVar.d((String) arrayList.get(2));
            return lVar;
        }

        public void b(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"formattedPrice\" is null.");
            }
            this.f10384b = str;
        }

        public void c(Long l10) {
            if (l10 == null) {
                throw new IllegalStateException("Nonnull field \"priceAmountMicros\" is null.");
            }
            this.f10383a = l10;
        }

        public void d(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"priceCurrencyCode\" is null.");
            }
            this.f10385c = str;
        }

        ArrayList<Object> e() {
            ArrayList<Object> arrayList = new ArrayList<>(3);
            arrayList.add(this.f10383a);
            arrayList.add(this.f10384b);
            arrayList.add(this.f10385c);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public static final class m {

        /* renamed from: a  reason: collision with root package name */
        private Long f10389a;

        /* renamed from: b  reason: collision with root package name */
        private w f10390b;

        /* renamed from: c  reason: collision with root package name */
        private Long f10391c;

        /* renamed from: d  reason: collision with root package name */
        private String f10392d;

        /* renamed from: e  reason: collision with root package name */
        private String f10393e;

        /* renamed from: f  reason: collision with root package name */
        private String f10394f;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private Long f10395a;

            /* renamed from: b  reason: collision with root package name */
            private w f10396b;

            /* renamed from: c  reason: collision with root package name */
            private Long f10397c;

            /* renamed from: d  reason: collision with root package name */
            private String f10398d;

            /* renamed from: e  reason: collision with root package name */
            private String f10399e;

            /* renamed from: f  reason: collision with root package name */
            private String f10400f;

            public m a() {
                m mVar = new m();
                mVar.b(this.f10395a);
                mVar.g(this.f10396b);
                mVar.e(this.f10397c);
                mVar.c(this.f10398d);
                mVar.d(this.f10399e);
                mVar.f(this.f10400f);
                return mVar;
            }

            public a b(Long l10) {
                this.f10395a = l10;
                return this;
            }

            public a c(String str) {
                this.f10398d = str;
                return this;
            }

            public a d(String str) {
                this.f10399e = str;
                return this;
            }

            public a e(Long l10) {
                this.f10397c = l10;
                return this;
            }

            public a f(String str) {
                this.f10400f = str;
                return this;
            }

            public a g(w wVar) {
                this.f10396b = wVar;
                return this;
            }
        }

        m() {
        }

        static m a(ArrayList<Object> arrayList) {
            Long valueOf;
            m mVar = new m();
            Object obj = arrayList.get(0);
            Long l10 = null;
            if (obj == null) {
                valueOf = null;
            } else {
                valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            mVar.b(valueOf);
            mVar.g(w.values()[((Integer) arrayList.get(1)).intValue()]);
            Object obj2 = arrayList.get(2);
            if (obj2 != null) {
                l10 = Long.valueOf(obj2 instanceof Integer ? ((Integer) obj2).intValue() : ((Long) obj2).longValue());
            }
            mVar.e(l10);
            mVar.c((String) arrayList.get(3));
            mVar.d((String) arrayList.get(4));
            mVar.f((String) arrayList.get(5));
            return mVar;
        }

        public void b(Long l10) {
            if (l10 == null) {
                throw new IllegalStateException("Nonnull field \"billingCycleCount\" is null.");
            }
            this.f10389a = l10;
        }

        public void c(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"billingPeriod\" is null.");
            }
            this.f10392d = str;
        }

        public void d(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"formattedPrice\" is null.");
            }
            this.f10393e = str;
        }

        public void e(Long l10) {
            if (l10 == null) {
                throw new IllegalStateException("Nonnull field \"priceAmountMicros\" is null.");
            }
            this.f10391c = l10;
        }

        public void f(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"priceCurrencyCode\" is null.");
            }
            this.f10394f = str;
        }

        public void g(w wVar) {
            if (wVar == null) {
                throw new IllegalStateException("Nonnull field \"recurrenceMode\" is null.");
            }
            this.f10390b = wVar;
        }

        ArrayList<Object> h() {
            ArrayList<Object> arrayList = new ArrayList<>(6);
            arrayList.add(this.f10389a);
            w wVar = this.f10390b;
            arrayList.add(wVar == null ? null : Integer.valueOf(wVar.index));
            arrayList.add(this.f10391c);
            arrayList.add(this.f10392d);
            arrayList.add(this.f10393e);
            arrayList.add(this.f10394f);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public static final class n {

        /* renamed from: a  reason: collision with root package name */
        private String f10401a;

        /* renamed from: b  reason: collision with root package name */
        private String f10402b;

        /* renamed from: c  reason: collision with root package name */
        private String f10403c;

        /* renamed from: d  reason: collision with root package name */
        private p f10404d;

        /* renamed from: e  reason: collision with root package name */
        private String f10405e;

        /* renamed from: f  reason: collision with root package name */
        private l f10406f;

        /* renamed from: g  reason: collision with root package name */
        private List<x> f10407g;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private String f10408a;

            /* renamed from: b  reason: collision with root package name */
            private String f10409b;

            /* renamed from: c  reason: collision with root package name */
            private String f10410c;

            /* renamed from: d  reason: collision with root package name */
            private p f10411d;

            /* renamed from: e  reason: collision with root package name */
            private String f10412e;

            /* renamed from: f  reason: collision with root package name */
            private l f10413f;

            /* renamed from: g  reason: collision with root package name */
            private List<x> f10414g;

            public n a() {
                n nVar = new n();
                nVar.b(this.f10408a);
                nVar.c(this.f10409b);
                nVar.e(this.f10410c);
                nVar.f(this.f10411d);
                nVar.h(this.f10412e);
                nVar.d(this.f10413f);
                nVar.g(this.f10414g);
                return nVar;
            }

            public a b(String str) {
                this.f10408a = str;
                return this;
            }

            public a c(String str) {
                this.f10409b = str;
                return this;
            }

            public a d(l lVar) {
                this.f10413f = lVar;
                return this;
            }

            public a e(String str) {
                this.f10410c = str;
                return this;
            }

            public a f(p pVar) {
                this.f10411d = pVar;
                return this;
            }

            public a g(List<x> list) {
                this.f10414g = list;
                return this;
            }

            public a h(String str) {
                this.f10412e = str;
                return this;
            }
        }

        n() {
        }

        static n a(ArrayList<Object> arrayList) {
            n nVar = new n();
            nVar.b((String) arrayList.get(0));
            nVar.c((String) arrayList.get(1));
            nVar.e((String) arrayList.get(2));
            nVar.f(p.values()[((Integer) arrayList.get(3)).intValue()]);
            nVar.h((String) arrayList.get(4));
            Object obj = arrayList.get(5);
            nVar.d(obj == null ? null : l.a((ArrayList) obj));
            nVar.g((List) arrayList.get(6));
            return nVar;
        }

        public void b(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"description\" is null.");
            }
            this.f10401a = str;
        }

        public void c(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"name\" is null.");
            }
            this.f10402b = str;
        }

        public void d(l lVar) {
            this.f10406f = lVar;
        }

        public void e(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"productId\" is null.");
            }
            this.f10403c = str;
        }

        public void f(p pVar) {
            if (pVar == null) {
                throw new IllegalStateException("Nonnull field \"productType\" is null.");
            }
            this.f10404d = pVar;
        }

        public void g(List<x> list) {
            this.f10407g = list;
        }

        public void h(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"title\" is null.");
            }
            this.f10405e = str;
        }

        ArrayList<Object> i() {
            ArrayList<Object> arrayList = new ArrayList<>(7);
            arrayList.add(this.f10401a);
            arrayList.add(this.f10402b);
            arrayList.add(this.f10403c);
            p pVar = this.f10404d;
            arrayList.add(pVar == null ? null : Integer.valueOf(pVar.index));
            arrayList.add(this.f10405e);
            l lVar = this.f10406f;
            arrayList.add(lVar != null ? lVar.e() : null);
            arrayList.add(this.f10407g);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public static final class o {

        /* renamed from: a  reason: collision with root package name */
        private k f10415a;

        /* renamed from: b  reason: collision with root package name */
        private List<n> f10416b;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private k f10417a;

            /* renamed from: b  reason: collision with root package name */
            private List<n> f10418b;

            public o a() {
                o oVar = new o();
                oVar.b(this.f10417a);
                oVar.c(this.f10418b);
                return oVar;
            }

            public a b(k kVar) {
                this.f10417a = kVar;
                return this;
            }

            public a c(List<n> list) {
                this.f10418b = list;
                return this;
            }
        }

        o() {
        }

        static o a(ArrayList<Object> arrayList) {
            o oVar = new o();
            Object obj = arrayList.get(0);
            oVar.b(obj == null ? null : k.a((ArrayList) obj));
            oVar.c((List) arrayList.get(1));
            return oVar;
        }

        public void b(k kVar) {
            if (kVar == null) {
                throw new IllegalStateException("Nonnull field \"billingResult\" is null.");
            }
            this.f10415a = kVar;
        }

        public void c(List<n> list) {
            if (list == null) {
                throw new IllegalStateException("Nonnull field \"productDetails\" is null.");
            }
            this.f10416b = list;
        }

        ArrayList<Object> d() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            k kVar = this.f10415a;
            arrayList.add(kVar == null ? null : kVar.d());
            arrayList.add(this.f10416b);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public enum p {
        INAPP(0),
        SUBS(1);
        
        final int index;

        p(int i10) {
            this.index = i10;
        }
    }

    /* loaded from: classes.dex */
    public static final class q {

        /* renamed from: a  reason: collision with root package name */
        private String f10419a;

        /* renamed from: b  reason: collision with root package name */
        private String f10420b;

        /* renamed from: c  reason: collision with root package name */
        private Long f10421c;

        /* renamed from: d  reason: collision with root package name */
        private String f10422d;

        /* renamed from: e  reason: collision with root package name */
        private String f10423e;

        /* renamed from: f  reason: collision with root package name */
        private List<String> f10424f;

        /* renamed from: g  reason: collision with root package name */
        private Boolean f10425g;

        /* renamed from: h  reason: collision with root package name */
        private String f10426h;

        /* renamed from: i  reason: collision with root package name */
        private String f10427i;

        /* renamed from: j  reason: collision with root package name */
        private Boolean f10428j;

        /* renamed from: k  reason: collision with root package name */
        private Long f10429k;

        /* renamed from: l  reason: collision with root package name */
        private t f10430l;

        /* renamed from: m  reason: collision with root package name */
        private f f10431m;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private String f10432a;

            /* renamed from: b  reason: collision with root package name */
            private String f10433b;

            /* renamed from: c  reason: collision with root package name */
            private Long f10434c;

            /* renamed from: d  reason: collision with root package name */
            private String f10435d;

            /* renamed from: e  reason: collision with root package name */
            private String f10436e;

            /* renamed from: f  reason: collision with root package name */
            private List<String> f10437f;

            /* renamed from: g  reason: collision with root package name */
            private Boolean f10438g;

            /* renamed from: h  reason: collision with root package name */
            private String f10439h;

            /* renamed from: i  reason: collision with root package name */
            private String f10440i;

            /* renamed from: j  reason: collision with root package name */
            private Boolean f10441j;

            /* renamed from: k  reason: collision with root package name */
            private Long f10442k;

            /* renamed from: l  reason: collision with root package name */
            private t f10443l;

            /* renamed from: m  reason: collision with root package name */
            private f f10444m;

            public q a() {
                q qVar = new q();
                qVar.f(this.f10432a);
                qVar.h(this.f10433b);
                qVar.k(this.f10434c);
                qVar.l(this.f10435d);
                qVar.n(this.f10436e);
                qVar.i(this.f10437f);
                qVar.e(this.f10438g);
                qVar.g(this.f10439h);
                qVar.c(this.f10440i);
                qVar.d(this.f10441j);
                qVar.m(this.f10442k);
                qVar.j(this.f10443l);
                qVar.b(this.f10444m);
                return qVar;
            }

            public a b(f fVar) {
                this.f10444m = fVar;
                return this;
            }

            public a c(String str) {
                this.f10440i = str;
                return this;
            }

            public a d(Boolean bool) {
                this.f10441j = bool;
                return this;
            }

            public a e(Boolean bool) {
                this.f10438g = bool;
                return this;
            }

            public a f(String str) {
                this.f10432a = str;
                return this;
            }

            public a g(String str) {
                this.f10439h = str;
                return this;
            }

            public a h(String str) {
                this.f10433b = str;
                return this;
            }

            public a i(List<String> list) {
                this.f10437f = list;
                return this;
            }

            public a j(t tVar) {
                this.f10443l = tVar;
                return this;
            }

            public a k(Long l10) {
                this.f10434c = l10;
                return this;
            }

            public a l(String str) {
                this.f10435d = str;
                return this;
            }

            public a m(Long l10) {
                this.f10442k = l10;
                return this;
            }

            public a n(String str) {
                this.f10436e = str;
                return this;
            }
        }

        q() {
        }

        static q a(ArrayList<Object> arrayList) {
            Long valueOf;
            Long valueOf2;
            q qVar = new q();
            qVar.f((String) arrayList.get(0));
            qVar.h((String) arrayList.get(1));
            Object obj = arrayList.get(2);
            if (obj == null) {
                valueOf = null;
            } else {
                valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            qVar.k(valueOf);
            qVar.l((String) arrayList.get(3));
            qVar.n((String) arrayList.get(4));
            qVar.i((List) arrayList.get(5));
            qVar.e((Boolean) arrayList.get(6));
            qVar.g((String) arrayList.get(7));
            qVar.c((String) arrayList.get(8));
            qVar.d((Boolean) arrayList.get(9));
            Object obj2 = arrayList.get(10);
            if (obj2 == null) {
                valueOf2 = null;
            } else {
                valueOf2 = Long.valueOf(obj2 instanceof Integer ? ((Integer) obj2).intValue() : ((Long) obj2).longValue());
            }
            qVar.m(valueOf2);
            qVar.j(t.values()[((Integer) arrayList.get(11)).intValue()]);
            Object obj3 = arrayList.get(12);
            qVar.b(obj3 != null ? f.a((ArrayList) obj3) : null);
            return qVar;
        }

        public void b(f fVar) {
            this.f10431m = fVar;
        }

        public void c(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"developerPayload\" is null.");
            }
            this.f10427i = str;
        }

        public void d(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"isAcknowledged\" is null.");
            }
            this.f10428j = bool;
        }

        public void e(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"isAutoRenewing\" is null.");
            }
            this.f10425g = bool;
        }

        public void f(String str) {
            this.f10419a = str;
        }

        public void g(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"originalJson\" is null.");
            }
            this.f10426h = str;
        }

        public void h(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"packageName\" is null.");
            }
            this.f10420b = str;
        }

        public void i(List<String> list) {
            if (list == null) {
                throw new IllegalStateException("Nonnull field \"products\" is null.");
            }
            this.f10424f = list;
        }

        public void j(t tVar) {
            if (tVar == null) {
                throw new IllegalStateException("Nonnull field \"purchaseState\" is null.");
            }
            this.f10430l = tVar;
        }

        public void k(Long l10) {
            if (l10 == null) {
                throw new IllegalStateException("Nonnull field \"purchaseTime\" is null.");
            }
            this.f10421c = l10;
        }

        public void l(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"purchaseToken\" is null.");
            }
            this.f10422d = str;
        }

        public void m(Long l10) {
            if (l10 == null) {
                throw new IllegalStateException("Nonnull field \"quantity\" is null.");
            }
            this.f10429k = l10;
        }

        public void n(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"signature\" is null.");
            }
            this.f10423e = str;
        }

        ArrayList<Object> o() {
            ArrayList<Object> arrayList = new ArrayList<>(13);
            arrayList.add(this.f10419a);
            arrayList.add(this.f10420b);
            arrayList.add(this.f10421c);
            arrayList.add(this.f10422d);
            arrayList.add(this.f10423e);
            arrayList.add(this.f10424f);
            arrayList.add(this.f10425g);
            arrayList.add(this.f10426h);
            arrayList.add(this.f10427i);
            arrayList.add(this.f10428j);
            arrayList.add(this.f10429k);
            t tVar = this.f10430l;
            arrayList.add(tVar == null ? null : Integer.valueOf(tVar.index));
            f fVar = this.f10431m;
            arrayList.add(fVar != null ? fVar.d() : null);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public static final class r {

        /* renamed from: a  reason: collision with root package name */
        private Long f10445a;

        /* renamed from: b  reason: collision with root package name */
        private Long f10446b;

        /* renamed from: c  reason: collision with root package name */
        private String f10447c;

        /* renamed from: d  reason: collision with root package name */
        private String f10448d;

        /* renamed from: e  reason: collision with root package name */
        private String f10449e;

        /* renamed from: f  reason: collision with root package name */
        private String f10450f;

        /* renamed from: g  reason: collision with root package name */
        private List<String> f10451g;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private Long f10452a;

            /* renamed from: b  reason: collision with root package name */
            private Long f10453b;

            /* renamed from: c  reason: collision with root package name */
            private String f10454c;

            /* renamed from: d  reason: collision with root package name */
            private String f10455d;

            /* renamed from: e  reason: collision with root package name */
            private String f10456e;

            /* renamed from: f  reason: collision with root package name */
            private String f10457f;

            /* renamed from: g  reason: collision with root package name */
            private List<String> f10458g;

            public r a() {
                r rVar = new r();
                rVar.g(this.f10452a);
                rVar.e(this.f10453b);
                rVar.b(this.f10454c);
                rVar.c(this.f10455d);
                rVar.f(this.f10456e);
                rVar.h(this.f10457f);
                rVar.d(this.f10458g);
                return rVar;
            }

            public a b(String str) {
                this.f10454c = str;
                return this;
            }

            public a c(String str) {
                this.f10455d = str;
                return this;
            }

            public a d(List<String> list) {
                this.f10458g = list;
                return this;
            }

            public a e(Long l10) {
                this.f10453b = l10;
                return this;
            }

            public a f(String str) {
                this.f10456e = str;
                return this;
            }

            public a g(Long l10) {
                this.f10452a = l10;
                return this;
            }

            public a h(String str) {
                this.f10457f = str;
                return this;
            }
        }

        r() {
        }

        static r a(ArrayList<Object> arrayList) {
            Long valueOf;
            r rVar = new r();
            Object obj = arrayList.get(0);
            Long l10 = null;
            if (obj == null) {
                valueOf = null;
            } else {
                valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            rVar.g(valueOf);
            Object obj2 = arrayList.get(1);
            if (obj2 != null) {
                l10 = Long.valueOf(obj2 instanceof Integer ? ((Integer) obj2).intValue() : ((Long) obj2).longValue());
            }
            rVar.e(l10);
            rVar.b((String) arrayList.get(2));
            rVar.c((String) arrayList.get(3));
            rVar.f((String) arrayList.get(4));
            rVar.h((String) arrayList.get(5));
            rVar.d((List) arrayList.get(6));
            return rVar;
        }

        public void b(String str) {
            this.f10447c = str;
        }

        public void c(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"originalJson\" is null.");
            }
            this.f10448d = str;
        }

        public void d(List<String> list) {
            if (list == null) {
                throw new IllegalStateException("Nonnull field \"products\" is null.");
            }
            this.f10451g = list;
        }

        public void e(Long l10) {
            if (l10 == null) {
                throw new IllegalStateException("Nonnull field \"purchaseTime\" is null.");
            }
            this.f10446b = l10;
        }

        public void f(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"purchaseToken\" is null.");
            }
            this.f10449e = str;
        }

        public void g(Long l10) {
            if (l10 == null) {
                throw new IllegalStateException("Nonnull field \"quantity\" is null.");
            }
            this.f10445a = l10;
        }

        public void h(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"signature\" is null.");
            }
            this.f10450f = str;
        }

        ArrayList<Object> i() {
            ArrayList<Object> arrayList = new ArrayList<>(7);
            arrayList.add(this.f10445a);
            arrayList.add(this.f10446b);
            arrayList.add(this.f10447c);
            arrayList.add(this.f10448d);
            arrayList.add(this.f10449e);
            arrayList.add(this.f10450f);
            arrayList.add(this.f10451g);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public static final class s {

        /* renamed from: a  reason: collision with root package name */
        private k f10459a;

        /* renamed from: b  reason: collision with root package name */
        private List<r> f10460b;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private k f10461a;

            /* renamed from: b  reason: collision with root package name */
            private List<r> f10462b;

            public s a() {
                s sVar = new s();
                sVar.b(this.f10461a);
                sVar.c(this.f10462b);
                return sVar;
            }

            public a b(k kVar) {
                this.f10461a = kVar;
                return this;
            }

            public a c(List<r> list) {
                this.f10462b = list;
                return this;
            }
        }

        s() {
        }

        static s a(ArrayList<Object> arrayList) {
            s sVar = new s();
            Object obj = arrayList.get(0);
            sVar.b(obj == null ? null : k.a((ArrayList) obj));
            sVar.c((List) arrayList.get(1));
            return sVar;
        }

        public void b(k kVar) {
            if (kVar == null) {
                throw new IllegalStateException("Nonnull field \"billingResult\" is null.");
            }
            this.f10459a = kVar;
        }

        public void c(List<r> list) {
            if (list == null) {
                throw new IllegalStateException("Nonnull field \"purchases\" is null.");
            }
            this.f10460b = list;
        }

        ArrayList<Object> d() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            k kVar = this.f10459a;
            arrayList.add(kVar == null ? null : kVar.d());
            arrayList.add(this.f10460b);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public enum t {
        UNSPECIFIED(0),
        PURCHASED(1),
        PENDING(2);
        
        final int index;

        t(int i10) {
            this.index = i10;
        }
    }

    /* loaded from: classes.dex */
    public static final class u {

        /* renamed from: a  reason: collision with root package name */
        private k f10463a;

        /* renamed from: b  reason: collision with root package name */
        private List<q> f10464b;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private k f10465a;

            /* renamed from: b  reason: collision with root package name */
            private List<q> f10466b;

            public u a() {
                u uVar = new u();
                uVar.b(this.f10465a);
                uVar.c(this.f10466b);
                return uVar;
            }

            public a b(k kVar) {
                this.f10465a = kVar;
                return this;
            }

            public a c(List<q> list) {
                this.f10466b = list;
                return this;
            }
        }

        u() {
        }

        static u a(ArrayList<Object> arrayList) {
            u uVar = new u();
            Object obj = arrayList.get(0);
            uVar.b(obj == null ? null : k.a((ArrayList) obj));
            uVar.c((List) arrayList.get(1));
            return uVar;
        }

        public void b(k kVar) {
            if (kVar == null) {
                throw new IllegalStateException("Nonnull field \"billingResult\" is null.");
            }
            this.f10463a = kVar;
        }

        public void c(List<q> list) {
            if (list == null) {
                throw new IllegalStateException("Nonnull field \"purchases\" is null.");
            }
            this.f10464b = list;
        }

        ArrayList<Object> d() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            k kVar = this.f10463a;
            arrayList.add(kVar == null ? null : kVar.d());
            arrayList.add(this.f10464b);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public static final class v {

        /* renamed from: a  reason: collision with root package name */
        private String f10467a;

        /* renamed from: b  reason: collision with root package name */
        private p f10468b;

        v() {
        }

        static v a(ArrayList<Object> arrayList) {
            v vVar = new v();
            vVar.d((String) arrayList.get(0));
            vVar.e(p.values()[((Integer) arrayList.get(1)).intValue()]);
            return vVar;
        }

        public String b() {
            return this.f10467a;
        }

        public p c() {
            return this.f10468b;
        }

        public void d(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"productId\" is null.");
            }
            this.f10467a = str;
        }

        public void e(p pVar) {
            if (pVar == null) {
                throw new IllegalStateException("Nonnull field \"productType\" is null.");
            }
            this.f10468b = pVar;
        }

        ArrayList<Object> f() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            arrayList.add(this.f10467a);
            p pVar = this.f10468b;
            arrayList.add(pVar == null ? null : Integer.valueOf(pVar.index));
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public enum w {
        FINITE_RECURRING(0),
        INFINITE_RECURRING(1),
        NON_RECURRING(2);
        
        final int index;

        w(int i10) {
            this.index = i10;
        }
    }

    /* loaded from: classes.dex */
    public static final class x {

        /* renamed from: a  reason: collision with root package name */
        private String f10469a;

        /* renamed from: b  reason: collision with root package name */
        private String f10470b;

        /* renamed from: c  reason: collision with root package name */
        private String f10471c;

        /* renamed from: d  reason: collision with root package name */
        private List<String> f10472d;

        /* renamed from: e  reason: collision with root package name */
        private List<m> f10473e;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private String f10474a;

            /* renamed from: b  reason: collision with root package name */
            private String f10475b;

            /* renamed from: c  reason: collision with root package name */
            private String f10476c;

            /* renamed from: d  reason: collision with root package name */
            private List<String> f10477d;

            /* renamed from: e  reason: collision with root package name */
            private List<m> f10478e;

            public x a() {
                x xVar = new x();
                xVar.b(this.f10474a);
                xVar.c(this.f10475b);
                xVar.e(this.f10476c);
                xVar.d(this.f10477d);
                xVar.f(this.f10478e);
                return xVar;
            }

            public a b(String str) {
                this.f10474a = str;
                return this;
            }

            public a c(String str) {
                this.f10475b = str;
                return this;
            }

            public a d(List<String> list) {
                this.f10477d = list;
                return this;
            }

            public a e(String str) {
                this.f10476c = str;
                return this;
            }

            public a f(List<m> list) {
                this.f10478e = list;
                return this;
            }
        }

        x() {
        }

        static x a(ArrayList<Object> arrayList) {
            x xVar = new x();
            xVar.b((String) arrayList.get(0));
            xVar.c((String) arrayList.get(1));
            xVar.e((String) arrayList.get(2));
            xVar.d((List) arrayList.get(3));
            xVar.f((List) arrayList.get(4));
            return xVar;
        }

        public void b(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"basePlanId\" is null.");
            }
            this.f10469a = str;
        }

        public void c(String str) {
            this.f10470b = str;
        }

        public void d(List<String> list) {
            if (list == null) {
                throw new IllegalStateException("Nonnull field \"offerTags\" is null.");
            }
            this.f10472d = list;
        }

        public void e(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"offerToken\" is null.");
            }
            this.f10471c = str;
        }

        public void f(List<m> list) {
            if (list == null) {
                throw new IllegalStateException("Nonnull field \"pricingPhases\" is null.");
            }
            this.f10473e = list;
        }

        ArrayList<Object> g() {
            ArrayList<Object> arrayList = new ArrayList<>(5);
            arrayList.add(this.f10469a);
            arrayList.add(this.f10470b);
            arrayList.add(this.f10471c);
            arrayList.add(this.f10472d);
            arrayList.add(this.f10473e);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public static final class y {

        /* renamed from: a  reason: collision with root package name */
        private String f10479a;

        /* renamed from: b  reason: collision with root package name */
        private String f10480b;

        /* renamed from: c  reason: collision with root package name */
        private List<z> f10481c;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private String f10482a;

            /* renamed from: b  reason: collision with root package name */
            private String f10483b;

            /* renamed from: c  reason: collision with root package name */
            private List<z> f10484c;

            public y a() {
                y yVar = new y();
                yVar.c(this.f10482a);
                yVar.b(this.f10483b);
                yVar.d(this.f10484c);
                return yVar;
            }

            public a b(String str) {
                this.f10483b = str;
                return this;
            }

            public a c(String str) {
                this.f10482a = str;
                return this;
            }

            public a d(List<z> list) {
                this.f10484c = list;
                return this;
            }
        }

        y() {
        }

        static y a(ArrayList<Object> arrayList) {
            y yVar = new y();
            yVar.c((String) arrayList.get(0));
            yVar.b((String) arrayList.get(1));
            yVar.d((List) arrayList.get(2));
            return yVar;
        }

        public void b(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"externalTransactionToken\" is null.");
            }
            this.f10480b = str;
        }

        public void c(String str) {
            this.f10479a = str;
        }

        public void d(List<z> list) {
            if (list == null) {
                throw new IllegalStateException("Nonnull field \"products\" is null.");
            }
            this.f10481c = list;
        }

        ArrayList<Object> e() {
            ArrayList<Object> arrayList = new ArrayList<>(3);
            arrayList.add(this.f10479a);
            arrayList.add(this.f10480b);
            arrayList.add(this.f10481c);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public static final class z {

        /* renamed from: a  reason: collision with root package name */
        private String f10485a;

        /* renamed from: b  reason: collision with root package name */
        private String f10486b;

        /* renamed from: c  reason: collision with root package name */
        private p f10487c;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private String f10488a;

            /* renamed from: b  reason: collision with root package name */
            private String f10489b;

            /* renamed from: c  reason: collision with root package name */
            private p f10490c;

            public z a() {
                z zVar = new z();
                zVar.b(this.f10488a);
                zVar.c(this.f10489b);
                zVar.d(this.f10490c);
                return zVar;
            }

            public a b(String str) {
                this.f10488a = str;
                return this;
            }

            public a c(String str) {
                this.f10489b = str;
                return this;
            }

            public a d(p pVar) {
                this.f10490c = pVar;
                return this;
            }
        }

        z() {
        }

        static z a(ArrayList<Object> arrayList) {
            z zVar = new z();
            zVar.b((String) arrayList.get(0));
            zVar.c((String) arrayList.get(1));
            zVar.d(p.values()[((Integer) arrayList.get(2)).intValue()]);
            return zVar;
        }

        public void b(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"id\" is null.");
            }
            this.f10485a = str;
        }

        public void c(String str) {
            this.f10486b = str;
        }

        public void d(p pVar) {
            if (pVar == null) {
                throw new IllegalStateException("Nonnull field \"type\" is null.");
            }
            this.f10487c = pVar;
        }

        ArrayList<Object> e() {
            ArrayList<Object> arrayList = new ArrayList<>(3);
            arrayList.add(this.f10485a);
            arrayList.add(this.f10486b);
            p pVar = this.f10487c;
            arrayList.add(pVar == null ? null : Integer.valueOf(pVar.index));
            return arrayList;
        }
    }

    protected static a a(String str) {
        return new a("channel-error", "Unable to establish connection on channel: " + str + ".", "");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static ArrayList<Object> b(Throwable th) {
        Object obj;
        ArrayList<Object> arrayList = new ArrayList<>(3);
        if (th instanceof a) {
            a aVar = (a) th;
            arrayList.add(aVar.f10354e);
            arrayList.add(aVar.getMessage());
            obj = aVar.f10355f;
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            obj = "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th);
        }
        arrayList.add(obj);
        return arrayList;
    }
}
