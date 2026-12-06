package X;

import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: renamed from: X.NCl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6362NCl implements Sen {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;
    public final String A04;

    public C6362NCl(ImageAspectRatio imageAspectRatio, String str, String str2, String str3, Sen sen, int i) {
        this.$t = i;
        this.A01 = sen;
        this.A03 = str;
        this.A00 = imageAspectRatio;
        this.A02 = str2;
        this.A04 = str3;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:120:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:127:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:139:0x01c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x01da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Code duplicated, block: B:29:0x0060  */
    /* JADX WARN: Code duplicated, block: B:43:0x009a  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00be  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ea A[PHI: r6 r7
      0x00ea: PHI (r6v5 com.google.common.collect.ImmutableList) = (r6v4 com.google.common.collect.ImmutableList), (r6v10 com.google.common.collect.ImmutableList) binds: [B:60:0x00e7, B:42:0x0098] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r7v2 X.NaJ) = (r7v1 X.NaJ), (r7v7 X.NaJ) binds: [B:60:0x00e7, B:42:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ee A[PHI: r6 r7 r15
      0x00ee: PHI (r6v6 com.google.common.collect.ImmutableList) = 
      (r6v5 com.google.common.collect.ImmutableList)
      (r6v9 com.google.common.collect.ImmutableList)
      (r6v9 com.google.common.collect.ImmutableList)
     binds: [B:63:0x00eb, B:45:0x00a2, B:47:0x00a8] A[DONT_GENERATE, DONT_INLINE]
      0x00ee: PHI (r7v3 X.NaJ) = (r7v2 X.NaJ), (r7v6 X.NaJ), (r7v6 X.NaJ) binds: [B:63:0x00eb, B:45:0x00a2, B:47:0x00a8] A[DONT_GENERATE, DONT_INLINE]
      0x00ee: PHI (r15v1 java.lang.String) = (r15v0 java.lang.String), (r15v3 java.lang.String), (r15v3 java.lang.String) binds: [B:63:0x00eb, B:45:0x00a2, B:47:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:83:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x011e  */
    /* JADX WARN: Code duplicated, block: B:90:0x012e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x012f A[PHI: r1 r2 r3 r4
      0x012f: PHI (r1v6 X.Sen) = (r1v2 X.Sen), (r1v12 X.Sen) binds: [B:151:0x012f, B:84:0x011c] A[DONT_GENERATE, DONT_INLINE]
      0x012f: PHI (r2v5 X.1HI) = (r2v0 X.1HI), (r2v10 X.1HI) binds: [B:151:0x012f, B:84:0x011c] A[DONT_GENERATE, DONT_INLINE]
      0x012f: PHI (r3v6 X.NGb) = (r3v1 X.NGb), (r3v11 X.NGb) binds: [B:151:0x012f, B:84:0x011c] A[DONT_GENERATE, DONT_INLINE]
      0x012f: PHI (r4v10 java.util.ArrayList) = (r4v8 java.util.ArrayList), (r4v20 java.util.ArrayList) binds: [B:151:0x012f, B:84:0x011c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x0134 A[PHI: r1 r2 r3 r7
      0x0134: PHI (r1v5 X.Sen) = (r1v2 X.Sen), (r1v12 X.Sen) binds: [B:70:0x00fb, B:83:0x011a] A[DONT_GENERATE, DONT_INLINE]
      0x0134: PHI (r2v4 X.1HI) = (r2v0 X.1HI), (r2v10 X.1HI) binds: [B:70:0x00fb, B:83:0x011a] A[DONT_GENERATE, DONT_INLINE]
      0x0134: PHI (r3v5 X.NGb) = (r3v1 X.NGb), (r3v11 X.NGb) binds: [B:70:0x00fb, B:83:0x011a] A[DONT_GENERATE, DONT_INLINE]
      0x0134: PHI (r7v10 X.NaJ) = (r7v4 X.NaJ), (r7v13 X.NaJ) binds: [B:70:0x00fb, B:83:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x013d A[PHI: r1 r2 r3 r7
      0x013d: PHI (r1v4 X.Sen) = (r1v2 X.Sen), (r1v12 X.Sen) binds: [B:69:0x00f9, B:82:0x0118] A[DONT_GENERATE, DONT_INLINE]
      0x013d: PHI (r2v3 X.1HI) = (r2v0 X.1HI), (r2v10 X.1HI) binds: [B:69:0x00f9, B:82:0x0118] A[DONT_GENERATE, DONT_INLINE]
      0x013d: PHI (r3v4 X.NGb) = (r3v1 X.NGb), (r3v11 X.NGb) binds: [B:69:0x00f9, B:82:0x0118] A[DONT_GENERATE, DONT_INLINE]
      0x013d: PHI (r7v9 X.NaJ) = (r7v4 X.NaJ), (r7v13 X.NaJ) binds: [B:69:0x00f9, B:82:0x0118] A[DONT_GENERATE, DONT_INLINE]] */
    public final Object emit(Object obj, 5Bx r21) throws 0Up {
        NGb nGb;
        Object obj2;
        1HI r2;
        Sen sen;
        Object objA04;
        String strDQv;
        ImmutableList immutableListCu4;
        InterfaceC6928NaJ interfaceC6928NaJAFz;
        String strDLA;
        String id;
        gcC gccBdu;
        boolean zAyz;
        ArrayList arrayListA0z;
        Iterator it;
        InterfaceC6815NWk interfaceC6815NWkAG0;
        ImagineGeneratedMedia imagineGeneratedMediaA05;
        InterfaceC6927NaI interfaceC6927NaIDcp;
        NWR nwrDQN;
        InterfaceC6927NaI interfaceC6927NaIDcp2;
        InterfaceC6927NaI interfaceC6927NaIDcp3;
        InterfaceC6881NYy interfaceC6881NYy;
        M4F m4fA0e;
        NWV nwvDcq;
        ImmutableList immutableListBZF;
        NWU nwu;
        NZ0 nz0CQE;
        AbstractCollection abstractCollectionCu4;
        Iterator it2;
        gcC gccBdu2;
        InterfaceC6815NWk interfaceC6815NWkAG1;
        ImagineGeneratedMedia imagineGeneratedMediaA06;
        if (this.$t != 0) {
            if (r21 instanceof NGb) {
                nGb = (NGb) r21;
                if (nGb.$t == 20) {
                    int i = nGb.A01;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        nGb.A01 = i - Integer.MIN_VALUE;
                    } else {
                        nGb = new NGb(this, r21, 20);
                    }
                } else {
                    nGb = new NGb(this, r21, 20);
                }
            } else {
                nGb = new NGb(this, r21, 20);
            }
            obj2 = nGb.A05;
            r2 = 1HI.A02;
            int i2 = nGb.A01;
            if (i2 != 0) {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(obj2);
            } else {
                04M.A01(obj2);
                sen = (Sen) this.A01;
                8Jm r6 = (afs) obj;
                if (r6 instanceof 8Jm) {
                    63B r0 = (63B) r6.A00;
                    NWW nww = (NWW) r0.Cue();
                    69y r1 = r0.DCF();
                    strDQv = null;
                    Boolean boolValueOf = r1 != null ? Boolean.valueOf(r1.isFinal()) : null;
                    if (nww == null || (nwvDcq = nww.Dcq()) == null || (immutableListBZF = nwvDcq.BZF()) == null || (nwu = (NWU) QJb.A10(immutableListBZF)) == null || (nz0CQE = nwu.CQE()) == null) {
                        abstractCollectionCu4 = null;
                    } else {
                        abstractCollectionCu4 = nz0CQE.Cu4();
                        if (abstractCollectionCu4 != null) {
                            Iterator it3 = abstractCollectionCu4.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    InterfaceC6882NYz interfaceC6882NYz = (InterfaceC6882NYz) it3.next();
                                    if (interfaceC6882NYz == null || (interfaceC6928NaJAFz = interfaceC6882NYz.AFz()) == null) {
                                    }
                                }
                                arrayListA0z = 001.A0z();
                                it2 = abstractCollectionCu4.iterator();
                                while (it2.hasNext()) {
                                    interfaceC6815NWkAG1 = ((InterfaceC6882NYz) it2.next()).AG0();
                                    if (interfaceC6815NWkAG1 != null) {
                                        imagineGeneratedMediaA06 = AbstractC5342Mmm.A05(null, interfaceC6815NWkAG1, (ImageAspectRatio) this.A00, boolValueOf, this.A03, this.A02, null, null, this.A04, null);
                                        if (imagineGeneratedMediaA06 != null) {
                                            arrayListA0z.add(imagineGeneratedMediaA06);
                                        }
                                    }
                                }
                                if (interfaceC6928NaJAFz != null) {
                                    gccBdu2 = interfaceC6928NaJAFz.Bdu();
                                }
                                if (gccBdu2 != gcC.A02) {
                                    if (interfaceC6928NaJAFz == null) {
                                        strDQv = interfaceC6928NaJAFz.DQv();
                                        zAyz = interfaceC6928NaJAFz.Ayz();
                                    } else if (arrayListA0z == null) {
                                        zAyz = true;
                                    } else {
                                        m4fA0e = AbstractC1600L6t.A0e(arrayListA0z);
                                    }
                                    objA04 = new ImagineError.Unknown(strDQv, zAyz);
                                } else {
                                    objA04 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
                                }
                                m4fA0e = M4F.A00(objA04);
                            }
                        }
                        gccBdu2 = null;
                        if (gccBdu2 != gcC.A02) {
                            if (interfaceC6928NaJAFz == null) {
                                strDQv = interfaceC6928NaJAFz.DQv();
                                zAyz = interfaceC6928NaJAFz.Ayz();
                            } else if (arrayListA0z == null) {
                                zAyz = true;
                            } else {
                                m4fA0e = AbstractC1600L6t.A0e(arrayListA0z);
                            }
                            objA04 = new ImagineError.Unknown(strDQv, zAyz);
                        } else {
                            objA04 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
                        }
                        m4fA0e = M4F.A00(objA04);
                    }
                    interfaceC6928NaJAFz = null;
                    if (abstractCollectionCu4 == null) {
                        arrayListA0z = null;
                    } else {
                        arrayListA0z = 001.A0z();
                        it2 = abstractCollectionCu4.iterator();
                        while (it2.hasNext()) {
                            interfaceC6815NWkAG1 = ((InterfaceC6882NYz) it2.next()).AG0();
                            if (interfaceC6815NWkAG1 != null) {
                                imagineGeneratedMediaA06 = AbstractC5342Mmm.A05(null, interfaceC6815NWkAG1, (ImageAspectRatio) this.A00, boolValueOf, this.A03, this.A02, null, null, this.A04, null);
                                if (imagineGeneratedMediaA06 != null) {
                                    arrayListA0z.add(imagineGeneratedMediaA06);
                                }
                            }
                        }
                        if (interfaceC6928NaJAFz != null) {
                            gccBdu2 = interfaceC6928NaJAFz.Bdu();
                        }
                        if (gccBdu2 != gcC.A02) {
                            if (interfaceC6928NaJAFz == null) {
                                strDQv = interfaceC6928NaJAFz.DQv();
                                zAyz = interfaceC6928NaJAFz.Ayz();
                            } else if (arrayListA0z == null) {
                                zAyz = true;
                            } else {
                                m4fA0e = AbstractC1600L6t.A0e(arrayListA0z);
                            }
                            objA04 = new ImagineError.Unknown(strDQv, zAyz);
                        } else {
                            objA04 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
                        }
                        m4fA0e = M4F.A00(objA04);
                    }
                    gccBdu2 = null;
                    if (gccBdu2 != gcC.A02) {
                        if (interfaceC6928NaJAFz == null) {
                            strDQv = interfaceC6928NaJAFz.DQv();
                            zAyz = interfaceC6928NaJAFz.Ayz();
                        } else if (arrayListA0z == null) {
                            zAyz = true;
                        } else {
                            m4fA0e = AbstractC1600L6t.A0e(arrayListA0z);
                        }
                        objA04 = new ImagineError.Unknown(strDQv, zAyz);
                    } else {
                        objA04 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
                    }
                    m4fA0e = M4F.A00(objA04);
                } else {
                    if (!(r6 instanceof M4F)) {
                        throw 18k.A1A();
                    }
                    m4fA0e = M4F.A00(AbstractC5342Mmm.A04((MJA) ((M4F) r6).A00));
                }
                if (NGb.A00(m4fA0e, nGb, sen) == r2) {
                    return r2;
                }
            }
        } else {
            if (r21 instanceof NGb) {
                nGb = (NGb) r21;
                if (nGb.$t == 19) {
                    int i3 = nGb.A01;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        nGb.A01 = i3 - Integer.MIN_VALUE;
                    } else {
                        nGb = new NGb(this, r21, 19);
                    }
                } else {
                    nGb = new NGb(this, r21, 19);
                }
            } else {
                nGb = new NGb(this, r21, 19);
            }
            obj2 = nGb.A05;
            r2 = 1HI.A02;
            int i4 = nGb.A01;
            if (i4 != 0) {
                if (i4 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(obj2);
            } else {
                04M.A01(obj2);
                sen = (Sen) this.A01;
                afs afsVar = (afs) obj;
                if (afsVar instanceof 8Jm) {
                    NWS nws = (NWS) HqD.A0n(afsVar);
                    strDQv = null;
                    if (nws == null || (interfaceC6927NaIDcp3 = nws.Dcp()) == null) {
                        immutableListCu4 = null;
                    } else {
                        immutableListCu4 = interfaceC6927NaIDcp3.Cu4();
                        if (immutableListCu4 != null && (interfaceC6881NYy = (InterfaceC6881NYy) QJb.A10(immutableListCu4)) != null) {
                            interfaceC6928NaJAFz = interfaceC6881NYy.AFz();
                        }
                        interfaceC6927NaIDcp2 = nws.Dcp();
                        if (interfaceC6927NaIDcp2 != null) {
                            strDLA = interfaceC6927NaIDcp2.DLA();
                        } else {
                            strDLA = null;
                            if (nws == null) {
                                id = null;
                            }
                            if (immutableListCu4 != null) {
                                arrayListA0z = 001.A0z();
                                it = immutableListCu4.iterator();
                                while (it.hasNext()) {
                                    interfaceC6815NWkAG0 = ((InterfaceC6881NYy) it.next()).AG0();
                                    if (interfaceC6815NWkAG0 != null) {
                                        imagineGeneratedMediaA05 = AbstractC5342Mmm.A05(null, interfaceC6815NWkAG0, (ImageAspectRatio) this.A00, null, this.A03, this.A02, strDLA, id, this.A04, null);
                                        if (imagineGeneratedMediaA05 != null) {
                                            arrayListA0z.add(imagineGeneratedMediaA05);
                                        }
                                    }
                                }
                                m4fA0e = AbstractC1600L6t.A0e(arrayListA0z);
                                if (NGb.A00(m4fA0e, nGb, sen) == r2) {
                                    return r2;
                                }
                            } else {
                                if (interfaceC6928NaJAFz != null) {
                                    gccBdu = interfaceC6928NaJAFz.Bdu();
                                } else {
                                    gccBdu = null;
                                }
                                if (gccBdu != gcC.A02) {
                                    if (interfaceC6928NaJAFz == null) {
                                        zAyz = true;
                                    } else {
                                        strDQv = interfaceC6928NaJAFz.DQv();
                                        zAyz = interfaceC6928NaJAFz.Ayz();
                                    }
                                    objA04 = new ImagineError.Unknown(strDQv, zAyz);
                                } else {
                                    objA04 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
                                }
                            }
                        }
                        interfaceC6927NaIDcp = nws.Dcp();
                        if (interfaceC6927NaIDcp != null || (nwrDQN = interfaceC6927NaIDcp.DQN()) == null) {
                            id = null;
                        } else {
                            id = nwrDQN.getId();
                        }
                        if (immutableListCu4 != null) {
                            arrayListA0z = 001.A0z();
                            it = immutableListCu4.iterator();
                            while (it.hasNext()) {
                                interfaceC6815NWkAG0 = ((InterfaceC6881NYy) it.next()).AG0();
                                if (interfaceC6815NWkAG0 != null) {
                                    imagineGeneratedMediaA05 = AbstractC5342Mmm.A05(null, interfaceC6815NWkAG0, (ImageAspectRatio) this.A00, null, this.A03, this.A02, strDLA, id, this.A04, null);
                                    if (imagineGeneratedMediaA05 != null) {
                                        arrayListA0z.add(imagineGeneratedMediaA05);
                                    }
                                }
                            }
                            m4fA0e = AbstractC1600L6t.A0e(arrayListA0z);
                            if (NGb.A00(m4fA0e, nGb, sen) == r2) {
                                return r2;
                            }
                        } else {
                            if (interfaceC6928NaJAFz != null) {
                                gccBdu = interfaceC6928NaJAFz.Bdu();
                            } else {
                                gccBdu = null;
                            }
                            if (gccBdu != gcC.A02) {
                                if (interfaceC6928NaJAFz == null) {
                                    zAyz = true;
                                } else {
                                    strDQv = interfaceC6928NaJAFz.DQv();
                                    zAyz = interfaceC6928NaJAFz.Ayz();
                                }
                                objA04 = new ImagineError.Unknown(strDQv, zAyz);
                            } else {
                                objA04 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
                            }
                        }
                    }
                    interfaceC6928NaJAFz = null;
                    if (nws != null) {
                        interfaceC6927NaIDcp2 = nws.Dcp();
                        if (interfaceC6927NaIDcp2 != null) {
                            strDLA = interfaceC6927NaIDcp2.DLA();
                        } else {
                            strDLA = null;
                            if (nws == null) {
                            }
                            if (immutableListCu4 != null) {
                                arrayListA0z = 001.A0z();
                                it = immutableListCu4.iterator();
                                while (it.hasNext()) {
                                    interfaceC6815NWkAG0 = ((InterfaceC6881NYy) it.next()).AG0();
                                    if (interfaceC6815NWkAG0 != null) {
                                        imagineGeneratedMediaA05 = AbstractC5342Mmm.A05(null, interfaceC6815NWkAG0, (ImageAspectRatio) this.A00, null, this.A03, this.A02, strDLA, id, this.A04, null);
                                        if (imagineGeneratedMediaA05 != null) {
                                            arrayListA0z.add(imagineGeneratedMediaA05);
                                        }
                                    }
                                }
                                m4fA0e = AbstractC1600L6t.A0e(arrayListA0z);
                                if (NGb.A00(m4fA0e, nGb, sen) == r2) {
                                    return r2;
                                }
                            } else {
                                if (interfaceC6928NaJAFz != null) {
                                    gccBdu = interfaceC6928NaJAFz.Bdu();
                                } else {
                                    gccBdu = null;
                                }
                                if (gccBdu != gcC.A02) {
                                    if (interfaceC6928NaJAFz == null) {
                                        zAyz = true;
                                    } else {
                                        strDQv = interfaceC6928NaJAFz.DQv();
                                        zAyz = interfaceC6928NaJAFz.Ayz();
                                    }
                                    objA04 = new ImagineError.Unknown(strDQv, zAyz);
                                } else {
                                    objA04 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
                                }
                            }
                        }
                        interfaceC6927NaIDcp = nws.Dcp();
                        if (interfaceC6927NaIDcp != null) {
                        }
                        if (immutableListCu4 != null) {
                            arrayListA0z = 001.A0z();
                            it = immutableListCu4.iterator();
                            while (it.hasNext()) {
                                interfaceC6815NWkAG0 = ((InterfaceC6881NYy) it.next()).AG0();
                                if (interfaceC6815NWkAG0 != null) {
                                    imagineGeneratedMediaA05 = AbstractC5342Mmm.A05(null, interfaceC6815NWkAG0, (ImageAspectRatio) this.A00, null, this.A03, this.A02, strDLA, id, this.A04, null);
                                    if (imagineGeneratedMediaA05 != null) {
                                        arrayListA0z.add(imagineGeneratedMediaA05);
                                    }
                                }
                            }
                            m4fA0e = AbstractC1600L6t.A0e(arrayListA0z);
                            if (NGb.A00(m4fA0e, nGb, sen) == r2) {
                                return r2;
                            }
                        } else {
                            if (interfaceC6928NaJAFz != null) {
                                gccBdu = interfaceC6928NaJAFz.Bdu();
                            } else {
                                gccBdu = null;
                            }
                            if (gccBdu != gcC.A02) {
                                if (interfaceC6928NaJAFz == null) {
                                    zAyz = true;
                                } else {
                                    strDQv = interfaceC6928NaJAFz.DQv();
                                    zAyz = interfaceC6928NaJAFz.Ayz();
                                }
                                objA04 = new ImagineError.Unknown(strDQv, zAyz);
                            } else {
                                objA04 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
                            }
                        }
                    } else {
                        strDLA = null;
                        if (nws == null) {
                            interfaceC6927NaIDcp = nws.Dcp();
                            if (interfaceC6927NaIDcp != null) {
                            }
                        }
                        if (immutableListCu4 != null) {
                            arrayListA0z = 001.A0z();
                            it = immutableListCu4.iterator();
                            while (it.hasNext()) {
                                interfaceC6815NWkAG0 = ((InterfaceC6881NYy) it.next()).AG0();
                                if (interfaceC6815NWkAG0 != null) {
                                    imagineGeneratedMediaA05 = AbstractC5342Mmm.A05(null, interfaceC6815NWkAG0, (ImageAspectRatio) this.A00, null, this.A03, this.A02, strDLA, id, this.A04, null);
                                    if (imagineGeneratedMediaA05 != null) {
                                        arrayListA0z.add(imagineGeneratedMediaA05);
                                    }
                                }
                            }
                            m4fA0e = AbstractC1600L6t.A0e(arrayListA0z);
                            if (NGb.A00(m4fA0e, nGb, sen) == r2) {
                                return r2;
                            }
                        } else {
                            if (interfaceC6928NaJAFz != null) {
                                gccBdu = interfaceC6928NaJAFz.Bdu();
                            } else {
                                gccBdu = null;
                            }
                            if (gccBdu != gcC.A02) {
                                if (interfaceC6928NaJAFz == null) {
                                    zAyz = true;
                                } else {
                                    strDQv = interfaceC6928NaJAFz.DQv();
                                    zAyz = interfaceC6928NaJAFz.Ayz();
                                }
                                objA04 = new ImagineError.Unknown(strDQv, zAyz);
                            } else {
                                objA04 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
                            }
                        }
                    }
                    id = null;
                    if (immutableListCu4 != null) {
                        arrayListA0z = 001.A0z();
                        it = immutableListCu4.iterator();
                        while (it.hasNext()) {
                            interfaceC6815NWkAG0 = ((InterfaceC6881NYy) it.next()).AG0();
                            if (interfaceC6815NWkAG0 != null) {
                                imagineGeneratedMediaA05 = AbstractC5342Mmm.A05(null, interfaceC6815NWkAG0, (ImageAspectRatio) this.A00, null, this.A03, this.A02, strDLA, id, this.A04, null);
                                if (imagineGeneratedMediaA05 != null) {
                                    arrayListA0z.add(imagineGeneratedMediaA05);
                                }
                            }
                        }
                        m4fA0e = AbstractC1600L6t.A0e(arrayListA0z);
                        if (NGb.A00(m4fA0e, nGb, sen) == r2) {
                            return r2;
                        }
                    } else {
                        if (interfaceC6928NaJAFz != null) {
                            gccBdu = interfaceC6928NaJAFz.Bdu();
                        } else {
                            gccBdu = null;
                        }
                        if (gccBdu != gcC.A02) {
                            if (interfaceC6928NaJAFz == null) {
                                zAyz = true;
                            } else {
                                strDQv = interfaceC6928NaJAFz.DQv();
                                zAyz = interfaceC6928NaJAFz.Ayz();
                            }
                            objA04 = new ImagineError.Unknown(strDQv, zAyz);
                        } else {
                            objA04 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
                        }
                    }
                } else {
                    if (!(afsVar instanceof M4F)) {
                        throw 18k.A1A();
                    }
                    objA04 = AbstractC5342Mmm.A04((MJA) ((M4F) afsVar).A00);
                }
                m4fA0e = M4F.A00(objA04);
                if (NGb.A00(m4fA0e, nGb, sen) == r2) {
                    return r2;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
