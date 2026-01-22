package defpackage;

import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
/* compiled from: PG */
/* renamed from: lm  reason: default package */
/* loaded from: classes.dex */
public class lm extends vu {
    final RecyclerView a;
    public final ll b;

    public lm(RecyclerView recyclerView) {
        this.a = recyclerView;
        vu j = j();
        if (j != null && (j instanceof ll)) {
            this.b = (ll) j;
        } else {
            this.b = new ll(this);
        }
    }

    @Override // defpackage.vu
    public final void b(View view, AccessibilityEvent accessibilityEvent) {
        kw kwVar;
        super.b(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !k() && (kwVar = ((RecyclerView) view).n) != null) {
            kwVar.Q(accessibilityEvent);
        }
    }

    @Override // defpackage.vu
    public final void c(View view, xq xqVar) {
        kw kwVar;
        super.c(view, xqVar);
        if (!k() && (kwVar = this.a.n) != null) {
            RecyclerView recyclerView = kwVar.s;
            kwVar.m(recyclerView.e, recyclerView.K, xqVar);
        }
    }

    @Override // defpackage.vu
    public final boolean i(View view, int i, Bundle bundle) {
        kw kwVar;
        if (super.i(view, i, bundle)) {
            return true;
        }
        if (!k() && (kwVar = this.a.n) != null) {
            return kwVar.t(i, bundle);
        }
        return false;
    }

    public vu j() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean k() {
        return this.a.af();
    }
}
