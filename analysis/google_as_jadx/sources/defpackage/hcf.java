package defpackage;

import android.content.LocusId;
import android.service.contentcapture.DataShareCallback;
import android.view.contentcapture.DataShareRequest;
/* compiled from: PG */
/* renamed from: hcf  reason: default package */
/* loaded from: classes.dex */
public final class hcf {
    public final DataShareCallback a;
    private final DataShareRequest b;

    public hcf(DataShareRequest dataShareRequest, DataShareCallback dataShareCallback) {
        this.b = dataShareRequest;
        this.a = dataShareCallback;
    }

    public final String a() {
        LocusId locusId = this.b.getLocusId();
        if (locusId == null) {
            return "";
        }
        return locusId.getId();
    }

    public final String b() {
        return this.b.getPackageName();
    }
}
