package r;

import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.s1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public final class c extends s1<b> {

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<b> f14086a = new ArrayList();

        a(List<b> list) {
            for (b bVar : list) {
                this.f14086a.add(bVar);
            }
        }

        public void a() {
            for (b bVar : this.f14086a) {
                bVar.a();
            }
        }

        public List<q0> b() {
            ArrayList arrayList = new ArrayList();
            for (b bVar : this.f14086a) {
                q0 b10 = bVar.b();
                if (b10 != null) {
                    arrayList.add(b10);
                }
            }
            return arrayList;
        }

        public List<q0> c() {
            ArrayList arrayList = new ArrayList();
            for (b bVar : this.f14086a) {
                q0 c10 = bVar.c();
                if (c10 != null) {
                    arrayList.add(c10);
                }
            }
            return arrayList;
        }

        public List<q0> d() {
            ArrayList arrayList = new ArrayList();
            for (b bVar : this.f14086a) {
                q0 d10 = bVar.d();
                if (d10 != null) {
                    arrayList.add(d10);
                }
            }
            return arrayList;
        }

        public List<q0> e() {
            ArrayList arrayList = new ArrayList();
            for (b bVar : this.f14086a) {
                q0 e10 = bVar.e();
                if (e10 != null) {
                    arrayList.add(e10);
                }
            }
            return arrayList;
        }
    }

    public c(b... bVarArr) {
        a(Arrays.asList(bVarArr));
    }

    public static c e() {
        return new c(new b[0]);
    }

    @Override // androidx.camera.core.impl.s1
    /* renamed from: b */
    public s1<b> clone() {
        c e10 = e();
        e10.a(c());
        return e10;
    }

    public a d() {
        return new a(c());
    }
}
