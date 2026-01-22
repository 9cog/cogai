package defpackage;

import java.io.InputStream;
import java.util.concurrent.atomic.AtomicReferenceArray;
/* compiled from: PG */
/* renamed from: njc  reason: default package */
/* loaded from: classes.dex */
public final class njc {
    public final njb a;
    public final String b;
    public final String c;
    public final nja d;
    public final nja e;
    public final boolean f;

    public njc(njb njbVar, String str, nja njaVar, nja njaVar2, boolean z) {
        String substring;
        new AtomicReferenceArray(2);
        a.x(njbVar, "type");
        this.a = njbVar;
        a.x(str, "fullMethodName");
        this.b = str;
        a.x(str, "fullMethodName");
        int lastIndexOf = str.lastIndexOf(47);
        if (lastIndexOf == -1) {
            substring = null;
        } else {
            substring = str.substring(0, lastIndexOf);
        }
        this.c = substring;
        a.x(njaVar, "requestMarshaller");
        this.d = njaVar;
        a.x(njaVar2, "responseMarshaller");
        this.e = njaVar2;
        this.f = z;
    }

    public static niz a() {
        niz nizVar = new niz();
        nizVar.a = null;
        nizVar.b = null;
        return nizVar;
    }

    public static String c(String str, String str2) {
        a.x(str, "fullServiceName");
        a.x(str2, "methodName");
        return str + "/" + str2;
    }

    public final InputStream b(Object obj) {
        return this.d.a(obj);
    }

    public final String toString() {
        kzh aA = hgz.aA(this);
        aA.b("fullMethodName", this.b);
        aA.b("type", this.a);
        aA.g("idempotent", false);
        aA.g("safe", false);
        aA.g("sampledToLocalTracing", this.f);
        aA.b("requestMarshaller", this.d);
        aA.b("responseMarshaller", this.e);
        aA.b("schemaDescriptor", null);
        aA.d();
        return aA.toString();
    }
}
