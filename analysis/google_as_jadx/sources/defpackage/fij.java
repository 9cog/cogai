package defpackage;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
/* compiled from: PG */
/* renamed from: fij  reason: default package */
/* loaded from: classes.dex */
public final class fij extends ContentObserver {
    final /* synthetic */ fil a;
    final /* synthetic */ onn b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fij(onn onnVar, fil filVar, Handler handler) {
        super(handler);
        this.b = onnVar;
        this.a = filVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        if (this.b.h(Boolean.valueOf(this.a.i())) instanceof ong) {
            ((lpe) fli.a.h()).s("Failed to send update for DMA");
        }
    }
}
