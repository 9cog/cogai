package defpackage;

import android.content.Context;
import android.net.Uri;
/* compiled from: PG */
/* renamed from: kcd  reason: default package */
/* loaded from: classes.dex */
public final class kcd extends kbx {
    private final mvg e;

    public kcd(Context context, String str, mvg mvgVar) {
        super(context, str);
        this.e = mvgVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.kby
    public final String a() {
        String uri = Uri.parse(e()).buildUpon().encodedPath("/v1/survey/event_anonymous").build().toString();
        long j = kcu.a;
        return uri;
    }

    @Override // defpackage.kbx
    protected final byte[] b() {
        return this.e.toByteArray();
    }
}
