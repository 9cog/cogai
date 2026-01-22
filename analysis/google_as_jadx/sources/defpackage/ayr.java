package defpackage;

import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: PG */
/* renamed from: ayr  reason: default package */
/* loaded from: classes.dex */
public final class ayr extends ofb implements ofx {
    int a;
    final /* synthetic */ Object b;
    final /* synthetic */ Object c;
    final /* synthetic */ Object d;
    final /* synthetic */ Object e;
    private final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ayr(ConstraintTrackingWorker constraintTrackingWorker, aps apsVar, bdx bdxVar, awp awpVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.f = i;
        this.b = constraintTrackingWorker;
        this.c = apsVar;
        this.d = bdxVar;
        this.e = awpVar;
    }

    @Override // defpackage.ofx
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        if (this.f != 0) {
            return ((ayr) c((okh) obj, (oei) obj2)).b(ocn.a);
        }
        return ((ayr) c((okh) obj, (oei) obj2)).b(ocn.a);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, man] */
    @Override // defpackage.oev
    public final Object b(Object obj) {
        if (this.f != 0) {
            oeq oeqVar = oeq.a;
            int i = this.a;
            obr.k(obj);
            if (i == 0) {
                Object obj2 = this.c;
                Object obj3 = this.d;
                this.a = 1;
                obj = ayx.a((bdx) obj2, (awp) obj3, this);
                if (obj == oeqVar) {
                    return oeqVar;
                }
            }
            ((AtomicInteger) this.b).set(((Number) obj).intValue());
            this.e.cancel(true);
            return ocn.a;
        }
        oeq oeqVar2 = oeq.a;
        if (this.a != 0) {
            obr.k(obj);
        } else {
            obr.k(obj);
            Object obj4 = this.b;
            Object obj5 = this.c;
            Object obj6 = this.d;
            Object obj7 = this.e;
            this.a = 1;
            aps apsVar = (aps) obj5;
            ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) obj4;
            obj = constraintTrackingWorker.h(apsVar, (bdx) obj6, (awp) obj7, this);
            if (obj == oeqVar2) {
                return oeqVar2;
            }
        }
        return obj;
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, man] */
    @Override // defpackage.oev
    public final oei c(Object obj, oei oeiVar) {
        if (this.f != 0) {
            Object obj2 = this.c;
            Object obj3 = this.d;
            return new ayr((bdx) obj2, (awp) obj3, (AtomicInteger) this.b, (man) this.e, oeiVar, 1);
        }
        Object obj4 = this.b;
        Object obj5 = this.c;
        return new ayr((ConstraintTrackingWorker) obj4, (aps) obj5, (bdx) this.d, (awp) this.e, oeiVar, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ayr(bdx bdxVar, awp awpVar, AtomicInteger atomicInteger, man manVar, oei oeiVar, int i) {
        super(2, oeiVar);
        this.f = i;
        this.c = bdxVar;
        this.d = awpVar;
        this.b = atomicInteger;
        this.e = manVar;
    }
}
