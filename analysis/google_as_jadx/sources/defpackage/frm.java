package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* compiled from: PG */
/* renamed from: frm  reason: default package */
/* loaded from: classes.dex */
public final class frm {
    public boolean a;
    public String b;
    public long c;
    public boolean d;
    public List e;
    public boolean f;
    public fsx g;
    public boolean h;
    public boolean i;
    public String j;
    public boolean k;
    public fsw l;
    public boolean m;
    public String n;
    public doz o;

    public frm() {
    }

    public final Bundle a() {
        String str;
        Iterator it;
        String str2;
        String str3;
        Iterator it2;
        String str4;
        String str5;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = new Bundle();
        String str6 = "id";
        bundle3.putString("id", this.b);
        bundle3.putLong("screenSessionId", this.c);
        List list = this.e;
        String str7 = "opaquePayload";
        ArrayList<Integer> arrayList = null;
        if (list == null) {
            bundle3.putParcelableArrayList("contentGroups", null);
            str = "opaquePayload";
        } else {
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(list.size());
            Iterator it3 = this.e.iterator();
            while (it3.hasNext()) {
                frl frlVar = (frl) it3.next();
                if (frlVar == null) {
                    arrayList2.add(arrayList);
                } else {
                    Bundle bundle4 = new Bundle();
                    List list2 = frlVar.b;
                    if (list2 == null) {
                        bundle4.putParcelableArrayList("contentRects", arrayList);
                    } else {
                        ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(list2.size());
                        for (fsn fsnVar : frlVar.b) {
                            if (fsnVar == null) {
                                arrayList3.add(arrayList);
                            } else {
                                arrayList3.add(fsnVar.a());
                            }
                        }
                        bundle4.putParcelableArrayList("contentRects", arrayList3);
                    }
                    List list3 = frlVar.d;
                    if (list3 == null) {
                        bundle4.putParcelableArrayList("selections", arrayList);
                        it = it3;
                    } else {
                        ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(list3.size());
                        for (fro froVar : frlVar.d) {
                            if (froVar == null) {
                                arrayList4.add(arrayList);
                            } else {
                                Bundle bundle5 = new Bundle();
                                List list4 = froVar.b;
                                Iterator it4 = it3;
                                if (list4 == null) {
                                    bundle5.putIntegerArrayList("rectIndices", arrayList);
                                } else {
                                    bundle5.putIntegerArrayList("rectIndices", new ArrayList<>(list4));
                                }
                                bundle5.putString(str6, froVar.d);
                                bundle5.putBoolean("isSmartSelection", froVar.e);
                                bundle5.putInt("suggestedPresentationMode", froVar.f);
                                bundle5.putString(str7, froVar.h);
                                int i = froVar.k;
                                if (i == 0) {
                                    bundle5.putBundle("interactionType", null);
                                } else {
                                    bundle5.putBundle("interactionType", doz.az(i));
                                }
                                bundle5.putInt("contentGroupIndex", froVar.j);
                                arrayList4.add(bundle5);
                                it3 = it4;
                                arrayList = null;
                            }
                        }
                        it = it3;
                        bundle4.putParcelableArrayList("selections", arrayList4);
                    }
                    bundle4.putString("text", frlVar.f);
                    bundle4.putInt("numLines", frlVar.g);
                    List list5 = frlVar.i;
                    if (list5 == null) {
                        bundle4.putParcelableArrayList("searchSuggestions", null);
                        str2 = str6;
                        str3 = str7;
                    } else {
                        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>(list5.size());
                        Iterator it5 = frlVar.i.iterator();
                        while (it5.hasNext()) {
                            frn frnVar = (frn) it5.next();
                            if (frnVar == null) {
                                arrayList5.add(null);
                            } else {
                                Bundle bundle6 = new Bundle();
                                fss fssVar = frnVar.e;
                                if (fssVar == null) {
                                    bundle6.putBundle("appActionSuggestion", null);
                                    it2 = it5;
                                } else {
                                    Bundle bundle7 = new Bundle();
                                    it2 = it5;
                                    bundle7.putString("displayText", fssVar.b);
                                    bundle7.putString("subtitle", fssVar.d);
                                    bundle6.putBundle("appActionSuggestion", bundle7);
                                }
                                fsw fswVar = frnVar.f;
                                if (fswVar == null) {
                                    bundle6.putBundle("appIcon", null);
                                    str4 = str6;
                                    str5 = str7;
                                    bundle = null;
                                } else {
                                    Bundle bundle8 = new Bundle();
                                    bundle8.putString("iconUri", (String) fswVar.f);
                                    Object obj = fswVar.e;
                                    if (obj == null) {
                                        str4 = str6;
                                        bundle8.putBundle("appPackage", null);
                                        str5 = str7;
                                    } else {
                                        str4 = str6;
                                        Bundle bundle9 = new Bundle();
                                        str5 = str7;
                                        bundle9.putString("packageName", (String) ((mjc) obj).b);
                                        bundle8.putBundle("appPackage", bundle9);
                                    }
                                    int i2 = fswVar.d;
                                    if (i2 == 0) {
                                        bundle = null;
                                        bundle8.putBundle("appIconType", null);
                                    } else {
                                        bundle = null;
                                        bundle8.putBundle("appIconType", fss.a(i2));
                                    }
                                    bundle6.putBundle("appIcon", bundle8);
                                }
                                mjc mjcVar = frnVar.g;
                                if (mjcVar == null) {
                                    bundle6.putBundle("executionInfo", bundle);
                                } else {
                                    Bundle bundle10 = new Bundle();
                                    bundle10.putString("deeplinkUri", (String) mjcVar.b);
                                    bundle6.putBundle("executionInfo", bundle10);
                                }
                                bundle6.putFloat("confScore", frnVar.d);
                                arrayList5.add(bundle6);
                                it5 = it2;
                                str6 = str4;
                                str7 = str5;
                            }
                        }
                        str2 = str6;
                        str3 = str7;
                        bundle4.putParcelableArrayList("searchSuggestions", arrayList5);
                    }
                    arrayList2.add(bundle4);
                    it3 = it;
                    str6 = str2;
                    str7 = str3;
                    arrayList = null;
                }
            }
            str = str7;
            bundle3.putParcelableArrayList("contentGroups", arrayList2);
        }
        fsx fsxVar = this.g;
        if (fsxVar == null) {
            bundle2 = null;
            bundle3.putBundle("stats", null);
        } else {
            bundle2 = null;
            bundle3.putBundle("stats", fsxVar.a());
        }
        if (this.o == null) {
            bundle3.putBundle("debugInfo", bundle2);
        } else {
            bundle3.putBundle("debugInfo", new Bundle());
        }
        bundle3.putString(str, this.j);
        fsw fswVar2 = this.l;
        if (fswVar2 == null) {
            bundle3.putBundle("setupInfo", bundle2);
        } else {
            bundle3.putBundle("setupInfo", fswVar2.a());
        }
        bundle3.putString("contentUri", this.n);
        return bundle3;
    }

