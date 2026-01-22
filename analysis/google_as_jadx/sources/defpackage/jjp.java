package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
/* compiled from: PG */
/* renamed from: jjp  reason: default package */
/* loaded from: classes.dex */
public final class jjp {
    public static final AtomicLong a = new AtomicLong();
    public final kzi b;
    public final kzi c;
    public final kzi d;
    public final jje e;
    public final lgy f;
    public final lhz g;
    public final mns h;
    private final long i;

    public jjp() {
        throw null;
    }

    public final jji a() {
        return this.e.a;
    }

    public final jjk b() {
        return this.e.e;
    }

    public final lhz c() {
        return this.e.c();
    }

    public final boolean d() {
        return this.e.c;
    }

    public final boolean e() {
        return this.e.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jjp) {
            jjp jjpVar = (jjp) obj;
            if (this.i == jjpVar.i && this.b.equals(jjpVar.b) && this.c.equals(jjpVar.c) && this.d.equals(jjpVar.d) && this.e.equals(jjpVar.e) && this.h.equals(jjpVar.h) && hie.L(this.f, jjpVar.f) && this.g.equals(jjpVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.i;
        int hashCode = ((((((((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ 2040732332) * 1000003) ^ this.c.hashCode()) * 1000003) ^ 2040732332) * 1000003) ^ 1237) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.h.hashCode();
        return this.g.hashCode() ^ (((hashCode * 1000003) ^ this.f.hashCode()) * 1000003);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(this.e.b);
        sb.append("> (ID:");
        sb.append(this.e.a());
        sb.append(") ");
        sb.append(a().c);
        mxi mxiVar = ((bjj) this.h.b).d;
        if (mxiVar == null) {
            mxiVar = mxi.a;
        }
        char c = 2;
        boolean z = true;
        if ((mxiVar.b & 2) != 0) {
            sb.append(" Status: ");
            mxi mxiVar2 = ((bjj) this.h.b).d;
            if (mxiVar2 == null) {
                mxiVar2 = mxi.a;
            }
            mxh mxhVar = mxiVar2.d;
            if (mxhVar == null) {
                mxhVar = mxh.a;
            }
            if ((mxhVar.b & 2) != 0) {
                mxi mxiVar3 = ((bjj) this.h.b).d;
                if (mxiVar3 == null) {
                    mxiVar3 = mxi.a;
                }
                mxh mxhVar2 = mxiVar3.d;
                if (mxhVar2 == null) {
                    mxhVar2 = mxh.a;
                }
                sb.append(mxhVar2.d);
                sb.append(":");
                mxi mxiVar4 = ((bjj) this.h.b).d;
                if (mxiVar4 == null) {
                    mxiVar4 = mxi.a;
                }
                mxh mxhVar3 = mxiVar4.d;
                if (mxhVar3 == null) {
                    mxhVar3 = mxh.a;
                }
                sb.append(mxhVar3.c);
            } else {
                mxi mxiVar5 = ((bjj) this.h.b).d;
                if (mxiVar5 == null) {
                    mxiVar5 = mxi.a;
                }
                mxh mxhVar4 = mxiVar5.d;
                if (mxhVar4 == null) {
                    mxhVar4 = mxh.a;
                }
                int i = mxhVar4.c;
                if (i != 20) {
                    switch (i) {
                        case 0:
                            c = 1;
                            break;
                        case 1:
                            break;
                        case 2:
                            c = 3;
                            break;
                        case 3:
                            c = 4;
                            break;
                        case 4:
                            c = 5;
                            break;
                        case Barcode.PRODUCT /* 5 */:
                            c = 6;
                            break;
                        case Barcode.SMS /* 6 */:
                            c = 7;
                            break;
                        case Barcode.TEXT /* 7 */:
                            c = '\b';
                            break;
                        case 8:
                            c = '\t';
                            break;
                        case Barcode.WIFI /* 9 */:
                            c = '\n';
                            break;
                        case Barcode.GEO /* 10 */:
                            c = 11;
                            break;
                        case Barcode.CALENDAR_EVENT /* 11 */:
                            c = '\f';
                            break;
                        case Barcode.DRIVER_LICENSE /* 12 */:
                            c = '\r';
                            break;
                        case Barcode.BOARDING_PASS /* 13 */:
                            c = 14;
                            break;
                        case 14:
                            c = 15;
                            break;
                        case 15:
                            c = 16;
                            break;
                        case 16:
                            c = 17;
                            break;
                        default:
                            c = 0;
                            break;
                    }
                } else {
                    c = 21;
                }
                if (c != 0) {
                    if (c != 21) {
                        switch (c) {
                            case 1:
                                str = "OK";
                                break;
                            case 2:
                                str = "CANCELLED";
                                break;
                            case 3:
                                break;
                            case 4:
                                str = "INVALID_ARGUMENT";
                                break;
                            case Barcode.PRODUCT /* 5 */:
                                str = "DEADLINE_EXCEEDED";
                                break;
                            case Barcode.SMS /* 6 */:
                                str = "NOT_FOUND";
                                break;
                            case Barcode.TEXT /* 7 */:
                                str = "ALREADY_EXISTS";
                                break;
                            case '\b':
                                str = "PERMISSION_DENIED";
                                break;
                            case Barcode.WIFI /* 9 */:
                                str = "RESOURCE_EXHAUSTED";
                                break;
                            case Barcode.GEO /* 10 */:
                                str = "FAILED_PRECONDITION";
                                break;
                            case Barcode.CALENDAR_EVENT /* 11 */:
                                str = "ABORTED";
                                break;
                            case Barcode.DRIVER_LICENSE /* 12 */:
                                str = "OUT_OF_RANGE";
                                break;
                            case Barcode.BOARDING_PASS /* 13 */:
                                str = "UNIMPLEMENTED";
                                break;
                            case 14:
                                str = "INTERNAL";
                                break;
                            case 15:
                                str = "UNAVAILABLE";
                                break;
                            case 16:
                                str = "DATA_LOSS";
                                break;
                            case 17:
                                str = "UNAUTHENTICATED";
                                break;
                            default:
                                str = "null";
                                break;
                        }
                    } else {
                        str = "DO_NOT_USE_RESERVED_FOR_FUTURE_EXPANSION_USE_DEFAULT_IN_SWITCH_INSTEAD_";
                    }
                    sb.append(str);
                }
                str = "UNKNOWN";
                sb.append(str);
            }
        }
        sb.append(" Timestamp");
        if (this.c.e()) {
            sb.append(" [Custom]: ");
            sb.append(this.c.b());
        } else {
            sb.append(": ");
            mxi mxiVar6 = ((bjj) this.h.b).d;
            if (mxiVar6 == null) {
                mxiVar6 = mxi.a;
            }
            mqg mqgVar = mxiVar6.c;
            if (mqgVar == null) {
                mqgVar = mqg.a;
            }
            mrc.e(mqgVar);
            sb.append(mgb.ag(mgb.ah(mqgVar.b, 1000000000L), mqgVar.c));
        }
        sb.append("ns. ");
        if (!this.f.isEmpty()) {
            sb.append(", Tags: [");
            lnq it = this.f.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (!z) {
                    sb.append("; ");
                }
                sb.append(str2);
                sb.append(":");
                Set set = (Set) this.f.get(str2);
                if (set == null) {
                    sb.append("<null>");
                } else {
                    new kze(",").f(sb, set);
                }
                z = false;
            }
            sb.append("]");
        }
        sb.append("}");
        return sb.toString();
    }

    public jjp(long j, kzi kziVar, kzi kziVar2, kzi kziVar3, jje jjeVar, mns mnsVar, lgy lgyVar, lhz lhzVar) {
        this.i = j;
        this.b = kziVar;
        this.c = kziVar2;
        this.d = kziVar3;
        this.e = jjeVar;
        this.h = mnsVar;
        this.f = lgyVar;
        this.g = lhzVar;
    }
}
