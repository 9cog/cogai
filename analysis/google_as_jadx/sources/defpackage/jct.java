package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: jct  reason: default package */
/* loaded from: classes.dex */
public final class jct implements jby {
    public final jfy a;
    public final ico b;

    public jct(iyx iyxVar, ico icoVar, jfy jfyVar) {
        ogo.e(iyxVar, "connectionRequest");
        ogo.e(icoVar, "stream");
        ogo.e(jfyVar, "timeSource");
        this.b = icoVar;
        this.a = jfyVar;
    }

    @Override // defpackage.jby
    public final /* synthetic */ man a(okh okhVar, List list) {
        ogo.e(okhVar, "scope");
        ogo.e(list, "batch");
        return ogy.ak(okhVar, new jbx(this, list, null));
    }
}
