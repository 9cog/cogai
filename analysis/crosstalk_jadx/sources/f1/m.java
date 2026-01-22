package f1;

import i8.j0;
import i8.u;
import i8.w;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import o7.k;
import p7.v;
/*  JADX ERROR: JadxRuntimeException in pass: ClassModifier
    jadx.core.utils.exceptions.JadxRuntimeException: Not class type: T
    	at jadx.core.dex.info.ClassInfo.checkClassType(ClassInfo.java:53)
    	at jadx.core.dex.info.ClassInfo.fromType(ClassInfo.java:31)
    	at jadx.core.dex.visitors.ClassModifier.removeSyntheticFields(ClassModifier.java:83)
    	at jadx.core.dex.visitors.ClassModifier.visit(ClassModifier.java:61)
    	at jadx.core.dex.visitors.ClassModifier.visit(ClassModifier.java:55)
    */
/* loaded from: classes.dex */
public final class m<T> implements f1.f<T> {

    /* renamed from: k  reason: collision with root package name */
    public static final a f8636k = new a(null);

    /* renamed from: l  reason: collision with root package name */
    private static final Set<String> f8637l = new LinkedHashSet();

    /* renamed from: m  reason: collision with root package name */
    private static final Object f8638m = new Object();

    /* renamed from: a  reason: collision with root package name */
    private final y7.a<File> f8639a;

    /* renamed from: b  reason: collision with root package name */
    private final f1.k<T> f8640b;

    /* renamed from: c  reason: collision with root package name */
    private final f1.b<T> f8641c;

    /* renamed from: d  reason: collision with root package name */
    private final j0 f8642d;

    /* renamed from: e  reason: collision with root package name */
    private final l8.b<T> f8643e;

    /* renamed from: f  reason: collision with root package name */
    private final String f8644f;

    /* renamed from: g  reason: collision with root package name */
    private final o7.e f8645g;

    /* renamed from: h  reason: collision with root package name */
    private final l8.j<f1.n<T>> f8646h;

    /* renamed from: i  reason: collision with root package name */
    private List<? extends y7.p<? super f1.i<T>, ? super q7.d<? super o7.r>, ? extends Object>> f8647i;

    /* renamed from: j  reason: collision with root package name */
    private final f1.l<b<T>> f8648j;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final Set<String> a() {
            return m.f8637l;
        }

        public final Object b() {
            return m.f8638m;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class b<T> {

        /* loaded from: classes.dex */
        public static final class a<T> extends b<T> {

            /* renamed from: a  reason: collision with root package name */
            private final f1.n<T> f8649a;

            public a(f1.n<T> nVar) {
                super(null);
                this.f8649a = nVar;
            }

            public f1.n<T> a() {
                return this.f8649a;
            }
        }

        /* renamed from: f1.m$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0120b<T> extends b<T> {

            /* renamed from: a  reason: collision with root package name */
            private final y7.p<T, q7.d<? super T>, Object> f8650a;

            /* renamed from: b  reason: collision with root package name */
            private final u<T> f8651b;

            /* renamed from: c  reason: collision with root package name */
            private final f1.n<T> f8652c;

            /* renamed from: d  reason: collision with root package name */
            private final q7.g f8653d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0120b(y7.p<? super T, ? super q7.d<? super T>, ? extends Object> transform, u<T> ack, f1.n<T> nVar, q7.g callerContext) {
                super(null);
                kotlin.jvm.internal.k.e(transform, "transform");
                kotlin.jvm.internal.k.e(ack, "ack");
                kotlin.jvm.internal.k.e(callerContext, "callerContext");
                this.f8650a = transform;
                this.f8651b = ack;
                this.f8652c = nVar;
                this.f8653d = callerContext;
            }

            public final u<T> a() {
                return this.f8651b;
            }

            public final q7.g b() {
                return this.f8653d;
            }

            public f1.n<T> c() {
                return this.f8652c;
            }

            public final y7.p<T, q7.d<? super T>, Object> d() {
                return this.f8650a;
            }
        }

        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c extends OutputStream {

        /* renamed from: e  reason: collision with root package name */
        private final FileOutputStream f8654e;

        public c(FileOutputStream fileOutputStream) {
            kotlin.jvm.internal.k.e(fileOutputStream, "fileOutputStream");
            this.f8654e = fileOutputStream;
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            this.f8654e.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
            this.f8654e.write(i10);
        }

        @Override // java.io.OutputStream
        public void write(byte[] b10) {
            kotlin.jvm.internal.k.e(b10, "b");
            this.f8654e.write(b10);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bytes, int i10, int i11) {
            kotlin.jvm.internal.k.e(bytes, "bytes");
            this.f8654e.write(bytes, i10, i11);
        }
    }

    /* loaded from: classes.dex */
    static final class d extends kotlin.jvm.internal.l implements y7.l<Throwable, o7.r> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ m<T> f8655e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(m<T> mVar) {
            super(1);
            this.f8655e = mVar;
        }

        public final void a(Throwable th) {
            if (th != null) {
                ((m) this.f8655e).f8646h.setValue(new f1.h(th));
            }
            a aVar = m.f8636k;
            Object b10 = aVar.b();
            m<T> mVar = this.f8655e;
            synchronized (b10) {
                aVar.a().remove(mVar.q().getAbsolutePath());
                o7.r rVar = o7.r.f12379a;
            }
        }

        @Override // y7.l
        public /* bridge */ /* synthetic */ o7.r invoke(Throwable th) {
            a(th);
            return o7.r.f12379a;
        }
    }

    /* loaded from: classes.dex */
    static final class e extends kotlin.jvm.internal.l implements y7.p<b<T>, Throwable, o7.r> {

        /* renamed from: e  reason: collision with root package name */
        public static final e f8656e = new e();

        e() {
            super(2);
        }

