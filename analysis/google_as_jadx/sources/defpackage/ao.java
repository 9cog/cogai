package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Objects;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ao  reason: default package */
/* loaded from: classes.dex */
public final class ao implements LayoutInflater.Factory2 {
    final bd a;

    public ao(bd bdVar) {
        this.a = bdVar;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        bn i;
        if (ak.class.getName().equals(str)) {
            return new ak(context, attributeSet, this.a);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                ClassLoader classLoader = context.getClassLoader();
                int i2 = al.a;
                try {
                    if (ac.class.isAssignableFrom(al.a(classLoader, attributeValue))) {
                        int id = view != null ? view.getId() : 0;
                        if (id == -1) {
                            if (resourceId != -1) {
                                id = -1;
                            } else if (string == null) {
                                throw new IllegalArgumentException(a.an(attributeValue, attributeSet, ": Must specify unique android:id, android:tag, or have a parent with an id for "));
                            } else {
                                id = -1;
                                resourceId = -1;
                            }
                        }
                        ac d = resourceId != -1 ? this.a.d(resourceId) : null;
                        if (d == null && string != null) {
                            d = this.a.e(string);
                        }
                        if (d == null && id != -1) {
                            d = this.a.d(id);
                        }
                        if (d == null) {
                            al g = this.a.g();
                            context.getClassLoader();
                            d = g.b(attributeValue);
                            d.u = true;
                            d.E = resourceId != 0 ? resourceId : id;
                            d.F = id;
                            d.G = string;
                            d.v = true;
                            d.A = this.a;
                            bd bdVar = this.a;
                            d.B = bdVar.l;
                            Context context2 = bdVar.l.c;
                            Bundle bundle = d.g;
                            d.an();
                            i = this.a.h(d);
                            if (bd.V(2)) {
                                Objects.toString(d);
                                Integer.toHexString(resourceId);
                            }
                        } else if (!d.v) {
                            d.v = true;
                            d.A = this.a;
                            bd bdVar2 = this.a;
                            d.B = bdVar2.l;
                            Context context3 = bdVar2.l.c;
                            d.an();
                            i = this.a.i(d);
                            if (bd.V(2)) {
                                Objects.toString(d);
                                Integer.toHexString(resourceId);
                            }
                        } else {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        ViewGroup viewGroup = (ViewGroup) view;
                        int i3 = zz.a;
                        ogo.e(d, "fragment");
                        aaa aaaVar = new aaa(d, viewGroup);
                        zz.d(aaaVar);
                        zy b = zz.b(d);
                        if (b.b.contains(zx.DETECT_FRAGMENT_TAG_USAGE) && zz.e(b, d.getClass(), aaaVar.getClass())) {
                            zz.c(b, aaaVar);
                        }
                        d.O = viewGroup;
                        i.d();
                        i.c();
                        View view2 = d.P;
                        if (view2 != null) {
                            if (resourceId != 0) {
                                view2.setId(resourceId);
                            }
                            if (d.P.getTag() == null) {
                                d.P.setTag(string);
                            }
                            d.P.addOnAttachStateChangeListener(new an(this, i));
                            return d.P;
                        }
                        throw new IllegalStateException(a.am(attributeValue, "Fragment ", " did not create a view."));
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
