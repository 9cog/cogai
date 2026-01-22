package defpackage;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
/* compiled from: PG */
/* renamed from: gwm  reason: default package */
/* loaded from: classes.dex */
public final class gwm extends gwg {
    private static final lph a = flf.a;
    private final Context b;

    public gwm(Context context) {
        this.b = context;
    }

    @Override // defpackage.gwg
    public final /* bridge */ /* synthetic */ Object c() {
        try {
            InputStream open = this.b.getAssets().open("default_rules_chat.pb");
            mfq mfqVar = (mfq) mnz.parseFrom(mfq.a, open, mnl.a());
            if (open != null) {
                open.close();
                return mfqVar;
            }
            return mfqVar;
        } catch (IOException unused) {
            ((lpe) a.m().j("com/google/android/apps/miphone/aiai/viewsemantics/config/impl/ConversationRulesSupplier", "getBuiltInRules", 38, "ConversationRulesSupplier.java")).s("[ConversationRulesSupplier] Failed to parse rules, using default instance");
            return mfq.a;
        }
    }
}
