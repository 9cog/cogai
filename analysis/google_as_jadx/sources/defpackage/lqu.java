package defpackage;

import dalvik.system.VMStack;
/* compiled from: PG */
/* renamed from: lqu  reason: default package */
/* loaded from: classes.dex */
class lqu extends lqm {
    @Override // defpackage.lqm
    public lok a(Class cls, int i) {
        return lok.a;
    }

    @Override // defpackage.lqm
    public String b(Class cls) {
        boolean z;
        boolean z2;
        z = lqw.a;
        if (z) {
            try {
                if (cls.equals(lqw.p())) {
                    return VMStack.getStackClass2().getName();
                }
            } catch (Throwable unused) {
            }
        }
        z2 = lqw.b;
        if (z2) {
            lsa lsaVar = lrx.a;
            lre.m(cls, "target");
            StackTraceElement a = lrx.a.a(cls);
            if (a != null) {
                return a.getClassName();
            }
            return null;
        }
        return null;
    }
}
