package defpackage;

import android.view.contentcapture.DataRemovalRequest;
import j$.util.Optional;
/* compiled from: PG */
/* renamed from: bzt  reason: default package */
/* loaded from: classes.dex */
public final class bzt implements iza {
    public static final lph a = flb.a;
    public final bxx b;
    private final mar c;

    public bzt(bxx bxxVar, mar marVar) {
        this.b = bxxVar;
        this.c = marVar;
    }

    @Override // defpackage.iza
    public final void a(final DataRemovalRequest dataRemovalRequest) {
        mgb.N(new lzb() { // from class: bzs
            @Override // defpackage.lzb
            public final man a() {
                DataRemovalRequest dataRemovalRequest2 = dataRemovalRequest;
                bzt bztVar = bzt.this;
                ((lpe) bzt.a.l().j("com/google/android/apps/miphone/aiai/autofill/settings/AutofillDataRemovalDownstreamListener", "onDataRemoval", 40, "AutofillDataRemovalDownstreamListener.java")).G("[%s] onDataRemoval for package %s", bztVar.getClass().getSimpleName(), dataRemovalRequest2.getPackageName());
                return bztVar.b.a(new eay(false, Optional.of(dataRemovalRequest2.getPackageName()), 0L, 0L));
            }
        }, this.c);
    }
}
