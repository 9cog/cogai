package i8;
/* loaded from: classes.dex */
final class y {

    /* renamed from: a  reason: collision with root package name */
    public final Object f9782a;

    /* renamed from: b  reason: collision with root package name */
    public final j f9783b;

    /* renamed from: c  reason: collision with root package name */
    public final y7.l<Throwable, o7.r> f9784c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f9785d;

    /* renamed from: e  reason: collision with root package name */
    public final Throwable f9786e;

    /* JADX WARN: Multi-variable type inference failed */
    public y(Object obj, j jVar, y7.l<? super Throwable, o7.r> lVar, Object obj2, Throwable th) {
        this.f9782a = obj;
        this.f9783b = jVar;
        this.f9784c = lVar;
        this.f9785d = obj2;
        this.f9786e = th;
    }

    public /* synthetic */ y(Object obj, j jVar, y7.l lVar, Object obj2, Throwable th, int i10, kotlin.jvm.internal.g gVar) {
        this(obj, (i10 & 2) != 0 ? null : jVar, (i10 & 4) != 0 ? null : lVar, (i10 & 8) != 0 ? null : obj2, (i10 & 16) != 0 ? null : th);
    }

    public static /* synthetic */ y b(y yVar, Object obj, j jVar, y7.l lVar, Object obj2, Throwable th, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = yVar.f9782a;
        }
        if ((i10 & 2) != 0) {
            jVar = yVar.f9783b;
        }
        j jVar2 = jVar;
        y7.l<Throwable, o7.r> lVar2 = lVar;
        if ((i10 & 4) != 0) {
            lVar2 = yVar.f9784c;
        }
        y7.l lVar3 = lVar2;
        if ((i10 & 8) != 0) {
            obj2 = yVar.f9785d;
        }
        Object obj4 = obj2;
        if ((i10 & 16) != 0) {
            th = yVar.f9786e;
        }
        return yVar.a(obj, jVar2, lVar3, obj4, th);
    }

    public final y a(Object obj, j jVar, y7.l<? super Throwable, o7.r> lVar, Object obj2, Throwable th) {
        return new y(obj, jVar, lVar, obj2, th);
    }

    public final boolean c() {
        return this.f9786e != null;
    }

    public final void d(m<?> mVar, Throwable th) {
        j jVar = this.f9783b;
        if (jVar != null) {
            mVar.m(jVar, th);
        }
        y7.l<Throwable, o7.r> lVar = this.f9784c;
        if (lVar != null) {
            mVar.n(lVar, th);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y) {
            y yVar = (y) obj;
            return kotlin.jvm.internal.k.a(this.f9782a, yVar.f9782a) && kotlin.jvm.internal.k.a(this.f9783b, yVar.f9783b) && kotlin.jvm.internal.k.a(this.f9784c, yVar.f9784c) && kotlin.jvm.internal.k.a(this.f9785d, yVar.f9785d) && kotlin.jvm.internal.k.a(this.f9786e, yVar.f9786e);
        }
        return false;
    }

    public int hashCode() {
        Object obj = this.f9782a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        j jVar = this.f9783b;
        int hashCode2 = (hashCode + (jVar == null ? 0 : jVar.hashCode())) * 31;
        y7.l<Throwable, o7.r> lVar = this.f9784c;
        int hashCode3 = (hashCode2 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        Object obj2 = this.f9785d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f9786e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f9782a + ", cancelHandler=" + this.f9783b + ", onCancellation=" + this.f9784c + ", idempotentResume=" + this.f9785d + ", cancelCause=" + this.f9786e + ')';
    }
}
