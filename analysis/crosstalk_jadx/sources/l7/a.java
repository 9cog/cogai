package l7;

import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;
import f7.r;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;
/* loaded from: classes.dex */
public class a {

    /* renamed from: l7.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0177a {

        /* renamed from: a  reason: collision with root package name */
        private Boolean f11579a;

        C0177a() {
        }

        static C0177a a(ArrayList<Object> arrayList) {
            C0177a c0177a = new C0177a();
            c0177a.c((Boolean) arrayList.get(0));
            return c0177a;
        }

        public Boolean b() {
            return this.f11579a;
        }

        public void c(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"showTitle\" is null.");
            }
            this.f11579a = bool;
        }

        ArrayList<Object> d() {
            ArrayList<Object> arrayList = new ArrayList<>(1);
            arrayList.add(this.f11579a);
            return arrayList;
        }
    }

    /* loaded from: classes.dex */
    public static class b extends RuntimeException {

        /* renamed from: e  reason: collision with root package name */
        public final String f11580e;

        /* renamed from: f  reason: collision with root package name */
        public final Object f11581f;

        public b(String str, String str2, Object obj) {
            super(str2);
            this.f11580e = str;
            this.f11581f = obj;
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        Boolean a(String str);

        Boolean b(String str, Boolean bool, e eVar, C0177a c0177a);

        Boolean c();

        void d();

        Boolean e(String str, Map<String, String> map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d extends r {

        /* renamed from: d  reason: collision with root package name */
        public static final d f11582d = new d();

        private d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // f7.r
        public Object g(byte b10, ByteBuffer byteBuffer) {
            return b10 != Byte.MIN_VALUE ? b10 != -127 ? super.g(b10, byteBuffer) : e.a((ArrayList) f(byteBuffer)) : C0177a.a((ArrayList) f(byteBuffer));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // f7.r
        public void p(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
            ArrayList<Object> h10;
            if (obj instanceof C0177a) {
                byteArrayOutputStream.write(RecognitionOptions.ITF);
                h10 = ((C0177a) obj).d();
            } else if (!(obj instanceof e)) {
                super.p(byteArrayOutputStream, obj);
                return;
            } else {
                byteArrayOutputStream.write(129);
                h10 = ((e) obj).h();
            }
            p(byteArrayOutputStream, h10);
        }
    }

    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        private Boolean f11583a;

        /* renamed from: b  reason: collision with root package name */
        private Boolean f11584b;

        /* renamed from: c  reason: collision with root package name */
        private Map<String, String> f11585c;

        e() {
        }

        static e a(ArrayList<Object> arrayList) {
            e eVar = new e();
            eVar.f((Boolean) arrayList.get(0));
            eVar.e((Boolean) arrayList.get(1));
            eVar.g((Map) arrayList.get(2));
            return eVar;
        }

        public Boolean b() {
            return this.f11584b;
        }

        public Boolean c() {
            return this.f11583a;
        }

        public Map<String, String> d() {
            return this.f11585c;
        }

        public void e(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"enableDomStorage\" is null.");
            }
            this.f11584b = bool;
        }

        public void f(Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"enableJavaScript\" is null.");
            }
            this.f11583a = bool;
        }

        public void g(Map<String, String> map) {
            if (map == null) {
                throw new IllegalStateException("Nonnull field \"headers\" is null.");
            }
            this.f11585c = map;
        }

        ArrayList<Object> h() {
            ArrayList<Object> arrayList = new ArrayList<>(3);
            arrayList.add(this.f11583a);
            arrayList.add(this.f11584b);
            arrayList.add(this.f11585c);
            return arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static ArrayList<Object> a(Throwable th) {
        Object obj;
        ArrayList<Object> arrayList = new ArrayList<>(3);
        if (th instanceof b) {
            b bVar = (b) th;
            arrayList.add(bVar.f11580e);
            arrayList.add(bVar.getMessage());
            obj = bVar.f11581f;
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            obj = "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th);
        }
        arrayList.add(obj);
        return arrayList;
    }
}
