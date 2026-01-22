package defpackage;

import android.content.ComponentName;
import android.util.ArrayMap;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: era  reason: default package */
/* loaded from: classes.dex */
final class era {
    public final Map a = new ArrayMap(20);
    public final ArrayList b = new ArrayList(100);
    public long c = 0;
    public bqu d = null;

    public final bqe a(bqu bquVar) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        bqe bqeVar = null;
        for (int i = 0; i < size; i++) {
            bqe bqeVar2 = (bqe) arrayList.get(i);
            if (bquVar.b.equals(bqeVar2.a.b) && (bqeVar == null || bqeVar2.c > bqeVar.c)) {
                bqeVar = bqeVar2;
            }
        }
        return bqeVar;
    }

    public final lgq b() {
        return lgq.j(this.b);
    }

    public final lhz c(final boolean z) {
        return lhz.G((Collection) Collection.EL.stream(this.a.values()).filter(new Predicate() { // from class: eqx
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                eqz eqzVar = (eqz) obj;
                if (z && !eqzVar.b()) {
                    return false;
                }
                return true;
            }
        }).map(new Function() { // from class: eqy
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((eqz) obj).a.b;
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(Collectors.toList()));
    }

    public final String toString() {
        String format;
        String str;
        eqz eqzVar;
        bqd bqdVar;
        StringBuilder sb = new StringBuilder();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss.S", Locale.US);
        bqu bquVar = this.d;
        if (bquVar != null) {
            sb.append(String.format("FocusedActivity: %s\n", bquVar));
        }
        sb.append(String.format("Latency: %d\n", Long.valueOf(this.c)));
        sb.append(String.format("Activities: %d\n", Integer.valueOf(c(false).size())));
        sb.append(String.format("VisibleActivities: %d\n", Integer.valueOf(c(true).size())));
        lnq it = c(false).iterator();
        while (it.hasNext()) {
            ComponentName componentName = (ComponentName) it.next();
            if (componentName == null || (eqzVar = (eqz) this.a.get(componentName)) == null) {
                bqdVar = null;
            } else {
                bqdVar = new bqd(eqzVar.a, eqzVar.b, eqzVar.b(), eqzVar.c, eqzVar.d, eqzVar.e);
            }
            if (bqdVar != null) {
                sb.append(String.format("State: %s => %s Visible: %s Times: %s/%s/%s\n", componentName, bqdVar.a, Boolean.valueOf(bqdVar.b), simpleDateFormat.format(new Date(bqdVar.c)), simpleDateFormat.format(new Date(bqdVar.d)), simpleDateFormat.format(new Date(bqdVar.e))));
            }
        }
        sb.append(String.format("History: %d\n", Integer.valueOf(b().size())));
        lgq b = b();
        int size = b.size();
        int i = 1;
        int i2 = 0;
        while (i2 < size) {
            bqe bqeVar = (bqe) b.get(i2);
            Integer valueOf = Integer.valueOf(i);
            bqu bquVar2 = bqeVar.a;
            String format2 = simpleDateFormat.format(new Date(bqeVar.c));
            long j = bqeVar.d;
            if (j == Long.MAX_VALUE) {
                format = "<RUNNING>";
            } else {
                format = simpleDateFormat.format(new Date(j));
            }
            if (true != bqeVar.b) {
                str = "";
            } else {
                str = " [CAPTURED}";
            }
            sb.append(String.format("Activity: %d = %s (%s/%s)%s\n", valueOf, bquVar2, format2, format, str));
            if (i >= 100) {
                break;
            }
            i2++;
            i++;
        }
        return sb.toString();
    }
}
