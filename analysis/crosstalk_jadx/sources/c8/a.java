package c8;

import java.util.Random;
/* loaded from: classes.dex */
public abstract class a extends c {
    @Override // c8.c
    public int b() {
        return d().nextInt();
    }

    @Override // c8.c
    public int c(int i10) {
        return d().nextInt(i10);
    }

    public abstract Random d();
}
