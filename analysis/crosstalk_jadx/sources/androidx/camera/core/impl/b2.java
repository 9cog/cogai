package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class b2 {

    /* renamed from: a  reason: collision with root package name */
    private final List<a2> f2271a;

    public b2(List<a2> list) {
        this.f2271a = new ArrayList(list);
    }

    public boolean a(Class<? extends a2> cls) {
        for (a2 a2Var : this.f2271a) {
            if (cls.isAssignableFrom(a2Var.getClass())) {
                return true;
            }
        }
        return false;
    }

    public <T extends a2> T b(Class<T> cls) {
        Iterator<a2> it = this.f2271a.iterator();
        while (it.hasNext()) {
            T t9 = (T) it.next();
            if (t9.getClass() == cls) {
                return t9;
            }
        }
        return null;
    }
}
