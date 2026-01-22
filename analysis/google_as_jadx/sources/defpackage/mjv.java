package defpackage;

import android.util.StatsEvent;
import android.util.StatsLog;
import java.nio.charset.StandardCharsets;
/* compiled from: PG */
/* renamed from: mjv  reason: default package */
/* loaded from: classes.dex */
public final class mjv extends mjb {
    @Override // defpackage.mjb
    public final void a(mhp mhpVar, mhw mhwVar) {
        String str;
        int i;
        String str2 = null;
        int i2 = 0;
        if (mhwVar instanceof mhv) {
            mhv mhvVar = (mhv) mhwVar;
            lgq d = mic.d(mhvVar);
            if (mhpVar != null) {
                str2 = mhpVar.a;
            }
            if (mhvVar.f == 5) {
                String str3 = mhvVar.i;
                int i3 = mhn.a;
                if (str3 != null && str3.startsWith("androidtc|")) {
                    if (mhvVar.b - mhvVar.a > 1) {
                        i = 4;
                    } else {
                        i = 3;
                    }
                    int c = mic.c(mhvVar);
                    int i4 = mhvVar.j;
                    Object e = mic.e(mhvVar.g, 0);
                    int i5 = mhvVar.a;
                    int i6 = mhvVar.b;
                    int i7 = mhvVar.c;
                    int i8 = mhvVar.d;
                    String f = mic.f(mhvVar);
                    StatsEvent.Builder newBuilder = StatsEvent.newBuilder();
                    newBuilder.setAtomId(219);
                    newBuilder.writeString(str2);
                    newBuilder.writeInt(i);
                    newBuilder.writeString((String) mic.h(d, 0));
                    newBuilder.writeInt(c);
                    newBuilder.writeInt(i4);
                    newBuilder.writeString((String) e);
                    newBuilder.writeInt(i5);
                    newBuilder.writeInt(i6);
                    newBuilder.writeInt(i7);
                    newBuilder.writeInt(i8);
                    newBuilder.writeString(f);
                    newBuilder.writeString((String) mic.h(d, 1));
                    newBuilder.usePooledBuffer();
                    StatsLog.write(newBuilder.build());
                }
            }
            i = mhvVar.f;
            int c2 = mic.c(mhvVar);
            int i42 = mhvVar.j;
            Object e2 = mic.e(mhvVar.g, 0);
            int i52 = mhvVar.a;
            int i62 = mhvVar.b;
            int i72 = mhvVar.c;
            int i82 = mhvVar.d;
            String f2 = mic.f(mhvVar);
            StatsEvent.Builder newBuilder2 = StatsEvent.newBuilder();
            newBuilder2.setAtomId(219);
            newBuilder2.writeString(str2);
            newBuilder2.writeInt(i);
            newBuilder2.writeString((String) mic.h(d, 0));
            newBuilder2.writeInt(c2);
            newBuilder2.writeInt(i42);
            newBuilder2.writeString((String) e2);
            newBuilder2.writeInt(i52);
            newBuilder2.writeInt(i62);
            newBuilder2.writeInt(i72);
            newBuilder2.writeInt(i82);
            newBuilder2.writeString(f2);
            newBuilder2.writeString((String) mic.h(d, 1));
            newBuilder2.usePooledBuffer();
            StatsLog.write(newBuilder2.build());
        } else if (mhwVar instanceof mht) {
            mht mhtVar = (mht) mhwVar;
            lgq d2 = mic.d(mhtVar);
            if (mhpVar != null) {
                str2 = mhpVar.a;
            }
            int i9 = mhtVar.f;
            int c3 = mic.c(mhtVar);
            int i10 = mhtVar.j;
            Object e3 = mic.e(mhtVar.g, 0);
            String f3 = mic.f(mhtVar);
            StatsEvent.Builder newBuilder3 = StatsEvent.newBuilder();
            newBuilder3.setAtomId(220);
            newBuilder3.writeString(str2);
            newBuilder3.writeInt(i9);
            newBuilder3.writeString((String) mic.h(d2, 0));
            newBuilder3.writeInt(c3);
            newBuilder3.writeInt(i10);
            newBuilder3.writeString((String) e3);
            newBuilder3.writeInt(0);
            newBuilder3.writeInt(0);
            newBuilder3.writeInt(0);
            newBuilder3.writeLong(0L);
            newBuilder3.writeString(f3);
            newBuilder3.writeString((String) mic.h(d2, 1));
            newBuilder3.usePooledBuffer();
            StatsLog.write(newBuilder3.build());
        } else if (mhwVar instanceof mhr) {
            mhr mhrVar = (mhr) mhwVar;
            String ax = hgz.ax(mhrVar.i);
            lgq a = mhn.a(ax);
            if (mhpVar == null) {
                int i11 = ltd.b;
                hgz.ab(true, "Number of bits must be positive");
                str = ltn.a.a(ax, StandardCharsets.UTF_8).toString();
            } else {
                str = mhpVar.a;
            }
            int i12 = mhrVar.f;
            int c4 = mic.c(mhrVar);
            Object e4 = mic.e(mhrVar.g, 0);
            Object e5 = mic.e(mhrVar.g, 1);
            String[] strArr = mhrVar.g;
            float[] fArr = mhrVar.k;
            Object e6 = mic.e(strArr, 2);
            float g = mic.g(fArr);
            String f4 = mic.f(mhrVar);
            StatsEvent.Builder newBuilder4 = StatsEvent.newBuilder();
            newBuilder4.setAtomId(221);
            newBuilder4.writeString(str);
            newBuilder4.writeInt(i12);
            newBuilder4.writeString((String) mic.h(a, 0));
            newBuilder4.writeInt(c4);
            newBuilder4.writeString((String) e4);
            newBuilder4.writeString((String) e5);
            newBuilder4.writeString((String) e6);
            newBuilder4.writeFloat(g);
            newBuilder4.writeString(f4);
            newBuilder4.writeString((String) mic.h(a, 1));
            newBuilder4.writeString((String) mic.h(a, 2));
            newBuilder4.usePooledBuffer();
            StatsLog.write(newBuilder4.build());
        } else if (mhwVar instanceof mhs) {
            mhs mhsVar = (mhs) mhwVar;
            if (mhpVar != null) {
                str2 = mhpVar.a;
            }
            int i13 = mhsVar.f;
            String str4 = (String) mic.h(mic.d(mhsVar), 0);
            int c5 = mic.c(mhsVar);
            Object e7 = mic.e(mhsVar.g, 0);
            float[] fArr2 = mhsVar.k;
            int[] iArr = mhsVar.m;
            float g2 = mic.g(fArr2);
            if (iArr != null && iArr.length > 0) {
                i2 = iArr[0];
            }
            String f5 = mic.f(mhsVar);
            StatsEvent.Builder newBuilder5 = StatsEvent.newBuilder();
            newBuilder5.setAtomId(222);
            newBuilder5.writeString(str2);
            newBuilder5.writeInt(i13);
            newBuilder5.writeString(str4);
            newBuilder5.writeInt(c5);
            newBuilder5.writeString((String) e7);
            newBuilder5.writeFloat(g2);
            newBuilder5.writeInt(i2);
            newBuilder5.writeString(f5);
            newBuilder5.usePooledBuffer();
            StatsLog.write(newBuilder5.build());
        } else {
            int i14 = mhwVar.e;
            mic.m("Unexpected events, category=" + i14);
        }
    }
}
