package f1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.t;
import o7.r;
import y7.p;
/* loaded from: classes.dex */
public final class e<T> {

    /* renamed from: a  reason: collision with root package name */
    public static final a f8605a = new a(null);

    /* loaded from: classes.dex */
    public static final class a {

        @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataMigrationInitializer$Companion$getInitializer$1", f = "DataMigrationInitializer.kt", l = {33}, m = "invokeSuspend")
        /* renamed from: f1.e$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static final class C0118a extends kotlin.coroutines.jvm.internal.k implements p<i<T>, q7.d<? super r>, Object> {

            /* renamed from: e  reason: collision with root package name */
            int f8606e;

            /* renamed from: f  reason: collision with root package name */
            /* synthetic */ Object f8607f;

            /* renamed from: g  reason: collision with root package name */
            final /* synthetic */ List<d<T>> f8608g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0118a(List<? extends d<T>> list, q7.d<? super C0118a> dVar) {
                super(2, dVar);
                this.f8608g = list;
            }

            @Override // y7.p
            /* renamed from: a */
            public final Object invoke(i<T> iVar, q7.d<? super r> dVar) {
                return ((C0118a) create(iVar, dVar)).invokeSuspend(r.f12379a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final q7.d<r> create(Object obj, q7.d<?> dVar) {
                C0118a c0118a = new C0118a(this.f8608g, dVar);
                c0118a.f8607f = obj;
                return c0118a;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object c10;
                c10 = r7.d.c();
                int i10 = this.f8606e;
                if (i10 == 0) {
                    o7.l.b(obj);
                    a aVar = e.f8605a;
                    List<d<T>> list = this.f8608g;
                    this.f8606e = 1;
                    if (aVar.c(list, (i) this.f8607f, this) == c10) {
                        return c10;
                    }
                } else if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                } else {
                    o7.l.b(obj);
                }
                return r.f12379a;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataMigrationInitializer$Companion", f = "DataMigrationInitializer.kt", l = {42, 57}, m = "runMigrations")
        /* loaded from: classes.dex */
        public static final class b<T> extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: e  reason: collision with root package name */
            Object f8609e;

            /* renamed from: f  reason: collision with root package name */
            Object f8610f;

            /* renamed from: g  reason: collision with root package name */
            /* synthetic */ Object f8611g;

            /* renamed from: i  reason: collision with root package name */
            int f8613i;

            b(q7.d<? super b> dVar) {
                super(dVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f8611g = obj;
                this.f8613i |= Integer.MIN_VALUE;
                return a.this.c(null, null, this);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", f = "DataMigrationInitializer.kt", l = {44, 46}, m = "invokeSuspend")
        /* loaded from: classes.dex */
        public static final class c extends kotlin.coroutines.jvm.internal.k implements p<T, q7.d<? super T>, Object> {

            /* renamed from: e  reason: collision with root package name */
            Object f8614e;

            /* renamed from: f  reason: collision with root package name */
            Object f8615f;

            /* renamed from: g  reason: collision with root package name */
            Object f8616g;

            /* renamed from: h  reason: collision with root package name */
            int f8617h;

            /* renamed from: i  reason: collision with root package name */
            /* synthetic */ Object f8618i;

            /* renamed from: j  reason: collision with root package name */
            final /* synthetic */ List<d<T>> f8619j;

            /* renamed from: k  reason: collision with root package name */
            final /* synthetic */ List<y7.l<q7.d<? super r>, Object>> f8620k;

            /* JADX INFO: Access modifiers changed from: package-private */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1", f = "DataMigrationInitializer.kt", l = {45}, m = "invokeSuspend")
            /* renamed from: f1.e$a$c$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static final class C0119a extends kotlin.coroutines.jvm.internal.k implements y7.l<q7.d<? super r>, Object> {

                /* renamed from: e  reason: collision with root package name */
                int f8621e;

                /* renamed from: f  reason: collision with root package name */
                final /* synthetic */ d<T> f8622f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0119a(d<T> dVar, q7.d<? super C0119a> dVar2) {
                    super(1, dVar2);
                    this.f8622f = dVar;
                }

                @Override // y7.l
                /* renamed from: a */
                public final Object invoke(q7.d<? super r> dVar) {
                    return ((C0119a) create(dVar)).invokeSuspend(r.f12379a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final q7.d<r> create(q7.d<?> dVar) {
                    return new C0119a(this.f8622f, dVar);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object c10;
                    c10 = r7.d.c();
                    int i10 = this.f8621e;
                    if (i10 == 0) {
                        o7.l.b(obj);
                        d<T> dVar = this.f8622f;
                        this.f8621e = 1;
                        if (dVar.b(this) == c10) {
                            return c10;
                        }
                    } else if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        o7.l.b(obj);
                    }
                    return r.f12379a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            c(List<? extends d<T>> list, List<y7.l<q7.d<? super r>, Object>> list2, q7.d<? super c> dVar) {
                super(2, dVar);
                this.f8619j = list;
                this.f8620k = list2;
            }

            @Override // y7.p
            /* renamed from: a */
            public final Object invoke(T t9, q7.d<? super T> dVar) {
                return ((c) create(t9, dVar)).invokeSuspend(r.f12379a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final q7.d<r> create(Object obj, q7.d<?> dVar) {
                c cVar = new c(this.f8619j, this.f8620k, dVar);
                cVar.f8618i = obj;
                return cVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0091 A[RETURN] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x008f -> B:22:0x008c). Please submit an issue!!! */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object c10;
                List<y7.l<q7.d<? super r>, Object>> list;
                Iterator<T> it;
                c cVar;
                c cVar2;
                d dVar;
                Iterator<T> it2;
                Object obj2;
                c10 = r7.d.c();
                int i10 = this.f8617h;
                if (i10 == 0) {
                    o7.l.b(obj);
                    obj = this.f8618i;
                    List<d<T>> list2 = this.f8619j;
                    list = this.f8620k;
                    it = list2.iterator();
                    cVar = this;
                    if (!it.hasNext()) {
                    }
                } else if (i10 == 1) {
                    obj2 = this.f8616g;
                    it2 = (Iterator) this.f8614e;
                    List<y7.l<q7.d<? super r>, Object>> list3 = (List) this.f8618i;
                    o7.l.b(obj);
                    cVar2 = this;
                    dVar = (d) this.f8615f;
                    list = list3;
                    if (((Boolean) obj).booleanValue()) {
                    }
                    it = it2;
                    cVar = cVar2;
                    if (!it.hasNext()) {
                    }
                } else if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                } else {
                    it = (Iterator) this.f8614e;
                    list = (List) this.f8618i;
                    o7.l.b(obj);
                    cVar2 = this;
                    cVar = cVar2;
                    if (!it.hasNext()) {
                        dVar = (d) it.next();
                        cVar.f8618i = list;
                        cVar.f8614e = it;
                        cVar.f8615f = dVar;
                        cVar.f8616g = obj;
                        cVar.f8617h = 1;
                        Object c11 = dVar.c(obj, cVar);
                        if (c11 == c10) {
                            return c10;
                        }
                        Iterator<T> it3 = it;
                        obj2 = obj;
                        obj = c11;
                        cVar2 = cVar;
                        it2 = it3;
                        if (((Boolean) obj).booleanValue()) {
                            obj = obj2;
                        } else {
                            list.add(new C0119a(dVar, null));
                            cVar2.f8618i = list;
                            cVar2.f8614e = it2;
                            cVar2.f8615f = null;
                            cVar2.f8616g = null;
                            cVar2.f8617h = 2;
                            obj = dVar.a(obj2, cVar2);
                            if (obj == c10) {
                                return c10;
                            }
                        }
                        it = it2;
                        cVar = cVar2;
                        if (!it.hasNext()) {
                            return obj;
                        }
                    }
                }
            }
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x009d  */
        /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Throwable, T] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0086 -> B:25:0x0069). Please submit an issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0089 -> B:25:0x0069). Please submit an issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final <T> Object c(List<? extends d<T>> list, i<T> iVar, q7.d<? super r> dVar) {
            b bVar;
            Object c10;
            int i10;
            List list2;
            t tVar;
            Iterator<T> it;
            Throwable th;
            if (dVar instanceof b) {
                bVar = (b) dVar;
                int i11 = bVar.f8613i;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    bVar.f8613i = i11 - Integer.MIN_VALUE;
                    Object obj = bVar.f8611g;
                    c10 = r7.d.c();
                    i10 = bVar.f8613i;
                    if (i10 != 0) {
                        o7.l.b(obj);
                        ArrayList arrayList = new ArrayList();
                        p<? super T, ? super q7.d<? super T>, ? extends Object> cVar = new c(list, arrayList, null);
                        bVar.f8609e = arrayList;
                        bVar.f8613i = 1;
                        if (iVar.a(cVar, bVar) == c10) {
                            return c10;
                        }
                        list2 = arrayList;
                    } else if (i10 != 1) {
                        if (i10 == 2) {
                            it = (Iterator) bVar.f8610f;
                            tVar = (t) bVar.f8609e;
                            try {
                                o7.l.b(obj);
                            } catch (Throwable r9) {
                                r9 = (T) th;
                                T t9 = tVar.f11466e;
                                if (t9 == null) {
                                    tVar.f11466e = r9;
                                } else {
                                    kotlin.jvm.internal.k.b(t9);
                                    o7.b.a((Throwable) tVar.f11466e, r9);
                                }
                            }
                            while (it.hasNext()) {
                                y7.l lVar = (y7.l) it.next();
                                bVar.f8609e = tVar;
                                bVar.f8610f = it;
                                bVar.f8613i = 2;
                                if (lVar.invoke(bVar) == c10) {
                                    return c10;
                                }
                            }
                            th = (Throwable) tVar.f11466e;
                            if (th == null) {
                                return r.f12379a;
                            }
                            throw th;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        list2 = (List) bVar.f8609e;
                        o7.l.b(obj);
                    }
                    tVar = new t();
                    it = list2.iterator();
                    while (it.hasNext()) {
                    }
                    th = (Throwable) tVar.f11466e;
                    if (th == null) {
                    }
                }
            }
            bVar = new b(dVar);
            Object obj2 = bVar.f8611g;
            c10 = r7.d.c();
            i10 = bVar.f8613i;
            if (i10 != 0) {
            }
            tVar = new t();
            it = list2.iterator();
            while (it.hasNext()) {
            }
            th = (Throwable) tVar.f11466e;
            if (th == null) {
            }
        }

        public final <T> p<i<T>, q7.d<? super r>, Object> b(List<? extends d<T>> migrations) {
            kotlin.jvm.internal.k.e(migrations, "migrations");
            return new C0118a(migrations, null);
        }
    }
}
