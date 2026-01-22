package defpackage;

import android.content.Context;
import android.net.Uri;
/* compiled from: PG */
/* renamed from: kbw  reason: default package */
/* loaded from: classes.dex */
public final class kbw extends kbx {
    private final nek e;

    public kbw(Context context, String str, nek nekVar) {
        super(context, str);
        this.e = nekVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.kby
    public final String a() {
        String uri = Uri.parse(e()).buildUpon().encodedPath("/v1/survey/startup_config").build().toString();
        long j = kcu.a;
        return uri;
    }

    @Override // defpackage.kbx
    protected final byte[] b() {
        return this.e.toByteArray();
    }
}
