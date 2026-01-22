package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
/* compiled from: PG */
/* renamed from: jxb  reason: default package */
/* loaded from: classes.dex */
public abstract class jxb extends aen {
    protected final jwi af = new jwi();

    @Override // defpackage.aen, defpackage.ac
    public View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        jwi jwiVar = this.af;
        jwe jweVar = new jwe(bundle, 2);
        jwiVar.b(jweVar);
        jwiVar.j = jweVar;
        return super.H(layoutInflater, viewGroup, bundle);
    }

    @Override // defpackage.ac
    public final void P(Bundle bundle) {
        jwi jwiVar = this.af;
        jwe jweVar = new jwe(bundle, 1);
        jwiVar.b(jweVar);
        jwiVar.h = jweVar;
        super.P(bundle);
    }

    @Override // defpackage.ac
    public final void Q(int i, int i2, Intent intent) {
        super.Q(i, i2, intent);
        jwi jwiVar = this.af;
        for (int i3 = 0; i3 < jwiVar.a.size(); i3++) {
            jwz jwzVar = (jwz) jwiVar.a.get(i3);
            if (jwzVar instanceof jwj) {
                ((jwj) jwzVar).a();
            }
        }
    }

    @Override // defpackage.ac
    public void R(Activity activity) {
        jwi jwiVar = this.af;
        jwd jwdVar = new jwd();
        jwiVar.b(jwdVar);
        jwiVar.g = jwdVar;
        super.R(activity);
    }

    @Override // defpackage.ac
    public final void S(Menu menu, MenuInflater menuInflater) {
        jwi jwiVar = this.af;
        boolean z = false;
        for (int i = 0; i < jwiVar.a.size(); i++) {
            jwz jwzVar = (jwz) jwiVar.a.get(i);
            if (jwzVar instanceof jwo) {
                z |= ((jwo) jwzVar).a();
            }
        }
        if (z) {
            ao();
        }
    }

    @Override // defpackage.ac
    public final void T() {
        jwi jwiVar = this.af;
        jwh jwhVar = jwiVar.f;
        if (jwhVar != null) {
            jwiVar.a(jwhVar);
            jwiVar.f = null;
        }
        jwh jwhVar2 = jwiVar.c;
        if (jwhVar2 != null) {
            jwiVar.a(jwhVar2);
            jwiVar.c = null;
        }
        for (int i = 0; i < jwiVar.a.size(); i++) {
            jwz jwzVar = (jwz) jwiVar.a.get(i);
            jxc.a(jwzVar);
            if (jwzVar instanceof jwp) {
                ((jwp) jwzVar).a();
            }
        }
        jwh jwhVar3 = jwiVar.h;
        if (jwhVar3 != null) {
            jwiVar.a(jwhVar3);
            jwiVar.h = null;
        }
        jwh jwhVar4 = jwiVar.j;
        if (jwhVar4 != null) {
            jwiVar.a(jwhVar4);
            jwiVar.j = null;
        }
        super.T();
    }

    @Override // defpackage.ac
    public final void U() {
        jwi jwiVar = this.af;
        jwh jwhVar = jwiVar.e;
        if (jwhVar != null) {
            jwiVar.a(jwhVar);
            jwiVar.e = null;
        }
        for (int i = 0; i < jwiVar.a.size(); i++) {
            jwz jwzVar = (jwz) jwiVar.a.get(i);
            jxc.a(jwzVar);
            if (jwzVar instanceof jws) {
                ((jws) jwzVar).a();
            }
        }
        super.U();
    }

    @Override // defpackage.ac
    public final void V() {
        jro.h(E());
        jwi jwiVar = this.af;
        jwf jwfVar = new jwf(0);
        jwiVar.b(jwfVar);
        jwiVar.e = jwfVar;
        super.V();
    }

    @Override // defpackage.aen, defpackage.ac
    public final void W(View view, Bundle bundle) {
        jwi jwiVar = this.af;
        jwe jweVar = new jwe(bundle, 3);
        jwiVar.b(jweVar);
        jwiVar.i = jweVar;
        super.W(view, bundle);
    }

    @Override // defpackage.ac
    public final void ag(boolean z) {
        jwi jwiVar = this.af;
        jwh jwhVar = jwiVar.k;
        if (jwhVar != null) {
            jwiVar.a(jwhVar);
            jwiVar.k = null;
        }
        if (!z) {
            jwe jweVar = new jwe(jwiVar, 0);
            jwiVar.b(jweVar);
            jwiVar.k = jweVar;
        } else {
            for (int i = 0; i < jwiVar.a.size(); i++) {
                jwiVar.d((jwz) jwiVar.a.get(i));
            }
        }
        super.ag(z);
    }

    @Override // defpackage.ac
    public final boolean aq() {
        jwi jwiVar = this.af;
        for (int i = 0; i < jwiVar.a.size(); i++) {
            jwz jwzVar = (jwz) jwiVar.a.get(i);
            if ((jwzVar instanceof jwl) && ((jwl) jwzVar).a()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ac
    public final boolean ar() {
        jwi jwiVar = this.af;
        for (int i = 0; i < jwiVar.a.size(); i++) {
            jwz jwzVar = (jwz) jwiVar.a.get(i);
            if ((jwzVar instanceof jwr) && ((jwr) jwzVar).a()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ac
    public final void as() {
        jwi jwiVar = this.af;
        boolean z = false;
        for (int i = 0; i < jwiVar.a.size(); i++) {
            jwz jwzVar = (jwz) jwiVar.a.get(i);
            if (jwzVar instanceof jwt) {
                z |= ((jwt) jwzVar).a();
            }
        }
        if (z) {
            ao();
        }
    }

    @Override // defpackage.ac
    public final void at() {
        jwi jwiVar = this.af;
        for (int i = 0; i < jwiVar.a.size(); i++) {
            jwz jwzVar = (jwz) jwiVar.a.get(i);
            if (jwzVar instanceof jwu) {
                ((jwu) jwzVar).a();
            }
        }
    }

    @Override // defpackage.aen, defpackage.ac
    public void g(Bundle bundle) {
        jwi jwiVar = this.af;
        jwg jwgVar = new jwg(bundle, 1);
        jwiVar.b(jwgVar);
        jwiVar.c = jwgVar;
        super.g(bundle);
    }

    @Override // defpackage.aen, defpackage.ac
    public final void h() {
        jwi jwiVar = this.af;
        jwh jwhVar = jwiVar.i;
        if (jwhVar != null) {
            jwiVar.a(jwhVar);
            jwiVar.i = null;
        }
        for (int i = 0; i < jwiVar.a.size(); i++) {
            jwz jwzVar = (jwz) jwiVar.a.get(i);
            jxc.a(jwzVar);
            if (jwzVar instanceof jvy) {
                ((jvy) jwzVar).a();
            }
        }
        super.h();
    }

    @Override // defpackage.ac
    public final void i() {
        jwi jwiVar = this.af;
        jwh jwhVar = jwiVar.g;
        if (jwhVar != null) {
            jwiVar.a(jwhVar);
            jwiVar.g = null;
        }
        for (int i = 0; i < jwiVar.a.size(); i++) {
            jwz jwzVar = (jwz) jwiVar.a.get(i);
            jxc.a(jwzVar);
            if (jwzVar instanceof jvz) {
                ((jvz) jwzVar).a();
            }
        }
        super.i();
    }

    @Override // defpackage.aen, defpackage.ac
    public final void j(Bundle bundle) {
        jwi jwiVar = this.af;
        jwg jwgVar = new jwg(bundle, 0);
        jwiVar.b(jwgVar);
        jwiVar.f = jwgVar;
        super.j(bundle);
    }

    @Override // defpackage.aen, defpackage.ac
    public final void k() {
        jro.h(E());
        jwi jwiVar = this.af;
        jwf jwfVar = new jwf(1);
        jwiVar.b(jwfVar);
        jwiVar.d = jwfVar;
        super.k();
    }

    @Override // defpackage.aen, defpackage.ac
    public final void l() {
        jwi jwiVar = this.af;
        jwh jwhVar = jwiVar.d;
        if (jwhVar != null) {
            jwiVar.a(jwhVar);
            jwiVar.d = null;
        }
        for (int i = 0; i < jwiVar.a.size(); i++) {
            jwz jwzVar = (jwz) jwiVar.a.get(i);
            jxc.a(jwzVar);
            if (jwzVar instanceof jwy) {
                ((jwy) jwzVar).a();
            }
        }
        super.l();
    }

    @Override // defpackage.ac, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        jwi jwiVar = this.af;
        for (int i = 0; i < jwiVar.a.size(); i++) {
            jwz jwzVar = (jwz) jwiVar.a.get(i);
            if (jwzVar instanceof jwk) {
                ((jwk) jwzVar).a();
            }
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // defpackage.ac, android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        jwi jwiVar = this.af;
        for (int i = 0; i < jwiVar.a.size(); i++) {
            jwz jwzVar = (jwz) jwiVar.a.get(i);
            if (jwzVar instanceof jwn) {
                ((jwn) jwzVar).a();
            }
        }
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // defpackage.ac, android.content.ComponentCallbacks
    public final void onLowMemory() {
        for (jwz jwzVar : this.af.a) {
            if (jwzVar instanceof jwq) {
                ((jwq) jwzVar).a();
            }
        }
        super.onLowMemory();
    }
}
