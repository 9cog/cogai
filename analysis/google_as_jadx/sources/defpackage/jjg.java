package defpackage;
/* compiled from: PG */
/* renamed from: jjg  reason: default package */
/* loaded from: classes.dex */
public final class jjg {
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jjg) {
            jjg jjgVar = (jjg) obj;
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return -1774303173;
    }

    public final String toString() {
        return "ExperimentConfiguration{tiktokIntegrationEnabled=false, throwExceptionForEventsLoggedInFuture=false, throwExceptionForEventsLoggedInFutureInCollector=false, enableIndividualFlowEventsSending=false, loggerIdMatchingEnabled=false, throwExceptionForLoggerIdMismatch=false}";
    }
}
