package defpackage;

import android.content.Context;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: afn  reason: default package */
/* loaded from: classes.dex */
public final class afn {
    public final Context a;
    public final String b;
    public final ajq c;
    public final List d;
    public final boolean e;
    public final agn f;
    public final Executor g;
    public final Executor h;
    public final boolean i;
    public final boolean j;
    public final Set k;
    public final List l;
    public final List m;
    public final bdx n;

    public afn(Context context, String str, ajq ajqVar, bdx bdxVar, List list, boolean z, agn agnVar, Executor executor, Executor executor2, boolean z2, boolean z3, Set set, List list2, List list3) {
        ogo.e(context, "context");
        ogo.e(agnVar, "journalMode");
        this.a = context;
        this.b = str;
        this.c = ajqVar;
        this.n = bdxVar;
        this.d = list;
        this.e = z;
        this.f = agnVar;
        this.g = executor;
        this.h = executor2;
        this.i = z2;
        this.j = z3;
        this.k = set;
        this.l = list2;
        this.m = list3;
    }
}
