package defpackage;

import android.os.Trace;
import com.google.android.apps.miphone.aiai.pecan.pipelines.impl.ConversationTaskQueueImpl;
/* compiled from: PG */
/* renamed from: fyy  reason: default package */
/* loaded from: classes.dex */
public final class fyy extends ogp implements oft {
    final /* synthetic */ ConversationTaskQueueImpl a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fyy(ConversationTaskQueueImpl conversationTaskQueueImpl) {
        super(1);
        this.a = conversationTaskQueueImpl;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        fww fwwVar = (fww) obj;
        ogo.e(fwwVar, "it");
        ConversationTaskQueueImpl conversationTaskQueueImpl = this.a;
        if (!conversationTaskQueueImpl.d) {
            ((lpe) ConversationTaskQueueImpl.a.f()).s("Pecan disabled - processing skipped");
        } else {
            Trace.endAsyncSection("pecan onConversationTurn", (int) fwwVar.i.toEpochMilli());
            ConversationTaskQueueImpl.a.l().G("[%s] - Conversation Handling Starts: %s ", ConversationTaskQueueImpl.b, fwwVar);
            if (conversationTaskQueueImpl.g >= 1000) {
                conversationTaskQueueImpl.e.poll();
            }
            conversationTaskQueueImpl.e.offer(fwwVar);
            conversationTaskQueueImpl.f.h(ocn.a);
        }
        return ocn.a;
    }
}
