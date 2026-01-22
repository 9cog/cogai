package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: hjg  reason: default package */
/* loaded from: classes.dex */
final class hjg extends hmi {
    private final byte[] a;

    public hjg(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.a = bArr;
    }

    @Override // defpackage.hmi
    public final byte[] w() {
        return this.a;
    }
}
