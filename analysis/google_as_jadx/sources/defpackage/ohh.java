package defpackage;

import j$.util.concurrent.ThreadLocalRandom;
import java.util.Random;
/* compiled from: PG */
/* renamed from: ohh  reason: default package */
/* loaded from: classes.dex */
public final class ohh extends ohb {
    @Override // defpackage.ohb
    public final Random c() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        ogo.d(current, "current(...)");
        return current;
    }
}
