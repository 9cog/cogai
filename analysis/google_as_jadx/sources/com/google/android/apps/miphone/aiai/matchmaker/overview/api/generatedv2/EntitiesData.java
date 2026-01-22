package com.google.android.apps.miphone.aiai.matchmaker.overview.api.generatedv2;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* loaded from: classes.dex */
public class EntitiesData implements Parcelable {
    public static final Parcelable.Creator CREATOR = new frp();
    private final Map bitmapMap;
    private final fso entities;
    private final Map pendingIntentMap;

    private EntitiesData(fso fsoVar, Map map, Map map2) {
        this.entities = fsoVar;
        this.bitmapMap = map;
        this.pendingIntentMap = map2;
    }

    public static EntitiesData create(fso fsoVar, Map map, Map map2) {
        return new EntitiesData(fsoVar, map, map2);
    }

    public static EntitiesData read(Parcel parcel) {
        fso fsoVar = new fso(parcel.readBundle());
        HashMap hashMap = new HashMap();
        fsr fsrVar = fsoVar.j;
        if (fsrVar != null && fsrVar.b) {
            parcel.readMap(hashMap, Bitmap.class.getClassLoader());
        }
        HashMap hashMap2 = new HashMap();
        fsr fsrVar2 = fsoVar.j;
        if (fsrVar2 != null && fsrVar2.a) {
            parcel.readMap(hashMap2, PendingIntent.class.getClassLoader());
        }
        return create(fsoVar, hashMap, hashMap2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public fso entities() {
        return this.entities;
    }

    public Bitmap getBitmap(String str) {
        return (Bitmap) this.bitmapMap.get(str);
    }

    public Map getBitmapMap() {
        return this.bitmapMap;
    }

    public PendingIntent getPendingIntent(String str) {
        return (PendingIntent) this.pendingIntentMap.get(str);
    }

    public Map getPendingIntentMap() {
        return this.pendingIntentMap;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Iterator it;
        String str;
        Iterator it2;
        ArrayList<? extends Parcelable> arrayList;
        Iterator it3;
        Iterator it4;
        ArrayList<String> arrayList2;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        fso fsoVar = this.entities;
        String str2 = "id";
        bundle2.putString("id", fsoVar.b);
        bundle2.putBoolean("success", fsoVar.c);
        List list = fsoVar.e;
        ArrayList<? extends Parcelable> arrayList3 = null;
        if (list == null) {
            bundle2.putParcelableArrayList("entities", null);
        } else {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(list.size());
            Iterator it5 = fsoVar.e.iterator();
            while (it5.hasNext()) {
                fsp fspVar = (fsp) it5.next();
                if (fspVar == null) {
                    arrayList4.add(arrayList3);
                } else {
                    Bundle bundle3 = new Bundle();
                    bundle3.putString(str2, fspVar.b);
                    List list2 = fspVar.d;
                    if (list2 == null) {
                        bundle3.putParcelableArrayList("actions", arrayList3);
                        it = it5;
                        str = str2;
                    } else {
                        ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>(list2.size());
                        Iterator it6 = fspVar.d.iterator();
                        while (it6.hasNext()) {
                            fsm fsmVar = (fsm) it6.next();
                            if (fsmVar == null) {
                                arrayList5.add(arrayList3);
                            } else {
                                Bundle bundle4 = new Bundle();
                                Iterator it7 = it5;
                                bundle4.putString(str2, fsmVar.b);
                                String str3 = str2;
                                bundle4.putString("displayName", fsmVar.d);
                                fsl fslVar = fsmVar.f;
                                if (fslVar == null) {
                                    it2 = it6;
                                    arrayList = null;
                                    bundle4.putBundle("mainAction", null);
                                } else {
                                    it2 = it6;
                                    arrayList = null;
                                    bundle4.putBundle("mainAction", fslVar.a());
                                }
                                List list3 = fsmVar.h;
                                if (list3 == null) {
                                    bundle4.putParcelableArrayList("alternateActions", arrayList);
                                } else {
                                    ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>(list3.size());
                                    Iterator it8 = fsmVar.h.iterator();
                                    while (it8.hasNext()) {
                                        fsl fslVar2 = (fsl) it8.next();
                                        if (fslVar2 == null) {
                                            it3 = it8;
                                            arrayList6.add(null);
                                        } else {
                                            it3 = it8;
                                            arrayList6.add(fslVar2.a());
                                        }
                                        it8 = it3;
                                    }
                                    bundle4.putParcelableArrayList("alternateActions", arrayList6);
                                }
                                bundle4.putBoolean("isHiddenAction", fsmVar.i);
                                bundle4.putString("opaquePayload", fsmVar.k);
                                arrayList5.add(bundle4);
                                it5 = it7;
                                str2 = str3;
                                it6 = it2;
                                arrayList3 = null;
                            }
                        }
                        it = it5;
                        str = str2;
                        bundle3.putParcelableArrayList("actions", arrayList5);
                    }
                    List list4 = fspVar.f;
                    if (list4 == null) {
                        bundle3.putParcelableArrayList("entitySpans", null);
                    } else {
                        ArrayList<? extends Parcelable> arrayList7 = new ArrayList<>(list4.size());
                        Iterator it9 = fspVar.f.iterator();
                        while (it9.hasNext()) {
                            fsq fsqVar = (fsq) it9.next();
                            if (fsqVar == null) {
                                arrayList7.add(null);
                            } else {
                                Bundle bundle5 = new Bundle();
                                List list5 = fsqVar.b;
                                Iterator it10 = it9;
                                if (list5 == null) {
                                    bundle5.putParcelableArrayList("rects", null);
                                } else {
                                    ArrayList<? extends Parcelable> arrayList8 = new ArrayList<>(list5.size());
                                    Iterator it11 = fsqVar.b.iterator();
                                    while (it11.hasNext()) {
                                        fsn fsnVar = (fsn) it11.next();
                                        if (fsnVar == null) {
                                            it4 = it11;
                                            arrayList8.add(null);
                                        } else {
                                            it4 = it11;
                                            arrayList8.add(fsnVar.a());
                                        }
                                        it11 = it4;
                                    }
                                    bundle5.putParcelableArrayList("rects", arrayList8);
                                }
                                bundle5.putString("selectionId", fsqVar.d);
                                List list6 = fsqVar.f;
                                if (list6 == null) {
                                    bundle5.putIntegerArrayList("rectIndices", null);
                                } else {
                                    bundle5.putIntegerArrayList("rectIndices", new ArrayList<>(list6));
                                }
                                arrayList7.add(bundle5);
                                it9 = it10;
                            }
                        }
                        bundle3.putParcelableArrayList("entitySpans", arrayList7);
                    }
                    bundle3.putString("searchQueryHint", fspVar.h);
                    bundle3.putString("annotationTypeName", fspVar.j);
                    bundle3.putString("annotationSourceName", fspVar.l);
                    bundle3.putString("verticalTypeName", fspVar.n);
                    bundle3.putFloat("annotationScore", fspVar.o);
                    bundle3.putInt("contentGroupIndex", fspVar.p);
                    bundle3.putInt("selectionIndex", fspVar.q);
                    bundle3.putBoolean("isSmartSelection", fspVar.r);
                    bundle3.putInt("suggestedPresentationMode", fspVar.s);
                    bundle3.putInt("numWords", fspVar.t);
                    bundle3.putInt("startIndex", fspVar.u);
                    bundle3.putInt("endIndex", fspVar.v);
                    bundle3.putString("opaquePayload", fspVar.x);
                    int i2 = fspVar.C;
                    if (i2 == 0) {
                        arrayList2 = null;
                        bundle3.putBundle("interactionType", null);
                    } else {
                        arrayList2 = null;
                        bundle3.putBundle("interactionType", doz.az(i2));
                    }
                    bundle3.putBoolean("shouldStartForResult", fspVar.z);
                    List list7 = fspVar.B;
                    if (list7 == null) {
                        bundle3.putStringArrayList("kgCollections", arrayList2);
                    } else {
                        bundle3.putStringArrayList("kgCollections", new ArrayList<>(list7));
                    }
                    arrayList4.add(bundle3);
                    it5 = it;
                    str2 = str;
                    arrayList3 = null;
                }
            }
            bundle2.putParcelableArrayList("entities", arrayList4);
        }
        fsx fsxVar = fsoVar.g;
        if (fsxVar == null) {
            bundle = null;
            bundle2.putBundle("stats", null);
        } else {
            bundle = null;
            bundle2.putBundle("stats", fsxVar.a());
        }
        if (fsoVar.o == null) {
            bundle2.putBundle("debugInfo", bundle);
        } else {
            bundle2.putBundle("debugInfo", new Bundle());
        }
        fsr fsrVar = fsoVar.j;
        if (fsrVar == null) {
            bundle2.putBundle("extrasInfo", bundle);
        } else {
            Bundle bundle6 = new Bundle();
            bundle6.putBoolean("containsPendingIntents", fsrVar.a);
            bundle6.putBoolean("containsBitmaps", fsrVar.b);
            bundle2.putBundle("extrasInfo", bundle6);
        }
        bundle2.putString("opaquePayload", fsoVar.l);
        fsw fswVar = fsoVar.n;
        if (fswVar == null) {
            bundle2.putBundle("setupInfo", null);
        } else {
            bundle2.putBundle("setupInfo", fswVar.a());
        }
        bundle2.writeToParcel(parcel, 0);
        fsr fsrVar2 = this.entities.j;
        if (fsrVar2 != null) {
            if (fsrVar2.b) {
                parcel.writeMap(this.bitmapMap);
            }
            if (this.entities.j.a) {
                parcel.writeMap(this.pendingIntentMap);
            }
        }
    }

    public static EntitiesData create(fso fsoVar) {
        return new EntitiesData(fsoVar, new HashMap(), new HashMap());
    }
}
