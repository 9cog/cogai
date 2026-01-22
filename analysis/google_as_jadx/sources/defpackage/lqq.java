package defpackage;

import android.util.Log;
/* compiled from: PG */
/* renamed from: lqq  reason: default package */
/* loaded from: classes.dex */
public abstract class lqq extends lpp {
    private final String a;

    /* JADX INFO: Access modifiers changed from: protected */
    public lqq(String str) {
        this.a = str;
    }

    @Override // defpackage.lpp
    public String d() {
        return this.a;
    }

    @Override // defpackage.lpp
    public void e(RuntimeException runtimeException, lpo lpoVar) {
        Log.e("AbstractAndroidBackend", "Internal logging error", runtimeException);
    }
}
