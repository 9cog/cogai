package com.google.android.apps.miphone.aiai.pecan.pipelines.impl;

import com.google.android.apps.miphone.aiai.pecan.pipelines.impl.ConversationTaskQueueImpl;
import java.util.concurrent.PriorityBlockingQueue;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class ConversationTaskQueueImpl implements bnt {
    public static final lph a;
    public static final String b;
    public final fzb c;
    public boolean d;
    public final PriorityBlockingQueue e;
    public final ond f;
    public final int g;
    public final nzn h;
    private final okh i;
    private final dpt j;

    static {
        lph lphVar = flt.a;
        ogo.d(lphVar, "people(...)");
        a = lphVar;
        b = "ConversationTaskQueueImpl";
    }

    public ConversationTaskQueueImpl(iys iysVar, fzb fzbVar, jay jayVar, fxn fxnVar, fvz fvzVar, nzn nznVar, oeo oeoVar) {
        ogo.e(iysVar, "chronicle");
        ogo.e(fzbVar, "conversationTaskProcessor");
        ogo.e(jayVar, "policy");
        ogo.e(fvzVar, "configReader");
        ogo.e(nznVar, "diagnosticsLogger");
        ogo.e(oeoVar, "coroutineContext");
        this.c = fzbVar;
        this.h = nznVar;
        okh U = ogy.U(oeoVar.plus(new okg("ConversationTaskQueueImpl")));
        this.i = U;
        PriorityBlockingQueue priorityBlockingQueue = new PriorityBlockingQueue(1000, new fzc());
        this.e = priorityBlockingQueue;
        this.f = ogo.B(1, 0, 6);
        iyx iyxVar = new iyx(dpt.class, fxnVar, jayVar);
        lph lphVar = a;
        dpt dptVar = (dpt) iysVar.b(iyxVar, fye.c(lphVar, "ConversationFragmentListener"));
        this.j = dptVar;
        if (dptVar == null) {
            ((lpe) lphVar.f()).s("Conversation processing disabled: Chronicle not available.");
        } else {
            lphVar.l().v("[%s] using Chronicle listener", b);
            dptVar.a(new fyy(this));
        }
        this.d = ((fvw) fvzVar.f()).a;
        fvzVar.g(new hel() { // from class: fyx
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                fvw fvwVar = (fvw) obj2;
                ConversationTaskQueueImpl.this.d = ((fvw) obj).a;
            }
        });
        ogl.s(U, null, null, new fza(this, null), 3);
        this.g = priorityBlockingQueue.size();
    }

    @Override // defpackage.bnt
    public final void k() {
        a.l().v("[%s] initialized", b);
    }
}
