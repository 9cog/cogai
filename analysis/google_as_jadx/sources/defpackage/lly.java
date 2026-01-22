package defpackage;
/* compiled from: PG */
/* renamed from: lly  reason: default package */
/* loaded from: classes.dex */
final class lly extends lgb {
    final /* synthetic */ lma a;

    public lly(lma lmaVar) {
        this.a = lmaVar;
    }

    @Override // defpackage.lgb
    public final /* synthetic */ lgh a() {
        return this.a;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        boolean z;
        hgz.as(i, size());
        Integer num = (Integer) this.a.first();
        long j = i;
        if (j >= 0) {
            long longValue = num.longValue() + j;
            int i2 = (int) longValue;
            if (i2 == longValue) {
                z = true;
            } else {
                z = false;
            }
            hgz.ae(z, "Out of range: %s", longValue);
            return Integer.valueOf(i2);
        }
        throw new IllegalArgumentException(a.as(j, "distance cannot be negative but was: "));
    }

    @Override // defpackage.lgb, defpackage.lgq, defpackage.lgh
    public Object writeReplace() {
        return super.writeReplace();
    }
}
