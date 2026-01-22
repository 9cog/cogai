package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class s1 {

    /* renamed from: b  reason: collision with root package name */
    private static volatile s1 f6917b;

    /* renamed from: c  reason: collision with root package name */
    static final s1 f6918c = new s1(true);

    /* renamed from: a  reason: collision with root package name */
    private final Map f6919a;

    s1() {
        this.f6919a = new HashMap();
    }

    s1(boolean z9) {
        this.f6919a = Collections.emptyMap();
    }

    public static s1 a() {
        s1 s1Var = f6917b;
        if (s1Var != null) {
            return s1Var;
        }
        synchronized (s1.class) {
            s1 s1Var2 = f6917b;
            if (s1Var2 != null) {
                return s1Var2;
            }
            s1 b10 = a2.b(s1.class);
            f6917b = b10;
            return b10;
        }
    }

    public final f2 b(m3 m3Var, int i10) {
        return (f2) this.f6919a.get(new r1(m3Var, i10));
    }
}
