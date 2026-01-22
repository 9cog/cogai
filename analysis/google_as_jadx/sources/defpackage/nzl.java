package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;
/* compiled from: PG */
/* renamed from: nzl  reason: default package */
/* loaded from: classes.dex */
public final class nzl {
    private static nzl b;
    public final Object a;

    public nzl(Object obj) {
        this.a = obj;
    }

    public static int d(mpe mpeVar, Object obj, Object obj2) {
        return mnn.a((mqr) mpeVar.c, 1, obj) + mnn.a((mqr) mpeVar.d, 2, obj2);
    }

    public static void e(mnh mnhVar, mpe mpeVar, Object obj, Object obj2) {
        mnn.g(mnhVar, (mqr) mpeVar.c, 1, obj);
        mnn.g(mnhVar, (mqr) mpeVar.d, 2, obj2);
    }

    public static synchronized nzl f() {
        nzl nzlVar;
        synchronized (nzl.class) {
            if (b == null) {
                b = new nzl((byte[]) null, (byte[]) null);
            }
            nzlVar = b;
        }
        return nzlVar;
    }

    public final void A(byte[] bArr, long j, int i) {
        boolean z;
        File parentFile = ((File) this.a).getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Error creating output directory");
        }
        if (j > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && j != ((File) this.a).length()) {
            throw new IOException("Given offsetBytes does not correspond with existing data: " + j + ", " + ((File) this.a).length());
        }
        FileOutputStream fileOutputStream = new FileOutputStream((File) this.a, z);
        try {
            fileOutputStream.write(bArr, 0, i);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void B(Object obj, int i) {
        try {
            ((Field) this.a).set(obj, Integer.valueOf(i));
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        }
    }

    public final void C(Object obj, Object obj2) {
        try {
            ((Field) this.a).set(obj, obj2);
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        }
    }

    public final long a(long j) {
        return ((AtomicLong) this.a).addAndGet(j);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List, java.lang.Object] */
    public final synchronized List b() {
        return this.a;
    }

    public final synchronized void c() {
    }

    public final void g(int i, boolean z) {
        ((mnh) this.a).l(i, z);
    }

    public final void h(int i, mmy mmyVar) {
        ((mnh) this.a).m(i, mmyVar);
    }

    public final void i(int i, double d) {
        ((mnh) this.a).ai(i, d);
    }

    public final void j(int i, int i2) {
        ((mnh) this.a).s(i, i2);
    }

    public final void k(int i, int i2) {
        ((mnh) this.a).o(i, i2);
    }

    public final void l(int i, long j) {
        ((mnh) this.a).q(i, j);
    }

    public final void m(int i, float f) {
        ((mnh) this.a).ak(i, f);
    }

    public final void n(int i, Object obj, mpz mpzVar) {
        mnh mnhVar = (mnh) this.a;
        mnhVar.A(i, 3);
        mpzVar.m((mpk) obj, mnhVar.f);
        mnhVar.A(i, 4);
    }

    public final void o(int i, int i2) {
        ((mnh) this.a).s(i, i2);
    }

    public final void p(int i, long j) {
        ((mnh) this.a).D(i, j);
    }

    public final void q(int i, Object obj, mpz mpzVar) {
        ((mnh) this.a).u(i, (mpk) obj, mpzVar);
    }

    public final void r(int i, Object obj) {
        boolean z = obj instanceof mmy;
        Object obj2 = this.a;
        if (z) {
            ((mnh) obj2).x(i, (mmy) obj);
            return;
        }
        ((mnh) obj2).w(i, (mpk) obj);
    }

    public final void s(int i, int i2) {
        ((mnh) this.a).o(i, i2);
    }

    public final void t(int i, long j) {
        ((mnh) this.a).q(i, j);
    }

    public final void u(int i, int i2) {
        ((mnh) this.a).an(i, i2);
    }

    public final void v(int i, long j) {
        ((mnh) this.a).ap(i, j);
    }

    public final void w(int i, String str) {
        ((mnh) this.a).y(i, str);
    }

    public final void x(int i, int i2) {
        ((mnh) this.a).B(i, i2);
    }

    public final void y(int i, long j) {
        ((mnh) this.a).D(i, j);
    }

    public final void z() {
        if (!((File) this.a).exists() || ((File) this.a).delete()) {
            return;
        }
        throw new IOException("Failed to delete output file.");
    }

    public nzl(Object obj, byte[] bArr) {
        this.a = obj;
    }

    public nzl(mqr mqrVar, Object obj, mqr mqrVar2, Object obj2) {
        this.a = new mpe(mqrVar, obj, mqrVar2, obj2);
    }

    public nzl(int i, String str) {
        this.a = String.format(Locale.US, "%s_v%d", str, Integer.valueOf(i));
    }

    public nzl(Field field) {
        this.a = field;
        field.setAccessible(true);
    }

    public nzl(byte[] bArr, byte[] bArr2) {
        this.a = Collections.emptyList();
    }

    public nzl(char[] cArr) {
        this.a = new LinkedHashMap();
    }

    public nzl(short[] sArr) {
        this.a = new HashMap();
    }

    public nzl(mnh mnhVar) {
        byte[] bArr = mop.b;
        this.a = mnhVar;
        mnhVar.f = this;
    }

    public nzl(byte[] bArr) {
        this.a = new AtomicLong();
    }

    public nzl() {
        this.a = new ArrayList(20);
    }
}
