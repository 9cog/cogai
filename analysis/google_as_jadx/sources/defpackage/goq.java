package defpackage;

import android.os.Bundle;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Locale;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: goq  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class goq implements Function {
    private final /* synthetic */ int a;

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        if (this.a != 0) {
            return Function$CC.$default$andThen(this, function);
        }
        return Function$CC.$default$andThen(this, function);
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        ArrayList parcelableArrayList;
        if (this.a != 0) {
            return ((mfa) ((Optional) obj).get()).name().toLowerCase(Locale.ENGLISH);
        }
        Bundle deepCopy = ((miy) obj).c.deepCopy();
        mit mitVar = new mit();
        mitVar.a = deepCopy.getString("textclassifier.extras.KG_MID");
        mitVar.b = deepCopy.getString("textclassifier.extras.KG_TITLE");
        mitVar.c = (lsf) deepCopy.getSerializable("textclassifier.extras.KG_LAT_LNG");
        mitVar.d = deepCopy.getString("textclassifier.extras.CONTACT_NAME");
        mitVar.e = deepCopy.getString("textclassifier.extras.CONTACT_GIVEN_NAME");
        mitVar.f = deepCopy.getString("textclassifier.extras.CONTACT_FAMILY_NAME");
        mitVar.g = deepCopy.getString("textclassifier.extras.CONTACT_NICKNAME");
        mitVar.h = deepCopy.getString("textclassifier.extras.CONTACT_EMAIL_ADDRESS");
        mitVar.i = deepCopy.getString("textclassifier.extras.CONTACT_PHONE_NUMBER");
        mitVar.j = deepCopy.getString("textclassifier.extras.CONTACT_ACCOUNT_TYPE");
        mitVar.k = deepCopy.getString("textclassifier.extras.CONTACT_ACCOUNT_NAME");
        mitVar.l = deepCopy.getString("textclassifier.extras.CONTACT_ALTERNATE_NAME");
        mitVar.m = deepCopy.getString("textclassifier.extras.CONTACT_ID");
        mitVar.n = deepCopy.getString("textclassifier.extras.APP_NAME");
        mitVar.o = deepCopy.getString("textclassifier.extras.APP_PACKAGE_NAME");
        ArrayList<String> stringArrayList = deepCopy.getStringArrayList("textclassifier.extras.KG_COLLECTION_HRIDS");
        if (stringArrayList != null) {
            int size = stringArrayList.size();
            for (int i = 0; i < size; i++) {
                mitVar.c(stringArrayList.get(i));
            }
        }
        ArrayList parcelableArrayList2 = deepCopy.getParcelableArrayList("textclassifier.extras.KG_DEEPLINKS");
        if (parcelableArrayList2 != null) {
            int size2 = parcelableArrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                mitVar.d((miw) parcelableArrayList2.get(i2));
            }
        }
        if (deepCopy.containsKey("textclassifier.extras.KG_TOPICALITY_SCORE")) {
            mitVar.p = Float.valueOf(deepCopy.getFloat("textclassifier.extras.KG_TOPICALITY_SCORE"));
        }
        if (deepCopy.containsKey("textclassifier.extras.BROADER_USER_INTERESTS") && (parcelableArrayList = deepCopy.getParcelableArrayList("textclassifier.extras.BROADER_USER_INTERESTS")) != null) {
            int size3 = parcelableArrayList.size();
            for (int i3 = 0; i3 < size3; i3++) {
                mitVar.b((mis) parcelableArrayList.get(i3));
            }
        }
        return mitVar.a();
    }

    public final /* synthetic */ Function compose(Function function) {
        if (this.a != 0) {
            return Function$CC.$default$compose(this, function);
        }
        return Function$CC.$default$compose(this, function);
    }
}
