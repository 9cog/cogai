package h1;

import android.content.Context;
import i8.i2;
import i8.j0;
import i8.k0;
import i8.w0;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import p7.n;
/* loaded from: classes.dex */
public final class a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0133a extends l implements y7.l<Context, List<? extends f1.d<i1.d>>> {

        /* renamed from: e  reason: collision with root package name */
        public static final C0133a f9556e = new C0133a();

        C0133a() {
            super(1);
        }

        @Override // y7.l
        /* renamed from: a */
        public final List<f1.d<i1.d>> invoke(Context it) {
            List<f1.d<i1.d>> d10;
            k.e(it, "it");
            d10 = n.d();
            return d10;
        }
    }

    public static final b8.a<Context, f1.f<i1.d>> a(String name, g1.b<i1.d> bVar, y7.l<? super Context, ? extends List<? extends f1.d<i1.d>>> produceMigrations, j0 scope) {
        k.e(name, "name");
        k.e(produceMigrations, "produceMigrations");
        k.e(scope, "scope");
        return new c(name, bVar, produceMigrations, scope);
    }

    public static /* synthetic */ b8.a b(String str, g1.b bVar, y7.l lVar, j0 j0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bVar = null;
        }
        if ((i10 & 4) != 0) {
            lVar = C0133a.f9556e;
        }
        if ((i10 & 8) != 0) {
            j0Var = k0.a(w0.b().l(i2.b(null, 1, null)));
        }
        return a(str, bVar, lVar, j0Var);
    }
}
