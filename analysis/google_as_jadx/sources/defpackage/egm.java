package defpackage;
/* compiled from: PG */
/* renamed from: egm  reason: default package */
/* loaded from: classes.dex */
public final class egm implements ecn {
    static final hee a = new hee("Location__min_travel_distance_meters", 100000);
    static final hee b = new hee("Location__min_update_interval_seconds", 21600);
    public static final egm c = new egm();

    private egm() {
    }

    @Override // defpackage.ecn
    public final /* bridge */ /* synthetic */ Object a(Object obj, hei heiVar) {
        ego egoVar = (ego) obj;
        int i = egoVar.b;
        long j = egoVar.a;
        if (i <= 0) {
            i = hfc.e(heiVar, a).intValue();
        }
        if (j <= 0) {
            j = hfc.e(heiVar, b).intValue();
        }
        return new egc(j, i);
    }
}
