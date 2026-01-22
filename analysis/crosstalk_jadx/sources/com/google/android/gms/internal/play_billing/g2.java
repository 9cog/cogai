package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.c2;
import com.google.android.gms.internal.play_billing.g2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public abstract class g2<MessageType extends g2<MessageType, BuilderType>, BuilderType extends c2<MessageType, BuilderType>> extends o0<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected p4 zzc = p4.c();

    private final int A(x3 x3Var) {
        return u3.a().b(getClass()).e(this);
    }

    private static g2 i(g2 g2Var, byte[] bArr, int i10, int i11, s1 s1Var) {
        g2 m10 = g2Var.m();
        try {
            x3 b10 = u3.a().b(m10.getClass());
            b10.i(m10, bArr, 0, i11, new r0(s1Var));
            b10.a(m10);
            return m10;
        } catch (n4 e10) {
            q2 a10 = e10.a();
            a10.f(m10);
            throw a10;
        } catch (q2 e11) {
            e11.f(m10);
            throw e11;
        } catch (IOException e12) {
            if (e12.getCause() instanceof q2) {
                throw ((q2) e12.getCause());
            }
            q2 q2Var = new q2(e12);
            q2Var.f(m10);
            throw q2Var;
        } catch (IndexOutOfBoundsException unused) {
            q2 g10 = q2.g();
            g10.f(m10);
            throw g10;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static g2 l(Class cls) {
        Map map = zzb;
        g2 g2Var = (g2) map.get(cls);
        if (g2Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                g2Var = (g2) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (g2Var == null) {
            g2Var = (g2) ((g2) y4.j(cls)).z(6, null, null);
            if (g2Var == null) {
                throw new IllegalStateException();
            }
            map.put(cls, g2Var);
        }
        return g2Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static g2 n(g2 g2Var, byte[] bArr, s1 s1Var) {
        g2 i10 = i(g2Var, bArr, 0, bArr.length, s1Var);
        if (i10 == null || i10.x()) {
            return i10;
        }
        q2 a10 = new n4(i10).a();
        a10.f(i10);
        throw a10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static l2 o() {
        return h2.o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static n2 p() {
        return v3.m();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static n2 q(n2 n2Var) {
        int size = n2Var.size();
        return n2Var.e(size == 0 ? 10 : size + size);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object r(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Object s(m3 m3Var, String str, Object[] objArr) {
        return new w3(m3Var, str, objArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void v(Class cls, g2 g2Var) {
        g2Var.u();
        zzb.put(cls, g2Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.o0
    public final int a(x3 x3Var) {
        if (y()) {
            int e10 = x3Var.e(this);
            if (e10 >= 0) {
                return e10;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + e10);
        }
        int i10 = this.zzd & Integer.MAX_VALUE;
        if (i10 == Integer.MAX_VALUE) {
            int e11 = x3Var.e(this);
            if (e11 >= 0) {
                this.zzd = (this.zzd & Integer.MIN_VALUE) | e11;
                return e11;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + e11);
        }
        return i10;
    }

    @Override // com.google.android.gms.internal.play_billing.m3
    public final /* synthetic */ l3 c() {
        return (c2) z(5, null, null);
    }

    @Override // com.google.android.gms.internal.play_billing.m3
    public final void d(n1 n1Var) {
        u3.a().b(getClass()).h(this, o1.K(n1Var));
    }

    @Override // com.google.android.gms.internal.play_billing.n3
    public final /* synthetic */ m3 e() {
        return (g2) z(6, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return u3.a().b(getClass()).g(this, (g2) obj);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.m3
    public final int f() {
        int i10;
        if (y()) {
            i10 = A(null);
            if (i10 < 0) {
                throw new IllegalStateException("serialized size must be non-negative, was " + i10);
            }
        } else {
            i10 = this.zzd & Integer.MAX_VALUE;
            if (i10 == Integer.MAX_VALUE) {
                i10 = A(null);
                if (i10 < 0) {
                    throw new IllegalStateException("serialized size must be non-negative, was " + i10);
                }
                this.zzd = (this.zzd & Integer.MIN_VALUE) | i10;
            }
        }
        return i10;
    }

    public final int hashCode() {
        if (y()) {
            return j();
        }
        int i10 = this.zza;
        if (i10 == 0) {
            int j10 = j();
            this.zza = j10;
            return j10;
        }
        return i10;
    }

    final int j() {
        return u3.a().b(getClass()).d(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final c2 k() {
        return (c2) z(5, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final g2 m() {
        return (g2) z(4, null, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void t() {
        u3.a().b(getClass()).a(this);
        u();
    }

    public final String toString() {
        return o3.a(this, super.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void u() {
        this.zzd &= Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void w(int i10) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean x() {
        byte byteValue = ((Byte) z(1, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean c10 = u3.a().b(getClass()).c(this);
        z(2, true != c10 ? null : this, null);
        return c10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean y() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract Object z(int i10, Object obj, Object obj2);
}
