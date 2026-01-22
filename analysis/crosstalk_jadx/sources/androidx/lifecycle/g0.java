package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import p1.a;
/* loaded from: classes.dex */
public class g0 {

    /* renamed from: a  reason: collision with root package name */
    private final j0 f4607a;

    /* renamed from: b  reason: collision with root package name */
    private final b f4608b;

    /* renamed from: c  reason: collision with root package name */
    private final p1.a f4609c;

    /* loaded from: classes.dex */
    public static class a extends c {

        /* renamed from: f  reason: collision with root package name */
        private static a f4611f;

        /* renamed from: d  reason: collision with root package name */
        private final Application f4613d;

        /* renamed from: e  reason: collision with root package name */
        public static final C0057a f4610e = new C0057a(null);

        /* renamed from: g  reason: collision with root package name */
        public static final a.b<Application> f4612g = C0057a.C0058a.f4614a;

        /* renamed from: androidx.lifecycle.g0$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0057a {

            /* renamed from: androidx.lifecycle.g0$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            private static final class C0058a implements a.b<Application> {

                /* renamed from: a  reason: collision with root package name */
                public static final C0058a f4614a = new C0058a();

                private C0058a() {
                }
            }

            private C0057a() {
            }

            public /* synthetic */ C0057a(kotlin.jvm.internal.g gVar) {
                this();
            }

            public final b a(k0 owner) {
                kotlin.jvm.internal.k.e(owner, "owner");
                return owner instanceof f ? ((f) owner).getDefaultViewModelProviderFactory() : c.f4615a.a();
            }

            public final a b(Application application) {
                kotlin.jvm.internal.k.e(application, "application");
                if (a.f4611f == null) {
                    a.f4611f = new a(application);
                }
                a aVar = a.f4611f;
                kotlin.jvm.internal.k.b(aVar);
                return aVar;
            }
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            kotlin.jvm.internal.k.e(application, "application");
        }

        private a(Application application, int i10) {
            this.f4613d = application;
        }

        private final <T extends f0> T g(Class<T> cls, Application application) {
            if (androidx.lifecycle.a.class.isAssignableFrom(cls)) {
                try {
                    T newInstance = cls.getConstructor(Application.class).newInstance(application);
                    kotlin.jvm.internal.k.d(newInstance, "{\n                try {\n…          }\n            }");
                    return newInstance;
                } catch (IllegalAccessException e10) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e10);
                } catch (InstantiationException e11) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e11);
                } catch (NoSuchMethodException e12) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e12);
                } catch (InvocationTargetException e13) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e13);
                }
            }
            return (T) super.a(cls);
        }

        @Override // androidx.lifecycle.g0.c, androidx.lifecycle.g0.b
        public <T extends f0> T a(Class<T> modelClass) {
            kotlin.jvm.internal.k.e(modelClass, "modelClass");
            Application application = this.f4613d;
            if (application != null) {
                return (T) g(modelClass, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.g0.c, androidx.lifecycle.g0.b
        public <T extends f0> T b(Class<T> modelClass, p1.a extras) {
            kotlin.jvm.internal.k.e(modelClass, "modelClass");
            kotlin.jvm.internal.k.e(extras, "extras");
            if (this.f4613d != null) {
                return (T) a(modelClass);
            }
            Application application = (Application) extras.a(f4612g);
            if (application != null) {
                return (T) g(modelClass, application);
            }
            if (androidx.lifecycle.a.class.isAssignableFrom(modelClass)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return (T) super.a(modelClass);
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        <T extends f0> T a(Class<T> cls);

        <T extends f0> T b(Class<T> cls, p1.a aVar);
    }

    /* loaded from: classes.dex */
    public static class c implements b {

        /* renamed from: b  reason: collision with root package name */
        private static c f4616b;

        /* renamed from: a  reason: collision with root package name */
        public static final a f4615a = new a(null);

        /* renamed from: c  reason: collision with root package name */
        public static final a.b<String> f4617c = a.C0059a.f4618a;

        /* loaded from: classes.dex */
        public static final class a {

            /* renamed from: androidx.lifecycle.g0$c$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            private static final class C0059a implements a.b<String> {

                /* renamed from: a  reason: collision with root package name */
                public static final C0059a f4618a = new C0059a();

                private C0059a() {
                }
            }

            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
                this();
            }

            public final c a() {
                if (c.f4616b == null) {
                    c.f4616b = new c();
                }
                c cVar = c.f4616b;
                kotlin.jvm.internal.k.b(cVar);
                return cVar;
            }
        }

        @Override // androidx.lifecycle.g0.b
        public <T extends f0> T a(Class<T> modelClass) {
            kotlin.jvm.internal.k.e(modelClass, "modelClass");
            try {
                T newInstance = modelClass.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                kotlin.jvm.internal.k.d(newInstance, "{\n                modelC…wInstance()\n            }");
                return newInstance;
            } catch (IllegalAccessException e10) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e12);
            }
        }

        @Override // androidx.lifecycle.g0.b
        public /* synthetic */ f0 b(Class cls, p1.a aVar) {
            return h0.b(this, cls, aVar);
        }
    }

    /* loaded from: classes.dex */
    public static class d {
        public void c(f0 viewModel) {
            kotlin.jvm.internal.k.e(viewModel, "viewModel");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g0(j0 store, b factory) {
        this(store, factory, null, 4, null);
        kotlin.jvm.internal.k.e(store, "store");
        kotlin.jvm.internal.k.e(factory, "factory");
    }

    public g0(j0 store, b factory, p1.a defaultCreationExtras) {
        kotlin.jvm.internal.k.e(store, "store");
        kotlin.jvm.internal.k.e(factory, "factory");
        kotlin.jvm.internal.k.e(defaultCreationExtras, "defaultCreationExtras");
        this.f4607a = store;
        this.f4608b = factory;
        this.f4609c = defaultCreationExtras;
    }

    public /* synthetic */ g0(j0 j0Var, b bVar, p1.a aVar, int i10, kotlin.jvm.internal.g gVar) {
        this(j0Var, bVar, (i10 & 4) != 0 ? a.C0189a.f12515b : aVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g0(k0 owner) {
        this(owner.getViewModelStore(), a.f4610e.a(owner), i0.a(owner));
        kotlin.jvm.internal.k.e(owner, "owner");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g0(k0 owner, b factory) {
        this(owner.getViewModelStore(), factory, i0.a(owner));
        kotlin.jvm.internal.k.e(owner, "owner");
        kotlin.jvm.internal.k.e(factory, "factory");
    }

    public <T extends f0> T a(Class<T> modelClass) {
        kotlin.jvm.internal.k.e(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return (T) b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public <T extends f0> T b(String key, Class<T> modelClass) {
        T t9;
        kotlin.jvm.internal.k.e(key, "key");
        kotlin.jvm.internal.k.e(modelClass, "modelClass");
        T t10 = (T) this.f4607a.b(key);
        if (!modelClass.isInstance(t10)) {
            p1.d dVar = new p1.d(this.f4609c);
            dVar.c(c.f4617c, key);
            try {
                t9 = (T) this.f4608b.b(modelClass, dVar);
            } catch (AbstractMethodError unused) {
                t9 = (T) this.f4608b.a(modelClass);
            }
            this.f4607a.d(key, t9);
            return t9;
        }
        b bVar = this.f4608b;
        d dVar2 = bVar instanceof d ? (d) bVar : null;
        if (dVar2 != null) {
            kotlin.jvm.internal.k.b(t10);
            dVar2.c(t10);
        }
        kotlin.jvm.internal.k.c(t10, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
        return t10;
    }
}
