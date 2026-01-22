package defpackage;

import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: arv  reason: default package */
/* loaded from: classes.dex */
public final class arv extends aaw {
    private static final String g = apt.a("WorkContinuationImpl");
    public final ask a;
    public final String b;
    public final apg c;
    public final List d;
    public final List e;
    public boolean f;
    private final List h;
    private apz i;

    public arv(ask askVar, String str, apg apgVar, List list) {
        this(askVar, str, apgVar, list, null);
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final apz h() {
        if (!this.f) {
            xm xmVar = this.a.c.i;
            String valueOf = String.valueOf(this.c.name());
            this.i = aaw.f(xmVar, "EnqueueRunnable_".concat(valueOf), this.a.j.d, new ofi() { // from class: aru
                @Override // defpackage.ofi
                public final Object a() {
                    axr.a(arv.this);
                    return ocn.a;
                }
            });
        } else {
            apt.b();
            String str = g;
            Log.w(str, "Already enqueued work ids (" + TextUtils.join(", ", this.e) + ")");
        }
        return this.i;
    }

    public arv(ask askVar, String str, apg apgVar, List list, byte[] bArr) {
        super(null);
        this.a = askVar;
        this.b = str;
        this.c = apgVar;
        this.d = list;
        this.e = new ArrayList(list.size());
        this.h = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            if (apgVar == apg.REPLACE && ((awp) ((nzn) list.get(i)).a).u != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String U = ((nzn) list.get(i)).U();
            this.e.add(U);
            this.h.add(U);
        }
    }
}
