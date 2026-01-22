package defpackage;
/* compiled from: PG */
/* renamed from: oqr  reason: default package */
/* loaded from: classes.dex */
public final class oqr {
    public static final orr a = new orr("CLOSED");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4 */
    public static final Object a(oqs oqsVar, long j, ofx ofxVar) {
        while (true) {
            oqs oqsVar2 = oqsVar;
            if (oqsVar2.b >= j && !oqsVar2.i()) {
                return oqsVar;
            }
            Object a2 = oqsVar2.a();
            orr orrVar = a;
            if (a2 == orrVar) {
                return orrVar;
            }
            Object obj = (oqs) a2;
            if (obj == null) {
                obj = ofxVar.a(Long.valueOf(oqsVar2.b + 1), oqsVar);
                if (oqsVar2.a.d(null, obj)) {
                    if (oqsVar2.i()) {
                        oqsVar2.e();
                    }
                }
            }
            oqsVar = obj;
        }
    }
}
