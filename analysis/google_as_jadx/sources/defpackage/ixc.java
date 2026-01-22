package defpackage;

import android.content.Context;
/* compiled from: PG */
/* renamed from: ixc  reason: default package */
/* loaded from: classes.dex */
public final class ixc extends iwy {
    private static final String[] b = new String[0];

    public ixc(Context context) {
        super(context, b);
    }

    @Override // defpackage.iwy
    public final void a() {
        this.a.setMicrophoneMute(true);
    }

    @Override // defpackage.iwy
    public final void b() {
        this.a.setMicrophoneMute(false);
    }

    @Override // defpackage.iwy
    public final int c() {
        if (this.a.isMicrophoneMute()) {
            return 2;
        }
        return 3;
    }
}
