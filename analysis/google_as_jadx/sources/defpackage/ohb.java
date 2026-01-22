package defpackage;

import java.util.Random;
/* compiled from: PG */
/* renamed from: ohb  reason: default package */
/* loaded from: classes.dex */
public abstract class ohb extends ohg {
    @Override // defpackage.ohg
    public final double a() {
        return c().nextDouble();
    }

    @Override // defpackage.ohg
    public final int b(int i) {
        return c().nextInt(i);
    }

    public abstract Random c();
}
