package defpackage;

import android.content.Context;
import android.net.Uri;
/* compiled from: PG */
/* renamed from: kce  reason: default package */
/* loaded from: classes.dex */
public final class kce extends kbx {
    private final mvi e;

    public kce(Context context, String str, mvi mviVar) {
        super(context, str);
        this.e = mviVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.kby
    public final String a() {
        String uri = Uri.parse(e()).buildUpon().encodedPath("/v1/survey/trigger/trigger_anonymous").build().toString();
        long j = kcu.a;
        return uri;
    }

    @Override // defpackage.kbx
    protected final byte[] b() {
        return this.e.toByteArray();
    }
}
