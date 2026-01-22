package defpackage;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: lte  reason: default package */
/* loaded from: classes.dex */
final class lte implements ltf {
    public static final lte a;
    private static final /* synthetic */ lte[] b;

    static {
        lte lteVar = new lte();
        a = lteVar;
        b = new lte[]{lteVar};
    }

    private lte() {
    }

    public static lte[] values() {
        return (lte[]) b.clone();
    }

    @Override // defpackage.ltf
    public final /* synthetic */ long a(byte[] bArr, int i) {
        if (ordinal() == 0) {
            byte b2 = bArr[i + 7];
            return ((bArr[i + 6] & 255) << 48) | ((b2 & 255) << 56) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
        }
        throw null;
    }
}
