package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: oiu  reason: default package */
/* loaded from: classes.dex */
public final class oiu extends ogp implements ofx {
    final /* synthetic */ List a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oiu(List list) {
        super(2);
        this.a = list;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        Object obj3;
        ocb ocbVar;
        Object obj4;
        Object obj5;
        CharSequence charSequence = (CharSequence) obj;
        int intValue = ((Number) obj2).intValue();
        ogo.e(charSequence, "$this$DelimitedRangesSequence");
        List list = this.a;
        if (list.size() == 1) {
            ogo.e(list, "<this>");
            if (list instanceof List) {
                ogo.e(list, "<this>");
                int size = list.size();
                if (size != 0) {
                    if (size == 1) {
                        obj5 = list.get(0);
                    } else {
                        throw new IllegalArgumentException("List has more than one element.");
                    }
                } else {
                    throw new NoSuchElementException("List is empty.");
                }
            } else {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    if (!it.hasNext()) {
                        obj5 = next;
                    } else {
                        throw new IllegalArgumentException("Collection has more than one element.");
                    }
                } else {
                    throw new NoSuchElementException("Collection is empty.");
                }
            }
            String str = (String) obj5;
            int F = ogy.F(charSequence, str, intValue, 4);
            if (F >= 0) {
                ocbVar = new ocb(Integer.valueOf(F), str);
            }
            ocbVar = null;
        } else {
            ohj ohjVar = new ohj(ogl.i(intValue, 0), charSequence.length());
            if (charSequence instanceof String) {
                int i = ohjVar.a;
                int i2 = ohjVar.b;
                int i3 = ohjVar.c;
                if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
                    while (true) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                obj4 = it2.next();
                                String str2 = (String) obj4;
                                if (ogy.m(str2, 0, (String) charSequence, i, str2.length(), false)) {
                                    break;
                                }
                            } else {
                                obj4 = null;
                                break;
                            }
                        }
                        String str3 = (String) obj4;
                        if (str3 != null) {
                            ocbVar = new ocb(Integer.valueOf(i), str3);
                            break;
                        } else if (i == i2) {
                            break;
                        } else {
                            i += i3;
                        }
                    }
                }
                ocbVar = null;
            } else {
                int i4 = ohjVar.a;
                int i5 = ohjVar.b;
                int i6 = ohjVar.c;
                if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                    while (true) {
                        Iterator it3 = list.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                obj3 = it3.next();
                                String str4 = (String) obj3;
                                if (ogy.K(str4, 0, charSequence, i4, str4.length())) {
                                    break;
                                }
                            } else {
                                obj3 = null;
                                break;
                            }
                        }
                        String str5 = (String) obj3;
                        if (str5 != null) {
                            ocbVar = new ocb(Integer.valueOf(i4), str5);
                            break;
                        } else if (i4 == i5) {
                            break;
                        } else {
                            i4 += i6;
                        }
                    }
                }
                ocbVar = null;
            }
        }
        if (ocbVar == null) {
            return null;
        }
        return new ocb(ocbVar.a, Integer.valueOf(((String) ocbVar.b).length()));
    }
}
