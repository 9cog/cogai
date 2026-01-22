package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: bh  reason: default package */
/* loaded from: classes.dex */
public final class bh extends ace {
    public static final acg a = new bg();
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public bh(boolean z) {
        this.e = z;
    }

    private final void g(String str, boolean z) {
        bh bhVar = (bh) this.c.get(str);
        if (bhVar != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(bhVar.c.keySet());
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    bhVar.b((String) arrayList.get(i), true);
                }
            }
            bhVar.c();
            this.c.remove(str);
        }
        bdx bdxVar = (bdx) this.d.get(str);
        if (bdxVar != null) {
            bdxVar.r();
            this.d.remove(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(ac acVar, boolean z) {
        if (bd.V(3)) {
            Objects.toString(acVar);
        }
        g(acVar.k, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(String str, boolean z) {
        bd.V(3);
        g(str, z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ace
    public final void c() {
        if (bd.V(3)) {
            toString();
        }
        this.f = true;
    }

    public final void d(ac acVar) {
        if (this.g) {
            bd.V(2);
        } else if (this.b.remove(acVar.k) != null && bd.V(2)) {
            Objects.toString(acVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean e(ac acVar) {
        if (this.b.containsKey(acVar.k) && this.e) {
            return this.f;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            bh bhVar = (bh) obj;
            if (this.b.equals(bhVar.b) && this.c.equals(bhVar.c) && this.d.equals(bhVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.b.hashCode() * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
