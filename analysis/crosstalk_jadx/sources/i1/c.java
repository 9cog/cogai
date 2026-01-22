package i1;

import i8.j0;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import w7.j;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f9672a = new c();

    /* loaded from: classes.dex */
    static final class a extends l implements y7.a<File> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ y7.a<File> f9673e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(y7.a<? extends File> aVar) {
            super(0);
            this.f9673e = aVar;
        }

        @Override // y7.a
        /* renamed from: a */
        public final File invoke() {
            String c10;
            File invoke = this.f9673e.invoke();
            c10 = j.c(invoke);
            h hVar = h.f9680a;
            if (k.a(c10, hVar.f())) {
                return invoke;
            }
            throw new IllegalStateException(("File extension for file: " + invoke + " does not match required extension for Preferences file: " + hVar.f()).toString());
        }
    }

    private c() {
    }

    public final f1.f<d> a(g1.b<d> bVar, List<? extends f1.d<d>> migrations, j0 scope, y7.a<? extends File> produceFile) {
        k.e(migrations, "migrations");
        k.e(scope, "scope");
        k.e(produceFile, "produceFile");
        return new b(f1.g.f8623a.a(h.f9680a, bVar, migrations, scope, new a(produceFile)));
    }
}
