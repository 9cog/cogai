package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: miw  reason: default package */
/* loaded from: classes.dex */
public final class miw implements Parcelable {
    public static final Parcelable.Creator CREATOR = new miu(0);
    public static final lgy a;
    private final String b;
    private final Uri c;
    private final lgh d;
    private final String e;

    static {
        miv[] values;
        lgu lguVar = new lgu();
        for (miv mivVar : miv.values()) {
            lguVar.h(Integer.valueOf(mivVar.o), mivVar);
        }
        a = lguVar.b();
    }

    public miw(String str, Uri uri, lgh lghVar, String str2) {
        this.b = str;
        this.c = uri;
        this.d = lghVar;
        this.e = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("textclassifier.extras.KgDeeplink.PACKAGE_ID", this.b);
        bundle.putParcelable("textclassifier.extras.KgDeeplink.URI", this.c);
        ArrayList<Integer> arrayList = new ArrayList<>();
        lnr listIterator = ((lgq) this.d).listIterator();
        while (listIterator.hasNext()) {
            arrayList.add(Integer.valueOf(((miv) listIterator.next()).o));
        }
        bundle.putIntegerArrayList("textclassifier.extras.KgDeeplink.ACTIONS", arrayList);
        bundle.putString("textclassifier.extras.KgDeeplink.DISPLAY_LABEL", this.e);
        bundle.writeToParcel(parcel, i);
    }

    public miw(Parcel parcel) {
        Bundle bundle = new Bundle();
        bundle.readFromParcel(parcel);
        this.b = bundle.getString("textclassifier.extras.KgDeeplink.PACKAGE_ID");
        this.c = (Uri) bundle.getParcelable("textclassifier.extras.KgDeeplink.URI");
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("textclassifier.extras.KgDeeplink.ACTIONS");
        int i = lgq.d;
        lgl lglVar = new lgl();
        int size = integerArrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Integer num = integerArrayList.get(i2);
            lgy lgyVar = a;
            if (lgyVar.containsKey(num)) {
                lglVar.h((miv) lgyVar.get(num));
            } else {
                Objects.toString(num);
                throw new IllegalArgumentException("Unknown action value: ".concat(String.valueOf(num)));
            }
        }
        this.d = lglVar.f();
        this.e = bundle.getString("textclassifier.extras.KgDeeplink.DISPLAY_LABEL");
    }
}
