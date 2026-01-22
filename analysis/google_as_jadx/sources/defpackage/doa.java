package defpackage;

import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import java.util.List;
/* compiled from: PG */
/* renamed from: doa  reason: default package */
/* loaded from: classes.dex */
final class doa extends WindowInsetsAnimation.Callback {
    final /* synthetic */ ViewGroup a;
    final /* synthetic */ dlc b;
    final /* synthetic */ dkf c;
    final /* synthetic */ dmf d;
    final /* synthetic */ cxc e;
    final /* synthetic */ dod f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public doa(dod dodVar, ViewGroup viewGroup, dlc dlcVar, dkf dkfVar, dmf dmfVar, cxc cxcVar) {
        super(1);
        this.a = viewGroup;
        this.b = dlcVar;
        this.c = dkfVar;
        this.d = dmfVar;
        this.e = cxcVar;
        this.f = dodVar;
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        super.onEnd(windowInsetsAnimation);
        dod dodVar = this.f;
        dodVar.y(this.a, this.b, this.c, this.d, this.e, dodVar.l);
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        dod dodVar = this.f;
        dodVar.y(this.a, this.b, this.c, this.d, this.e, dodVar.l);
        return windowInsets;
    }
}
