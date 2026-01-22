package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.lifecycle.g;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
/* loaded from: classes.dex */
public abstract class o0 {

    /* renamed from: a  reason: collision with root package name */
    private final w f4435a;

    /* renamed from: b  reason: collision with root package name */
    private final ClassLoader f4436b;

    /* renamed from: d  reason: collision with root package name */
    int f4438d;

    /* renamed from: e  reason: collision with root package name */
    int f4439e;

    /* renamed from: f  reason: collision with root package name */
    int f4440f;

    /* renamed from: g  reason: collision with root package name */
    int f4441g;

    /* renamed from: h  reason: collision with root package name */
    int f4442h;

    /* renamed from: i  reason: collision with root package name */
    boolean f4443i;

    /* renamed from: k  reason: collision with root package name */
    String f4445k;

    /* renamed from: l  reason: collision with root package name */
    int f4446l;

    /* renamed from: m  reason: collision with root package name */
    CharSequence f4447m;

    /* renamed from: n  reason: collision with root package name */
    int f4448n;

    /* renamed from: o  reason: collision with root package name */
    CharSequence f4449o;

    /* renamed from: p  reason: collision with root package name */
    ArrayList<String> f4450p;

    /* renamed from: q  reason: collision with root package name */
    ArrayList<String> f4451q;

    /* renamed from: s  reason: collision with root package name */
    ArrayList<Runnable> f4453s;

    /* renamed from: c  reason: collision with root package name */
    ArrayList<a> f4437c = new ArrayList<>();

    /* renamed from: j  reason: collision with root package name */
    boolean f4444j = true;

    /* renamed from: r  reason: collision with root package name */
    boolean f4452r = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        int f4454a;

        /* renamed from: b  reason: collision with root package name */
        Fragment f4455b;

        /* renamed from: c  reason: collision with root package name */
        boolean f4456c;

        /* renamed from: d  reason: collision with root package name */
        int f4457d;

        /* renamed from: e  reason: collision with root package name */
        int f4458e;

        /* renamed from: f  reason: collision with root package name */
        int f4459f;

        /* renamed from: g  reason: collision with root package name */
        int f4460g;

        /* renamed from: h  reason: collision with root package name */
        g.b f4461h;

        /* renamed from: i  reason: collision with root package name */
        g.b f4462i;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(int i10, Fragment fragment) {
            this.f4454a = i10;
            this.f4455b = fragment;
            this.f4456c = false;
            g.b bVar = g.b.RESUMED;
            this.f4461h = bVar;
            this.f4462i = bVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(int i10, Fragment fragment, boolean z9) {
            this.f4454a = i10;
            this.f4455b = fragment;
            this.f4456c = z9;
            g.b bVar = g.b.RESUMED;
            this.f4461h = bVar;
            this.f4462i = bVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o0(w wVar, ClassLoader classLoader) {
        this.f4435a = wVar;
        this.f4436b = classLoader;
    }

    public o0 b(int i10, Fragment fragment, String str) {
        k(i10, fragment, str, 1);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o0 c(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.L = viewGroup;
        return b(viewGroup.getId(), fragment, str);
    }

    public o0 d(Fragment fragment, String str) {
        k(0, fragment, str, 1);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(a aVar) {
        this.f4437c.add(aVar);
        aVar.f4457d = this.f4438d;
        aVar.f4458e = this.f4439e;
        aVar.f4459f = this.f4440f;
        aVar.f4460g = this.f4441g;
    }

    public abstract int f();

    public abstract int g();

    public abstract void h();

    public abstract void i();

    public o0 j() {
        if (this.f4443i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f4444j = false;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(int i10, Fragment fragment, String str, int i11) {
        String str2 = fragment.V;
        if (str2 != null) {
            m1.d.h(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.D;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.D + " now " + str);
            }
            fragment.D = str;
        }
        if (i10 != 0) {
            if (i10 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i12 = fragment.B;
            if (i12 != 0 && i12 != i10) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.B + " now " + i10);
            }
            fragment.B = i10;
            fragment.C = i10;
        }
        e(new a(i11, fragment));
    }

    public o0 l(Fragment fragment) {
        e(new a(3, fragment));
        return this;
    }

    public o0 m(int i10, Fragment fragment) {
        return n(i10, fragment, null);
    }

    public o0 n(int i10, Fragment fragment, String str) {
        if (i10 != 0) {
            k(i10, fragment, str, 2);
            return this;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    public o0 o(boolean z9) {
        this.f4452r = z9;
        return this;
    }
}
