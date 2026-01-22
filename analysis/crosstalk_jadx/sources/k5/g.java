package k5;

import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class g extends j implements Iterable<j> {

    /* renamed from: e  reason: collision with root package name */
    private final ArrayList<j> f11209e = new ArrayList<>();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof g) && ((g) obj).f11209e.equals(this.f11209e));
    }

    public int hashCode() {
        return this.f11209e.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<j> iterator() {
        return this.f11209e.iterator();
    }

    public void x(j jVar) {
        if (jVar == null) {
            jVar = l.f11210e;
        }
        this.f11209e.add(jVar);
    }
}
