package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: ifm  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ifm implements kza {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ ifm(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                Void r11 = (Void) obj;
                                int i2 = ifq.d;
                                return (List) ((AtomicReference) this.a).get();
                            }
                            hvv hvvVar = (hvv) obj;
                            int i3 = ifq.d;
                            ((AtomicReference) this.a).set(hvvVar.d);
                            mns builder = hvvVar.toBuilder();
                            if (!builder.b.isMutable()) {
                                builder.o();
                            }
                            ((hvv) builder.b).d = hvv.emptyProtobufList();
                            return (hvv) builder.m();
                        }
                        Void r112 = (Void) obj;
                        int i4 = ifq.d;
                        return (kzi) ((AtomicReference) this.a).get();
                    }
                    hvv hvvVar2 = (hvv) obj;
                    long j = hfc.j();
                    Long valueOf = Long.valueOf(j);
                    mqg mqgVar = hvvVar2.c;
                    if (mqgVar == null) {
                        mqgVar = mqg.a;
                    }
                    long a = mrc.a(mqgVar);
                    Long valueOf2 = Long.valueOf(a);
                    mns builder2 = hvvVar2.toBuilder();
                    valueOf.getClass();
                    mqg b = mrc.b(j);
                    if (!builder2.b.isMutable()) {
                        builder2.o();
                    }
                    hvv hvvVar3 = (hvv) builder2.b;
                    b.getClass();
                    hvvVar3.c = b;
                    hvvVar3.b |= 1;
                    hvv hvvVar4 = (hvv) builder2.m();
                    if ((hvvVar2.b & 1) != 0) {
                        Object obj2 = this.a;
                        valueOf.getClass();
                        long f = ifq.f(j);
                        valueOf2.getClass();
                        ((AtomicReference) obj2).set(kzi.h(Integer.valueOf(mgb.Y(TimeUnit.MILLISECONDS.toDays(f - ifq.f(a))))));
                    }
                    return hvvVar4;
                }
                hvv hvvVar5 = (hvv) obj;
                hvx hvxVar = hvvVar5.f;
                if (hvxVar == null) {
                    hvxVar = hvx.a;
                }
                if ((hvxVar.b & 1) == 0) {
                    long nextLong = ((ifq) this.a).b.nextLong();
                    mns builder3 = hvvVar5.toBuilder();
                    hvx hvxVar2 = hvvVar5.f;
                    if (hvxVar2 == null) {
                        hvxVar2 = hvx.a;
                    }
                    mns builder4 = hvxVar2.toBuilder();
                    if (!builder4.b.isMutable()) {
                        builder4.o();
                    }
                    hvx hvxVar3 = (hvx) builder4.b;
                    hvxVar3.b = 1 | hvxVar3.b;
                    hvxVar3.c = nextLong;
                    mqg b2 = mrc.b(hfc.j());
                    if (!builder4.b.isMutable()) {
                        builder4.o();
                    }
                    hvx hvxVar4 = (hvx) builder4.b;
                    b2.getClass();
                    hvxVar4.d = b2;
                    hvxVar4.b |= 2;
                    if (!builder3.b.isMutable()) {
                        builder3.o();
                    }
                    hvv hvvVar6 = (hvv) builder3.b;
                    hvx hvxVar5 = (hvx) builder4.m();
                    hvxVar5.getClass();
                    hvvVar6.f = hvxVar5;
                    hvvVar6.b |= 4;
                    return (hvv) builder3.m();
                }
                return hvvVar5;
            }
            hvv hvvVar7 = (hvv) obj;
            int i5 = ifq.d;
            moo mooVar = hvvVar7.d;
            Object obj3 = this.a;
            final hvn hvnVar = (hvn) obj3;
            kzk kzkVar = new kzk() { // from class: ifk
                @Override // defpackage.kzk
                public final boolean a(Object obj4) {
                    hvn hvnVar2 = (hvn) obj4;
                    int i6 = ifq.d;
                    hvn hvnVar3 = hvn.this;
                    hvs hvsVar = hvnVar3.c;
                    if (hvsVar == null) {
                        hvsVar = hvs.a;
                    }
                    hvs hvsVar2 = hvnVar2.c;
                    if (hvsVar2 == null) {
                        hvsVar2 = hvs.a;
                    }
                    if (hvsVar.equals(hvsVar2) && hvnVar3.f == hvnVar2.f && hvnVar3.d == hvnVar2.d) {
                        return true;
                    }
                    return false;
                }
            };
            Iterator<E> it = mooVar.iterator();
            int i6 = 0;
            while (true) {
                if (it.hasNext()) {
                    if (kzkVar.a(it.next())) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = -1;
                    break;
                }
            }
            if (i6 == -1) {
                mns builder5 = hvvVar7.toBuilder();
                if (!builder5.b.isMutable()) {
                    builder5.o();
                }
                hvv hvvVar8 = (hvv) builder5.b;
                obj3.getClass();
                hvvVar8.a();
                hvvVar8.d.add(obj3);
                return (hvv) builder5.m();
            }
            hvn hvnVar2 = (hvn) hvvVar7.d.get(i6);
            mns builder6 = hvnVar2.toBuilder();
            long j2 = hvnVar2.g + hvnVar.g;
            if (!builder6.b.isMutable()) {
                builder6.o();
            }
            mnz mnzVar = builder6.b;
            hvn hvnVar3 = (hvn) mnzVar;
            hvnVar3.b |= 16;
            hvnVar3.g = j2;
            long j3 = hvnVar2.h + hvnVar.h;
            if (!mnzVar.isMutable()) {
                builder6.o();
            }
            hvn hvnVar4 = (hvn) builder6.b;
            hvnVar4.b |= 32;
            hvnVar4.h = j3;
            hvn hvnVar5 = (hvn) builder6.m();
            mns builder7 = hvvVar7.toBuilder();
            if (!builder7.b.isMutable()) {
                builder7.o();
            }
            hvv hvvVar9 = (hvv) builder7.b;
            hvnVar5.getClass();
            hvvVar9.a();
            hvvVar9.d.set(i6, hvnVar5);
            return (hvv) builder7.m();
        }
        Void r113 = (Void) obj;
        int i7 = ifq.d;
        return (kzi) ((AtomicReference) this.a).get();
    }
}