    public final void b(List list) {
        this.e = list;
        this.d = true;
    }

    public final void c(String str) {
        boolean z;
        this.b = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
    }

    public final void d(String str) {
        boolean z;
        this.j = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
    }

    public final void e(fsx fsxVar) {
        this.g = fsxVar;
        this.f = true;
    }

    public final void f(doz dozVar) {
        this.o = dozVar;
        this.h = true;
    }

    public frm(Bundle bundle) {
        if (bundle.containsKey("id")) {
            this.a = true;
            this.b = bundle.getString("id");
        } else {
            this.a = false;
        }
        if (bundle.containsKey("screenSessionId")) {
            this.c = bundle.getLong("screenSessionId");
        }
        if (bundle.containsKey("contentGroups")) {
            this.d = true;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("contentGroups");
            if (parcelableArrayList == null) {
                this.e = null;
            } else {
                this.e = new ArrayList(parcelableArrayList.size());
                int size = parcelableArrayList.size();
                for (int i = 0; i < size; i++) {
                    Bundle bundle2 = (Bundle) parcelableArrayList.get(i);
                    if (bundle2 == null) {
                        this.e.add(null);
                    } else {
                        this.e.add(new frl(bundle2));
                    }
                }
            }
        } else {
            this.d = false;
        }
        if (bundle.containsKey("stats")) {
            this.f = true;
            Bundle bundle3 = bundle.getBundle("stats");
            if (bundle3 == null) {
                this.g = null;
            } else {
                this.g = new fsx(bundle3);
            }
        } else {
            this.f = false;
        }
        if (bundle.containsKey("debugInfo")) {
            this.h = true;
            if (bundle.getBundle("debugInfo") == null) {
                this.o = null;
            } else {
                this.o = new doz();
            }
        } else {
            this.h = false;
        }
        if (bundle.containsKey("opaquePayload")) {
            this.i = true;
            this.j = bundle.getString("opaquePayload");
        } else {
            this.i = false;
        }
        if (bundle.containsKey("setupInfo")) {
            this.k = true;
            Bundle bundle4 = bundle.getBundle("setupInfo");
            if (bundle4 == null) {
                this.l = null;
            } else {
                this.l = new fsw(bundle4);
            }
        } else {
            this.k = false;
        }
        if (!bundle.containsKey("contentUri")) {
            this.m = false;
            return;
        }
        this.m = true;
        this.n = bundle.getString("contentUri");
    }
}
