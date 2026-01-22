package defpackage;

import java.util.HashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: ikh  reason: default package */
/* loaded from: classes.dex */
public final class ikh {
    public static final ijg a = ijg.a;
    public static final iiy b = iiy.a;
    public static final ija c = ija.a;
    public final int d;
    private final Map e = new HashMap();
    private final ikg f = new ikg(this);

    public ikh(int i) {
        this.d = i;
    }

    private final synchronized ikg h(String str) {
        if (!this.e.containsKey(str)) {
            this.e.put(str, new ikg(this));
        }
        return (ikg) this.e.get(str);
    }

    public final synchronized int a(String str) {
        return e(str).d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized iiy b(String str) {
        return e(str).b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized ija c(String str) {
        return e(str).c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized ijg d(String str) {
        return e(str).a;
    }

    public final synchronized ikg e(String str) {
        if (str != null) {
            ikg ikgVar = (ikg) this.e.get(str);
            if (ikgVar != null) {
                return ikgVar;
            }
        }
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void f(String str, int i) {
        h(str).d = i;
    }

    public final synchronized void g(String str, ijg ijgVar) {
        h(str).a = ijgVar;
    }
}
