package defpackage;

import android.view.View;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: gsh  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gsh implements View.OnClickListener {
    public final /* synthetic */ gsn a;
    private final /* synthetic */ int b;

    public /* synthetic */ gsh(gsn gsnVar, int i) {
        this.b = i;
        this.a = gsnVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        gus gusVar;
        Consumer consumer;
        gus gusVar2;
        Consumer consumer2;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            this.a.b().dismiss();
                            return;
                        }
                        gsn gsnVar = this.a;
                        if (gsnVar.ag.get() && (gusVar2 = gsnVar.ai) != null && (consumer2 = gusVar2.b) != null) {
                            gsf gsfVar = gsnVar.ah;
                            if (gsfVar == null) {
                                gsfVar = gsf.a().a();
                            }
                            consumer2.accept(gsfVar);
                        }
                        gsnVar.b().cancel();
                        return;
                    }
                    gsn gsnVar2 = this.a;
                    if (gsnVar2.af.get() && (gusVar = gsnVar2.ai) != null && (consumer = gusVar.a) != null) {
                        gsf gsfVar2 = gsnVar2.ah;
                        if (gsfVar2 == null) {
                            gsfVar2 = gsf.a().a();
                        }
                        consumer.accept(gsfVar2);
                    }
                    gsnVar2.b().dismiss();
                    return;
                }
                this.a.ay(2);
                return;
            }
            this.a.ay(0);
            return;
        }
        this.a.ay(1);
    }
}