        public final void a(b<T> msg, Throwable th) {
            kotlin.jvm.internal.k.e(msg, "msg");
            if (msg instanceof b.C0120b) {
                u<T> a10 = ((b.C0120b) msg).a();
                if (th == null) {
                    th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                a10.B(th);
            }
        }

        @Override // y7.p
        public /* bridge */ /* synthetic */ o7.r invoke(Object obj, Throwable th) {
            a((b) obj, th);
            return o7.r.f12379a;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore$actor$3", f = "SingleProcessDataStore.kt", l = {239, 242}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class f extends kotlin.coroutines.jvm.internal.k implements y7.p<b<T>, q7.d<? super o7.r>, Object> {

        /* renamed from: e  reason: collision with root package name */
        int f8657e;

        /* renamed from: f  reason: collision with root package name */
        /* synthetic */ Object f8658f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ m<T> f8659g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(m<T> mVar, q7.d<? super f> dVar) {
            super(2, dVar);
            this.f8659g = mVar;
        }

        @Override // y7.p
        /* renamed from: a */
        public final Object invoke(b<T> bVar, q7.d<? super o7.r> dVar) {
            return ((f) create(bVar, dVar)).invokeSuspend(o7.r.f12379a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
            f fVar = new f(this.f8659g, dVar);
            fVar.f8658f = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object c10;
            c10 = r7.d.c();
            int i10 = this.f8657e;
            if (i10 == 0) {
                o7.l.b(obj);
                b bVar = (b) this.f8658f;
                if (bVar instanceof b.a) {
                    this.f8657e = 1;
                    if (this.f8659g.r((b.a) bVar, this) == c10) {
                        return c10;
                    }
                } else if (bVar instanceof b.C0120b) {
                    this.f8657e = 2;
                    if (this.f8659g.s((b.C0120b) bVar, this) == c10) {
                        return c10;
                    }
                }
            } else if (i10 != 1 && i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                o7.l.b(obj);
            }
            return o7.r.f12379a;
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore$data$1", f = "SingleProcessDataStore.kt", l = {117}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class g extends kotlin.coroutines.jvm.internal.k implements y7.p<l8.c<? super T>, q7.d<? super o7.r>, Object> {

        /* renamed from: e  reason: collision with root package name */
        int f8660e;

        /* renamed from: f  reason: collision with root package name */
        private /* synthetic */ Object f8661f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ m<T> f8662g;

        /* JADX INFO: Access modifiers changed from: package-private */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore$data$1$1", f = "SingleProcessDataStore.kt", l = {}, m = "invokeSuspend")
        /* loaded from: classes.dex */
        public static final class a extends kotlin.coroutines.jvm.internal.k implements y7.p<f1.n<T>, q7.d<? super Boolean>, Object> {

            /* renamed from: e  reason: collision with root package name */
            int f8663e;

            /* renamed from: f  reason: collision with root package name */
            /* synthetic */ Object f8664f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ f1.n<T> f8665g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f1.n<T> nVar, q7.d<? super a> dVar) {
                super(2, dVar);
                this.f8665g = nVar;
            }

            @Override // y7.p
            /* renamed from: a */
            public final Object invoke(f1.n<T> nVar, q7.d<? super Boolean> dVar) {
                return ((a) create(nVar, dVar)).invokeSuspend(o7.r.f12379a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
                a aVar = new a(this.f8665g, dVar);
                aVar.f8664f = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                r7.d.c();
                if (this.f8663e == 0) {
                    o7.l.b(obj);
                    f1.n<T> nVar = (f1.n) this.f8664f;
                    f1.n<T> nVar2 = this.f8665g;
                    boolean z9 = false;
                    if (!(nVar2 instanceof f1.c) && !(nVar2 instanceof f1.h) && nVar == nVar2) {
                        z9 = true;
                    }
                    return kotlin.coroutines.jvm.internal.b.a(z9);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* loaded from: classes.dex */
        public static final class b implements l8.b<T> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ l8.b f8666e;

            /* loaded from: classes.dex */
            public static final class a implements l8.c<f1.n<T>> {

                /* renamed from: e  reason: collision with root package name */
                final /* synthetic */ l8.c f8667e;

                @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2", f = "SingleProcessDataStore.kt", l = {137}, m = "emit")
                /* renamed from: f1.m$g$b$a$a  reason: collision with other inner class name */
                /* loaded from: classes.dex */
                public static final class C0121a extends kotlin.coroutines.jvm.internal.d {

                    /* renamed from: e  reason: collision with root package name */
                    /* synthetic */ Object f8668e;

                    /* renamed from: f  reason: collision with root package name */
                    int f8669f;

                    public C0121a(q7.d dVar) {
                        super(dVar);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f8668e = obj;
                        this.f8669f |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(l8.c cVar) {
                    this.f8667e = cVar;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
                @Override // l8.c
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public Object emit(Object obj, q7.d dVar) {
                    C0121a c0121a;
                    Object c10;
                    int i10;
                    if (dVar instanceof C0121a) {
                        c0121a = (C0121a) dVar;
                        int i11 = c0121a.f8669f;
                        if ((i11 & Integer.MIN_VALUE) != 0) {
                            c0121a.f8669f = i11 - Integer.MIN_VALUE;
                            Object obj2 = c0121a.f8668e;
                            c10 = r7.d.c();
                            i10 = c0121a.f8669f;
                            if (i10 != 0) {
                                o7.l.b(obj2);
                                l8.c cVar = this.f8667e;
                                f1.n nVar = (f1.n) obj;
                                if (nVar instanceof f1.j) {
                                    throw ((f1.j) nVar).a();
                                }
                                if (nVar instanceof f1.h) {
                                    throw ((f1.h) nVar).a();
                                }
                                if (!(nVar instanceof f1.c)) {
                                    if (nVar instanceof f1.o) {
                                        throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542".toString());
                                    }
                                    throw new o7.i();
                                }
                                Object b10 = ((f1.c) nVar).b();
                                c0121a.f8669f = 1;
                                if (cVar.emit(b10, c0121a) == c10) {
                                    return c10;
                                }
                            } else if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            } else {
                                o7.l.b(obj2);
                            }
                            return o7.r.f12379a;
                        }
                    }
                    c0121a = new C0121a(dVar);
                    Object obj22 = c0121a.f8668e;
                    c10 = r7.d.c();
                    i10 = c0121a.f8669f;
                    if (i10 != 0) {
                    }
                    return o7.r.f12379a;
                }
            }

            public b(l8.b bVar) {
                this.f8666e = bVar;
            }

            @Override // l8.b
            public Object a(l8.c cVar, q7.d dVar) {
                Object c10;
                Object a10 = this.f8666e.a(new a(cVar), dVar);
                c10 = r7.d.c();
                return a10 == c10 ? a10 : o7.r.f12379a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(m<T> mVar, q7.d<? super g> dVar) {
            super(2, dVar);
            this.f8662g = mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
            g gVar = new g(this.f8662g, dVar);
            gVar.f8661f = obj;
            return gVar;
        }

        @Override // y7.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, q7.d<? super o7.r> dVar) {
            return invoke((l8.c) ((l8.c) obj), dVar);
        }

        public final Object invoke(l8.c<? super T> cVar, q7.d<? super o7.r> dVar) {
            return ((g) create(cVar, dVar)).invokeSuspend(o7.r.f12379a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object c10;
            c10 = r7.d.c();
            int i10 = this.f8660e;
            if (i10 == 0) {
                o7.l.b(obj);
                l8.c cVar = (l8.c) this.f8661f;
                f1.n nVar = (f1.n) ((m) this.f8662g).f8646h.getValue();
                if (!(nVar instanceof f1.c)) {
                    ((m) this.f8662g).f8648j.e(new b.a(nVar));
                }
                b bVar = new b(l8.d.a(((m) this.f8662g).f8646h, new a(nVar, null)));
                this.f8660e = 1;
                if (l8.d.b(cVar, bVar, this) == c10) {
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

    /* loaded from: classes.dex */
    static final class h extends kotlin.jvm.internal.l implements y7.a<File> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ m<T> f8671e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(m<T> mVar) {
            super(0);
            this.f8671e = mVar;
        }

        @Override // y7.a
        /* renamed from: a */
        public final File invoke() {
            File file = (File) ((m) this.f8671e).f8639a.invoke();
            String it = file.getAbsolutePath();
            a aVar = m.f8636k;
            synchronized (aVar.b()) {
                if (!(!aVar.a().contains(it))) {
                    throw new IllegalStateException(("There are multiple DataStores active for the same file: " + file + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                }
                Set<String> a10 = aVar.a();
                kotlin.jvm.internal.k.d(it, "it");
                a10.add(it);
            }
            return file;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {276, 281, 284}, m = "handleUpdate")
    /* loaded from: classes.dex */
    public static final class i extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: e  reason: collision with root package name */
        Object f8672e;

        /* renamed from: f  reason: collision with root package name */
        Object f8673f;

        /* renamed from: g  reason: collision with root package name */
        Object f8674g;

        /* renamed from: h  reason: collision with root package name */
        /* synthetic */ Object f8675h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ m<T> f8676i;

        /* renamed from: j  reason: collision with root package name */
        int f8677j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(m<T> mVar, q7.d<? super i> dVar) {
            super(dVar);
            this.f8676i = mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f8675h = obj;
            this.f8677j |= Integer.MIN_VALUE;
            return this.f8676i.s(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {322, 348, 505}, m = "readAndInit")
    /* loaded from: classes.dex */
    public static final class j extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: e  reason: collision with root package name */
        Object f8678e;

        /* renamed from: f  reason: collision with root package name */
        Object f8679f;

        /* renamed from: g  reason: collision with root package name */
        Object f8680g;

        /* renamed from: h  reason: collision with root package name */
        Object f8681h;

        /* renamed from: i  reason: collision with root package name */
        Object f8682i;

        /* renamed from: j  reason: collision with root package name */
        Object f8683j;

        /* renamed from: k  reason: collision with root package name */
        /* synthetic */ Object f8684k;

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ m<T> f8685l;

        /* renamed from: m  reason: collision with root package name */
        int f8686m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(m<T> mVar, q7.d<? super j> dVar) {
            super(dVar);
            this.f8685l = mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f8684k = obj;
            this.f8686m |= Integer.MIN_VALUE;
            return this.f8685l.t(this);
        }
    }

    /* loaded from: classes.dex */
    public static final class k implements f1.i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r8.a f8687a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ s f8688b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ t<T> f8689c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ m<T> f8690d;

        /* JADX INFO: Access modifiers changed from: package-private */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore$readAndInit$api$1", f = "SingleProcessDataStore.kt", l = {503, 337, 339}, m = "updateData")
        /* loaded from: classes.dex */
        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: e  reason: collision with root package name */
            Object f8691e;

            /* renamed from: f  reason: collision with root package name */
            Object f8692f;

            /* renamed from: g  reason: collision with root package name */
            Object f8693g;

            /* renamed from: h  reason: collision with root package name */
            Object f8694h;

            /* renamed from: i  reason: collision with root package name */
            Object f8695i;

            /* renamed from: j  reason: collision with root package name */
            /* synthetic */ Object f8696j;

            /* renamed from: l  reason: collision with root package name */
            int f8698l;

            a(q7.d<? super a> dVar) {
                super(dVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f8696j = obj;
                this.f8698l |= Integer.MIN_VALUE;
                return k.this.a(null, this);
            }
        }

        k(r8.a aVar, s sVar, t<T> tVar, m<T> mVar) {
            this.f8687a = aVar;
            this.f8688b = sVar;
            this.f8689c = tVar;
            this.f8690d = mVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x009a A[Catch: all -> 0x00df, TRY_LEAVE, TryCatch #2 {all -> 0x00df, blocks: (B:30:0x0096, B:32:0x009a, B:47:0x00d7, B:48:0x00de), top: B:57:0x0096 }] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00ba A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #0 {all -> 0x0056, blocks: (B:21:0x0052, B:36:0x00b2, B:38:0x00ba), top: B:53:0x0052 }] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00d0  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00d7 A[Catch: all -> 0x00df, TRY_ENTER, TryCatch #2 {all -> 0x00df, blocks: (B:30:0x0096, B:32:0x009a, B:47:0x00d7, B:48:0x00de), top: B:57:0x0096 }] */
        @Override // f1.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object a(y7.p<? super T, ? super q7.d<? super T>, ? extends Object> pVar, q7.d<? super T> dVar) {
            a aVar;
            Object c10;
            int i10;
            r8.a aVar2;
            m mVar;
            s sVar;
            t<T> tVar;
            r8.a aVar3;
            r8.a aVar4;
            m mVar2;
            T t9;
            t<T> tVar2;
            try {
                if (dVar instanceof a) {
                    aVar = (a) dVar;
                    int i11 = aVar.f8698l;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        aVar.f8698l = i11 - Integer.MIN_VALUE;
                        Object obj = aVar.f8696j;
                        c10 = r7.d.c();
                        i10 = aVar.f8698l;
                        if (i10 != 0) {
                            o7.l.b(obj);
                            aVar2 = this.f8687a;
                            s sVar2 = this.f8688b;
                            t<T> tVar3 = this.f8689c;
                            mVar = this.f8690d;
                            aVar.f8691e = pVar;
                            aVar.f8692f = aVar2;
                            aVar.f8693g = sVar2;
                            aVar.f8694h = tVar3;
                            aVar.f8695i = mVar;
                            aVar.f8698l = 1;
                            if (aVar2.a(null, aVar) == c10) {
                                return c10;
                            }
                            sVar = sVar2;
                            tVar = tVar3;
                        } else if (i10 != 1) {
                            if (i10 != 2) {
                                if (i10 == 3) {
                                    t9 = (T) aVar.f8693g;
                                    tVar2 = (t) aVar.f8692f;
                                    aVar3 = (r8.a) aVar.f8691e;
                                    try {
                                        o7.l.b(obj);
                                        tVar2.f11466e = t9;
                                        tVar = tVar2;
                                        T t10 = tVar.f11466e;
                                        aVar3.b(null);
                                        return t10;
                                    } catch (Throwable th) {
                                        th = th;
                                        aVar3.b(null);
                                        throw th;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            mVar2 = (m) aVar.f8693g;
                            tVar = (t) aVar.f8692f;
                            aVar4 = (r8.a) aVar.f8691e;
                            try {
                                o7.l.b(obj);
                                if (!kotlin.jvm.internal.k.a(obj, tVar.f11466e)) {
                                    aVar3 = aVar4;
                                    T t102 = tVar.f11466e;
                                    aVar3.b(null);
                                    return t102;
                                }
                                aVar.f8691e = aVar4;
                                aVar.f8692f = tVar;
                                aVar.f8693g = obj;
                                aVar.f8698l = 3;
                                if (mVar2.z(obj, aVar) == c10) {
                                    return c10;
                                }
                                t9 = (T) obj;
                                tVar2 = tVar;
                                aVar3 = aVar4;
                                tVar2.f11466e = t9;
                                tVar = tVar2;
                                T t1022 = tVar.f11466e;
                                aVar3.b(null);
                                return t1022;
                            } catch (Throwable th2) {
                                th = th2;
                                aVar3 = aVar4;
                                aVar3.b(null);
                                throw th;
                            }
                        } else {
                            tVar = (t) aVar.f8694h;
                            sVar = (s) aVar.f8693g;
                            y7.p<? super T, ? super q7.d<? super T>, ? extends Object> pVar2 = (y7.p) aVar.f8691e;
                            o7.l.b(obj);
                            aVar2 = (r8.a) aVar.f8692f;
                            mVar = (m) aVar.f8695i;
                            pVar = pVar2;
                        }
                        if (!sVar.f11465e) {
                            throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                        }
                        aVar.f8691e = aVar2;
                        aVar.f8692f = tVar;
                        aVar.f8693g = mVar;
                        aVar.f8694h = null;
                        aVar.f8695i = null;
                        aVar.f8698l = 2;
                        Object invoke = pVar.invoke((T) tVar.f11466e, aVar);
                        if (invoke == c10) {
                            return c10;
                        }
                        aVar4 = aVar2;
                        obj = invoke;
                        mVar2 = mVar;
                        if (!kotlin.jvm.internal.k.a(obj, tVar.f11466e)) {
                        }
                    }
                }
                if (!sVar.f11465e) {
                }
            } catch (Throwable th3) {
                th = th3;
                aVar3 = aVar2;
                aVar3.b(null);
                throw th;
            }
            aVar = new a(dVar);
            Object obj2 = aVar.f8696j;
            c10 = r7.d.c();
            i10 = aVar.f8698l;
            if (i10 != 0) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {302}, m = "readAndInitOrPropagateAndThrowFailure")
    /* loaded from: classes.dex */
    public static final class l extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: e  reason: collision with root package name */
        Object f8699e;

        /* renamed from: f  reason: collision with root package name */
        /* synthetic */ Object f8700f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ m<T> f8701g;

        /* renamed from: h  reason: collision with root package name */
        int f8702h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(m<T> mVar, q7.d<? super l> dVar) {
            super(dVar);
            this.f8701g = mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f8700f = obj;
            this.f8702h |= Integer.MIN_VALUE;
            return this.f8701g.u(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {311}, m = "readAndInitOrPropagateFailure")
    /* renamed from: f1.m$m  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0122m extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: e  reason: collision with root package name */
        Object f8703e;

        /* renamed from: f  reason: collision with root package name */
        /* synthetic */ Object f8704f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ m<T> f8705g;

        /* renamed from: h  reason: collision with root package name */
        int f8706h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0122m(m<T> mVar, q7.d<? super C0122m> dVar) {
            super(dVar);
            this.f8705g = mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f8704f = obj;
            this.f8706h |= Integer.MIN_VALUE;
            return this.f8705g.v(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {381}, m = "readData")
    /* loaded from: classes.dex */
    public static final class n extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: e  reason: collision with root package name */
        Object f8707e;

        /* renamed from: f  reason: collision with root package name */
        Object f8708f;

        /* renamed from: g  reason: collision with root package name */
        Object f8709g;

        /* renamed from: h  reason: collision with root package name */
        /* synthetic */ Object f8710h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ m<T> f8711i;

        /* renamed from: j  reason: collision with root package name */
        int f8712j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(m<T> mVar, q7.d<? super n> dVar) {
            super(dVar);
            this.f8711i = mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f8710h = obj;
            this.f8712j |= Integer.MIN_VALUE;
            return this.f8711i.w(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {359, 362, 365}, m = "readDataOrHandleCorruption")
    /* loaded from: classes.dex */
    public static final class o extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: e  reason: collision with root package name */
        Object f8713e;

        /* renamed from: f  reason: collision with root package name */
        Object f8714f;

        /* renamed from: g  reason: collision with root package name */
        /* synthetic */ Object f8715g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ m<T> f8716h;

        /* renamed from: i  reason: collision with root package name */
        int f8717i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(m<T> mVar, q7.d<? super o> dVar) {
            super(dVar);
            this.f8716h = mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f8715g = obj;
            this.f8717i |= Integer.MIN_VALUE;
            return this.f8716h.x(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {402, 410}, m = "transformAndWrite")
    /* loaded from: classes.dex */
    public static final class p extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: e  reason: collision with root package name */
        Object f8718e;

        /* renamed from: f  reason: collision with root package name */
        Object f8719f;

        /* renamed from: g  reason: collision with root package name */
        Object f8720g;

        /* renamed from: h  reason: collision with root package name */
        /* synthetic */ Object f8721h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ m<T> f8722i;

        /* renamed from: j  reason: collision with root package name */
        int f8723j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(m<T> mVar, q7.d<? super p> dVar) {
            super(dVar);
            this.f8722i = mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f8721h = obj;
            this.f8723j |= Integer.MIN_VALUE;
            return this.f8722i.y(null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore$transformAndWrite$newData$1", f = "SingleProcessDataStore.kt", l = {402}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    public static final class q extends kotlin.coroutines.jvm.internal.k implements y7.p<j0, q7.d<? super T>, Object> {

        /* renamed from: e  reason: collision with root package name */
        int f8724e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ y7.p<T, q7.d<? super T>, Object> f8725f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ T f8726g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        q(y7.p<? super T, ? super q7.d<? super T>, ? extends Object> pVar, T t9, q7.d<? super q> dVar) {
            super(2, dVar);
            this.f8725f = pVar;
            this.f8726g = t9;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final q7.d<o7.r> create(Object obj, q7.d<?> dVar) {
            return new q(this.f8725f, this.f8726g, dVar);
        }

        public final Object invoke(j0 j0Var, q7.d<? super T> dVar) {
            return ((q) create(j0Var, dVar)).invokeSuspend(o7.r.f12379a);
        }

        @Override // y7.p
        public /* bridge */ /* synthetic */ Object invoke(j0 j0Var, Object obj) {
            return invoke(j0Var, (q7.d) ((q7.d) obj));
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object c10;
            c10 = r7.d.c();
            int i10 = this.f8724e;
            if (i10 == 0) {
                o7.l.b(obj);
                y7.p<T, q7.d<? super T>, Object> pVar = this.f8725f;
                T t9 = this.f8726g;
                this.f8724e = 1;
                obj = pVar.invoke(t9, this);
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
    @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {426}, m = "writeData$datastore_core")
    /* loaded from: classes.dex */
    public static final class r extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: e  reason: collision with root package name */
        Object f8727e;

        /* renamed from: f  reason: collision with root package name */
        Object f8728f;

        /* renamed from: g  reason: collision with root package name */
        Object f8729g;

        /* renamed from: h  reason: collision with root package name */
        Object f8730h;

        /* renamed from: i  reason: collision with root package name */
        Object f8731i;

        /* renamed from: j  reason: collision with root package name */
        /* synthetic */ Object f8732j;

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ m<T> f8733k;

        /* renamed from: l  reason: collision with root package name */
        int f8734l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(m<T> mVar, q7.d<? super r> dVar) {
            super(dVar);
            this.f8733k = mVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f8732j = obj;
            this.f8734l |= Integer.MIN_VALUE;
            return this.f8733k.z(null, this);
        }
    }

    static {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(y7.a<? extends File> produceFile, f1.k<T> serializer, List<? extends y7.p<? super f1.i<T>, ? super q7.d<? super o7.r>, ? extends Object>> initTasksList, f1.b<T> corruptionHandler, j0 scope) {
        o7.e a10;
        List<? extends y7.p<? super f1.i<T>, ? super q7.d<? super o7.r>, ? extends Object>> F;
        kotlin.jvm.internal.k.e(produceFile, "produceFile");
        kotlin.jvm.internal.k.e(serializer, "serializer");
        kotlin.jvm.internal.k.e(initTasksList, "initTasksList");
        kotlin.jvm.internal.k.e(corruptionHandler, "corruptionHandler");
        kotlin.jvm.internal.k.e(scope, "scope");
        this.f8639a = produceFile;
        this.f8640b = serializer;
        this.f8641c = corruptionHandler;
        this.f8642d = scope;
        this.f8643e = l8.d.e(new g(this, null));
        this.f8644f = ".tmp";
        a10 = o7.g.a(new h(this));
        this.f8645g = a10;
        this.f8646h = l8.m.a(f1.o.f8735a);
        F = v.F(initTasksList);
        this.f8647i = F;
        this.f8648j = new f1.l<>(scope, new d(this), e.f8656e, new f(this, null));
    }

    private final void p(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (!parentFile.isDirectory()) {
            throw new IOException(kotlin.jvm.internal.k.j("Unable to create parent directories of ", file));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File q() {
        return (File) this.f8645g.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object r(b.a<T> aVar, q7.d<? super o7.r> dVar) {
        Object c10;
        Object c11;
        f1.n<T> value = this.f8646h.getValue();
        if (!(value instanceof f1.c)) {
            if (value instanceof f1.j) {
                if (value == aVar.a()) {
                    Object v9 = v(dVar);
                    c11 = r7.d.c();
                    return v9 == c11 ? v9 : o7.r.f12379a;
                }
            } else if (kotlin.jvm.internal.k.a(value, f1.o.f8735a)) {
                Object v10 = v(dVar);
                c10 = r7.d.c();
                return v10 == c10 ? v10 : o7.r.f12379a;
            } else if (value instanceof f1.h) {
                throw new IllegalStateException("Can't read in final state.".toString());
            }
        }
        return o7.r.f12379a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(13:1|(2:3|(10:5|6|7|(5:(1:(1:(1:12)(2:19|20))(3:21|22|23))(1:28)|13|14|15|16)(4:29|30|31|(6:33|(1:35)|26|14|15|16)(3:36|(1:38)(1:54)|(2:40|(2:42|(1:44)(1:45))(2:46|47))(2:48|(2:50|51)(2:52|53))))|24|(1:27)|26|14|15|16))|59|6|7|(0)(0)|24|(0)|26|14|15|16|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
        r10 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b7 A[RETURN] */
    /* JADX WARN: Type inference failed for: r8v0, types: [f1.m, f1.m<T>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v20, types: [i8.u] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(b.C0120b<T> c0120b, q7.d<? super o7.r> dVar) {
        i iVar;
        Object c10;
        int i10;
        Object a10;
        u<T> uVar;
        u<T> a11;
        f1.n<T> value;
        m mVar;
        Object y9;
        b.C0120b<T> c0120b2;
        b.C0120b<T> c0120b3;
        if (dVar instanceof i) {
            iVar = (i) dVar;
            int i11 = iVar.f8677j;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                iVar.f8677j = i11 - Integer.MIN_VALUE;
                Object obj = iVar.f8675h;
                c10 = r7.d.c();
                i10 = iVar.f8677j;
                boolean z9 = true;
                if (i10 == 0) {
                    if (i10 == 1) {
                        c0120b3 = (u) iVar.f8672e;
                    } else if (i10 == 2) {
                        u<T> uVar2 = (u) iVar.f8674g;
                        mVar = (m) iVar.f8673f;
                        b.C0120b<T> c0120b4 = (b.C0120b) iVar.f8672e;
                        o7.l.b(obj);
                        a11 = uVar2;
                        c0120b2 = c0120b4;
                    } else if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        c0120b3 = (b.C0120b<T>) ((u) iVar.f8672e);
                    }
                    o7.l.b(obj);
                    c0120b = c0120b3;
                    a10 = o7.k.a(obj);
                    uVar = c0120b;
                    w.c(uVar, a10);
                    return o7.r.f12379a;
                }
                o7.l.b(obj);
                a11 = c0120b.a();
                try {
                    k.a aVar = o7.k.f12370e;
                    value = this.f8646h.getValue();
                } catch (Throwable th) {
                    th = th;
                    c0120b = a11;
                    k.a aVar2 = o7.k.f12370e;
                    a10 = o7.k.a(o7.l.a(th));
                    uVar = c0120b;
                    w.c(uVar, a10);
                    return o7.r.f12379a;
                }
                if (value instanceof f1.c) {
                    y7.p<T, q7.d<? super T>, Object> d10 = c0120b.d();
                    q7.g b10 = c0120b.b();
                    iVar.f8672e = a11;
                    iVar.f8677j = 1;
                    y9 = y(d10, b10, iVar);
                    if (y9 == c10) {
                        return c10;
                    }
                    u<T> uVar3 = a11;
                    obj = y9;
                    c0120b = uVar3;
                    a10 = o7.k.a(obj);
                    uVar = c0120b;
                    w.c(uVar, a10);
                    return o7.r.f12379a;
                }
                if (!(value instanceof f1.j)) {
                    z9 = value instanceof f1.o;
                }
                if (!z9) {
                    if (value instanceof f1.h) {
                        throw ((f1.h) value).a();
                    }
                    throw new o7.i();
                } else if (value != c0120b.c()) {
                    throw ((f1.j) value).a();
                } else {
                    iVar.f8672e = c0120b;
                    iVar.f8673f = this;
                    iVar.f8674g = a11;
                    iVar.f8677j = 2;
                    if (u(iVar) == c10) {
                        return c10;
                    }
                    mVar = this;
                    c0120b2 = c0120b;
                }
                y7.p<T, q7.d<? super T>, Object> d11 = c0120b2.d();
                q7.g b11 = c0120b2.b();
                iVar.f8672e = a11;
                iVar.f8673f = null;
                iVar.f8674g = null;
                iVar.f8677j = 3;
                y9 = mVar.y(d11, b11, iVar);
                if (y9 == c10) {
                    return c10;
                }
                u<T> uVar32 = a11;
                obj = y9;
                c0120b = uVar32;
                a10 = o7.k.a(obj);
                uVar = c0120b;
                w.c(uVar, a10);
                return o7.r.f12379a;
            }
        }
        iVar = new i(this, dVar);
        Object obj2 = iVar.f8675h;
        c10 = r7.d.c();
        i10 = iVar.f8677j;
        boolean z92 = true;
        if (i10 == 0) {
        }
        y7.p<T, q7.d<? super T>, Object> d112 = c0120b2.d();
        q7.g b112 = c0120b2.b();
        iVar.f8672e = a11;
        iVar.f8673f = null;
        iVar.f8674g = null;
        iVar.f8677j = 3;
        y9 = mVar.y(d112, b112, iVar);
        if (y9 == c10) {
        }
        u<T> uVar322 = a11;
        obj2 = y9;
        c0120b = uVar322;
        a10 = o7.k.a(obj2);
        uVar = c0120b;
        w.c(uVar, a10);
        return o7.r.f12379a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0114 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(q7.d<? super o7.r> dVar) {
        j jVar;
        Object c10;
        int i10;
        r8.a b10;
        t tVar;
        m<T> mVar;
        t tVar2;
        List<? extends y7.p<? super f1.i<T>, ? super q7.d<? super o7.r>, ? extends Object>> list;
        m<T> mVar2;
        t tVar3;
        k kVar;
        Iterator<T> it;
        r8.a aVar;
        s sVar;
        Object obj;
        r8.a aVar2;
        j jVar2;
        m<T> mVar3;
        t tVar4;
        s sVar2;
        if (dVar instanceof j) {
            jVar = (j) dVar;
            int i11 = jVar.f8686m;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                jVar.f8686m = i11 - Integer.MIN_VALUE;
                T t9 = (T) jVar.f8684k;
                c10 = r7.d.c();
                i10 = jVar.f8686m;
                if (i10 != 0) {
                    o7.l.b(t9);
                    if (!(kotlin.jvm.internal.k.a(this.f8646h.getValue(), f1.o.f8735a) || (this.f8646h.getValue() instanceof f1.j))) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    b10 = r8.c.b(false, 1, null);
                    tVar = new t();
                    jVar.f8678e = this;
                    jVar.f8679f = b10;
                    jVar.f8680g = tVar;
                    jVar.f8681h = tVar;
                    jVar.f8686m = 1;
                    t9 = (T) x(jVar);
                    if (t9 == c10) {
                        return c10;
                    }
                    mVar = this;
                    tVar2 = tVar;
                } else if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            aVar2 = (r8.a) jVar.f8681h;
                            sVar2 = (s) jVar.f8680g;
                            tVar4 = (t) jVar.f8679f;
                            mVar3 = (m) jVar.f8678e;
                            o7.l.b(t9);
                            try {
                                sVar2.f11465e = true;
                                o7.r rVar = o7.r.f12379a;
                                aVar2.b(null);
                                l8.j<f1.n<T>> jVar3 = mVar3.f8646h;
                                T t10 = tVar4.f11466e;
                                jVar3.setValue(new f1.c(t10, t10 != null ? t10.hashCode() : 0));
                                return o7.r.f12379a;
                            } catch (Throwable th) {
                                aVar2.b(null);
                                throw th;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (Iterator) jVar.f8683j;
                    kVar = (k) jVar.f8682i;
                    sVar = (s) jVar.f8681h;
                    tVar3 = (t) jVar.f8680g;
                    aVar = (r8.a) jVar.f8679f;
                    mVar2 = (m) jVar.f8678e;
                    o7.l.b(t9);
                    while (it.hasNext()) {
                        jVar.f8678e = mVar2;
                        jVar.f8679f = aVar;
                        jVar.f8680g = tVar3;
                        jVar.f8681h = sVar;
                        jVar.f8682i = kVar;
                        jVar.f8683j = it;
                        jVar.f8686m = 2;
                        if (((y7.p) it.next()).invoke(kVar, jVar) == c10) {
                            return c10;
                        }
                    }
                    jVar2 = jVar;
                    obj = c10;
                    tVar2 = tVar3;
                    aVar2 = aVar;
                    mVar3 = mVar2;
                    mVar3.f8647i = null;
                    jVar2.f8678e = mVar3;
                    jVar2.f8679f = tVar2;
                    jVar2.f8680g = sVar;
                    jVar2.f8681h = aVar2;
                    jVar2.f8682i = null;
                    jVar2.f8683j = null;
                    jVar2.f8686m = 3;
                    if (aVar2.a(null, jVar2) == obj) {
                        return obj;
                    }
                    tVar4 = tVar2;
                    sVar2 = sVar;
                    sVar2.f11465e = true;
                    o7.r rVar2 = o7.r.f12379a;
                    aVar2.b(null);
                    l8.j<f1.n<T>> jVar32 = mVar3.f8646h;
                    T t102 = tVar4.f11466e;
                    jVar32.setValue(new f1.c(t102, t102 != null ? t102.hashCode() : 0));
                    return o7.r.f12379a;
                } else {
                    tVar = (t) jVar.f8681h;
                    tVar2 = (t) jVar.f8680g;
                    b10 = (r8.a) jVar.f8679f;
                    mVar = (m) jVar.f8678e;
                    o7.l.b(t9);
                }
                tVar.f11466e = t9;
                s sVar3 = new s();
                k kVar2 = new k(b10, sVar3, tVar2, mVar);
                list = mVar.f8647i;
                if (list != null) {
                    obj = c10;
                    aVar2 = b10;
                    sVar = sVar3;
                    jVar2 = jVar;
                    mVar3 = mVar;
                    mVar3.f8647i = null;
                    jVar2.f8678e = mVar3;
                    jVar2.f8679f = tVar2;
                    jVar2.f8680g = sVar;
                    jVar2.f8681h = aVar2;
                    jVar2.f8682i = null;
                    jVar2.f8683j = null;
                    jVar2.f8686m = 3;
                    if (aVar2.a(null, jVar2) == obj) {
                    }
                } else {
                    mVar2 = mVar;
                    tVar3 = tVar2;
                    kVar = kVar2;
                    it = list.iterator();
                    aVar = b10;
                    sVar = sVar3;
                    while (it.hasNext()) {
                    }
                    jVar2 = jVar;
                    obj = c10;
                    tVar2 = tVar3;
                    aVar2 = aVar;
                    mVar3 = mVar2;
                    mVar3.f8647i = null;
                    jVar2.f8678e = mVar3;
                    jVar2.f8679f = tVar2;
                    jVar2.f8680g = sVar;
                    jVar2.f8681h = aVar2;
                    jVar2.f8682i = null;
                    jVar2.f8683j = null;
                    jVar2.f8686m = 3;
                    if (aVar2.a(null, jVar2) == obj) {
                    }
                }
            }
        }
        jVar = new j(this, dVar);
        T t92 = (T) jVar.f8684k;
        c10 = r7.d.c();
        i10 = jVar.f8686m;
        if (i10 != 0) {
        }
        tVar.f11466e = t92;
        s sVar32 = new s();
        k kVar22 = new k(b10, sVar32, tVar2, mVar);
        list = mVar.f8647i;
        if (list != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(q7.d<? super o7.r> dVar) {
        l lVar;
        Object c10;
        int i10;
        m<T> mVar;
        if (dVar instanceof l) {
            lVar = (l) dVar;
            int i11 = lVar.f8702h;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                lVar.f8702h = i11 - Integer.MIN_VALUE;
                Object obj = lVar.f8700f;
                c10 = r7.d.c();
                i10 = lVar.f8702h;
                if (i10 != 0) {
                    o7.l.b(obj);
                    try {
                        lVar.f8699e = this;
                        lVar.f8702h = 1;
                        if (t(lVar) == c10) {
                            return c10;
                        }
                    } catch (Throwable th) {
                        th = th;
                        mVar = this;
                        mVar.f8646h.setValue(new f1.j(th));
                        throw th;
                    }
                } else if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                } else {
                    mVar = (m) lVar.f8699e;
                    try {
                        o7.l.b(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        mVar.f8646h.setValue(new f1.j(th));
                        throw th;
                    }
                }
                return o7.r.f12379a;
            }
        }
        lVar = new l(this, dVar);
        Object obj2 = lVar.f8700f;
        c10 = r7.d.c();
        i10 = lVar.f8702h;
        if (i10 != 0) {
        }
        return o7.r.f12379a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(q7.d<? super o7.r> dVar) {
        C0122m c0122m;
        Object c10;
        int i10;
        m<T> mVar;
        if (dVar instanceof C0122m) {
            c0122m = (C0122m) dVar;
            int i11 = c0122m.f8706h;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0122m.f8706h = i11 - Integer.MIN_VALUE;
                Object obj = c0122m.f8704f;
                c10 = r7.d.c();
                i10 = c0122m.f8706h;
                if (i10 != 0) {
                    o7.l.b(obj);
                    try {
                        c0122m.f8703e = this;
                        c0122m.f8706h = 1;
                        if (t(c0122m) == c10) {
                            return c10;
                        }
                    } catch (Throwable th) {
                        th = th;
                        mVar = this;
                        mVar.f8646h.setValue(new f1.j(th));
                        return o7.r.f12379a;
                    }
                } else if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                } else {
                    mVar = (m) c0122m.f8703e;
                    try {
                        o7.l.b(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        mVar.f8646h.setValue(new f1.j(th));
                        return o7.r.f12379a;
                    }
                }
                return o7.r.f12379a;
            }
        }
        c0122m = new C0122m(this, dVar);
        Object obj2 = c0122m.f8704f;
        c10 = r7.d.c();
        i10 = c0122m.f8706h;
        if (i10 != 0) {
        }
        return o7.r.f12379a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v2, types: [f1.m$n, q7.d] */
    /* JADX WARN: Type inference failed for: r0v3, types: [f1.m] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v0, types: [f1.k, f1.k<T>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(q7.d<? super T> dVar) {
        ?? r02;
        Object c10;
        int i10;
        Throwable th;
        FileInputStream fileInputStream;
        try {
            if (dVar instanceof n) {
                n nVar = (n) dVar;
                int i11 = nVar.f8712j;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    nVar.f8712j = i11 - Integer.MIN_VALUE;
                    r02 = nVar;
                    Object obj = r02.f8710h;
                    c10 = r7.d.c();
                    i10 = r02.f8712j;
                    if (i10 != 0) {
                        o7.l.b(obj);
                        try {
                            FileInputStream fileInputStream2 = new FileInputStream(q());
                            try {
                                r02.f8707e = this;
                                r02.f8708f = fileInputStream2;
                                r02.f8709g = null;
                                r02.f8712j = 1;
                                Object c11 = this.f8640b.c(fileInputStream2, r02);
                                if (c11 == c10) {
                                    return c10;
                                }
                                th = null;
                                obj = c11;
                                fileInputStream = fileInputStream2;
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        } catch (FileNotFoundException e10) {
                            e = e10;
                            r02 = this;
                            if (r02.q().exists()) {
                                throw e;
                            }
                            return r02.f8640b.a();
                        }
                    } else if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        th = (Throwable) r02.f8709g;
                        ?? r22 = (Closeable) r02.f8708f;
                        m mVar = (m) r02.f8707e;
                        try {
                            o7.l.b(obj);
                            fileInputStream = r22;
                        } catch (Throwable th3) {
                            th = th3;
                            throw th;
                        }
                    }
                    w7.b.a(fileInputStream, th);
                    return obj;
                }
            }
            if (i10 != 0) {
            }
            w7.b.a(fileInputStream, th);
            return obj;
        } catch (FileNotFoundException e11) {
            e = e11;
        }
        r02 = new n(this, dVar);
        Object obj2 = r02.f8710h;
        c10 = r7.d.c();
        i10 = r02.f8712j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(q7.d<? super T> dVar) {
        o oVar;
        Object c10;
        int i10;
        m mVar;
        Object a10;
        f1.a aVar;
        m mVar2;
        f1.a aVar2;
        if (dVar instanceof o) {
            oVar = (o) dVar;
            int i11 = oVar.f8717i;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                oVar.f8717i = i11 - Integer.MIN_VALUE;
                Object obj = oVar.f8715g;
                c10 = r7.d.c();
                i10 = oVar.f8717i;
                if (i10 != 0) {
                    o7.l.b(obj);
                    try {
                        oVar.f8713e = this;
                        oVar.f8717i = 1;
                        obj = w(oVar);
                        if (obj == c10) {
                            return c10;
                        }
                    } catch (f1.a e10) {
                        e = e10;
                        mVar = this;
                        f1.b<T> bVar = mVar.f8641c;
                        oVar.f8713e = mVar;
                        oVar.f8714f = e;
                        oVar.f8717i = 2;
                        a10 = bVar.a(e, oVar);
                        if (a10 != c10) {
                        }
                    }
                } else if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            Object obj2 = oVar.f8714f;
                            aVar2 = (f1.a) oVar.f8713e;
                            try {
                                o7.l.b(obj);
                                return obj2;
                            } catch (IOException e11) {
                                e = e11;
                                o7.b.a(aVar2, e);
                                throw aVar2;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar = (f1.a) oVar.f8714f;
                    mVar2 = (m) oVar.f8713e;
                    o7.l.b(obj);
                    try {
                        oVar.f8713e = aVar;
                        oVar.f8714f = obj;
                        oVar.f8717i = 3;
                        return mVar2.z(obj, oVar) != c10 ? c10 : obj;
                    } catch (IOException e12) {
                        e = e12;
                        aVar2 = aVar;
                        o7.b.a(aVar2, e);
                        throw aVar2;
                    }
                } else {
                    mVar = (m) oVar.f8713e;
                    try {
                        o7.l.b(obj);
                    } catch (f1.a e13) {
                        e = e13;
                        f1.b<T> bVar2 = mVar.f8641c;
                        oVar.f8713e = mVar;
                        oVar.f8714f = e;
                        oVar.f8717i = 2;
                        a10 = bVar2.a(e, oVar);
                        if (a10 != c10) {
                            return c10;
                        }
                        m mVar3 = mVar;
                        aVar = e;
                        obj = a10;
                        mVar2 = mVar3;
                        oVar.f8713e = aVar;
                        oVar.f8714f = obj;
                        oVar.f8717i = 3;
                        if (mVar2.z(obj, oVar) != c10) {
                        }
                    }
                }
                return obj;
            }
        }
        oVar = new o(this, dVar);
        Object obj3 = oVar.f8715g;
        c10 = r7.d.c();
        i10 = oVar.f8717i;
        if (i10 != 0) {
        }
        return obj3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(y7.p<? super T, ? super q7.d<? super T>, ? extends Object> pVar, q7.g gVar, q7.d<? super T> dVar) {
        p pVar2;
        T t9;
        Object c10;
        int i10;
        f1.c cVar;
        Object obj;
        m<T> mVar;
        m mVar2;
        if (dVar instanceof p) {
            pVar2 = (p) dVar;
            int i11 = pVar2.f8723j;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                pVar2.f8723j = i11 - Integer.MIN_VALUE;
                t9 = (T) pVar2.f8721h;
                c10 = r7.d.c();
                i10 = pVar2.f8723j;
                if (i10 != 0) {
                    o7.l.b(t9);
                    f1.c cVar2 = (f1.c) this.f8646h.getValue();
                    cVar2.a();
                    Object b10 = cVar2.b();
                    q qVar = new q(pVar, b10, null);
                    pVar2.f8718e = this;
                    pVar2.f8719f = cVar2;
                    pVar2.f8720g = b10;
                    pVar2.f8723j = 1;
                    Object e10 = i8.g.e(gVar, qVar, pVar2);
                    if (e10 == c10) {
                        return c10;
                    }
                    cVar = cVar2;
                    t9 = e10;
                    obj = b10;
                    mVar = this;
                } else if (i10 != 1) {
                    if (i10 == 2) {
                        obj = pVar2.f8719f;
                        mVar2 = (m) pVar2.f8718e;
                        o7.l.b(t9);
                        mVar2.f8646h.setValue(new f1.c(obj, obj == null ? obj.hashCode() : 0));
                        return obj;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                } else {
                    obj = pVar2.f8720g;
                    cVar = (f1.c) pVar2.f8719f;
                    mVar = (m) pVar2.f8718e;
                    o7.l.b(t9);
                }
                cVar.a();
                if (!kotlin.jvm.internal.k.a(obj, t9)) {
                    pVar2.f8718e = mVar;
                    pVar2.f8719f = t9;
                    pVar2.f8720g = null;
                    pVar2.f8723j = 2;
                    if (mVar.z(t9, pVar2) == c10) {
                        return c10;
                    }
                    obj = t9;
                    mVar2 = mVar;
                    mVar2.f8646h.setValue(new f1.c(obj, obj == null ? obj.hashCode() : 0));
                }
                return obj;
            }
        }
        pVar2 = new p(this, dVar);
        t9 = (T) pVar2.f8721h;
        c10 = r7.d.c();
        i10 = pVar2.f8723j;
        if (i10 != 0) {
        }
        cVar.a();
        if (!kotlin.jvm.internal.k.a(obj, t9)) {
        }
        return obj;
    }

    @Override // f1.f
    public Object a(y7.p<? super T, ? super q7.d<? super T>, ? extends Object> pVar, q7.d<? super T> dVar) {
        u b10 = w.b(null, 1, null);
        this.f8648j.e(new b.C0120b(pVar, b10, this.f8646h.getValue(), dVar.getContext()));
        return b10.v(dVar);
    }

    @Override // f1.f
    public l8.b<T> getData() {
        return this.f8643e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2 A[Catch: IOException -> 0x00c6, TRY_ENTER, TryCatch #2 {IOException -> 0x00c6, blocks: (B:26:0x0092, B:30:0x00a2, B:31:0x00bd, B:34:0x00c0), top: B:47:0x0021 }] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(T t9, q7.d<? super o7.r> dVar) {
        r rVar;
        Object c10;
        int i10;
        File file;
        m<T> mVar;
        File file2;
        FileOutputStream fileOutputStream;
        Throwable th;
        FileOutputStream fileOutputStream2;
        try {
            if (dVar instanceof r) {
                rVar = (r) dVar;
                int i11 = rVar.f8734l;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    rVar.f8734l = i11 - Integer.MIN_VALUE;
                    Object obj = rVar.f8732j;
                    c10 = r7.d.c();
                    i10 = rVar.f8734l;
                    if (i10 != 0) {
                        o7.l.b(obj);
                        p(q());
                        file = new File(kotlin.jvm.internal.k.j(q().getAbsolutePath(), this.f8644f));
                        try {
                            FileOutputStream fileOutputStream3 = new FileOutputStream(file);
                            try {
                                f1.k<T> kVar = this.f8640b;
                                c cVar = new c(fileOutputStream3);
                                rVar.f8727e = this;
                                rVar.f8728f = file;
                                rVar.f8729g = fileOutputStream3;
                                rVar.f8730h = null;
                                rVar.f8731i = fileOutputStream3;
                                rVar.f8734l = 1;
                                if (kVar.b(t9, cVar, rVar) == c10) {
                                    return c10;
                                }
                                mVar = this;
                                file2 = file;
                                fileOutputStream = fileOutputStream3;
                                th = null;
                                fileOutputStream2 = fileOutputStream3;
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        } catch (IOException e10) {
                            e = e10;
                            if (file.exists()) {
                                file.delete();
                            }
                            throw e;
                        }
                    } else if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        fileOutputStream = (FileOutputStream) rVar.f8731i;
                        th = (Throwable) rVar.f8730h;
                        ?? r22 = (Closeable) rVar.f8729g;
                        file2 = (File) rVar.f8728f;
                        mVar = (m) rVar.f8727e;
                        try {
                            o7.l.b(obj);
                            fileOutputStream2 = r22;
                        } catch (Throwable th3) {
                            th = th3;
                            throw th;
                        }
                    }
                    fileOutputStream.getFD().sync();
                    o7.r rVar2 = o7.r.f12379a;
                    w7.b.a(fileOutputStream2, th);
                    if (file2.renameTo(mVar.q())) {
                        throw new IOException("Unable to rename " + file2 + ".This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                    }
                    return o7.r.f12379a;
                }
            }
            if (i10 != 0) {
            }
            fileOutputStream.getFD().sync();
            o7.r rVar22 = o7.r.f12379a;
            w7.b.a(fileOutputStream2, th);
            if (file2.renameTo(mVar.q())) {
            }
        } catch (IOException e11) {
            e = e11;
            file = 1;
        }
        rVar = new r(this, dVar);
        Object obj2 = rVar.f8732j;
        c10 = r7.d.c();
        i10 = rVar.f8734l;
    }
}
