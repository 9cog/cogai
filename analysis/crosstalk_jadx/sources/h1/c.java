package h1;

import android.content.Context;
import i8.j0;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.k;
import y7.l;
/* loaded from: classes.dex */
public final class c implements b8.a<Context, f1.f<i1.d>> {

    /* renamed from: a  reason: collision with root package name */
    private final String f9557a;

    /* renamed from: b  reason: collision with root package name */
    private final l<Context, List<f1.d<i1.d>>> f9558b;

    /* renamed from: c  reason: collision with root package name */
    private final j0 f9559c;

    /* renamed from: d  reason: collision with root package name */
    private final Object f9560d;

    /* renamed from: e  reason: collision with root package name */
    private volatile f1.f<i1.d> f9561e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class a extends kotlin.jvm.internal.l implements y7.a<File> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Context f9562e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ c f9563f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, c cVar) {
            super(0);
            this.f9562e = context;
            this.f9563f = cVar;
        }

        @Override // y7.a
        /* renamed from: a */
        public final File invoke() {
            Context applicationContext = this.f9562e;
            k.d(applicationContext, "applicationContext");
            return b.a(applicationContext, this.f9563f.f9557a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(String name, g1.b<i1.d> bVar, l<? super Context, ? extends List<? extends f1.d<i1.d>>> produceMigrations, j0 scope) {
        k.e(name, "name");
        k.e(produceMigrations, "produceMigrations");
        k.e(scope, "scope");
        this.f9557a = name;
        this.f9558b = produceMigrations;
        this.f9559c = scope;
        this.f9560d = new Object();
    }

    @Override // b8.a
    /* renamed from: c */
    public f1.f<i1.d> a(Context thisRef, f8.h<?> property) {
        f1.f<i1.d> fVar;
        k.e(thisRef, "thisRef");
        k.e(property, "property");
        f1.f<i1.d> fVar2 = this.f9561e;
        if (fVar2 == null) {
            synchronized (this.f9560d) {
                if (this.f9561e == null) {
                    Context applicationContext = thisRef.getApplicationContext();
                    i1.c cVar = i1.c.f9672a;
                    l<Context, List<f1.d<i1.d>>> lVar = this.f9558b;
                    k.d(applicationContext, "applicationContext");
                    this.f9561e = cVar.a(null, lVar.invoke(applicationContext), this.f9559c, new a(applicationContext, this));
                }
                fVar = this.f9561e;
                k.b(fVar);
            }
            return fVar;
        }
        return fVar2;
    }
}
