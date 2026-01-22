package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: hbc  reason: default package */
/* loaded from: classes.dex */
public final class hbc implements hbb {
    private final String a = "Autofill";
    private final Set b = obr.aW(new brm[]{brm.PIPELINE_SETUP_AUTOFILL_APP_SWITCH_ANNOTATION_LISTENER, brm.PIPELINE_SETUP_AUTOFILL_CONVERSATION_STARTER_MESSAGE_TURNS_LISTENER, brm.PIPELINE_SETUP_AUTOFILL_OBSERVED_ENTITIES_ANNOTATION_LISTENER, brm.PIPELINE_SETUP_AUTOFILL_SCREEN_CANDIDATES, brm.PIPELINE_SETUP_AUTOFILL_SCREEN_CONTEXT, brm.PIPELINE_SETUP_AUTOFILL_SCREEN_CONTEXT_ANNOTATION_LISTENER, brm.PIPELINE_SETUP_AUTOFILL_SMART_REPLY_MESSAGE_TURNS_LISTENER});

    @Override // defpackage.hbb
    public final String a() {
        return this.a;
    }

    @Override // defpackage.hbb
    public final Set b() {
        return this.b;
    }

    @Override // defpackage.hbb
    public final /* synthetic */ boolean c(hdy hdyVar) {
        return gsc.e(this, hdyVar);
    }
}
