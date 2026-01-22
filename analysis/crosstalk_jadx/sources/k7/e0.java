package k7;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import com.pichillilorenzo.flutter_inappwebview_android.R;
import i1.d;
import i8.j0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k7.z;
import x6.a;
/* loaded from: classes.dex */
public final class e0 implements x6.a, z {

    /* renamed from: e  reason: collision with root package name */
    private Context f11228e;

    /* renamed from: f  reason: collision with root package name */
    private c0 f11229f = new a();

    /* loaded from: classes.dex */
    public static final class a implements c0 {
        @Override // k7.c0
        public String a(List<String> list) {
            kotlin.jvm.internal.k.e(list, "list");
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                objectOutputStream.writeObject(list);
                objectOutputStream.flush();
                String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                kotlin.jvm.internal.k.d(encodeToString, "encodeToString(...)");
                return encodeToString;
            } catch (RuntimeException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // k7.c0
        public List<String> b(String listString) {
            kotlin.jvm.internal.k.e(listString, "listString");
            try {
                Object readObject = new ObjectInputStream(new ByteArrayInputStream(Base64.decode(listString, 0))).readObject();
                kotlin.jvm.internal.k.c(readObject, "null cannot be cast to non-null type kotlin.collections.List<*>");
                ArrayList arrayList = new ArrayList();
                for (Object obj : (List) readObject) {
                    if (obj instanceof String) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            } catch (RuntimeException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$clear$1", f = "SharedPreferencesPlugin.kt", l = {R.styleable.AppCompatTheme_toolbarStyle}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class b extends kotlin.coroutines.jvm.internal.k implements y7.p<j0, q7.d<? super i1.d>, Object> {

        /* renamed from: e  reason: collision with root package name */
        int f11230e;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ List<String> f11232g;

        /* JADX INFO: Access modifiers changed from: package-private */
        @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$clear$1$1", f = "SharedPreferencesPlugin.kt", l = {}, m = "invokeSuspend")
        /* loaded from: classes.dex */
        public static final class a extends kotlin.coroutines.jvm.internal.k implements y7.p<i1.a, q7.d<? super o7.r>, Object> {

            /* renamed from: e  reason: collision with root package name */
            int f11233e;

            /* renamed from: f  reason: collision with root package name */
            /* synthetic */ Object f11234f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ List<String> f11235g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(List<String> list, q7.d<? super a> dVar) {
                super(2, dVar);
                this.f11235g = list;
            }

            @Override // y7.p
            /* renamed from: a */
            public final Object invoke(i1.a aVar, q7.d<? super o7.r> dVar) {
                return ((a) create(aVar, dVar)).invokeSuspend(o7.r.f12379a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
                a aVar = new a(this.f11235g, dVar);
                aVar.f11234f = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                o7.r rVar;
                r7.d.c();
                if (this.f11233e == 0) {
                    o7.l.b(obj);
                    i1.a aVar = (i1.a) this.f11234f;
                    List<String> list = this.f11235g;
                    if (list != null) {
                        for (String str : list) {
                            aVar.i(i1.f.a(str));
                        }
                        rVar = o7.r.f12379a;
                    } else {
                        rVar = null;
                    }
                    if (rVar == null) {
                        aVar.f();
                    }
                    return o7.r.f12379a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List<String> list, q7.d<? super b> dVar) {
            super(2, dVar);
            this.f11232g = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
            return new b(this.f11232g, dVar);
        }

        @Override // y7.p
        public final Object invoke(j0 j0Var, q7.d<? super i1.d> dVar) {
            return ((b) create(j0Var, dVar)).invokeSuspend(o7.r.f12379a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object c10;
            c10 = r7.d.c();
            int i10 = this.f11230e;
            if (i10 == 0) {
                o7.l.b(obj);
                Context context = e0.this.f11228e;
                if (context == null) {
                    kotlin.jvm.internal.k.o("context");
                    context = null;
                }
                f1.f a10 = f0.a(context);
                a aVar = new a(this.f11232g, null);
                this.f11230e = 1;
                obj = i1.g.a(a10, aVar, this);
                if (obj == c10) {
                    return c10;
                }
            } else if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                o7.l.b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$dataStoreSetString$2", f = "SharedPreferencesPlugin.kt", l = {}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    public static final class c extends kotlin.coroutines.jvm.internal.k implements y7.p<i1.a, q7.d<? super o7.r>, Object> {

        /* renamed from: e  reason: collision with root package name */
        int f11236e;

        /* renamed from: f  reason: collision with root package name */
        /* synthetic */ Object f11237f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ d.a<String> f11238g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ String f11239h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(d.a<String> aVar, String str, q7.d<? super c> dVar) {
            super(2, dVar);
            this.f11238g = aVar;
            this.f11239h = str;
        }

        @Override // y7.p
        /* renamed from: a */
        public final Object invoke(i1.a aVar, q7.d<? super o7.r> dVar) {
            return ((c) create(aVar, dVar)).invokeSuspend(o7.r.f12379a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
            c cVar = new c(this.f11238g, this.f11239h, dVar);
            cVar.f11237f = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            r7.d.c();
            if (this.f11236e == 0) {
                o7.l.b(obj);
                ((i1.a) this.f11237f).j(this.f11238g, this.f11239h);
                return o7.r.f12379a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getAll$1", f = "SharedPreferencesPlugin.kt", l = {129}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class d extends kotlin.coroutines.jvm.internal.k implements y7.p<j0, q7.d<? super Map<String, ? extends Object>>, Object> {

        /* renamed from: e  reason: collision with root package name */
        int f11240e;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ List<String> f11242g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(List<String> list, q7.d<? super d> dVar) {
            super(2, dVar);
            this.f11242g = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
            return new d(this.f11242g, dVar);
        }

        @Override // y7.p
        public final Object invoke(j0 j0Var, q7.d<? super Map<String, ? extends Object>> dVar) {
            return ((d) create(j0Var, dVar)).invokeSuspend(o7.r.f12379a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object c10;
            c10 = r7.d.c();
            int i10 = this.f11240e;
            if (i10 == 0) {
                o7.l.b(obj);
                e0 e0Var = e0.this;
                List<String> list = this.f11242g;
                this.f11240e = 1;
                obj = e0Var.s(list, this);
                if (obj == c10) {
                    return c10;
                }
            } else if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                o7.l.b(obj);
            }
            return obj;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getBool$1", f = "SharedPreferencesPlugin.kt", l = {153}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class e extends kotlin.coroutines.jvm.internal.k implements y7.p<j0, q7.d<? super o7.r>, Object> {

        /* renamed from: e  reason: collision with root package name */
        Object f11243e;

        /* renamed from: f  reason: collision with root package name */
        int f11244f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ String f11245g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ e0 f11246h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.t<Boolean> f11247i;

        /* loaded from: classes.dex */
        public static final class a implements l8.b<Boolean> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ l8.b f11248e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ d.a f11249f;

            /* renamed from: k7.e0$e$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static final class C0163a implements l8.c<i1.d> {

                /* renamed from: e  reason: collision with root package name */
                final /* synthetic */ l8.c f11250e;

                /* renamed from: f  reason: collision with root package name */
                final /* synthetic */ d.a f11251f;

                @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getBool$1$invokeSuspend$$inlined$map$1$2", f = "SharedPreferencesPlugin.kt", l = {136}, m = "emit")
                /* renamed from: k7.e0$e$a$a$a  reason: collision with other inner class name */
                /* loaded from: classes.dex */
                public static final class C0164a extends kotlin.coroutines.jvm.internal.d {

                    /* renamed from: e  reason: collision with root package name */
                    /* synthetic */ Object f11252e;

                    /* renamed from: f  reason: collision with root package name */
                    int f11253f;

                    public C0164a(q7.d dVar) {
                        super(dVar);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f11252e = obj;
                        this.f11253f |= Integer.MIN_VALUE;
                        return C0163a.this.emit(null, this);
                    }
                }

                public C0163a(l8.c cVar, d.a aVar) {
                    this.f11250e = cVar;
                    this.f11251f = aVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
                @Override // l8.c
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public Object emit(i1.d dVar, q7.d dVar2) {
                    C0164a c0164a;
                    Object c10;
                    int i10;
                    if (dVar2 instanceof C0164a) {
                        c0164a = (C0164a) dVar2;
                        int i11 = c0164a.f11253f;
                        if ((i11 & Integer.MIN_VALUE) != 0) {
                            c0164a.f11253f = i11 - Integer.MIN_VALUE;
                            Object obj = c0164a.f11252e;
                            c10 = r7.d.c();
                            i10 = c0164a.f11253f;
                            if (i10 != 0) {
                                o7.l.b(obj);
                                l8.c cVar = this.f11250e;
                                Object b10 = dVar.b(this.f11251f);
                                c0164a.f11253f = 1;
                                if (cVar.emit(b10, c0164a) == c10) {
                                    return c10;
                                }
                            } else if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            } else {
                                o7.l.b(obj);
                            }
                            return o7.r.f12379a;
                        }
                    }
                    c0164a = new C0164a(dVar2);
                    Object obj2 = c0164a.f11252e;
                    c10 = r7.d.c();
                    i10 = c0164a.f11253f;
                    if (i10 != 0) {
                    }
                    return o7.r.f12379a;
                }
            }

            public a(l8.b bVar, d.a aVar) {
                this.f11248e = bVar;
                this.f11249f = aVar;
            }

            @Override // l8.b
            public Object a(l8.c<? super Boolean> cVar, q7.d dVar) {
                Object c10;
                Object a10 = this.f11248e.a(new C0163a(cVar, this.f11249f), dVar);
                c10 = r7.d.c();
                return a10 == c10 ? a10 : o7.r.f12379a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, e0 e0Var, kotlin.jvm.internal.t<Boolean> tVar, q7.d<? super e> dVar) {
            super(2, dVar);
            this.f11245g = str;
            this.f11246h = e0Var;
            this.f11247i = tVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
            return new e(this.f11245g, this.f11246h, this.f11247i, dVar);
        }

        @Override // y7.p
        public final Object invoke(j0 j0Var, q7.d<? super o7.r> dVar) {
            return ((e) create(j0Var, dVar)).invokeSuspend(o7.r.f12379a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object c10;
            kotlin.jvm.internal.t<Boolean> tVar;
            T t9;
            c10 = r7.d.c();
            int i10 = this.f11244f;
            if (i10 == 0) {
                o7.l.b(obj);
                d.a<Boolean> a10 = i1.f.a(this.f11245g);
                Context context = this.f11246h.f11228e;
                if (context == null) {
                    kotlin.jvm.internal.k.o("context");
                    context = null;
                }
                a aVar = new a(f0.a(context).getData(), a10);
                kotlin.jvm.internal.t<Boolean> tVar2 = this.f11247i;
                this.f11243e = tVar2;
                this.f11244f = 1;
                Object d10 = l8.d.d(aVar, this);
                if (d10 == c10) {
                    return c10;
                }
                tVar = tVar2;
                t9 = d10;
            } else if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                tVar = (kotlin.jvm.internal.t) this.f11243e;
                o7.l.b(obj);
                t9 = obj;
            }
            tVar.f11466e = t9;
            return o7.r.f12379a;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1", f = "SharedPreferencesPlugin.kt", l = {167}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class f extends kotlin.coroutines.jvm.internal.k implements y7.p<j0, q7.d<? super o7.r>, Object> {

        /* renamed from: e  reason: collision with root package name */
        Object f11255e;

        /* renamed from: f  reason: collision with root package name */
        int f11256f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ String f11257g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ e0 f11258h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.t<Double> f11259i;

        /* loaded from: classes.dex */
        public static final class a implements l8.b<Double> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ l8.b f11260e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ e0 f11261f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ d.a f11262g;

            /* renamed from: k7.e0$f$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static final class C0165a implements l8.c<i1.d> {

                /* renamed from: e  reason: collision with root package name */
                final /* synthetic */ l8.c f11263e;

                /* renamed from: f  reason: collision with root package name */
                final /* synthetic */ e0 f11264f;

                /* renamed from: g  reason: collision with root package name */
                final /* synthetic */ d.a f11265g;

                @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1$2", f = "SharedPreferencesPlugin.kt", l = {136}, m = "emit")
                /* renamed from: k7.e0$f$a$a$a  reason: collision with other inner class name */
                /* loaded from: classes.dex */
                public static final class C0166a extends kotlin.coroutines.jvm.internal.d {

                    /* renamed from: e  reason: collision with root package name */
                    /* synthetic */ Object f11266e;

                    /* renamed from: f  reason: collision with root package name */
                    int f11267f;

                    public C0166a(q7.d dVar) {
                        super(dVar);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f11266e = obj;
                        this.f11267f |= Integer.MIN_VALUE;
                        return C0165a.this.emit(null, this);
                    }
                }

                public C0165a(l8.c cVar, e0 e0Var, d.a aVar) {
                    this.f11263e = cVar;
                    this.f11264f = e0Var;
                    this.f11265g = aVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
                @Override // l8.c
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public Object emit(i1.d dVar, q7.d dVar2) {
                    C0166a c0166a;
                    Object c10;
                    int i10;
                    if (dVar2 instanceof C0166a) {
                        c0166a = (C0166a) dVar2;
                        int i11 = c0166a.f11267f;
                        if ((i11 & Integer.MIN_VALUE) != 0) {
                            c0166a.f11267f = i11 - Integer.MIN_VALUE;
                            Object obj = c0166a.f11266e;
                            c10 = r7.d.c();
                            i10 = c0166a.f11267f;
                            if (i10 != 0) {
                                o7.l.b(obj);
                                c0166a.f11267f = 1;
                                if (this.f11263e.emit((Double) this.f11264f.x(dVar.b(this.f11265g)), c0166a) == c10) {
                                    return c10;
                                }
                            } else if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            } else {
                                o7.l.b(obj);
                            }
                            return o7.r.f12379a;
                        }
                    }
                    c0166a = new C0166a(dVar2);
                    Object obj2 = c0166a.f11266e;
                    c10 = r7.d.c();
                    i10 = c0166a.f11267f;
                    if (i10 != 0) {
                    }
                    return o7.r.f12379a;
                }
            }

            public a(l8.b bVar, e0 e0Var, d.a aVar) {
                this.f11260e = bVar;
                this.f11261f = e0Var;
                this.f11262g = aVar;
            }

            @Override // l8.b
            public Object a(l8.c<? super Double> cVar, q7.d dVar) {
                Object c10;
                Object a10 = this.f11260e.a(new C0165a(cVar, this.f11261f, this.f11262g), dVar);
                c10 = r7.d.c();
                return a10 == c10 ? a10 : o7.r.f12379a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, e0 e0Var, kotlin.jvm.internal.t<Double> tVar, q7.d<? super f> dVar) {
            super(2, dVar);
            this.f11257g = str;
            this.f11258h = e0Var;
            this.f11259i = tVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
            return new f(this.f11257g, this.f11258h, this.f11259i, dVar);
        }

        @Override // y7.p
        public final Object invoke(j0 j0Var, q7.d<? super o7.r> dVar) {
            return ((f) create(j0Var, dVar)).invokeSuspend(o7.r.f12379a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object c10;
            kotlin.jvm.internal.t<Double> tVar;
            T t9;
            c10 = r7.d.c();
            int i10 = this.f11256f;
            if (i10 == 0) {
                o7.l.b(obj);
                d.a<String> f10 = i1.f.f(this.f11257g);
                Context context = this.f11258h.f11228e;
                if (context == null) {
                    kotlin.jvm.internal.k.o("context");
                    context = null;
                }
                a aVar = new a(f0.a(context).getData(), this.f11258h, f10);
                kotlin.jvm.internal.t<Double> tVar2 = this.f11259i;
                this.f11255e = tVar2;
                this.f11256f = 1;
                Object d10 = l8.d.d(aVar, this);
                if (d10 == c10) {
                    return c10;
                }
                tVar = tVar2;
                t9 = d10;
            } else if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                tVar = (kotlin.jvm.internal.t) this.f11255e;
                o7.l.b(obj);
                t9 = obj;
            }
            tVar.f11466e = t9;
            return o7.r.f12379a;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getInt$1", f = "SharedPreferencesPlugin.kt", l = {140}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class g extends kotlin.coroutines.jvm.internal.k implements y7.p<j0, q7.d<? super o7.r>, Object> {

        /* renamed from: e  reason: collision with root package name */
        Object f11269e;

        /* renamed from: f  reason: collision with root package name */
        int f11270f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ String f11271g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ e0 f11272h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.t<Long> f11273i;

        /* loaded from: classes.dex */
        public static final class a implements l8.b<Long> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ l8.b f11274e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ d.a f11275f;

            /* renamed from: k7.e0$g$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static final class C0167a implements l8.c<i1.d> {

                /* renamed from: e  reason: collision with root package name */
                final /* synthetic */ l8.c f11276e;

                /* renamed from: f  reason: collision with root package name */
                final /* synthetic */ d.a f11277f;

                @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getInt$1$invokeSuspend$$inlined$map$1$2", f = "SharedPreferencesPlugin.kt", l = {136}, m = "emit")
                /* renamed from: k7.e0$g$a$a$a  reason: collision with other inner class name */
                /* loaded from: classes.dex */
                public static final class C0168a extends kotlin.coroutines.jvm.internal.d {

                    /* renamed from: e  reason: collision with root package name */
                    /* synthetic */ Object f11278e;

                    /* renamed from: f  reason: collision with root package name */
                    int f11279f;

                    public C0168a(q7.d dVar) {
                        super(dVar);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f11278e = obj;
                        this.f11279f |= Integer.MIN_VALUE;
                        return C0167a.this.emit(null, this);
                    }
                }

                public C0167a(l8.c cVar, d.a aVar) {
                    this.f11276e = cVar;
                    this.f11277f = aVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
                @Override // l8.c
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public Object emit(i1.d dVar, q7.d dVar2) {
                    C0168a c0168a;
                    Object c10;
                    int i10;
                    if (dVar2 instanceof C0168a) {
                        c0168a = (C0168a) dVar2;
                        int i11 = c0168a.f11279f;
                        if ((i11 & Integer.MIN_VALUE) != 0) {
                            c0168a.f11279f = i11 - Integer.MIN_VALUE;
                            Object obj = c0168a.f11278e;
                            c10 = r7.d.c();
                            i10 = c0168a.f11279f;
                            if (i10 != 0) {
                                o7.l.b(obj);
                                l8.c cVar = this.f11276e;
                                Object b10 = dVar.b(this.f11277f);
                                c0168a.f11279f = 1;
                                if (cVar.emit(b10, c0168a) == c10) {
                                    return c10;
                                }
                            } else if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            } else {
                                o7.l.b(obj);
                            }
                            return o7.r.f12379a;
                        }
                    }
                    c0168a = new C0168a(dVar2);
                    Object obj2 = c0168a.f11278e;
                    c10 = r7.d.c();
                    i10 = c0168a.f11279f;
                    if (i10 != 0) {
                    }
                    return o7.r.f12379a;
                }
            }

            public a(l8.b bVar, d.a aVar) {
                this.f11274e = bVar;
                this.f11275f = aVar;
            }

            @Override // l8.b
            public Object a(l8.c<? super Long> cVar, q7.d dVar) {
                Object c10;
                Object a10 = this.f11274e.a(new C0167a(cVar, this.f11275f), dVar);
                c10 = r7.d.c();
                return a10 == c10 ? a10 : o7.r.f12379a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, e0 e0Var, kotlin.jvm.internal.t<Long> tVar, q7.d<? super g> dVar) {
            super(2, dVar);
            this.f11271g = str;
            this.f11272h = e0Var;
            this.f11273i = tVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
            return new g(this.f11271g, this.f11272h, this.f11273i, dVar);
        }

        @Override // y7.p
        public final Object invoke(j0 j0Var, q7.d<? super o7.r> dVar) {
            return ((g) create(j0Var, dVar)).invokeSuspend(o7.r.f12379a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object c10;
            kotlin.jvm.internal.t<Long> tVar;
            T t9;
            c10 = r7.d.c();
            int i10 = this.f11270f;
            if (i10 == 0) {
                o7.l.b(obj);
                d.a<Long> e10 = i1.f.e(this.f11271g);
                Context context = this.f11272h.f11228e;
                if (context == null) {
                    kotlin.jvm.internal.k.o("context");
                    context = null;
                }
                a aVar = new a(f0.a(context).getData(), e10);
                kotlin.jvm.internal.t<Long> tVar2 = this.f11273i;
                this.f11269e = tVar2;
                this.f11270f = 1;
                Object d10 = l8.d.d(aVar, this);
                if (d10 == c10) {
                    return c10;
                }
                tVar = tVar2;
                t9 = d10;
            } else if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                tVar = (kotlin.jvm.internal.t) this.f11269e;
                o7.l.b(obj);
                t9 = obj;
            }
            tVar.f11466e = t9;
            return o7.r.f12379a;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getKeys$prefs$1", f = "SharedPreferencesPlugin.kt", l = {195}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class h extends kotlin.coroutines.jvm.internal.k implements y7.p<j0, q7.d<? super Map<String, ? extends Object>>, Object> {

        /* renamed from: e  reason: collision with root package name */
        int f11281e;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ List<String> f11283g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(List<String> list, q7.d<? super h> dVar) {
            super(2, dVar);
            this.f11283g = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
            return new h(this.f11283g, dVar);
        }

        @Override // y7.p
        public final Object invoke(j0 j0Var, q7.d<? super Map<String, ? extends Object>> dVar) {
            return ((h) create(j0Var, dVar)).invokeSuspend(o7.r.f12379a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object c10;
            c10 = r7.d.c();
            int i10 = this.f11281e;
            if (i10 == 0) {
                o7.l.b(obj);
                e0 e0Var = e0.this;
                List<String> list = this.f11283g;
                this.f11281e = 1;
                obj = e0Var.s(list, this);
                if (obj == c10) {
                    return c10;
                }
            } else if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                o7.l.b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin", f = "SharedPreferencesPlugin.kt", l = {203, 205}, m = "getPrefs")
    /* loaded from: classes.dex */
    public static final class i extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: e  reason: collision with root package name */
        Object f11284e;

        /* renamed from: f  reason: collision with root package name */
        Object f11285f;

        /* renamed from: g  reason: collision with root package name */
        Object f11286g;

        /* renamed from: h  reason: collision with root package name */
        Object f11287h;

        /* renamed from: i  reason: collision with root package name */
        Object f11288i;

        /* renamed from: j  reason: collision with root package name */
        /* synthetic */ Object f11289j;

        /* renamed from: l  reason: collision with root package name */
        int f11291l;

        i(q7.d<? super i> dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f11289j = obj;
            this.f11291l |= Integer.MIN_VALUE;
            return e0.this.s(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getString$1", f = "SharedPreferencesPlugin.kt", l = {180}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    public static final class j extends kotlin.coroutines.jvm.internal.k implements y7.p<j0, q7.d<? super o7.r>, Object> {

        /* renamed from: e  reason: collision with root package name */
        Object f11292e;

        /* renamed from: f  reason: collision with root package name */
        int f11293f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ String f11294g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ e0 f11295h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.t<String> f11296i;

        /* loaded from: classes.dex */
        public static final class a implements l8.b<String> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ l8.b f11297e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ d.a f11298f;

            /* renamed from: k7.e0$j$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static final class C0169a implements l8.c<i1.d> {

                /* renamed from: e  reason: collision with root package name */
                final /* synthetic */ l8.c f11299e;

                /* renamed from: f  reason: collision with root package name */
                final /* synthetic */ d.a f11300f;

                @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getString$1$invokeSuspend$$inlined$map$1$2", f = "SharedPreferencesPlugin.kt", l = {136}, m = "emit")
                /* renamed from: k7.e0$j$a$a$a  reason: collision with other inner class name */
                /* loaded from: classes.dex */
                public static final class C0170a extends kotlin.coroutines.jvm.internal.d {

                    /* renamed from: e  reason: collision with root package name */
                    /* synthetic */ Object f11301e;

                    /* renamed from: f  reason: collision with root package name */
                    int f11302f;

                    public C0170a(q7.d dVar) {
                        super(dVar);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f11301e = obj;
                        this.f11302f |= Integer.MIN_VALUE;
                        return C0169a.this.emit(null, this);
                    }
                }

                public C0169a(l8.c cVar, d.a aVar) {
                    this.f11299e = cVar;
                    this.f11300f = aVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
                @Override // l8.c
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public Object emit(i1.d dVar, q7.d dVar2) {
                    C0170a c0170a;
                    Object c10;
                    int i10;
                    if (dVar2 instanceof C0170a) {
                        c0170a = (C0170a) dVar2;
                        int i11 = c0170a.f11302f;
                        if ((i11 & Integer.MIN_VALUE) != 0) {
                            c0170a.f11302f = i11 - Integer.MIN_VALUE;
                            Object obj = c0170a.f11301e;
                            c10 = r7.d.c();
                            i10 = c0170a.f11302f;
                            if (i10 != 0) {
                                o7.l.b(obj);
                                l8.c cVar = this.f11299e;
                                Object b10 = dVar.b(this.f11300f);
                                c0170a.f11302f = 1;
                                if (cVar.emit(b10, c0170a) == c10) {
                                    return c10;
                                }
                            } else if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            } else {
                                o7.l.b(obj);
                            }
                            return o7.r.f12379a;
                        }
                    }
                    c0170a = new C0170a(dVar2);
                    Object obj2 = c0170a.f11301e;
                    c10 = r7.d.c();
                    i10 = c0170a.f11302f;
                    if (i10 != 0) {
                    }
                    return o7.r.f12379a;
                }
            }

            public a(l8.b bVar, d.a aVar) {
                this.f11297e = bVar;
                this.f11298f = aVar;
            }

            @Override // l8.b
            public Object a(l8.c<? super String> cVar, q7.d dVar) {
                Object c10;
                Object a10 = this.f11297e.a(new C0169a(cVar, this.f11298f), dVar);
                c10 = r7.d.c();
                return a10 == c10 ? a10 : o7.r.f12379a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(String str, e0 e0Var, kotlin.jvm.internal.t<String> tVar, q7.d<? super j> dVar) {
            super(2, dVar);
            this.f11294g = str;
            this.f11295h = e0Var;
            this.f11296i = tVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
            return new j(this.f11294g, this.f11295h, this.f11296i, dVar);
        }

        @Override // y7.p
        public final Object invoke(j0 j0Var, q7.d<? super o7.r> dVar) {
            return ((j) create(j0Var, dVar)).invokeSuspend(o7.r.f12379a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object c10;
            kotlin.jvm.internal.t<String> tVar;
            T t9;
            c10 = r7.d.c();
            int i10 = this.f11293f;
            if (i10 == 0) {
                o7.l.b(obj);
                d.a<String> f10 = i1.f.f(this.f11294g);
                Context context = this.f11295h.f11228e;
                if (context == null) {
                    kotlin.jvm.internal.k.o("context");
                    context = null;
                }
                a aVar = new a(f0.a(context).getData(), f10);
                kotlin.jvm.internal.t<String> tVar2 = this.f11296i;
                this.f11292e = tVar2;
                this.f11293f = 1;
                Object d10 = l8.d.d(aVar, this);
                if (d10 == c10) {
                    return c10;
                }
                tVar = tVar2;
                t9 = d10;
            } else if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                tVar = (kotlin.jvm.internal.t) this.f11292e;
                o7.l.b(obj);
                t9 = obj;
            }
            tVar.f11466e = t9;
            return o7.r.f12379a;
        }
    }

    /* loaded from: classes.dex */
    public static final class k implements l8.b<Object> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ l8.b f11304e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ d.a f11305f;

        /* loaded from: classes.dex */
        public static final class a implements l8.c<i1.d> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ l8.c f11306e;

            /* renamed from: f  reason: collision with root package name */
            final /* synthetic */ d.a f11307f;

            @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getValueByKey$$inlined$map$1$2", f = "SharedPreferencesPlugin.kt", l = {136}, m = "emit")
            /* renamed from: k7.e0$k$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static final class C0171a extends kotlin.coroutines.jvm.internal.d {

                /* renamed from: e  reason: collision with root package name */
                /* synthetic */ Object f11308e;

                /* renamed from: f  reason: collision with root package name */
                int f11309f;

                public C0171a(q7.d dVar) {
                    super(dVar);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f11308e = obj;
                    this.f11309f |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(l8.c cVar, d.a aVar) {
                this.f11306e = cVar;
                this.f11307f = aVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
            /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
            @Override // l8.c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Object emit(i1.d dVar, q7.d dVar2) {
                C0171a c0171a;
                Object c10;
                int i10;
                if (dVar2 instanceof C0171a) {
                    c0171a = (C0171a) dVar2;
                    int i11 = c0171a.f11309f;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c0171a.f11309f = i11 - Integer.MIN_VALUE;
                        Object obj = c0171a.f11308e;
                        c10 = r7.d.c();
                        i10 = c0171a.f11309f;
                        if (i10 != 0) {
                            o7.l.b(obj);
                            l8.c cVar = this.f11306e;
                            Object b10 = dVar.b(this.f11307f);
                            c0171a.f11309f = 1;
                            if (cVar.emit(b10, c0171a) == c10) {
                                return c10;
                            }
                        } else if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        } else {
                            o7.l.b(obj);
                        }
                        return o7.r.f12379a;
                    }
                }
                c0171a = new C0171a(dVar2);
                Object obj2 = c0171a.f11308e;
                c10 = r7.d.c();
                i10 = c0171a.f11309f;
                if (i10 != 0) {
                }
                return o7.r.f12379a;
            }
        }

        public k(l8.b bVar, d.a aVar) {
            this.f11304e = bVar;
            this.f11305f = aVar;
        }

        @Override // l8.b
        public Object a(l8.c<? super Object> cVar, q7.d dVar) {
            Object c10;
            Object a10 = this.f11304e.a(new a(cVar, this.f11305f), dVar);
            c10 = r7.d.c();
            return a10 == c10 ? a10 : o7.r.f12379a;
        }
    }

    /* loaded from: classes.dex */
    public static final class l implements l8.b<Set<? extends d.a<?>>> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ l8.b f11311e;

        /* loaded from: classes.dex */
        public static final class a implements l8.c<i1.d> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ l8.c f11312e;

            @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$readAllKeys$$inlined$map$1$2", f = "SharedPreferencesPlugin.kt", l = {136}, m = "emit")
            /* renamed from: k7.e0$l$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static final class C0172a extends kotlin.coroutines.jvm.internal.d {

                /* renamed from: e  reason: collision with root package name */
                /* synthetic */ Object f11313e;

                /* renamed from: f  reason: collision with root package name */
                int f11314f;

                public C0172a(q7.d dVar) {
                    super(dVar);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f11313e = obj;
                    this.f11314f |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(l8.c cVar) {
                this.f11312e = cVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
            /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
            @Override // l8.c
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Object emit(i1.d dVar, q7.d dVar2) {
                C0172a c0172a;
                Object c10;
                int i10;
                if (dVar2 instanceof C0172a) {
                    c0172a = (C0172a) dVar2;
                    int i11 = c0172a.f11314f;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c0172a.f11314f = i11 - Integer.MIN_VALUE;
                        Object obj = c0172a.f11313e;
                        c10 = r7.d.c();
                        i10 = c0172a.f11314f;
                        if (i10 != 0) {
                            o7.l.b(obj);
                            l8.c cVar = this.f11312e;
                            Set<d.a<?>> keySet = dVar.a().keySet();
                            c0172a.f11314f = 1;
                            if (cVar.emit(keySet, c0172a) == c10) {
                                return c10;
                            }
                        } else if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        } else {
                            o7.l.b(obj);
                        }
                        return o7.r.f12379a;
                    }
                }
                c0172a = new C0172a(dVar2);
                Object obj2 = c0172a.f11313e;
                c10 = r7.d.c();
                i10 = c0172a.f11314f;
                if (i10 != 0) {
                }
                return o7.r.f12379a;
            }
        }

        public l(l8.b bVar) {
            this.f11311e = bVar;
        }

        @Override // l8.b
        public Object a(l8.c<? super Set<? extends d.a<?>>> cVar, q7.d dVar) {
            Object c10;
            Object a10 = this.f11311e.a(new a(cVar), dVar);
            c10 = r7.d.c();
            return a10 == c10 ? a10 : o7.r.f12379a;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setBool$1", f = "SharedPreferencesPlugin.kt", l = {70}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class m extends kotlin.coroutines.jvm.internal.k implements y7.p<j0, q7.d<? super o7.r>, Object> {

        /* renamed from: e  reason: collision with root package name */
        int f11316e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f11317f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ e0 f11318g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ boolean f11319h;

        /* JADX INFO: Access modifiers changed from: package-private */
        @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setBool$1$1", f = "SharedPreferencesPlugin.kt", l = {}, m = "invokeSuspend")
        /* loaded from: classes.dex */
        public static final class a extends kotlin.coroutines.jvm.internal.k implements y7.p<i1.a, q7.d<? super o7.r>, Object> {

            /* renamed from: e  reason: collision with root package name */
            int f11320e;

            /* renamed from: f  reason: collision with root package name */
            /* synthetic */ Object f11321f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ d.a<Boolean> f11322g;

            /* renamed from: h  reason: collision with root package name */
            final /* synthetic */ boolean f11323h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d.a<Boolean> aVar, boolean z9, q7.d<? super a> dVar) {
                super(2, dVar);
                this.f11322g = aVar;
                this.f11323h = z9;
            }

            @Override // y7.p
            /* renamed from: a */
            public final Object invoke(i1.a aVar, q7.d<? super o7.r> dVar) {
                return ((a) create(aVar, dVar)).invokeSuspend(o7.r.f12379a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
                a aVar = new a(this.f11322g, this.f11323h, dVar);
                aVar.f11321f = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                r7.d.c();
                if (this.f11320e == 0) {
                    o7.l.b(obj);
                    ((i1.a) this.f11321f).j(this.f11322g, kotlin.coroutines.jvm.internal.b.a(this.f11323h));
                    return o7.r.f12379a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(String str, e0 e0Var, boolean z9, q7.d<? super m> dVar) {
            super(2, dVar);
            this.f11317f = str;
            this.f11318g = e0Var;
            this.f11319h = z9;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
            return new m(this.f11317f, this.f11318g, this.f11319h, dVar);
        }

        @Override // y7.p
        public final Object invoke(j0 j0Var, q7.d<? super o7.r> dVar) {
            return ((m) create(j0Var, dVar)).invokeSuspend(o7.r.f12379a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object c10;
            c10 = r7.d.c();
            int i10 = this.f11316e;
            if (i10 == 0) {
                o7.l.b(obj);
                d.a<Boolean> a10 = i1.f.a(this.f11317f);
                Context context = this.f11318g.f11228e;
                if (context == null) {
                    kotlin.jvm.internal.k.o("context");
                    context = null;
                }
                f1.f a11 = f0.a(context);
                a aVar = new a(a10, this.f11319h, null);
                this.f11316e = 1;
                if (i1.g.a(a11, aVar, this) == c10) {
                    return c10;
                }
            } else if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                o7.l.b(obj);
            }
            return o7.r.f12379a;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDouble$1", f = "SharedPreferencesPlugin.kt", l = {96}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class n extends kotlin.coroutines.jvm.internal.k implements y7.p<j0, q7.d<? super o7.r>, Object> {

        /* renamed from: e  reason: collision with root package name */
        int f11324e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f11325f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ e0 f11326g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ double f11327h;

        /* JADX INFO: Access modifiers changed from: package-private */
        @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDouble$1$1", f = "SharedPreferencesPlugin.kt", l = {}, m = "invokeSuspend")
        /* loaded from: classes.dex */
        public static final class a extends kotlin.coroutines.jvm.internal.k implements y7.p<i1.a, q7.d<? super o7.r>, Object> {

            /* renamed from: e  reason: collision with root package name */
            int f11328e;

            /* renamed from: f  reason: collision with root package name */
            /* synthetic */ Object f11329f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ d.a<Double> f11330g;

            /* renamed from: h  reason: collision with root package name */
            final /* synthetic */ double f11331h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d.a<Double> aVar, double d10, q7.d<? super a> dVar) {
                super(2, dVar);
                this.f11330g = aVar;
                this.f11331h = d10;
            }

            @Override // y7.p
            /* renamed from: a */
            public final Object invoke(i1.a aVar, q7.d<? super o7.r> dVar) {
                return ((a) create(aVar, dVar)).invokeSuspend(o7.r.f12379a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
                a aVar = new a(this.f11330g, this.f11331h, dVar);
                aVar.f11329f = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                r7.d.c();
                if (this.f11328e == 0) {
                    o7.l.b(obj);
                    ((i1.a) this.f11329f).j(this.f11330g, kotlin.coroutines.jvm.internal.b.b(this.f11331h));
                    return o7.r.f12379a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(String str, e0 e0Var, double d10, q7.d<? super n> dVar) {
            super(2, dVar);
            this.f11325f = str;
            this.f11326g = e0Var;
            this.f11327h = d10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
            return new n(this.f11325f, this.f11326g, this.f11327h, dVar);
        }

        @Override // y7.p
        public final Object invoke(j0 j0Var, q7.d<? super o7.r> dVar) {
            return ((n) create(j0Var, dVar)).invokeSuspend(o7.r.f12379a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object c10;
            c10 = r7.d.c();
            int i10 = this.f11324e;
            if (i10 == 0) {
                o7.l.b(obj);
                d.a<Double> b10 = i1.f.b(this.f11325f);
                Context context = this.f11326g.f11228e;
                if (context == null) {
                    kotlin.jvm.internal.k.o("context");
                    context = null;
                }
                f1.f a10 = f0.a(context);
                a aVar = new a(b10, this.f11327h, null);
                this.f11324e = 1;
                if (i1.g.a(a10, aVar, this) == c10) {
                    return c10;
                }
            } else if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                o7.l.b(obj);
            }
            return o7.r.f12379a;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setInt$1", f = "SharedPreferencesPlugin.kt", l = {88}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class o extends kotlin.coroutines.jvm.internal.k implements y7.p<j0, q7.d<? super o7.r>, Object> {

        /* renamed from: e  reason: collision with root package name */
        int f11332e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f11333f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ e0 f11334g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ long f11335h;

        /* JADX INFO: Access modifiers changed from: package-private */
        @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setInt$1$1", f = "SharedPreferencesPlugin.kt", l = {}, m = "invokeSuspend")
        /* loaded from: classes.dex */
        public static final class a extends kotlin.coroutines.jvm.internal.k implements y7.p<i1.a, q7.d<? super o7.r>, Object> {

            /* renamed from: e  reason: collision with root package name */
            int f11336e;

            /* renamed from: f  reason: collision with root package name */
            /* synthetic */ Object f11337f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ d.a<Long> f11338g;

            /* renamed from: h  reason: collision with root package name */
            final /* synthetic */ long f11339h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d.a<Long> aVar, long j10, q7.d<? super a> dVar) {
                super(2, dVar);
                this.f11338g = aVar;
                this.f11339h = j10;
            }

            @Override // y7.p
            /* renamed from: a */
            public final Object invoke(i1.a aVar, q7.d<? super o7.r> dVar) {
                return ((a) create(aVar, dVar)).invokeSuspend(o7.r.f12379a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
                a aVar = new a(this.f11338g, this.f11339h, dVar);
                aVar.f11337f = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                r7.d.c();
                if (this.f11336e == 0) {
                    o7.l.b(obj);
                    ((i1.a) this.f11337f).j(this.f11338g, kotlin.coroutines.jvm.internal.b.c(this.f11339h));
                    return o7.r.f12379a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(String str, e0 e0Var, long j10, q7.d<? super o> dVar) {
            super(2, dVar);
            this.f11333f = str;
            this.f11334g = e0Var;
            this.f11335h = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
            return new o(this.f11333f, this.f11334g, this.f11335h, dVar);
        }

        @Override // y7.p
        public final Object invoke(j0 j0Var, q7.d<? super o7.r> dVar) {
            return ((o) create(j0Var, dVar)).invokeSuspend(o7.r.f12379a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object c10;
            c10 = r7.d.c();
            int i10 = this.f11332e;
            if (i10 == 0) {
                o7.l.b(obj);
                d.a<Long> e10 = i1.f.e(this.f11333f);
                Context context = this.f11334g.f11228e;
                if (context == null) {
                    kotlin.jvm.internal.k.o("context");
                    context = null;
                }
                f1.f a10 = f0.a(context);
                a aVar = new a(e10, this.f11335h, null);
                this.f11332e = 1;
                if (i1.g.a(a10, aVar, this) == c10) {
                    return c10;
                }
            } else if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                o7.l.b(obj);
            }
            return o7.r.f12379a;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setString$1", f = "SharedPreferencesPlugin.kt", l = {76}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class p extends kotlin.coroutines.jvm.internal.k implements y7.p<j0, q7.d<? super o7.r>, Object> {

        /* renamed from: e  reason: collision with root package name */
        int f11340e;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ String f11342g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ String f11343h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(String str, String str2, q7.d<? super p> dVar) {
            super(2, dVar);
            this.f11342g = str;
            this.f11343h = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
            return new p(this.f11342g, this.f11343h, dVar);
        }

        @Override // y7.p
        public final Object invoke(j0 j0Var, q7.d<? super o7.r> dVar) {
            return ((p) create(j0Var, dVar)).invokeSuspend(o7.r.f12379a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object c10;
            c10 = r7.d.c();
            int i10 = this.f11340e;
            if (i10 == 0) {
                o7.l.b(obj);
                e0 e0Var = e0.this;
                String str = this.f11342g;
                String str2 = this.f11343h;
                this.f11340e = 1;
                if (e0Var.r(str, str2, this) == c10) {
                    return c10;
                }
            } else if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                o7.l.b(obj);
            }
            return o7.r.f12379a;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setStringList$1", f = "SharedPreferencesPlugin.kt", l = {107}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class q extends kotlin.coroutines.jvm.internal.k implements y7.p<j0, q7.d<? super o7.r>, Object> {

        /* renamed from: e  reason: collision with root package name */
        int f11344e;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ String f11346g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ String f11347h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(String str, String str2, q7.d<? super q> dVar) {
            super(2, dVar);
            this.f11346g = str;
            this.f11347h = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
            return new q(this.f11346g, this.f11347h, dVar);
        }

        @Override // y7.p
        public final Object invoke(j0 j0Var, q7.d<? super o7.r> dVar) {
            return ((q) create(j0Var, dVar)).invokeSuspend(o7.r.f12379a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object c10;
            c10 = r7.d.c();
            int i10 = this.f11344e;
            if (i10 == 0) {
                o7.l.b(obj);
                e0 e0Var = e0.this;
                String str = this.f11346g;
                String str2 = this.f11347h;
                this.f11344e = 1;
                if (e0Var.r(str, str2, this) == c10) {
                    return c10;
                }
            } else if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                o7.l.b(obj);
            }
            return o7.r.f12379a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object r(String str, String str2, q7.d<? super o7.r> dVar) {
        Object c10;
        d.a<String> f10 = i1.f.f(str);
        Context context = this.f11228e;
        if (context == null) {
            kotlin.jvm.internal.k.o("context");
            context = null;
        }
        Object a10 = i1.g.a(f0.a(context), new c(f10, str2, null), dVar);
        c10 = r7.d.c();
        return a10 == c10 ? a10 : o7.r.f12379a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00a1 -> B:32:0x00a4). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(List<String> list, q7.d<? super Map<String, ? extends Object>> dVar) {
        i iVar;
        Object c10;
        int i10;
        Set<String> J;
        Map linkedHashMap;
        e0 e0Var;
        Set set;
        Set<String> set2;
        e0 e0Var2;
        Map map;
        Iterator it;
        Object x9;
        if (dVar instanceof i) {
            iVar = (i) dVar;
            int i11 = iVar.f11291l;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                iVar.f11291l = i11 - Integer.MIN_VALUE;
                Object obj = iVar.f11289j;
                c10 = r7.d.c();
                i10 = iVar.f11291l;
                if (i10 != 0) {
                    o7.l.b(obj);
                    J = list != null ? p7.v.J(list) : null;
                    linkedHashMap = new LinkedHashMap();
                    iVar.f11284e = this;
                    iVar.f11285f = J;
                    iVar.f11286g = linkedHashMap;
                    iVar.f11291l = 1;
                    obj = v(iVar);
                    if (obj == c10) {
                        return c10;
                    }
                    e0Var = this;
                } else if (i10 == 1) {
                    linkedHashMap = (Map) iVar.f11286g;
                    J = (Set) iVar.f11285f;
                    e0Var = (e0) iVar.f11284e;
                    o7.l.b(obj);
                } else if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                } else {
                    d.a<?> aVar = (d.a) iVar.f11288i;
                    it = (Iterator) iVar.f11287h;
                    map = (Map) iVar.f11286g;
                    set2 = (Set) iVar.f11285f;
                    e0Var2 = (e0) iVar.f11284e;
                    o7.l.b(obj);
                    if (e0Var2.u(aVar.toString(), obj, set2) && (x9 = e0Var2.x(obj)) != null) {
                        map.put(aVar.toString(), x9);
                    }
                    if (it.hasNext()) {
                        aVar = (d.a) it.next();
                        iVar.f11284e = e0Var2;
                        iVar.f11285f = set2;
                        iVar.f11286g = map;
                        iVar.f11287h = it;
                        iVar.f11288i = aVar;
                        iVar.f11291l = 2;
                        obj = e0Var2.t(aVar, iVar);
                        if (obj == c10) {
                            return c10;
                        }
                        if (e0Var2.u(aVar.toString(), obj, set2)) {
                            map.put(aVar.toString(), x9);
                        }
                        if (it.hasNext()) {
                            return map;
                        }
                    }
                }
                set = (Set) obj;
                if (set != null) {
                    return linkedHashMap;
                }
                set2 = J;
                e0Var2 = e0Var;
                map = linkedHashMap;
                it = set.iterator();
                if (it.hasNext()) {
                }
            }
        }
        iVar = new i(dVar);
        Object obj2 = iVar.f11289j;
        c10 = r7.d.c();
        i10 = iVar.f11291l;
        if (i10 != 0) {
        }
        set = (Set) obj2;
        if (set != null) {
        }
    }

    private final Object t(d.a<?> aVar, q7.d<Object> dVar) {
        Context context = this.f11228e;
        if (context == null) {
            kotlin.jvm.internal.k.o("context");
            context = null;
        }
        return l8.d.d(new k(f0.a(context).getData(), aVar), dVar);
    }

    private final boolean u(String str, Object obj, Set<String> set) {
        return set == null ? (obj instanceof Boolean) || (obj instanceof Long) || (obj instanceof String) || (obj instanceof Double) : set.contains(str);
    }

    private final Object v(q7.d<? super Set<? extends d.a<?>>> dVar) {
        Context context = this.f11228e;
        if (context == null) {
            kotlin.jvm.internal.k.o("context");
            context = null;
        }
        return l8.d.d(new l(f0.a(context).getData()), dVar);
    }

    private final void w(f7.c cVar, Context context) {
        this.f11228e = context;
        try {
            z.f11368c.o(cVar, this);
        } catch (Exception e10) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesPlugin", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object x(Object obj) {
        boolean p10;
        if (obj instanceof String) {
            String str = (String) obj;
            p10 = h8.n.p(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu", false, 2, null);
            if (p10) {
                c0 c0Var = this.f11229f;
                String substring = str.substring(40);
                kotlin.jvm.internal.k.d(substring, "this as java.lang.String).substring(startIndex)");
                return c0Var.b(substring);
            }
            return obj;
        }
        return obj;
    }

    @Override // k7.z
    public List<String> a(List<String> list, d0 options) {
        Object b10;
        List<String> F;
        kotlin.jvm.internal.k.e(options, "options");
        b10 = i8.h.b(null, new h(list, null), 1, null);
        F = p7.v.F(((Map) b10).keySet());
        return F;
    }

    @Override // k7.z
    public Double b(String key, d0 options) {
        kotlin.jvm.internal.k.e(key, "key");
        kotlin.jvm.internal.k.e(options, "options");
        kotlin.jvm.internal.t tVar = new kotlin.jvm.internal.t();
        i8.h.b(null, new f(key, this, tVar, null), 1, null);
        return (Double) tVar.f11466e;
    }

    @Override // k7.z
    public void c(String key, boolean z9, d0 options) {
        kotlin.jvm.internal.k.e(key, "key");
        kotlin.jvm.internal.k.e(options, "options");
        i8.h.b(null, new m(key, this, z9, null), 1, null);
    }

    @Override // k7.z
    public Boolean d(String key, d0 options) {
        kotlin.jvm.internal.k.e(key, "key");
        kotlin.jvm.internal.k.e(options, "options");
        kotlin.jvm.internal.t tVar = new kotlin.jvm.internal.t();
        i8.h.b(null, new e(key, this, tVar, null), 1, null);
        return (Boolean) tVar.f11466e;
    }

    @Override // k7.z
    public List<String> e(String key, d0 options) {
        kotlin.jvm.internal.k.e(key, "key");
        kotlin.jvm.internal.k.e(options, "options");
        List list = (List) x(i(key, options));
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof String) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // k7.z
    public Map<String, Object> f(List<String> list, d0 options) {
        Object b10;
        kotlin.jvm.internal.k.e(options, "options");
        b10 = i8.h.b(null, new d(list, null), 1, null);
        return (Map) b10;
    }

    @Override // k7.z
    public void g(String key, List<String> value, d0 options) {
        kotlin.jvm.internal.k.e(key, "key");
        kotlin.jvm.internal.k.e(value, "value");
        kotlin.jvm.internal.k.e(options, "options");
        i8.h.b(null, new q(key, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + this.f11229f.a(value), null), 1, null);
    }

    @Override // k7.z
    public void h(String key, String value, d0 options) {
        kotlin.jvm.internal.k.e(key, "key");
        kotlin.jvm.internal.k.e(value, "value");
        kotlin.jvm.internal.k.e(options, "options");
        i8.h.b(null, new p(key, value, null), 1, null);
    }

    @Override // k7.z
    public String i(String key, d0 options) {
        kotlin.jvm.internal.k.e(key, "key");
        kotlin.jvm.internal.k.e(options, "options");
        kotlin.jvm.internal.t tVar = new kotlin.jvm.internal.t();
        i8.h.b(null, new j(key, this, tVar, null), 1, null);
        return (String) tVar.f11466e;
    }

    @Override // k7.z
    public void j(List<String> list, d0 options) {
        kotlin.jvm.internal.k.e(options, "options");
        i8.h.b(null, new b(list, null), 1, null);
    }

    @Override // k7.z
    public Long k(String key, d0 options) {
        kotlin.jvm.internal.k.e(key, "key");
        kotlin.jvm.internal.k.e(options, "options");
        kotlin.jvm.internal.t tVar = new kotlin.jvm.internal.t();
        i8.h.b(null, new g(key, this, tVar, null), 1, null);
        return (Long) tVar.f11466e;
    }

    @Override // k7.z
    public void l(String key, double d10, d0 options) {
        kotlin.jvm.internal.k.e(key, "key");
        kotlin.jvm.internal.k.e(options, "options");
        i8.h.b(null, new n(key, this, d10, null), 1, null);
    }

    @Override // k7.z
    public void m(String key, long j10, d0 options) {
        kotlin.jvm.internal.k.e(key, "key");
        kotlin.jvm.internal.k.e(options, "options");
        i8.h.b(null, new o(key, this, j10, null), 1, null);
    }

    @Override // x6.a
    public void onAttachedToEngine(a.b binding) {
        kotlin.jvm.internal.k.e(binding, "binding");
        f7.c b10 = binding.b();
        kotlin.jvm.internal.k.d(b10, "getBinaryMessenger(...)");
        Context a10 = binding.a();
        kotlin.jvm.internal.k.d(a10, "getApplicationContext(...)");
        w(b10, a10);
        new k7.a().onAttachedToEngine(binding);
    }

    @Override // x6.a
    public void onDetachedFromEngine(a.b binding) {
        kotlin.jvm.internal.k.e(binding, "binding");
        z.a aVar = z.f11368c;
        f7.c b10 = binding.b();
        kotlin.jvm.internal.k.d(b10, "getBinaryMessenger(...)");
        aVar.o(b10, null);
    }
}
