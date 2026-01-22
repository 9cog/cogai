package defpackage;

import android.content.Intent;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: cso  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cso implements lab {
    public final /* synthetic */ csz a;

    public /* synthetic */ cso(csz cszVar) {
        this.a = cszVar;
    }

    @Override // defpackage.lab
    public final Object a() {
        mbc mbcVar = new mbc();
        csz cszVar = this.a;
        css cssVar = new css(cszVar, mbcVar);
        Intent intent = new Intent();
        intent.setClassName(cszVar.b, "com.google.android.apps.miphone.aiai.common.superpacks.impl.AiAiSuperpacksService");
        if (!cszVar.b.bindService(intent, cssVar, 1)) {
            return mgb.H(new RuntimeException(String.format(Locale.US, "Failed to bind '%s'", "com.google.android.apps.miphone.aiai.common.superpacks.impl.AiAiSuperpacksService")));
        }
        return mbcVar;
    }
}
