package defpackage;

import android.view.View;
import android.widget.LinearLayout;
/* compiled from: PG */
/* renamed from: keb  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class keb implements View.OnClickListener {
    public final /* synthetic */ String a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ keb(keh kehVar, LinearLayout linearLayout, String str, int i) {
        this.d = i;
        this.b = kehVar;
        this.c = linearLayout;
        this.a = str;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View$OnClickListener, java.lang.Object] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    kcs kcsVar = new kcs();
                    ((kdl) this.b).c = null;
                    keh kehVar = (keh) this.c;
                    kehVar.j(kehVar.d, kehVar.k, kehVar.h, kcu.l(kehVar.f));
                    kehVar.b.dismissAllowingStateLoss();
                    kgj.h(kcsVar, kehVar.d);
                    return;
                }
                kcs kcsVar2 = new kcs();
                this.b.onClick(view);
                kgj.i(kcsVar2, ((keh) this.c).d);
                return;
            }
            kcs kcsVar3 = new kcs();
            ((kff) this.c).a = null;
            keh kehVar2 = (keh) this.b;
            kehVar2.j(kehVar2.d, kehVar2.k, kehVar2.h, kcu.l(kehVar2.f));
            kehVar2.b.dismissAllowingStateLoss();
            kgj.h(kcsVar3, kehVar2.d);
            return;
        }
        kcs kcsVar4 = new kcs();
        ((ket) this.c).a = null;
        keh kehVar3 = (keh) this.b;
        kehVar3.j(kehVar3.d, kehVar3.k, kehVar3.h, kcu.l(kehVar3.f));
        kehVar3.b.dismissAllowingStateLoss();
        kgj.h(kcsVar4, kehVar3.d);
    }

    public /* synthetic */ keb(keh kehVar, Object obj, String str, int i) {
        this.d = i;
        this.c = kehVar;
        this.b = obj;
        this.a = str;
    }
}
