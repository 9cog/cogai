package com.google.android.apps.miphone.aiai.echo.scheduler;

import android.app.job.JobParameters;
import j$.time.Instant;
import j$.util.Optional;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class EchoJobService extends fhd {
    public static final fha a;
    public static final lph b;
    public static final Map c;
    public eyu d;
    public fjk e;
    public Set f;
    public ehd g;
    public fil h;
    public hdy i;
    public hdy j;
    public hdy k;
    public okh l;
    public Optional m;
    public fhq n;
    public Optional o;
    public Optional p;
    public eqg q;
    public Optional r;

    static {
        fha fhaVar = new fha();
        a = fhaVar;
        b = fli.a;
        c = obr.D(new ocb(310487677, new fgz((Object) fhaVar, 1, (byte[]) null)), new ocb(315933870, new fgz(fhaVar, 0)), new ocb(405939170, new fgz((Object) fhaVar, 2, (char[]) null)), new ocb(441325365, new fgz((Object) fhaVar, 3, (short[]) null)), new ocb(452416931, new fgz(fhaVar, 4, (int[]) null)), new ocb(486216969, new fgz(fhaVar, 5, (boolean[]) null)));
    }

    public final eqg a() {
        eqg eqgVar = this.q;
        if (eqgVar != null) {
            return eqgVar;
        }
        ogo.h("tracer");
        return null;
    }

    public final eyu d() {
        eyu eyuVar = this.d;
        if (eyuVar != null) {
            return eyuVar;
        }
        ogo.h("eventBuffer");
        return null;
    }

    public final fil e() {
        fil filVar = this.h;
        if (filVar != null) {
            return filVar;
        }
        ogo.h("echoSettingRepository");
        return null;
    }

    public final hdy f() {
        hdy hdyVar = this.k;
        if (hdyVar != null) {
            return hdyVar;
        }
        ogo.h("avatarConfigReader");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(oei oeiVar) {
        fhc fhcVar;
        int i;
        EchoJobService echoJobService;
        Iterator it;
        EchoJobService echoJobService2;
        Optional optional;
        Optional optional2;
        fan fanVar;
        if (oeiVar instanceof fhc) {
            fhcVar = (fhc) oeiVar;
            int i2 = fhcVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fhcVar.d = i2 - Integer.MIN_VALUE;
                Object obj = fhcVar.b;
                oeq oeqVar = oeq.a;
                i = fhcVar.d;
                Optional optional3 = null;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            echoJobService2 = fhcVar.e;
                            obr.k(obj);
                            optional2 = echoJobService2.r;
                            if (optional2 == null) {
                                ogo.h("memorySchedulerOptional");
                            } else {
                                optional3 = optional2;
                            }
                            fanVar = (fan) ogy.e(optional3);
                            if (fanVar != null) {
                                fanVar.a();
                            }
                            return ocn.a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj2 = fhcVar.a;
                    echoJobService = fhcVar.e;
                    obr.k(obj);
                    it = obj2;
                } else {
                    obr.k(obj);
                    d().i();
                    fjk fjkVar = this.e;
                    if (fjkVar == null) {
                        ogo.h("sharesheetManager");
                        fjkVar = null;
                    }
                    fli.a.l().s("cleanStaleSharesheetEvents");
                    lxu lxuVar = fjkVar.m;
                    Instant now = Instant.now();
                    ogo.d(now, "instant(...)");
                    Instant minus = now.minus(fjk.a);
                    ogo.d(minus, "minus(...)");
                    ogl.s(fjkVar.g, null, null, new fjh(fjkVar, minus, null), 3);
                    Set set = this.f;
                    if (set == null) {
                        ogo.h("privacyDelegateSet");
                        set = null;
                    }
                    echoJobService = this;
                    it = set.iterator();
                }
                while (it.hasNext()) {
                    fhcVar.e = echoJobService;
                    fhcVar.a = it;
                    fhcVar.d = 1;
                    if (((ewy) it.next()).i(fhcVar) == oeqVar) {
                        return oeqVar;
                    }
                }
                if (((fka) echoJobService.f().f()).b && ((fka) echoJobService.f().f()).a) {
                    optional = echoJobService.p;
                    if (optional == null) {
                        ogo.h("avatarIngressOptional");
                        optional = null;
                    }
                    optional.isPresent();
                }
                echoJobService2 = echoJobService;
                optional2 = echoJobService2.r;
                if (optional2 == null) {
                }
                fanVar = (fan) ogy.e(optional3);
                if (fanVar != null) {
                }
                return ocn.a;
            }
        }
        fhcVar = new fhc(this, oeiVar);
        Object obj3 = fhcVar.b;
        oeq oeqVar2 = oeq.a;
        i = fhcVar.d;
        Optional optional32 = null;
        if (i == 0) {
        }
        while (it.hasNext()) {
        }
        if (((fka) echoJobService.f().f()).b) {
            optional = echoJobService.p;
            if (optional == null) {
            }
            optional.isPresent();
        }
        echoJobService2 = echoJobService;
        optional2 = echoJobService2.r;
        if (optional2 == null) {
        }
        fanVar = (fan) ogy.e(optional32);
        if (fanVar != null) {
        }
        return ocn.a;
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        ogo.e(jobParameters, "jobParameters");
        b.l().s("EchoJobService onStartJob called");
        okh okhVar = this.l;
        if (okhVar == null) {
            ogo.h("echoCoroutineScope");
            okhVar = null;
        }
        ogl.s(okhVar, null, null, new fhb(this, jobParameters, null), 3);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
