package defpackage;
/* compiled from: PG */
/* renamed from: ftg  reason: default package */
/* loaded from: classes.dex */
public final class ftg {
    public final Long a;
    public final Integer b;
    public final lgy c;
    public final lgy d;

    public ftg() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ftg) {
            ftg ftgVar = (ftg) obj;
            Long l = this.a;
            if (l != null ? l.equals(ftgVar.a) : ftgVar.a == null) {
                Integer num = this.b;
                if (num != null ? num.equals(ftgVar.b) : ftgVar.b == null) {
                    lgy lgyVar = this.c;
                    if (lgyVar != null ? hie.L(lgyVar, ftgVar.c) : ftgVar.c == null) {
                        lgy lgyVar2 = this.d;
                        if (lgyVar2 != null ? hie.L(lgyVar2, ftgVar.d) : ftgVar.d == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        Long l = this.a;
        int i = 0;
        if (l == null) {
            hashCode = 0;
        } else {
            hashCode = l.hashCode();
        }
        Integer num = this.b;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i2 = hashCode ^ 1000003;
        lgy lgyVar = this.c;
        if (lgyVar == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = lgyVar.hashCode();
        }
        int i3 = ((((i2 * 583896283) ^ hashCode2) * 583896283) ^ hashCode3) * 1000003;
        lgy lgyVar2 = this.d;
        if (lgyVar2 != null) {
            i = lgyVar2.hashCode();
        }
        return (i3 ^ i) * 1000003;
    }

    public final String toString() {
        lgy lgyVar = this.d;
        String valueOf = String.valueOf(this.c);
        String valueOf2 = String.valueOf(lgyVar);
        return "ContentSuggestionsDumpSysInfo{bitmapCaptureTimestampMs=" + this.a + ", numSelections=null, numContentGroups=null, numEntities=" + this.b + ", packageName=null, activityName=null, metricsClocks=" + valueOf + ", metricsCounters=" + valueOf2 + ", taskId=null}";
    }

    public ftg(Long l, Integer num, lgy lgyVar, lgy lgyVar2) {
        this.a = l;
        this.b = num;
        this.c = lgyVar;
        this.d = lgyVar2;
    }
}
