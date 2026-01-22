package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: bcc  reason: default package */
/* loaded from: classes.dex */
public final class bcc {
    public final Object a;
    public final Object b;
    public final Object c;
    public Object d;

    public bcc(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final Bundle a(String str, Bundle bundle) {
        if (bundle != null) {
            return (Bundle) ((HashMap) this.c).put(str, bundle);
        }
        return (Bundle) ((HashMap) this.c).remove(str);
    }

    public final ac b(String str) {
        bn bnVar = (bn) ((HashMap) this.b).get(str);
        if (bnVar != null) {
            return bnVar.a;
        }
        return null;
    }

    public final ac c(String str) {
        for (bn bnVar : ((HashMap) this.b).values()) {
            if (bnVar != null) {
                ac acVar = bnVar.a;
                if (!str.equals(acVar.k)) {
                    acVar = acVar.C.v.c(str);
                }
                if (acVar != null) {
                    return acVar;
                }
            }
        }
        return null;
    }

    public final bn d(String str) {
        return (bn) ((HashMap) this.b).get(str);
    }

    public final List e() {
        ArrayList arrayList = new ArrayList();
        for (bn bnVar : ((HashMap) this.b).values()) {
            if (bnVar != null) {
                arrayList.add(bnVar);
            }
        }
        return arrayList;
    }

    public final List f() {
        ArrayList arrayList = new ArrayList();
        for (bn bnVar : ((HashMap) this.b).values()) {
            if (bnVar != null) {
                arrayList.add(bnVar.a);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Collection, java.lang.Object] */
    public final List g() {
        ArrayList arrayList;
        if (((ArrayList) this.a).isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.a) {
            arrayList = new ArrayList((Collection) this.a);
        }
        return arrayList;
    }

    public final void h(ac acVar) {
        if (!((ArrayList) this.a).contains(acVar)) {
            synchronized (this.a) {
                ((ArrayList) this.a).add(acVar);
            }
            acVar.q = true;
            return;
        }
        Objects.toString(acVar);
        throw new IllegalStateException("Fragment already added: ".concat(String.valueOf(acVar)));
    }

    public final void i() {
        ((HashMap) this.b).values().removeAll(Collections.singleton(null));
    }

    public final void j(bn bnVar) {
        ac acVar = bnVar.a;
        if (!m(acVar.k)) {
            ((HashMap) this.b).put(acVar.k, bnVar);
            boolean z = acVar.K;
            if (bd.V(2)) {
                Objects.toString(acVar);
            }
        }
    }

    public final void k(bn bnVar) {
        ac acVar = bnVar.a;
        if (acVar.J) {
            ((bh) this.d).d(acVar);
        }
        if (((HashMap) this.b).get(acVar.k) == bnVar) {
            if (((bn) ((HashMap) this.b).put(acVar.k, null)) != null && bd.V(2)) {
                Objects.toString(acVar);
            }
        }
    }

    public final void l(ac acVar) {
        synchronized (this.a) {
            ((ArrayList) this.a).remove(acVar);
        }
        acVar.q = false;
    }

    public final boolean m(String str) {
        if (((HashMap) this.b).get(str) != null) {
            return true;
        }
        return false;
    }

    public bcc() {
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
    }
}
