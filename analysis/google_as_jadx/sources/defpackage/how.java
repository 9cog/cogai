package defpackage;
/* compiled from: PG */
/* renamed from: how  reason: default package */
/* loaded from: classes.dex */
final class how implements Runnable {
    final /* synthetic */ hpd a;
    final /* synthetic */ hox b;

    public how(hox hoxVar, hpd hpdVar) {
        this.a = hpdVar;
        this.b = hoxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jhf jhfVar;
        if (((hph) this.a).c) {
            hph hphVar = this.b.a;
            synchronized (hphVar.a) {
                if (hphVar.b) {
                    return;
                }
                hphVar.b = true;
                hphVar.c = true;
                hphVar.f.d(hphVar);
                return;
            }
        }
        try {
            hnj hnjVar = (hnj) this.a.b();
            mns createBuilder = jhe.a.createBuilder();
            String str = hnjVar.a;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar = createBuilder.b;
            jhe jheVar = (jhe) mnzVar;
            str.getClass();
            jheVar.b |= 1;
            jheVar.c = str;
            String str2 = hnjVar.c;
            if (!mnzVar.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar2 = createBuilder.b;
            jhe jheVar2 = (jhe) mnzVar2;
            str2.getClass();
            int i = 4;
            jheVar2.b |= 4;
            jheVar2.e = str2;
            boolean z = hnjVar.f;
            if (!mnzVar2.isMutable()) {
                createBuilder.o();
            }
            mnz mnzVar3 = createBuilder.b;
            jhe jheVar3 = (jhe) mnzVar3;
            jheVar3.b |= 8;
            jheVar3.h = z;
            long j = hnjVar.g;
            if (!mnzVar3.isMutable()) {
                createBuilder.o();
            }
            jhe jheVar4 = (jhe) createBuilder.b;
            jheVar4.b |= 16;
            jheVar4.i = j;
            byte[] bArr = hnjVar.b;
            int i2 = 2;
            if (bArr != null) {
                mmy q = mmy.q(bArr);
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                jhe jheVar5 = (jhe) createBuilder.b;
                jheVar5.b |= 2;
                jheVar5.d = q;
            }
            hnh[] hnhVarArr = hnjVar.d;
            int length = hnhVarArr.length;
            int i3 = 0;
            while (i3 < length) {
                hnh hnhVar = hnhVarArr[i3];
                hnq[] hnqVarArr = hnhVar.b;
                int length2 = hnqVarArr.length;
                int i4 = 0;
                while (i4 < length2) {
                    hnq hnqVar = hnqVarArr[i4];
                    int i5 = hnqVar.g;
                    if (i5 != 1) {
                        if (i5 != i2) {
                            if (i5 != 3) {
                                if (i5 != i) {
                                    if (i5 == 5) {
                                        mns createBuilder2 = jhf.a.createBuilder();
                                        String str3 = hnqVar.a;
                                        if (!createBuilder2.b.isMutable()) {
                                            createBuilder2.o();
                                        }
                                        jhf jhfVar2 = (jhf) createBuilder2.b;
                                        str3.getClass();
                                        jhfVar2.b |= 1;
                                        jhfVar2.e = str3;
                                        if (hnqVar.g == 5) {
                                            byte[] bArr2 = hnqVar.f;
                                            grx.n(bArr2);
                                            mmy q2 = mmy.q(bArr2);
                                            if (!createBuilder2.b.isMutable()) {
                                                createBuilder2.o();
                                            }
                                            jhf jhfVar3 = (jhf) createBuilder2.b;
                                            jhfVar3.c = 5;
                                            jhfVar3.d = q2;
                                            jhfVar = (jhf) createBuilder2.m();
                                        } else {
                                            throw new IllegalArgumentException("Not a bytes type");
                                        }
                                    } else {
                                        throw new IllegalArgumentException(a.ak(i5, "Unrecognized flag type: "));
                                    }
                                } else {
                                    mns createBuilder3 = jhf.a.createBuilder();
                                    String str4 = hnqVar.a;
                                    if (!createBuilder3.b.isMutable()) {
                                        createBuilder3.o();
                                    }
                                    jhf jhfVar4 = (jhf) createBuilder3.b;
                                    str4.getClass();
                                    jhfVar4.b |= 1;
                                    jhfVar4.e = str4;
                                    if (hnqVar.g == 4) {
                                        String str5 = hnqVar.e;
                                        grx.n(str5);
                                        if (!createBuilder3.b.isMutable()) {
                                            createBuilder3.o();
                                        }
                                        jhf jhfVar5 = (jhf) createBuilder3.b;
                                        jhfVar5.c = 4;
                                        jhfVar5.d = str5;
                                        jhfVar = (jhf) createBuilder3.m();
                                    } else {
                                        throw new IllegalArgumentException("Not a String type");
                                    }
                                }
                            } else {
                                mns createBuilder4 = jhf.a.createBuilder();
                                String str6 = hnqVar.a;
                                if (!createBuilder4.b.isMutable()) {
                                    createBuilder4.o();
                                }
                                mnz mnzVar4 = createBuilder4.b;
                                jhf jhfVar6 = (jhf) mnzVar4;
                                str6.getClass();
                                jhfVar6.b |= 1;
                                jhfVar6.e = str6;
                                if (hnqVar.g == 3) {
                                    double d = hnqVar.d;
                                    if (!mnzVar4.isMutable()) {
                                        createBuilder4.o();
                                    }
                                    jhf jhfVar7 = (jhf) createBuilder4.b;
                                    jhfVar7.c = 3;
                                    jhfVar7.d = Double.valueOf(d);
                                    jhfVar = (jhf) createBuilder4.m();
                                } else {
                                    throw new IllegalArgumentException("Not a double type");
                                }
                            }
                        } else {
                            mns createBuilder5 = jhf.a.createBuilder();
                            String str7 = hnqVar.a;
                            if (!createBuilder5.b.isMutable()) {
                                createBuilder5.o();
                            }
                            mnz mnzVar5 = createBuilder5.b;
                            jhf jhfVar8 = (jhf) mnzVar5;
                            str7.getClass();
                            jhfVar8.b |= 1;
                            jhfVar8.e = str7;
                            if (hnqVar.g == 2) {
                                boolean z2 = hnqVar.c;
                                if (!mnzVar5.isMutable()) {
                                    createBuilder5.o();
                                }
                                jhf jhfVar9 = (jhf) createBuilder5.b;
                                jhfVar9.c = 2;
                                jhfVar9.d = Boolean.valueOf(z2);
                                jhfVar = (jhf) createBuilder5.m();
                            } else {
                                throw new IllegalArgumentException("Not a boolean type");
                            }
                        }
                    } else {
                        mns createBuilder6 = jhf.a.createBuilder();
                        String str8 = hnqVar.a;
                        if (!createBuilder6.b.isMutable()) {
                            createBuilder6.o();
                        }
                        mnz mnzVar6 = createBuilder6.b;
                        jhf jhfVar10 = (jhf) mnzVar6;
                        str8.getClass();
                        jhfVar10.b |= 1;
                        jhfVar10.e = str8;
                        if (hnqVar.g == 1) {
                            long j2 = hnqVar.b;
                            if (!mnzVar6.isMutable()) {
                                createBuilder6.o();
                            }
                            jhf jhfVar11 = (jhf) createBuilder6.b;
                            jhfVar11.c = 1;
                            jhfVar11.d = Long.valueOf(j2);
                            jhfVar = (jhf) createBuilder6.m();
                        } else {
                            throw new IllegalArgumentException("Not a long type");
                        }
                    }
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    jhe jheVar6 = (jhe) createBuilder.b;
                    jhfVar.getClass();
                    moo mooVar = jheVar6.f;
                    if (!mooVar.c()) {
                        jheVar6.f = mnz.mutableCopy(mooVar);
                    }
                    jheVar6.f.add(jhfVar);
                    i4++;
                    i2 = 2;
                    i = 4;
                }
                String[] strArr = hnhVar.c;
                if (strArr != null) {
                    for (String str9 : strArr) {
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        jhe jheVar7 = (jhe) createBuilder.b;
                        str9.getClass();
                        moo mooVar2 = jheVar7.g;
                        if (!mooVar2.c()) {
                            jheVar7.g = mnz.mutableCopy(mooVar2);
                        }
                        jheVar7.g.add(str9);
                    }
                }
                i3++;
                i2 = 2;
                i = 4;
            }
            this.b.a.g((jhe) createBuilder.m());
        } catch (hpc e) {
            if (e.getCause() instanceof Exception) {
                this.b.a.f((Exception) e.getCause());
                return;
            }
            this.b.a.f(e);
        } catch (Exception e2) {
            this.b.a.f(e2);
        }
    }
}
