package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
/* compiled from: PG */
/* renamed from: kcj  reason: default package */
/* loaded from: classes.dex */
public final class kcj {
    public final Context a;
    public final String b;
    public final String c;
    public final String d;
    public final Handler e = new Handler(Looper.getMainLooper());
    public eqc f;
    public final kaz g;

    public kcj(Context context, String str, String str2, String str3, kaz kazVar) {
        this.a = context;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.g = kazVar;
    }

    public final void a(kbg kbgVar) {
        if (this.f != null) {
            this.e.post(new kcg(this, kbgVar, 0));
        } else {
            Log.w("SurveyNetworkConnection", "RequestSurveyCallback was null for trigger request.");
        }
    }

    public final kbs b(mvj mvjVar) {
        String str = mvjVar.g;
        mwn mwnVar = mvjVar.d;
        if (mwnVar == null) {
            mwnVar = mwn.a;
        }
        mwn mwnVar2 = mwnVar;
        String str2 = this.b;
        if (!TextUtils.isEmpty(str2)) {
            if (mwnVar2 != null) {
                mxc mxcVar = mvjVar.c;
                if (mxcVar == null) {
                    mxcVar = mxc.a;
                }
                mxc mxcVar2 = mxcVar;
                String str3 = mvjVar.e;
                long currentTimeMillis = System.currentTimeMillis();
                lgq j = lgq.j(mvjVar.f);
                if (currentTimeMillis != 0) {
                    return new kbs(str2, str, currentTimeMillis, mxcVar2, mwnVar2, str3, j);
                }
                throw new IllegalStateException("Trigger time is not set");
            }
            throw new IllegalArgumentException("Payload is null.");
        }
        throw new IllegalArgumentException("Trigger ID cannot be null or empty.");
    }
}
