package defpackage;

import com.google.android.apps.miphone.aiai.pecan.pipelines.impl.ConversationTaskQueueImpl;
/* compiled from: PG */
/* renamed from: fza  reason: default package */
/* loaded from: classes.dex */
public final class fza extends ofb implements ofx {
    Object a;
    Object b;
    int c;
    final /* synthetic */ ConversationTaskQueueImpl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fza(ConversationTaskQueueImpl conversationTaskQueueImpl, oei oeiVar) {
        super(2, oeiVar);
        this.d = conversationTaskQueueImpl;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fza) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x008e, code lost:
        if (r3 == null) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x004e -> B:20:0x008e). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0069 -> B:19:0x006c). Please submit an issue!!! */
    @Override // defpackage.oev
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        fww fwwVar;
        fww fwwVar2;
        fww fwwVar3;
        Object obj2;
        oeq oeqVar = oeq.a;
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    Object obj3 = this.b;
                    Object obj4 = this.a;
                    obr.k(obj);
                    obj2 = obj3;
                    fwwVar3 = obj4;
                    ((lpe) ConversationTaskQueueImpl.a.f()).z("[%d] fragments remain to process, dispatched event [%s]", ((ConversationTaskQueueImpl) obj2).e.size(), fye.f(fwwVar3.f.toString()));
                    fwwVar2 = fwwVar3;
                } else {
                    obr.k(obj);
                    lph lphVar = ConversationTaskQueueImpl.a;
                    fwwVar = (fww) this.d.e.poll();
                    fwwVar2 = fwwVar;
                    if (fwwVar != null) {
                        ConversationTaskQueueImpl conversationTaskQueueImpl = this.d;
                        conversationTaskQueueImpl.h.F(new fyz(fwwVar));
                        this.a = fwwVar;
                        this.b = conversationTaskQueueImpl;
                        this.c = 3;
                        Object c = conversationTaskQueueImpl.c.c(fwwVar);
                        obj2 = conversationTaskQueueImpl;
                        fwwVar3 = fwwVar;
                        if (c == oeqVar) {
                            return oeqVar;
                        }
                        ((lpe) ConversationTaskQueueImpl.a.f()).z("[%d] fragments remain to process, dispatched event [%s]", ((ConversationTaskQueueImpl) obj2).e.size(), fye.f(fwwVar3.f.toString()));
                        fwwVar2 = fwwVar3;
                    }
                }
            } else {
                obr.k(obj);
            }
        } else {
            obr.k(obj);
            ConversationTaskQueueImpl conversationTaskQueueImpl2 = this.d;
            lph lphVar2 = ConversationTaskQueueImpl.a;
            this.c = 1;
            if (conversationTaskQueueImpl2.c.b() == oeqVar) {
                return oeqVar;
            }
        }
        lph lphVar3 = ConversationTaskQueueImpl.a;
        this.a = null;
        this.b = null;
        this.c = 2;
        if (this.d.f.c(this) == oeqVar) {
            return oeqVar;
        }
        lph lphVar4 = ConversationTaskQueueImpl.a;
        fwwVar = (fww) this.d.e.poll();
        fwwVar2 = fwwVar;
        if (fwwVar != null) {
        }
    }

    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        return new fza(this.d, oeiVar);
    }
}
