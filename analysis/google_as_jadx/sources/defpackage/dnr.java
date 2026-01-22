package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
/* compiled from: PG */
/* renamed from: dnr  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dnr implements View.OnClickListener {
    public final /* synthetic */ dod a;
    public final /* synthetic */ ViewGroup b;
    private final /* synthetic */ int c;

    public /* synthetic */ dnr(dod dodVar, ViewGroup viewGroup, int i) {
        this.c = i;
        this.a = dodVar;
        this.b = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                this.a.B(dod.n(this.b));
                return;
            }
            this.a.x(dod.n(this.b));
            return;
        }
        dod.n(this.b).setText(((Button) view).getText().toString());
        dod dodVar = this.a;
        dodVar.u();
        dodVar.g.m();
    }
}
