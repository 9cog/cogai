package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
/* compiled from: PG */
/* renamed from: jwi  reason: default package */
/* loaded from: classes.dex */
public final class jwi {
    public final List a = new ArrayList();
    protected final List b = new ArrayList();
    public jwh c;
    public jwh d;
    public jwh e;
    public jwh f;
    public jwh g;
    public jwh h;
    public jwh i;
    public jwh j;
    public jwh k;

    static {
        new Bundle();
    }

    public jwi() {
        new HashSet();
        Thread.currentThread().getId();
    }

    public static final String c(jwz jwzVar) {
        if (jwzVar instanceof jww) {
            if (jwzVar instanceof jxa) {
                return ((jxa) jwzVar).a();
            }
            return jwzVar.getClass().getName();
        }
        return null;
    }

    public static final void e(jwz jwzVar, Bundle bundle) {
        String c;
        if (bundle != null && (c = c(jwzVar)) != null) {
            bundle.getBundle(c);
        }
    }

    public final void a(jwh jwhVar) {
        this.b.remove(jwhVar);
    }

    public final void b(jwh jwhVar) {
        if (jxe.b()) {
            for (int i = 0; i < this.a.size(); i++) {
                jwhVar.a((jwz) this.a.get(i));
            }
            this.b.add(jwhVar);
            return;
        }
        throw new jxd();
    }

    public final void d(jwz jwzVar) {
        if (jwzVar instanceof jwb) {
            ((jwb) jwzVar).a();
        }
    }
}
