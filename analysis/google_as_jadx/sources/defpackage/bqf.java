package defpackage;

import android.app.assist.ActivityId;
/* compiled from: PG */
/* renamed from: bqf  reason: default package */
/* loaded from: classes.dex */
public final class bqf extends bqh {
    public final bqu a;
    private final ActivityId c;

    public bqf() {
        throw null;
    }

    @Override // defpackage.bqh
    public final boolean a() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        ActivityId activityId;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bqf) {
            bqf bqfVar = (bqf) obj;
            if (this.a.equals(bqfVar.a) && ((activityId = this.c) != null ? activityId.equals(bqfVar.c) : bqfVar.c == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() ^ 1000003;
        ActivityId activityId = this.c;
        if (activityId == null) {
            hashCode = 0;
        } else {
            hashCode = activityId.hashCode();
        }
        return hashCode ^ (hashCode2 * 1000003);
    }

    public final String toString() {
        ActivityId activityId = this.c;
        String obj = this.a.toString();
        String valueOf = String.valueOf(activityId);
        return "AiAiWithActivityIdImpl{asTaskKey=" + obj + ", asActivityId=" + valueOf + "}";
    }

    public bqf(bqu bquVar, ActivityId activityId) {
        this.a = bquVar;
        this.c = activityId;
    }
}
