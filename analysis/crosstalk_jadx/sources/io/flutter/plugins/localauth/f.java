package io.flutter.plugins.localauth;

import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;
import f7.r;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class f {

    /* loaded from: classes.dex */
    public enum a {
        WEAK(0),
        STRONG(1);
        
        final int index;

        a(int i10) {
            this.index = i10;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private a f10574a;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private a f10575a;

            public b a() {
                b bVar = new b();
                bVar.b(this.f10575a);
                return bVar;
            }

            public a b(a aVar) {
                this.f10575a = aVar;
                return this;
            }
        }

        b() {
        }

        static b a(ArrayList<Object> arrayList) {
            b bVar = new b();
            bVar.b(a.values()[((Integer) arrayList.get(0)).intValue()]);
            return bVar;
        }

        public void b(a aVar) {
            if (aVar == null) {
                throw new IllegalStateException("Nonnull field \"value\" is null.");
            }
            this.f10574a = aVar;
        }

        ArrayList<Object> c() {
            ArrayList<Object> arrayList = new ArrayList<>(1);
            a aVar = this.f10574a;
            arrayList.add(aVar == null ? null : Integer.valueOf(aVar.index));
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private Boolean f10576a;

        /* renamed from: b  reason: collision with root package name */
        private Boolean f10577b;

        /* renamed from: c  reason: collision with root package name */
        private Boolean f10578c;

        /* renamed from: d  reason: collision with root package name */
        private Boolean f10579d;

        c() {
        }

        static c a(ArrayList<Object> arrayList) {
            c cVar = new c();
            cVar.f((Boolean) arrayList.get(0));
            cVar.g((Boolean) arrayList.get(1));
            cVar.h((Boolean) arrayList.get(2));
            cVar.i((Boolean) arrayList.get(3));
            return cVar;
        }

        public Boolean b() {
            return this.f10576a;
        }

        public Boolean c() {
            return this.f10577b;
        }

        public Boolean d() {
            return this.f10578c;
        }

        public Boolean e() {
            return this.f10579d;
        }

        public void f(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"biometricOnly\" is null.");
            }
            this.f10576a = bool;
        }

        public void g(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"sensitiveTransaction\" is null.");
            }
            this.f10577b = bool;
        }

        public void h(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"sticky\" is null.");
            }
            this.f10578c = bool;
        }

        public void i(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"useErrorDialgs\" is null.");
            }
            this.f10579d = bool;
        }

        ArrayList<Object> j() {
            ArrayList<Object> arrayList = new ArrayList<>(4);
            arrayList.add(this.f10576a);
            arrayList.add(this.f10577b);
            arrayList.add(this.f10578c);
            arrayList.add(this.f10579d);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public enum d {
        SUCCESS(0),
        FAILURE(1),
        ERROR_ALREADY_IN_PROGRESS(2),
        ERROR_NO_ACTIVITY(3),
        ERROR_NOT_FRAGMENT_ACTIVITY(4),
        ERROR_NOT_AVAILABLE(5),
        ERROR_NOT_ENROLLED(6),
        ERROR_LOCKED_OUT_TEMPORARILY(7),
        ERROR_LOCKED_OUT_PERMANENTLY(8);
        
        final int index;

        d(int i10) {
            this.index = i10;
        }
    }

    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        private String f10580a;

        /* renamed from: b  reason: collision with root package name */
        private String f10581b;

        /* renamed from: c  reason: collision with root package name */
        private String f10582c;

        /* renamed from: d  reason: collision with root package name */
        private String f10583d;

        /* renamed from: e  reason: collision with root package name */
        private String f10584e;

        /* renamed from: f  reason: collision with root package name */
        private String f10585f;

        /* renamed from: g  reason: collision with root package name */
        private String f10586g;

        /* renamed from: h  reason: collision with root package name */
        private String f10587h;

        /* renamed from: i  reason: collision with root package name */
        private String f10588i;

        /* renamed from: j  reason: collision with root package name */
        private String f10589j;

        e() {
        }

        static e a(ArrayList<Object> arrayList) {
            e eVar = new e();
            eVar.s((String) arrayList.get(0));
            eVar.k((String) arrayList.get(1));
            eVar.l((String) arrayList.get(2));
            eVar.m((String) arrayList.get(3));
            eVar.n((String) arrayList.get(4));
            eVar.o((String) arrayList.get(5));
            eVar.p((String) arrayList.get(6));
            eVar.q((String) arrayList.get(7));
            eVar.r((String) arrayList.get(8));
            eVar.t((String) arrayList.get(9));
            return eVar;
        }

        public String b() {
            return this.f10581b;
        }

        public String c() {
            return this.f10583d;
        }

        public String d() {
            return this.f10584e;
        }

        public String e() {
            return this.f10585f;
        }

        public String f() {
            return this.f10586g;
        }

        public String g() {
            return this.f10587h;
        }

        public String h() {
            return this.f10588i;
        }

        public String i() {
            return this.f10580a;
        }

        public String j() {
            return this.f10589j;
        }

        public void k(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"biometricHint\" is null.");
            }
            this.f10581b = str;
        }

        public void l(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"biometricNotRecognized\" is null.");
            }
            this.f10582c = str;
        }

        public void m(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"biometricRequiredTitle\" is null.");
            }
            this.f10583d = str;
        }

        public void n(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"cancelButton\" is null.");
            }
            this.f10584e = str;
        }

        public void o(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"deviceCredentialsRequiredTitle\" is null.");
            }
            this.f10585f = str;
        }

        public void p(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"deviceCredentialsSetupDescription\" is null.");
            }
            this.f10586g = str;
        }

        public void q(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"goToSettingsButton\" is null.");
            }
            this.f10587h = str;
        }

        public void r(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"goToSettingsDescription\" is null.");
            }
            this.f10588i = str;
        }

        public void s(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"reason\" is null.");
            }
            this.f10580a = str;
        }

        public void t(String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"signInTitle\" is null.");
            }
            this.f10589j = str;
        }

        ArrayList<Object> u() {
            ArrayList<Object> arrayList = new ArrayList<>(10);
            arrayList.add(this.f10580a);
            arrayList.add(this.f10581b);
            arrayList.add(this.f10582c);
            arrayList.add(this.f10583d);
            arrayList.add(this.f10584e);
            arrayList.add(this.f10585f);
            arrayList.add(this.f10586g);
            arrayList.add(this.f10587h);
            arrayList.add(this.f10588i);
            arrayList.add(this.f10589j);
            return arrayList;
        }
    }

    /* renamed from: io.flutter.plugins.localauth.f$f  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0146f extends RuntimeException {

        /* renamed from: e  reason: collision with root package name */
        public final String f10590e;

        /* renamed from: f  reason: collision with root package name */
        public final Object f10591f;
    }

    /* loaded from: classes.dex */
    public interface g {
        Boolean a();

        Boolean b();

        List<b> c();

        void d(c cVar, e eVar, i<d> iVar);

        Boolean e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class h extends r {

        /* renamed from: d  reason: collision with root package name */
        public static final h f10592d = new h();

        private h() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // f7.r
        public Object g(byte b10, ByteBuffer byteBuffer) {
            switch (b10) {
                case Byte.MIN_VALUE:
                    return b.a((ArrayList) f(byteBuffer));
                case -127:
                    return c.a((ArrayList) f(byteBuffer));
                case -126:
                    return e.a((ArrayList) f(byteBuffer));
                default:
                    return super.g(b10, byteBuffer);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // f7.r
        public void p(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
            ArrayList<Object> u9;
            if (obj instanceof b) {
                byteArrayOutputStream.write(RecognitionOptions.ITF);
                u9 = ((b) obj).c();
            } else if (obj instanceof c) {
                byteArrayOutputStream.write(129);
                u9 = ((c) obj).j();
            } else if (!(obj instanceof e)) {
                super.p(byteArrayOutputStream, obj);
                return;
            } else {
                byteArrayOutputStream.write(130);
                u9 = ((e) obj).u();
            }
            p(byteArrayOutputStream, u9);
        }
    }

    /* loaded from: classes.dex */
    public interface i<T> {
        void success(T t9);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static ArrayList<Object> a(Throwable th) {
        Object obj;
        ArrayList<Object> arrayList = new ArrayList<>(3);
        if (th instanceof C0146f) {
            C0146f c0146f = (C0146f) th;
            arrayList.add(c0146f.f10590e);
            arrayList.add(c0146f.getMessage());
            obj = c0146f.f10591f;
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            obj = "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th);
        }
        arrayList.add(obj);
        return arrayList;
    }
}
