package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: mnx  reason: default package */
/* loaded from: classes.dex */
public final class mnx extends mic {
    final mpk a;
    public final Object b;
    public final mpk c;
    public final mnw d;

    public mnx(mpk mpkVar, Object obj, mpk mpkVar2, mnw mnwVar) {
        super(null);
        if (mpkVar != null) {
            if (mnwVar.b == mqr.MESSAGE && mpkVar2 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.a = mpkVar;
            this.b = obj;
            this.c = mpkVar2;
            this.d = mnwVar;
            return;
        }
        throw new IllegalArgumentException("Null containingTypeDefaultInstance");
    }

    public final mqr ad() {
        return this.d.b;
    }

    public final Object ae(Object obj) {
        mnw mnwVar = this.d;
        if (mnwVar.c) {
            if (mnwVar.a() == mqs.ENUM) {
                mpu mpuVar = new mpu(mpu.a, 0, true);
                List<Object> list = (List) obj;
                mpuVar.e(list.size());
                for (Object obj2 : list) {
                    mpuVar.add(af(obj2));
                }
                mpuVar.b();
                return mpuVar;
            }
            return obj;
        }
        return af(obj);
    }

    final Object af(Object obj) {
        if (this.d.a() == mqs.ENUM) {
            return mso.b(((Integer) obj).intValue());
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object ag(Object obj) {
        if (this.d.a() == mqs.ENUM) {
            return Integer.valueOf(((mob) obj).a());
        }
        return obj;
    }

    public final boolean ah() {
        return this.d.c;
    }
}
