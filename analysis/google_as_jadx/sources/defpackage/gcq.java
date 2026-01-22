package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.SystemClock;
/* compiled from: PG */
/* renamed from: gcq  reason: default package */
/* loaded from: classes.dex */
public final class gcq {
    private final int a;
    private final ComponentName b;
    private final long c;
    private final gdc d;
    private long e;
    private frc f;

    private gcq(int i, ComponentName componentName, frc frcVar, long j) {
        this.a = i;
        this.b = componentName;
        this.c = SystemClock.elapsedRealtime();
        this.f = frcVar;
        this.e = j;
        this.d = gdc.UNKNOWN;
    }

    public static synchronized gcq h(int i, ComponentName componentName, frc frcVar, long j, gdc gdcVar) {
        gcq gcqVar;
        synchronized (gcq.class) {
            gcqVar = new gcq(i, componentName, frcVar, j, gdcVar);
        }
        return gcqVar;
    }

    public static synchronized gcq i(int i, ComponentName componentName, frc frcVar, long j) {
        gcq gcqVar;
        synchronized (gcq.class) {
            gcqVar = new gcq(i, componentName, frcVar, j);
        }
        return gcqVar;
    }

    private final synchronized void j(frc frcVar, long j) {
        if (this.f != null && this.e > j) {
            return;
        }
        this.f = frcVar;
        this.e = j;
    }

    public final synchronized void a(int i, String str, String str2, Bundle bundle) {
        if (c() && d(i, str, str2)) {
            this.f.b(bundle);
            this.f = null;
            this.e = -1L;
        }
    }

    public final synchronized void b(int i, String str, String str2, Bundle bundle, gdc gdcVar) {
        if (c() && e(i, str, str2, gdcVar)) {
            this.f.b(bundle);
            this.f = null;
            this.e = -1L;
        }
    }

    public final synchronized boolean c() {
        if (this.f != null) {
            if (this.e >= 0) {
                return true;
            }
        }
        return false;
    }

    public final synchronized boolean d(int i, String str, String str2) {
        if (this.a == i && this.b.getClassName().equals(str2)) {
            if (this.b.getPackageName().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public final synchronized boolean e(int i, String str, String str2, gdc gdcVar) {
        if (this.a == i && this.b.getClassName().equals(str2) && this.b.getPackageName().equals(str)) {
            if (this.d == gdcVar) {
                return true;
            }
        }
        return false;
    }

    public final synchronized boolean f(int i, String str, String str2, frc frcVar, long j) {
        if (SystemClock.elapsedRealtime() - this.c < 100 && d(i, str, str2) && c()) {
            j(frcVar, j);
            return true;
        }
        return false;
    }

    public final synchronized boolean g(int i, String str, String str2, frc frcVar, long j, gdc gdcVar) {
        if (SystemClock.elapsedRealtime() - this.c < 100 && e(i, str, str2, gdcVar) && c()) {
            j(frcVar, j);
            return true;
        }
        return false;
    }

    private gcq(int i, ComponentName componentName, frc frcVar, long j, gdc gdcVar) {
        this.a = i;
        this.b = componentName;
        this.c = SystemClock.elapsedRealtime();
        this.f = frcVar;
        this.e = j;
        this.d = gdcVar;
    }
}
