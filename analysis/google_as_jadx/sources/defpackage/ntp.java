package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ntp  reason: default package */
/* loaded from: classes.dex */
public final class ntp {
    static final nfv a = new nfv("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo");
    final Long b;
    final Boolean c;
    final Integer d;
    final Integer e;
    final nvz f;
    final nri g;

    public ntp(Map map, boolean z, int i, int i2) {
        Map map2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        nvz nvzVar;
        Map map3;
        boolean z9;
        boolean z10;
        nri nriVar;
        boolean z11;
        boolean z12;
        this.b = nsg.d(map, "timeout");
        this.c = nsg.a(map, "waitForReady");
        Integer c = nsg.c(map, "maxResponseMessageBytes");
        this.d = c;
        if (c != null) {
            if (c.intValue() >= 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            hgz.af(z12, "maxInboundMessageSize %s exceeds bounds", c);
        }
        Integer c2 = nsg.c(map, "maxRequestMessageBytes");
        this.e = c2;
        if (c2 != null) {
            if (c2.intValue() >= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            hgz.af(z11, "maxOutboundMessageSize %s exceeds bounds", c2);
        }
        if (z) {
            map2 = nsg.i(map, "retryPolicy");
        } else {
            map2 = null;
        }
        if (map2 == null) {
            nvzVar = null;
        } else {
            Integer c3 = nsg.c(map2, "maxAttempts");
            a.x(c3, "maxAttempts cannot be empty");
            int intValue = c3.intValue();
            if (intValue >= 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            hgz.ad(z2, "maxAttempts must be greater than 1: %s", intValue);
            int min = Math.min(intValue, i);
            Long d = nsg.d(map2, "initialBackoff");
            a.x(d, "initialBackoff cannot be empty");
            long longValue = d.longValue();
            if (longValue > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            hgz.ae(z3, "initialBackoffNanos must be greater than 0: %s", longValue);
            Long d2 = nsg.d(map2, "maxBackoff");
            a.x(d2, "maxBackoff cannot be empty");
            long longValue2 = d2.longValue();
            if (longValue2 > 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            hgz.ae(z4, "maxBackoff must be greater than 0: %s", longValue2);
            Double b = nsg.b(map2, "backoffMultiplier");
            a.x(b, "backoffMultiplier cannot be empty");
            double doubleValue = b.doubleValue();
            if (doubleValue > 0.0d) {
                z5 = true;
            } else {
                z5 = false;
            }
            hgz.af(z5, "backoffMultiplier must be greater than 0: %s", b);
            Long d3 = nsg.d(map2, "perAttemptRecvTimeout");
            if (d3 != null && d3.longValue() < 0) {
                z6 = false;
            } else {
                z6 = true;
            }
            hgz.af(z6, "perAttemptRecvTimeout cannot be negative: %s", d3);
            Set g = nxl.g(map2, "retryableStatusCodes");
            if (g != null) {
                z7 = true;
            } else {
                z7 = false;
            }
            hgz.U(z7, "%s is required in retry policy", "retryableStatusCodes");
            hgz.U(!g.contains(nkc.OK), "%s must not contain OK", "retryableStatusCodes");
            if (d3 == null && g.isEmpty()) {
                z8 = false;
            } else {
                z8 = true;
            }
            hgz.ab(z8, "retryableStatusCodes cannot be empty without perAttemptRecvTimeout");
            nvzVar = new nvz(min, longValue, longValue2, doubleValue, d3, g);
        }
        this.f = nvzVar;
        if (z) {
            map3 = nsg.i(map, "hedgingPolicy");
        } else {
            map3 = null;
        }
        if (map3 == null) {
            nriVar = null;
        } else {
            Integer c4 = nsg.c(map3, "maxAttempts");
            a.x(c4, "maxAttempts cannot be empty");
            int intValue2 = c4.intValue();
            if (intValue2 >= 2) {
                z9 = true;
            } else {
                z9 = false;
            }
            hgz.ad(z9, "maxAttempts must be greater than 1: %s", intValue2);
            int min2 = Math.min(intValue2, i2);
            Long d4 = nsg.d(map3, "hedgingDelay");
            a.x(d4, "hedgingDelay cannot be empty");
            long longValue3 = d4.longValue();
            if (longValue3 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            hgz.ae(z10, "hedgingDelay must not be negative: %s", longValue3);
            Set g2 = nxl.g(map3, "nonFatalStatusCodes");
            if (g2 == null) {
                g2 = DesugarCollections.unmodifiableSet(EnumSet.noneOf(nkc.class));
            } else {
                hgz.U(!g2.contains(nkc.OK), "%s must not contain OK", "nonFatalStatusCodes");
            }
            nriVar = new nri(min2, longValue3, g2);
        }
        this.g = nriVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ntp)) {
            return false;
        }
        ntp ntpVar = (ntp) obj;
        if (!a.m(this.b, ntpVar.b) || !a.m(this.c, ntpVar.c) || !a.m(this.d, ntpVar.d) || !a.m(this.e, ntpVar.e) || !a.m(this.f, ntpVar.f) || !a.m(this.g, ntpVar.g)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, this.c, this.d, this.e, this.f, this.g});
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("timeoutNanos", this.b);
        aA.b("waitForReady", this.c);
        aA.b("maxInboundMessageSize", this.d);
        aA.b("maxOutboundMessageSize", this.e);
        aA.b("retryPolicy", this.f);
        aA.b("hedgingPolicy", this.g);
        return aA.toString();
    }
}
