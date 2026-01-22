package defpackage;

import android.text.TextUtils;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: bys  reason: default package */
/* loaded from: classes.dex */
public final class bys {
    public final boq a;
    public final String b;
    public final Deque c = new ArrayDeque();
    public int d = 0;
    public int e = 0;
    public final Map f = new HashMap();
    public boolean g = false;
    public long h;
    public String i;

    public bys(boq boqVar, String str) {
        this.a = boqVar;
        this.b = str;
    }

    public final boq a() {
        if (TextUtils.isEmpty(this.i)) {
            return this.a;
        }
        return boq.e(this.a, this.i);
    }

    public final void b() {
        boolean z;
        long j = this.h;
        if (j != 0) {
            Map map = this.f;
            Long valueOf = Long.valueOf(j);
            if (this.e < this.d) {
                z = true;
            } else {
                z = false;
            }
            map.put(valueOf, new byr(z));
        }
    }
}
