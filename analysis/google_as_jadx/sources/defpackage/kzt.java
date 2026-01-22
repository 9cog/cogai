package defpackage;
/* compiled from: PG */
/* renamed from: kzt  reason: default package */
/* loaded from: classes.dex */
final class kzt extends kyj {
    final /* synthetic */ String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kzt(mjx mjxVar, CharSequence charSequence, String str) {
        super(mjxVar, charSequence);
        this.g = str;
    }

    @Override // defpackage.kyj
    public final int a(int i) {
        return i + this.g.length();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
        r7 = r7 + 1;
     */
    @Override // defpackage.kyj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(int i) {
        int length = this.b.length();
        int length2 = this.g.length();
        int i2 = length - length2;
        while (i <= i2) {
            for (int i3 = 0; i3 < length2; i3++) {
                if (this.b.charAt(i3 + i) != this.g.charAt(i3)) {
                    break;
                }
            }
            return i;
        }
        return -1;
    }
}
