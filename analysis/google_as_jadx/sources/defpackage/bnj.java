package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: PG */
/* renamed from: bnj  reason: default package */
/* loaded from: classes.dex */
public final class bnj implements bmg {
    public static final lph a = flo.a;
    public final hdy b;
    private final bmc c;
    private final AtomicReference d;
    private final bmd e;

    public bnj(hdy hdyVar, bmd bmdVar, bmc bmcVar) {
        int i = lgq.d;
        this.d = new AtomicReference(lmc.a);
        this.b = hdyVar;
        b(hdyVar);
        this.e = bmdVar;
        this.c = bmcVar;
        hdyVar.g(new hel() { // from class: bnh
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                bku bkuVar = (bku) obj;
                bku bkuVar2 = (bku) obj2;
                bnj.b(bnj.this.b);
            }
        });
    }

    public static void b(final hdy hdyVar) {
        hgz.W(new lab() { // from class: bni
            @Override // defpackage.lab
            public final Object a() {
                gof gofVar;
                ((lpe) ((lpe) bnj.a.f()).j("com/google/android/apps/miphone/aiai/actions/ranking/impl/RankerProviderImpl", "buildRankingStrategyByTypeSupplier", 244, "RankerProviderImpl.java")).v("Loading value for flag [%s]", "action_ranking_type_by_entity_type");
                lgq lgqVar = ((bku) hdy.this.f()).e;
                if (lgqVar.isEmpty()) {
                    return lmh.a;
                }
                lgu g = lgy.g(lgqVar.size());
                int size = lgqVar.size();
                for (int i = 0; i < size; i++) {
                    String str = (String) lgqVar.get(i);
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        int i2 = jSONObject.getInt("type");
                        String string = jSONObject.getString("strategy");
                        switch (i2) {
                            case 0:
                                gofVar = gof.ANNOTATION_UNSPECIFIED;
                                break;
                            case 1:
                                gofVar = gof.ADDRESS_ANNOTATION;
                                break;
                            case 2:
                                gofVar = gof.DATE_TIME_ANNOTATION;
                                break;
                            case 3:
                                gofVar = gof.WEBREF_ANNOTATION;
                                break;
                            case 4:
                                gofVar = gof.EMAIL_ANNOTATION;
                                break;
                            case Barcode.PRODUCT /* 5 */:
                                gofVar = gof.PHONE_ANNOTATION;
                                break;
                            case Barcode.SMS /* 6 */:
                                gofVar = gof.WEB_URL_ANNOTATION;
                                break;
                            case Barcode.TEXT /* 7 */:
                                gofVar = gof.FLIGHT_NUMBER_ANNOTATION;
                                break;
                            case 8:
                                gofVar = gof.TEXT_ANNOTATION;
                                break;
                            case Barcode.WIFI /* 9 */:
                                gofVar = gof.IMAGE_ANNOTATION;
                                break;
                            case Barcode.GEO /* 10 */:
                                gofVar = gof.DICTIONARY_ANNOTATION;
                                break;
                            case Barcode.CALENDAR_EVENT /* 11 */:
                            default:
                                gofVar = null;
                                break;
                            case Barcode.DRIVER_LICENSE /* 12 */:
                                gofVar = gof.DATE_ANNOTATION;
                                break;
                            case Barcode.BOARDING_PASS /* 13 */:
                                gofVar = gof.CONVERT_ANNOTATION;
                                break;
                            case 14:
                                gofVar = gof.TRANSLATE_ANNOTATION;
                                break;
                        }
                        if (gofVar == null) {
                            ((lpe) ((lpe) bnj.a.h()).j("com/google/android/apps/miphone/aiai/actions/ranking/impl/RankerProviderImpl", "buildRankingStrategyByTypeSupplier", 258, "RankerProviderImpl.java")).z("Invalid entity type num [%d] specified in flag [%s]", i2, "action_ranking_type_by_entity_type");
                        } else {
                            Map map = bkq.a;
                            bkq n = wq.n(string);
                            if (n == null) {
                                ((lpe) ((lpe) bnj.a.h()).j("com/google/android/apps/miphone/aiai/actions/ranking/impl/RankerProviderImpl", "buildRankingStrategyByTypeSupplier", 265, "RankerProviderImpl.java")).K("Invalid strategy [%s] specified for entity type [%s] in flag [%s]", string, Integer.valueOf(gofVar.o), "action_ranking_type_by_entity_type");
                            } else {
                                g.h(gofVar, n);
                            }
                        }
                    } catch (JSONException e) {
                        ((lpe) ((lpe) ((lpe) bnj.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/actions/ranking/impl/RankerProviderImpl", "buildRankingStrategyByTypeSupplier", 272, "RankerProviderImpl.java")).G("Invalid value for flag [%s]: %s", "action_ranking_type_by_entity_type", str);
                    }
                }
                return g.b();
            }
        });
    }

    private final synchronized void c() {
        this.d.lazySet(lgq.j(this.c.a()));
    }

    @Override // defpackage.bmg
    public final void a() {
        this.e.a();
        c();
    }
}
