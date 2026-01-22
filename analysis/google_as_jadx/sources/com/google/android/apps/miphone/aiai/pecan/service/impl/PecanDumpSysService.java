package com.google.android.apps.miphone.aiai.pecan.service.impl;

import android.content.Intent;
import android.os.IBinder;
import j$.time.Duration;
import j$.time.Instant;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class PecanDumpSysService extends fzq {
    private static final lph c;
    private static final String d;
    public Set a;
    public lxu b;
    private final fzs e = new fzs();

    static {
        lph lphVar = flt.a;
        ogo.d(lphVar, "people(...)");
        c = lphVar;
        d = "PecanDumpSysService";
    }

    @Override // android.app.Service
    protected final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Iterable iterable;
        ogo.e(fileDescriptor, "fd");
        ogo.e(printWriter, "writer");
        ogo.e(strArr, "args");
        c.l().v("%s: trying to dump", d);
        printWriter.println("Service: ".concat("PecanDumpSysService"));
        Set set = this.a;
        lxu lxuVar = null;
        if (set == null) {
            ogo.h("loggerWrappers");
            set = null;
        }
        lxu lxuVar2 = this.b;
        if (lxuVar2 == null) {
            ogo.h("timeSource");
        } else {
            lxuVar = lxuVar2;
        }
        ogo.e(set, "loggerWrappers");
        ogo.e(lxuVar, "timeSource");
        ArrayList arrayList = new ArrayList();
        lnq it = ((lmy) set).iterator();
        while (it.hasNext()) {
            nzn nznVar = (nzn) it.next();
            Object obj = nznVar.b;
            synchronized (obj) {
                if (((ArrayList) ((out) obj).b).size() > 0) {
                    Object obj2 = ((out) obj).b;
                    List subList = ((ArrayList) obj2).subList(((out) obj).a, Math.min(200, ((ArrayList) obj2).size()));
                    ogo.d(subList, "subList(...)");
                    List subList2 = ((ArrayList) ((out) obj).b).subList(0, ((out) obj).a);
                    ogo.d(subList2, "subList(...)");
                    iterable = obr.am(subList, subList2);
                } else {
                    iterable = odc.a;
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : iterable) {
                Object obj4 = nznVar.a;
                ogo.e(obj4, "ttl");
                ogo.e(lxuVar, "timeSource");
                if (((fzv) obj3).a.plusMillis(((Duration) obj4).toMillis()).isAfter(Instant.now())) {
                    arrayList2.add(obj3);
                }
            }
            obr.aA(arrayList, arrayList2);
        }
        for (fzv fzvVar : obr.ap(arrayList, new fzr())) {
            printWriter.println(fzvVar.toString());
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        ogo.e(intent, "intent");
        return this.e;
    }
}
