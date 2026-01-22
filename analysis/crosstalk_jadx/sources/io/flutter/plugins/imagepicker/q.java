package io.flutter.plugins.imagepicker;

import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class q {

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private String f10312a;

        /* renamed from: b  reason: collision with root package name */
        private String f10313b;

        /* renamed from: io.flutter.plugins.imagepicker.q$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0143a {

            /* renamed from: a  reason: collision with root package name */
            private String f10314a;

            /* renamed from: b  reason: collision with root package name */
            private String f10315b;

            public a a() {
                a aVar = new a();
                aVar.b(this.f10314a);
                aVar.c(this.f10315b);
                return aVar;
            }

            public C0143a b(String str) {
                this.f10314a = str;
                return this;
            }

            public C0143a c(String str) {
                this.f10315b = str;
                return this;
            }
        }

        a() {
        }

        static a a(ArrayList<Object> arrayList) {
            a aVar = new a();
            aVar.b((String) arrayList.get(0));
            aVar.c((String) arrayList.get(1));
            return aVar;
        }

        public void b(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"code\" is null.");
            }
            this.f10312a = str;
        }

        public void c(String str) {
            this.f10313b = str;
        }

        ArrayList<Object> d() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            arrayList.add(this.f10312a);
            arrayList.add(this.f10313b);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private c f10316a;

        /* renamed from: b  reason: collision with root package name */
        private a f10317b;

        /* renamed from: c  reason: collision with root package name */
        private List<String> f10318c;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private c f10319a;

            /* renamed from: b  reason: collision with root package name */
            private a f10320b;

            /* renamed from: c  reason: collision with root package name */
            private List<String> f10321c;

            public b a() {
                b bVar = new b();
                bVar.d(this.f10319a);
                bVar.b(this.f10320b);
                bVar.c(this.f10321c);
                return bVar;
            }

            public a b(a aVar) {
                this.f10320b = aVar;
                return this;
            }

            public a c(List<String> list) {
                this.f10321c = list;
                return this;
            }

            public a d(c cVar) {
                this.f10319a = cVar;
                return this;
            }
        }

        b() {
        }

        static b a(ArrayList<Object> arrayList) {
            b bVar = new b();
            bVar.d(c.values()[((Integer) arrayList.get(0)).intValue()]);
            Object obj = arrayList.get(1);
            bVar.b(obj == null ? null : a.a((ArrayList) obj));
            bVar.c((List) arrayList.get(2));
            return bVar;
        }

        public void b(a aVar) {
            this.f10317b = aVar;
        }

        public void c(List<String> list) {
            if (list == null) {
                throw new IllegalStateException("Nonnull field \"paths\" is null.");
            }
            this.f10318c = list;
        }

        public void d(c cVar) {
            if (cVar == null) {
                throw new IllegalStateException("Nonnull field \"type\" is null.");
            }
            this.f10316a = cVar;
        }

        ArrayList<Object> e() {
            ArrayList<Object> arrayList = new ArrayList<>(3);
            c cVar = this.f10316a;
            arrayList.add(cVar == null ? null : Integer.valueOf(cVar.index));
            a aVar = this.f10317b;
            arrayList.add(aVar != null ? aVar.d() : null);
            arrayList.add(this.f10318c);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public enum c {
        IMAGE(0),
        VIDEO(1);
        
        final int index;

        c(int i10) {
            this.index = i10;
        }
    }

    /* loaded from: classes.dex */
    public static class d extends RuntimeException {

        /* renamed from: e  reason: collision with root package name */
        public final String f10322e;

        /* renamed from: f  reason: collision with root package name */
        public final Object f10323f;

        public d(String str, String str2, Object obj) {
            super(str2);
            this.f10322e = str;
            this.f10323f = obj;
        }
    }

    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        private Boolean f10324a;

        /* renamed from: b  reason: collision with root package name */
        private Boolean f10325b;

        /* renamed from: c  reason: collision with root package name */
        private Long f10326c;

        e() {
        }

        static e a(ArrayList<Object> arrayList) {
            Long valueOf;
            e eVar = new e();
            eVar.e((Boolean) arrayList.get(0));
            eVar.g((Boolean) arrayList.get(1));
            Object obj = arrayList.get(2);
            if (obj == null) {
                valueOf = null;
            } else {
                valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            eVar.f(valueOf);
            return eVar;
        }

        public Boolean b() {
            return this.f10324a;
        }

        public Long c() {
            return this.f10326c;
        }

        public Boolean d() {
            return this.f10325b;
        }

        public void e(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"allowMultiple\" is null.");
            }
            this.f10324a = bool;
        }

        public void f(Long l10) {
            this.f10326c = l10;
        }

        public void g(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"usePhotoPicker\" is null.");
            }
            this.f10325b = bool;
        }

        ArrayList<Object> h() {
            ArrayList<Object> arrayList = new ArrayList<>(3);
            arrayList.add(this.f10324a);
            arrayList.add(this.f10325b);
            arrayList.add(this.f10326c);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public interface f {
        void a(i iVar, e eVar, j<List<String>> jVar);

        void b(l lVar, h hVar, e eVar, j<List<String>> jVar);

        void c(l lVar, n nVar, e eVar, j<List<String>> jVar);

        b d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class g extends f7.r {

        /* renamed from: d  reason: collision with root package name */
        public static final g f10327d = new g();

        private g() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // f7.r
        public Object g(byte b10, ByteBuffer byteBuffer) {
            switch (b10) {
                case Byte.MIN_VALUE:
                    return a.a((ArrayList) f(byteBuffer));
                case -127:
                    return b.a((ArrayList) f(byteBuffer));
                case -126:
                    return e.a((ArrayList) f(byteBuffer));
                case -125:
                    return h.a((ArrayList) f(byteBuffer));
                case -124:
                    return i.a((ArrayList) f(byteBuffer));
                case -123:
                    return l.a((ArrayList) f(byteBuffer));
                case -122:
                    return n.a((ArrayList) f(byteBuffer));
                default:
                    return super.g(b10, byteBuffer);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // f7.r
        public void p(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
            ArrayList<Object> f10;
            if (obj instanceof a) {
                byteArrayOutputStream.write(RecognitionOptions.ITF);
                f10 = ((a) obj).d();
            } else if (obj instanceof b) {
                byteArrayOutputStream.write(129);
                f10 = ((b) obj).e();
            } else if (obj instanceof e) {
                byteArrayOutputStream.write(130);
                f10 = ((e) obj).h();
            } else if (obj instanceof h) {
                byteArrayOutputStream.write(131);
                f10 = ((h) obj).h();
            } else if (obj instanceof i) {
                byteArrayOutputStream.write(132);
                f10 = ((i) obj).d();
            } else if (!(obj instanceof l)) {
                if (!(obj instanceof n)) {
                    super.p(byteArrayOutputStream, obj);
                    return;
                }
                byteArrayOutputStream.write(134);
                p(byteArrayOutputStream, ((n) obj).d());
                return;
            } else {
                byteArrayOutputStream.write(133);
                f10 = ((l) obj).f();
            }
            p(byteArrayOutputStream, f10);
        }
    }

    /* loaded from: classes.dex */
    public static final class h {

        /* renamed from: a  reason: collision with root package name */
        private Double f10328a;

        /* renamed from: b  reason: collision with root package name */
        private Double f10329b;

        /* renamed from: c  reason: collision with root package name */
        private Long f10330c;

        h() {
        }

        static h a(ArrayList<Object> arrayList) {
            Long valueOf;
            h hVar = new h();
            hVar.f((Double) arrayList.get(0));
            hVar.e((Double) arrayList.get(1));
            Object obj = arrayList.get(2);
            if (obj == null) {
                valueOf = null;
            } else {
                valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            hVar.g(valueOf);
            return hVar;
        }

        public Double b() {
            return this.f10329b;
        }

        public Double c() {
            return this.f10328a;
        }

        public Long d() {
            return this.f10330c;
        }

        public void e(Double d10) {
            this.f10329b = d10;
        }

        public void f(Double d10) {
            this.f10328a = d10;
        }

        public void g(Long l10) {
            if (l10 == null) {
                throw new IllegalStateException("Nonnull field \"quality\" is null.");
            }
            this.f10330c = l10;
        }

        ArrayList<Object> h() {
            ArrayList<Object> arrayList = new ArrayList<>(3);
            arrayList.add(this.f10328a);
            arrayList.add(this.f10329b);
            arrayList.add(this.f10330c);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public static final class i {

        /* renamed from: a  reason: collision with root package name */
        private h f10331a;

        i() {
        }

        static i a(ArrayList<Object> arrayList) {
            i iVar = new i();
            Object obj = arrayList.get(0);
            iVar.c(obj == null ? null : h.a((ArrayList) obj));
            return iVar;
        }

        public h b() {
            return this.f10331a;
        }

        public void c(h hVar) {
            if (hVar == null) {
                throw new IllegalStateException("Nonnull field \"imageSelectionOptions\" is null.");
            }
            this.f10331a = hVar;
        }

        ArrayList<Object> d() {
            ArrayList<Object> arrayList = new ArrayList<>(1);
            h hVar = this.f10331a;
            arrayList.add(hVar == null ? null : hVar.h());
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public interface j<T> {
        void a(Throwable th);

        void success(T t9);
    }

    /* loaded from: classes.dex */
    public enum k {
        REAR(0),
        FRONT(1);
        
        final int index;

        k(int i10) {
            this.index = i10;
        }
    }

    /* loaded from: classes.dex */
    public static final class l {

        /* renamed from: a  reason: collision with root package name */
        private m f10332a;

        /* renamed from: b  reason: collision with root package name */
        private k f10333b;

        l() {
        }

        static l a(ArrayList<Object> arrayList) {
            l lVar = new l();
            lVar.e(m.values()[((Integer) arrayList.get(0)).intValue()]);
            Object obj = arrayList.get(1);
            lVar.d(obj == null ? null : k.values()[((Integer) obj).intValue()]);
            return lVar;
        }

        public k b() {
            return this.f10333b;
        }

        public m c() {
            return this.f10332a;
        }

        public void d(k kVar) {
            this.f10333b = kVar;
        }

        public void e(m mVar) {
            if (mVar == null) {
                throw new IllegalStateException("Nonnull field \"type\" is null.");
            }
            this.f10332a = mVar;
        }

        ArrayList<Object> f() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            m mVar = this.f10332a;
            arrayList.add(mVar == null ? null : Integer.valueOf(mVar.index));
            k kVar = this.f10333b;
            arrayList.add(kVar != null ? Integer.valueOf(kVar.index) : null);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public enum m {
        CAMERA(0),
        GALLERY(1);
        
        final int index;

        m(int i10) {
            this.index = i10;
        }
    }

    /* loaded from: classes.dex */
    public static final class n {

        /* renamed from: a  reason: collision with root package name */
        private Long f10334a;

        static n a(ArrayList<Object> arrayList) {
            Long valueOf;
            n nVar = new n();
            Object obj = arrayList.get(0);
            if (obj == null) {
                valueOf = null;
            } else {
                valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            nVar.c(valueOf);
            return nVar;
        }

        public Long b() {
            return this.f10334a;
        }

        public void c(Long l10) {
            this.f10334a = l10;
        }

        ArrayList<Object> d() {
            ArrayList<Object> arrayList = new ArrayList<>(1);
            arrayList.add(this.f10334a);
            return arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static ArrayList<Object> a(Throwable th) {
        Object obj;
        ArrayList<Object> arrayList = new ArrayList<>(3);
        if (th instanceof d) {
            d dVar = (d) th;
            arrayList.add(dVar.f10322e);
            arrayList.add(dVar.getMessage());
            obj = dVar.f10323f;
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            obj = "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th);
        }
        arrayList.add(obj);
        return arrayList;
    }
}
