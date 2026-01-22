package defpackage;

import java.util.function.LongSupplier;
/* compiled from: PG */
/* renamed from: hdn  reason: default package */
/* loaded from: classes.dex */
final class hdn implements LongSupplier {
    public volatile long a = 0;

    @Override // java.util.function.LongSupplier
    public final long getAsLong() {
        return this.a;
    }
}
