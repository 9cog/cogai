package defpackage;

import android.content.res.AssetFileDescriptor;
import com.google.knowledge.cerebra.sense.textclassifier.lib3.ActionsSuggestionsModel;
import com.google.knowledge.cerebra.sense.textclassifier.lib3.AnnotatorModel;
import com.google.knowledge.cerebra.sense.textclassifier.lib3.LangIdModel;
import com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLibImpl;
import java.util.List;
/* compiled from: PG */
/* renamed from: mkm  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class mkm implements kza {
    public final /* synthetic */ TextClassifierLibImpl a;
    private final /* synthetic */ int b;

    public /* synthetic */ mkm(TextClassifierLibImpl textClassifierLibImpl, int i) {
        this.b = i;
        this.a = textClassifierLibImpl;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        LangIdModel langIdModel;
        mhy mhyVar;
        AnnotatorModel annotatorModel;
        int i = this.b;
        ActionsSuggestionsModel actionsSuggestionsModel = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return this.a.h((mkt) obj);
                    }
                    List list = (List) obj;
                    TextClassifierLibImpl textClassifierLibImpl = this.a;
                    textClassifierLibImpl.i.writeLock().lock();
                    textClassifierLibImpl.j.readLock().lock();
                    try {
                        LangIdModel langIdModel2 = textClassifierLibImpl.o;
                        if (langIdModel2 != null && (annotatorModel = textClassifierLibImpl.l) != null) {
                            annotatorModel.b = langIdModel2;
                            annotatorModel.nativeSetLangId(annotatorModel.a, langIdModel2.a);
                        }
                        textClassifierLibImpl.j.readLock().unlock();
                        textClassifierLibImpl.i.writeLock().unlock();
                        return mkn.a;
                    } catch (Throwable th) {
                        textClassifierLibImpl.j.readLock().unlock();
                        textClassifierLibImpl.i.writeLock().unlock();
                        throw th;
                    }
                }
                List list2 = (List) obj;
                TextClassifierLibImpl textClassifierLibImpl2 = this.a;
                try {
                    mjl a = textClassifierLibImpl2.f.e.a();
                    mjl a2 = textClassifierLibImpl2.f.j.a();
                    if (a.a || a2.a) {
                        Object obj2 = a.b;
                        mip mipVar = (mip) a2.b;
                        if (mipVar == null) {
                            mhyVar = null;
                        } else {
                            mns createBuilder = mhy.a.createBuilder();
                            String b = mic.b(mipVar.b());
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            mhy mhyVar2 = (mhy) createBuilder.b;
                            b.getClass();
                            mhyVar2.b = 1 | mhyVar2.b;
                            mhyVar2.c = b;
                            String b2 = mic.b(mipVar.a());
                            if (!createBuilder.b.isMutable()) {
                                createBuilder.o();
                            }
                            mhy mhyVar3 = (mhy) createBuilder.b;
                            b2.getClass();
                            mhyVar3.b = 2 | mhyVar3.b;
                            mhyVar3.d = b2;
                            mhyVar = (mhy) createBuilder.m();
                        }
                        if (obj2 != null) {
                            try {
                                actionsSuggestionsModel = new ActionsSuggestionsModel((AssetFileDescriptor) obj2);
                                if (mhyVar != null) {
                                    if (!actionsSuggestionsModel.nativeInitializeConversationIntentDetection(actionsSuggestionsModel.a, mhyVar.toByteArray())) {
                                        throw new IllegalArgumentException("Couldn't initialize conversation intent detection");
                                    }
                                }
                            } catch (IllegalArgumentException e) {
                                throw new mjk("Could not load actions model from ".concat(obj2.toString()), e);
                            }
                        }
                        textClassifierLibImpl2.m.b(actionsSuggestionsModel);
                        textClassifierLibImpl2.k.writeLock().lock();
                        textClassifierLibImpl2.o();
                        if (actionsSuggestionsModel != null) {
                            int nativeGetVersionWithOffset = ActionsSuggestionsModel.nativeGetVersionWithOffset(((AssetFileDescriptor) obj2).getParcelFileDescriptor().getFd(), ((AssetFileDescriptor) obj2).getStartOffset(), ((AssetFileDescriptor) obj2).getLength());
                            String nativeGetLocalesWithOffset = ActionsSuggestionsModel.nativeGetLocalesWithOffset(((AssetFileDescriptor) obj2).getParcelFileDescriptor().getFd(), ((AssetFileDescriptor) obj2).getStartOffset(), ((AssetFileDescriptor) obj2).getLength());
                            textClassifierLibImpl2.p = actionsSuggestionsModel;
                            textClassifierLibImpl2.u = new nzl(nativeGetVersionWithOffset, nativeGetLocalesWithOffset);
                            Object obj3 = textClassifierLibImpl2.u.a;
                        }
                        textClassifierLibImpl2.k.writeLock().unlock();
                    }
                    a2.close();
                    a.close();
                    return mkn.a;
                } catch (mjk e2) {
                    throw new mjq("Failed to load the native actions model.", e2);
                }
            }
            mkn mknVar = (mkn) obj;
            return this.a;
        }
        Void r11 = (Void) obj;
        TextClassifierLibImpl textClassifierLibImpl3 = this.a;
        try {
            mjl a3 = textClassifierLibImpl3.f.d.a();
            if (a3.a) {
                Object obj4 = a3.b;
                if (obj4 != null) {
                    try {
                        langIdModel = new LangIdModel(((AssetFileDescriptor) obj4).getParcelFileDescriptor().getFd(), ((AssetFileDescriptor) obj4).getStartOffset(), ((AssetFileDescriptor) obj4).getLength());
                    } catch (IllegalArgumentException e3) {
                        throw new mjk("Could not load LangId model from ".concat(obj4.toString()), e3);
                    }
                } else {
                    langIdModel = null;
                }
                textClassifierLibImpl3.m.d(langIdModel);
                textClassifierLibImpl3.j.writeLock().lock();
                if (langIdModel != null) {
                    textClassifierLibImpl3.o = langIdModel;
                    textClassifierLibImpl3.t = new nzl(langIdModel.a(), "*");
                    Object obj5 = textClassifierLibImpl3.t.a;
                } else {
                    textClassifierLibImpl3.o = null;
                    textClassifierLibImpl3.t = null;
                }
                textClassifierLibImpl3.j.writeLock().unlock();
            }
            a3.close();
            return mkn.a;
        } catch (mjk e4) {
            throw new mjq("Failed to load the native LangId.", e4);
        }
    }
}
