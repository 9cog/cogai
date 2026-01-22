package defpackage;

import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kmj  reason: default package */
/* loaded from: classes.dex */
public abstract class kmj {
    protected kmk j;
    protected final List k = new ArrayList();

    /* JADX INFO: Access modifiers changed from: protected */
    public kmj(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            this.k.add(new kmh());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final float f(int i, int i2, int i3) {
        return ta.C((i - i2) / i3, 0.0f, 1.0f);
    }

    public abstract void a();

    public abstract void b(akr akrVar);

    public abstract void c();

    public abstract void d();

    public abstract void e();
}
