package x;

import androidx.camera.core.impl.q1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
/* loaded from: classes.dex */
public final class q {

    /* renamed from: b  reason: collision with root package name */
    public static final q f16006b = new a().d(0).b();

    /* renamed from: c  reason: collision with root package name */
    public static final q f16007c = new a().d(1).b();

    /* renamed from: a  reason: collision with root package name */
    private LinkedHashSet<o> f16008a;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final LinkedHashSet<o> f16009a;

        public a() {
            this.f16009a = new LinkedHashSet<>();
        }

        private a(LinkedHashSet<o> linkedHashSet) {
            this.f16009a = new LinkedHashSet<>(linkedHashSet);
        }

        public static a c(q qVar) {
            return new a(qVar.c());
        }

        public a a(o oVar) {
            this.f16009a.add(oVar);
            return this;
        }

        public q b() {
            return new q(this.f16009a);
        }

        public a d(int i10) {
            w0.h.n(i10 != -1, "The specified lens facing is invalid.");
            this.f16009a.add(new q1(i10));
            return this;
        }
    }

    q(LinkedHashSet<o> linkedHashSet) {
        this.f16008a = linkedHashSet;
    }

    public LinkedHashSet<androidx.camera.core.impl.h0> a(LinkedHashSet<androidx.camera.core.impl.h0> linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator<androidx.camera.core.impl.h0> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a());
        }
        List<p> b10 = b(arrayList);
        LinkedHashSet<androidx.camera.core.impl.h0> linkedHashSet2 = new LinkedHashSet<>();
        Iterator<androidx.camera.core.impl.h0> it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            androidx.camera.core.impl.h0 next = it2.next();
            if (b10.contains(next.a())) {
                linkedHashSet2.add(next);
            }
        }
        return linkedHashSet2;
    }

    public List<p> b(List<p> list) {
        List<p> arrayList = new ArrayList<>(list);
        Iterator<o> it = this.f16008a.iterator();
        while (it.hasNext()) {
            arrayList = it.next().b(Collections.unmodifiableList(arrayList));
        }
        arrayList.retainAll(list);
        return arrayList;
    }

    public LinkedHashSet<o> c() {
        return this.f16008a;
    }

    public Integer d() {
        Iterator<o> it = this.f16008a.iterator();
        Integer num = null;
        while (it.hasNext()) {
            o next = it.next();
            if (next instanceof q1) {
                Integer valueOf = Integer.valueOf(((q1) next).c());
                if (num == null) {
                    num = valueOf;
                } else if (!num.equals(valueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    public androidx.camera.core.impl.h0 e(LinkedHashSet<androidx.camera.core.impl.h0> linkedHashSet) {
        Iterator<androidx.camera.core.impl.h0> it = a(linkedHashSet).iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new IllegalArgumentException("No available camera can be found");
    }
}
