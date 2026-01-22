package defpackage;

import android.util.Log;
/* compiled from: PG */
/* renamed from: arr  reason: default package */
/* loaded from: classes.dex */
public final class arr extends ofb implements ofz {
    int a;
    public /* synthetic */ Object b;
    public /* synthetic */ long c;

    public arr(oei oeiVar) {
        super(4, oeiVar);
    }

    @Override // defpackage.oev
    public final Object b(Object obj) {
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            Object obj2 = this.b;
            long j = this.c;
            apt.b();
            Log.e(art.a, "Cannot check for unfinished work", (Throwable) obj2);
            long min = Math.min(j * 30000, art.b);
            this.a = 1;
            if (okl.e(min, this) == oeqVar) {
                return oeqVar;
            }
        }
        return true;
    }
}
