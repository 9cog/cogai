package defpackage;

import android.view.contentcapture.DataRemovalRequest;
/* compiled from: PG */
/* renamed from: jfl  reason: default package */
/* loaded from: classes.dex */
public final class jfl implements iza {
    private final jfj a;

    public jfl(jfj jfjVar) {
        ogo.e(jfjVar, "dataCacheStorage");
        this.a = jfjVar;
    }

    @Override // defpackage.iza
    public final void a(DataRemovalRequest dataRemovalRequest) {
        ogo.e(dataRemovalRequest, "request");
        this.a.a();
    }
}
