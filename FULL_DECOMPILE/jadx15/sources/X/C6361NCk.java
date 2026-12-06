package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.google.common.collect.ImmutableList;
import com.meta.hatch.ui.settings.connectors.HatchConnectorDetailsScreenKey;
import com.meta.hatch.ui.settings.connectors.HatchConnectorDisconnectSheetKey;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NCk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6361NCk implements Sen {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    public C6361NCk(Object obj, Object obj2, String str, String str2, int i) {
        this.$t = i;
        this.A03 = str;
        this.A02 = str2;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:115:0x01c7 A[PHI: r11
      0x01c7: PHI (r11v14 X.i9f) = (r11v12 X.i9f), (r11v15 X.i9f) binds: [B:113:0x01c4, B:119:0x01e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:118:0x01dd A[PHI: r9 r11
      0x01dd: PHI (r9v19 X.NYh) = (r9v17 X.NYh), (r9v20 X.NYh) binds: [B:113:0x01c4, B:117:0x01db] A[DONT_GENERATE, DONT_INLINE]
      0x01dd: PHI (r11v15 X.i9f) = (r11v12 X.i9f), (r11v16 X.i9f) binds: [B:113:0x01c4, B:117:0x01db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:120:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:123:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:125:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:143:0x0266  */
    /* JADX WARN: Code duplicated, block: B:159:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:162:0x02af  */
    /* JADX WARN: Code duplicated, block: B:166:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:169:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:178:0x02ee A[PHI: r8 r9
      0x02ee: PHI (r8v14 com.google.common.collect.ImmutableList) = (r8v13 com.google.common.collect.ImmutableList), (r8v22 com.google.common.collect.ImmutableList) binds: [B:176:0x02eb, B:158:0x02a3] A[DONT_GENERATE, DONT_INLINE]
      0x02ee: PHI (r9v6 X.NaJ) = (r9v5 X.NaJ), (r9v13 X.NaJ) binds: [B:176:0x02eb, B:158:0x02a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:181:0x02f2 A[PHI: r8 r9 r15
      0x02f2: PHI (r8v15 com.google.common.collect.ImmutableList) = 
      (r8v14 com.google.common.collect.ImmutableList)
      (r8v21 com.google.common.collect.ImmutableList)
      (r8v21 com.google.common.collect.ImmutableList)
     binds: [B:179:0x02ef, B:161:0x02ad, B:163:0x02b3] A[DONT_GENERATE, DONT_INLINE]
      0x02f2: PHI (r9v7 X.NaJ) = (r9v6 X.NaJ), (r9v12 X.NaJ), (r9v12 X.NaJ) binds: [B:179:0x02ef, B:161:0x02ad, B:163:0x02b3] A[DONT_GENERATE, DONT_INLINE]
      0x02f2: PHI (r15v2 java.lang.String) = (r15v1 java.lang.String), (r15v4 java.lang.String), (r15v4 java.lang.String) binds: [B:179:0x02ef, B:161:0x02ad, B:163:0x02b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:185:0x0304  */
    /* JADX WARN: Code duplicated, block: B:187:0x0307  */
    /* JADX WARN: Code duplicated, block: B:190:0x030f  */
    /* JADX WARN: Code duplicated, block: B:193:0x0322 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:194:0x0324  */
    /* JADX WARN: Code duplicated, block: B:197:0x032c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x032e  */
    /* JADX WARN: Code duplicated, block: B:201:0x0336  */
    /* JADX WARN: Code duplicated, block: B:202:0x0338  */
    /* JADX WARN: Code duplicated, block: B:205:0x0343  */
    /* JADX WARN: Code duplicated, block: B:206:0x0345  */
    /* JADX WARN: Code duplicated, block: B:208:0x0349  */
    /* JADX WARN: Code duplicated, block: B:209:0x0357  */
    /* JADX WARN: Code duplicated, block: B:210:0x035d  */
    /* JADX WARN: Code duplicated, block: B:211:0x035f  */
    /* JADX WARN: Code duplicated, block: B:218:0x0375  */
    /* JADX WARN: Code duplicated, block: B:220:0x038b  */
    /* JADX WARN: Code duplicated, block: B:222:0x0396  */
    /* JADX WARN: Code duplicated, block: B:223:0x039b  */
    /* JADX WARN: Code duplicated, block: B:224:0x039d  */
    /* JADX WARN: Code duplicated, block: B:239:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:286:0x0494  */
    /* JADX WARN: Code duplicated, block: B:30:0x006d  */
    /* JADX WARN: Code duplicated, block: B:311:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:320:0x0528  */
    /* JADX WARN: Code duplicated, block: B:323:0x0530  */
    /* JADX WARN: Code duplicated, block: B:326:0x0543 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:327:0x0545  */
    /* JADX WARN: Code duplicated, block: B:330:0x054d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:331:0x054f  */
    /* JADX WARN: Code duplicated, block: B:334:0x0557  */
    /* JADX WARN: Code duplicated, block: B:335:0x0559  */
    /* JADX WARN: Code duplicated, block: B:338:0x0564  */
    /* JADX WARN: Code duplicated, block: B:339:0x0566  */
    /* JADX WARN: Code duplicated, block: B:33:0x0077  */
    /* JADX WARN: Code duplicated, block: B:341:0x056a  */
    /* JADX WARN: Code duplicated, block: B:342:0x0578  */
    /* JADX WARN: Code duplicated, block: B:343:0x057e  */
    /* JADX WARN: Code duplicated, block: B:344:0x0580  */
    /* JADX WARN: Code duplicated, block: B:357:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:359:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:361:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:362:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:368:0x05da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:369:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:372:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:376:0x05f7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:377:0x05f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:378:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:37:0x0083  */
    /* JADX WARN: Code duplicated, block: B:380:0x0608  */
    /* JADX WARN: Code duplicated, block: B:381:0x060a  */
    /* JADX WARN: Code duplicated, block: B:387:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:391:0x008b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:404:0x02d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:405:0x02e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:407:0x02c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:408:0x02c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0091  */
    /* JADX WARN: Code duplicated, block: B:424:0x0502 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:0x0513 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:427:0x04f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:428:0x04f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cd A[PHI: r5 r6
      0x00cd: PHI (r5v34 X.NaJ) = (r5v33 X.NaJ), (r5v39 X.NaJ) binds: [B:54:0x00ca, B:29:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r6v49 com.google.common.collect.ImmutableList) = (r6v48 com.google.common.collect.ImmutableList), (r6v55 com.google.common.collect.ImmutableList) binds: [B:54:0x00ca, B:29:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d1 A[PHI: r5 r6 r14
      0x00d1: PHI (r5v35 X.NaJ) = (r5v34 X.NaJ), (r5v38 X.NaJ), (r5v38 X.NaJ) binds: [B:57:0x00ce, B:32:0x0075, B:34:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x00d1: PHI (r6v50 com.google.common.collect.ImmutableList) = 
      (r6v49 com.google.common.collect.ImmutableList)
      (r6v54 com.google.common.collect.ImmutableList)
      (r6v54 com.google.common.collect.ImmutableList)
     binds: [B:57:0x00ce, B:32:0x0075, B:34:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x00d1: PHI (r14v8 java.lang.String) = (r14v7 java.lang.String), (r14v10 java.lang.String), (r14v10 java.lang.String) binds: [B:57:0x00ce, B:32:0x0075, B:34:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:91:0x0169  */
    public /* bridge */ /* synthetic */ Object emit(Object obj, 5Bx r21) throws 0Up {
        NGb nGb;
        Object obj2;
        1HI r4;
        Object objA04;
        8Jm r0;
        Object objA00;
        ImmutableList immutableListCu4;
        InterfaceC6928NaJ interfaceC6928NaJAFz;
        ArrayList arrayListA0z;
        gcC gccBdu;
        gcC gccBdu2;
        InterfaceC6946Nab interfaceC6946NabDOs;
        String strDJW;
        String strB9r;
        String strBBZ;
        String strBUJ;
        JFl jFlB7X;
        NWV nwvDcq;
        ImmutableList immutableListBZF;
        NWU nwu;
        NZ0 nz0CQE;
        NWT nwtCnU;
        gcC gccBdu3;
        Iterator it;
        InterfaceC6815NWk interfaceC6815NWkAG0;
        C4840McX c4840McXA00;
        NWV nwvDcq2;
        ImmutableList immutableListBZF2;
        NWU nwu2;
        NZ0 nz0CQE2;
        NGb nGb2;
        8Jm r1;
        InterfaceC6895NZm interfaceC6895NZmDd4;
        ImmutableList<InterfaceC6880NYx> immutableListCu5;
        String strD5X;
        C4840McX c4840McXA01;
        InterfaceC6987NbG interfaceC6987NbGBxD;
        NGb nGb3;
        Object objA05;
        8Jm r2;
        ImmutableList immutableListCu6;
        InterfaceC6928NaJ interfaceC6928NaJAFz2;
        String strDLA;
        String id;
        ArrayList arrayListA0z2;
        gcC gccBdu4;
        gcC gccBdu5;
        InterfaceC6945Naa interfaceC6945NaaDOr;
        String strDJW2;
        String strB9r2;
        String strBBZ2;
        String strBUJ2;
        JFl jFlB7X2;
        InterfaceC6927NaI interfaceC6927NaIDcp;
        NWQ nwqCnT;
        gcC gccBdu6;
        Iterator it2;
        InterfaceC6815NWk interfaceC6815NWkAG1;
        C4840McX c4840McXA02;
        InterfaceC6927NaI interfaceC6927NaIDcp2;
        NWR nwrDQN;
        InterfaceC6927NaI interfaceC6927NaIDcp3;
        InterfaceC6927NaI interfaceC6927NaIDcp4;
        InterfaceC6881NYy interfaceC6881NYy;
        NGb nGb4;
        Object obj3;
        Object obj4;
        C5289Mld c5289Mld;
        InterfaceC6864NYh interfaceC6864NYhDc2;
        i9f i9fVarA05;
        C5138Mhd c5138Mhd;
        MEK mek;
        InterfaceC6785NVg interfaceC6785NVgCXt;
        ImmutableList immutableListBZF3;
        InterfaceC6983NbC interfaceC6983NbCACz;
        MQG mqgA00;
        String str;
        NGb nGb5;
        8Jm r3;
        ImmutableList<InterfaceC6880NYx> immutableListCu7;
        InterfaceC6928NaJ interfaceC6928NaJAFz3;
        String strDLA2;
        String id2;
        gcC gccBdu7;
        boolean zAyz;
        Object unknown;
        InterfaceC6815NWk interfaceC6815NWkAG2;
        String strD5X2;
        InterfaceC6815NWk interfaceC6815NWkAG3;
        ImagineGeneratedMedia imagineGeneratedMediaA05;
        InterfaceC6987NbG interfaceC6987NbGBxD2;
        InterfaceC6895NZm interfaceC6895NZmDd5;
        NWO nwoDQM;
        InterfaceC6895NZm interfaceC6895NZmDd6;
        InterfaceC6895NZm interfaceC6895NZmDd7;
        InterfaceC6880NYx interfaceC6880NYx;
        switch (this.$t) {
            case 0:
                int iOrdinal = ((EG5) obj).ordinal();
                if (iOrdinal == 0) {
                    str = this.A03;
                } else {
                    if (iOrdinal != 1) {
                        throw 18k.A1A();
                    }
                    str = this.A02;
                }
                ((FtM) this.A01).Fsm((Context) this.A00, str);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                String str2 = this.A02;
                FtZ ftZ = (FtZ) this.A00;
                if (str2 == null) {
                    HatchConnectorDisconnectSheetKey hatchConnectorDisconnectSheetKey = (HatchConnectorDisconnectSheetKey) this.A01;
                    String str3 = this.A03;
                    csz.A0n(str3);
                    HatchConnectorDetailsScreenKey hatchConnectorDetailsScreenKey = new HatchConnectorDetailsScreenKey();
                    hatchConnectorDetailsScreenKey.A00 = str3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ftZ.FLa(Arrays.asList(hatchConnectorDisconnectSheetKey, hatchConnectorDetailsScreenKey));
                } else {
                    ftZ.AQt();
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (r21 instanceof NGb) {
                    nGb4 = (NGb) r21;
                    if (nGb4.$t == 3) {
                        int i = nGb4.A01;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            nGb4.A01 = i - Integer.MIN_VALUE;
                        } else {
                            nGb4 = new NGb(this, r21, 3);
                        }
                    } else {
                        nGb4 = new NGb(this, r21, 3);
                    }
                } else {
                    nGb4 = new NGb(this, r21, 3);
                }
                obj3 = nGb4.A05;
                r4 = 1HI.A02;
                int i2 = nGb4.A01;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj3);
                    return Unit.INSTANCE;
                }
                04M.A01(obj3);
                Sen sen = (Sen) this.A01;
                afs afsVar = (afs) obj;
                if (afsVar instanceof 8Jm) {
                    InterfaceC6786NVh interfaceC6786NVh = (InterfaceC6786NVh) HqD.A0n(afsVar);
                    if (interfaceC6786NVh != null) {
                        interfaceC6864NYhDc2 = interfaceC6786NVh.Dc2();
                        if (interfaceC6864NYhDc2 != null && (immutableListBZF3 = interfaceC6864NYhDc2.BZF()) != null) {
                            ArrayList arrayListA0z3 = 001.A0z();
                            Iterator it3 = immutableListBZF3.iterator();
                            while (it3.hasNext()) {
                                InterfaceC6783NVe interfaceC6783NVeCQ1 = ((InterfaceC6784NVf) it3.next()).CQ1();
                                if (interfaceC6783NVeCQ1 != null && (interfaceC6983NbCACz = interfaceC6783NVeCQ1.ACz()) != null && (mqgA00 = AbstractC4517MSu.A00(interfaceC6983NbCACz, null, null, false)) != null) {
                                    arrayListA0z3.add(mqgA00);
                                }
                            }
                            i9fVarA05 = EyS.A05(arrayListA0z3);
                            if (i9fVarA05 != null) {
                                interfaceC6785NVgCXt = interfaceC6864NYhDc2.CXt();
                                if (interfaceC6785NVgCXt != null) {
                                    c5138Mhd = C5117MhH.A00(interfaceC6785NVgCXt.ACy());
                                }
                            }
                            if (this.A02 != null) {
                                mek = MEK.NextPageSuccess;
                            } else {
                                mek = MEK.Success;
                            }
                            obj4 = null;
                            c5289Mld = new C5289Mld(null, mek, c5138Mhd, this.A03, null, i9fVarA05, huj.A01);
                        }
                        c5138Mhd = new C5138Mhd(null, null, false, false, null, null);
                        if (this.A02 != null) {
                            mek = MEK.NextPageSuccess;
                        } else {
                            mek = MEK.Success;
                        }
                        obj4 = null;
                        c5289Mld = new C5289Mld(null, mek, c5138Mhd, this.A03, null, i9fVarA05, huj.A01);
                    } else {
                        interfaceC6864NYhDc2 = null;
                    }
                    i9fVarA05 = huj.A01;
                    if (interfaceC6864NYhDc2 != null) {
                        interfaceC6785NVgCXt = interfaceC6864NYhDc2.CXt();
                        if (interfaceC6785NVgCXt != null) {
                            c5138Mhd = C5117MhH.A00(interfaceC6785NVgCXt.ACy());
                        } else {
                            c5138Mhd = new C5138Mhd(null, null, false, false, null, null);
                        }
                    } else {
                        c5138Mhd = new C5138Mhd(null, null, false, false, null, null);
                    }
                    if (this.A02 != null) {
                        mek = MEK.NextPageSuccess;
                    } else {
                        mek = MEK.Success;
                    }
                    obj4 = null;
                    c5289Mld = new C5289Mld(null, mek, c5138Mhd, this.A03, null, i9fVarA05, huj.A01);
                } else {
                    csz.A0t(afsVar, Yor.A00(482));
                    String string = ((M4F) afsVar).A00.toString();
                    MEK mek2 = this.A02 == null ? MEK.Failed : MEK.NextPageFailed;
                    String str4 = this.A03;
                    obj4 = null;
                    C5138Mhd c5138Mhd2 = new C5138Mhd(null, null, false, false, null, string);
                    huj hujVar = huj.A01;
                    c5289Mld = new C5289Mld(null, mek2, c5138Mhd2, str4, null, hujVar, hujVar);
                }
                nGb4.A02 = obj4;
                nGb4.A03 = obj4;
                nGb4.A04 = obj4;
                nGb4.A01 = 1;
                objA00 = sen.emit(c5289Mld, nGb4);
                if (objA00 == r4) {
                    return r4;
                }
                return Unit.INSTANCE;
            case 3:
                if (r21 instanceof NGb) {
                    nGb3 = (NGb) r21;
                    if (nGb3.$t == 12) {
                        int i3 = nGb3.A01;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            nGb3.A01 = i3 - Integer.MIN_VALUE;
                        } else {
                            nGb3 = new NGb(this, r21, 12);
                        }
                    } else {
                        nGb3 = new NGb(this, r21, 12);
                    }
                } else {
                    nGb3 = new NGb(this, r21, 12);
                }
                Object obj5 = nGb3.A05;
                r4 = 1HI.A02;
                int i4 = nGb3.A01;
                if (i4 == 0) {
                    04M.A01(obj5);
                    Sen sen2 = (Sen) this.A01;
                    afs afsVar2 = (afs) obj;
                    if (afsVar2 instanceof 8Jm) {
                        NWS nws = (NWS) HqD.A0n(afsVar2);
                        String strName = null;
                        if (nws == null || (interfaceC6927NaIDcp4 = nws.Dcp()) == null) {
                            immutableListCu6 = null;
                        } else {
                            immutableListCu6 = interfaceC6927NaIDcp4.Cu4();
                            if (immutableListCu6 != null && (interfaceC6881NYy = (InterfaceC6881NYy) QJb.A10(immutableListCu6)) != null) {
                                interfaceC6928NaJAFz2 = interfaceC6881NYy.AFz();
                            }
                            interfaceC6927NaIDcp3 = nws.Dcp();
                            if (interfaceC6927NaIDcp3 != null) {
                                strDLA = interfaceC6927NaIDcp3.DLA();
                            } else {
                                strDLA = null;
                                if (nws == null) {
                                    id = null;
                                }
                                if (immutableListCu6 != null) {
                                    arrayListA0z2 = 001.A0z();
                                    it2 = immutableListCu6.iterator();
                                    while (it2.hasNext()) {
                                        interfaceC6815NWkAG1 = ((InterfaceC6881NYy) it2.next()).AG0();
                                        if (interfaceC6815NWkAG1 != null) {
                                            c4840McXA02 = AbstractC5342Mmm.A00(interfaceC6815NWkAG1, (ImageAspectRatio) this.A00, this.A02, this.A03, strDLA, id, null);
                                            if (c4840McXA02 != null) {
                                                arrayListA0z2.add(c4840McXA02);
                                            }
                                        }
                                    }
                                } else {
                                    arrayListA0z2 = null;
                                }
                                if (interfaceC6928NaJAFz2 != null) {
                                    gccBdu4 = interfaceC6928NaJAFz2.Bdu();
                                } else {
                                    gccBdu4 = null;
                                }
                                if (gccBdu4 == gcC.A02) {
                                    objA05 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz2.getMessage());
                                } else {
                                    if (interfaceC6928NaJAFz2 != null) {
                                        gccBdu5 = interfaceC6928NaJAFz2.Bdu();
                                    } else {
                                        gccBdu5 = null;
                                    }
                                    if (gccBdu5 == gcC.A04) {
                                        if (nws != null || (interfaceC6927NaIDcp = nws.Dcp()) == null || (nwqCnT = interfaceC6927NaIDcp.CnT()) == null) {
                                            interfaceC6945NaaDOr = null;
                                        } else {
                                            interfaceC6945NaaDOr = nwqCnT.DOr();
                                        }
                                        String strDQv = interfaceC6928NaJAFz2.DQv();
                                        if (interfaceC6945NaaDOr != null) {
                                            strDJW2 = interfaceC6945NaaDOr.DJW();
                                            strB9r2 = interfaceC6945NaaDOr.B9r();
                                            strBBZ2 = interfaceC6945NaaDOr.BBZ();
                                            strBUJ2 = interfaceC6945NaaDOr.BUJ();
                                            jFlB7X2 = interfaceC6945NaaDOr.B7X();
                                            if (jFlB7X2 != null) {
                                                strName = jFlB7X2.name();
                                            }
                                        } else {
                                            strDJW2 = null;
                                            strB9r2 = null;
                                            strBBZ2 = null;
                                            strBUJ2 = null;
                                        }
                                        objA05 = new ImagineError.QuotaExhausted(strDQv, strDJW2, strB9r2, strBBZ2, strBUJ2, strName);
                                    } else {
                                        if (interfaceC6928NaJAFz2 != null) {
                                            gccBdu6 = interfaceC6928NaJAFz2.Bdu();
                                        } else {
                                            gccBdu6 = null;
                                        }
                                        if (gccBdu6 == gcC.A03) {
                                            if (nws != null) {
                                                interfaceC6945NaaDOr = null;
                                            } else {
                                                interfaceC6945NaaDOr = null;
                                            }
                                            String strDQv2 = interfaceC6928NaJAFz2.DQv();
                                            if (interfaceC6945NaaDOr != null) {
                                                strDJW2 = interfaceC6945NaaDOr.DJW();
                                                strB9r2 = interfaceC6945NaaDOr.B9r();
                                                strBBZ2 = interfaceC6945NaaDOr.BBZ();
                                                strBUJ2 = interfaceC6945NaaDOr.BUJ();
                                                jFlB7X2 = interfaceC6945NaaDOr.B7X();
                                                if (jFlB7X2 != null) {
                                                    strName = jFlB7X2.name();
                                                }
                                            } else {
                                                strDJW2 = null;
                                                strB9r2 = null;
                                                strBBZ2 = null;
                                                strBUJ2 = null;
                                            }
                                            objA05 = new ImagineError.QuotaExhausted(strDQv2, strDJW2, strB9r2, strBBZ2, strBUJ2, strName);
                                        } else if (arrayListA0z2 == null && !arrayListA0z2.isEmpty()) {
                                            r2 = AbstractC1600L6t.A0e(arrayListA0z2);
                                        } else if (interfaceC6928NaJAFz2 != null) {
                                            objA05 = new ImagineError.Unknown(interfaceC6928NaJAFz2.getMessage(), interfaceC6928NaJAFz2.Ayz());
                                        } else {
                                            objA05 = new ImagineError.Unknown(null, true);
                                        }
                                    }
                                    objA00 = NGb.A00(r2, nGb3, sen2);
                                    if (objA00 == r4) {
                                        return r4;
                                    }
                                }
                            }
                            interfaceC6927NaIDcp2 = nws.Dcp();
                            if (interfaceC6927NaIDcp2 != null || (nwrDQN = interfaceC6927NaIDcp2.DQN()) == null) {
                                id = null;
                            } else {
                                id = nwrDQN.getId();
                            }
                            if (immutableListCu6 != null) {
                                arrayListA0z2 = 001.A0z();
                                it2 = immutableListCu6.iterator();
                                while (it2.hasNext()) {
                                    interfaceC6815NWkAG1 = ((InterfaceC6881NYy) it2.next()).AG0();
                                    if (interfaceC6815NWkAG1 != null) {
                                        c4840McXA02 = AbstractC5342Mmm.A00(interfaceC6815NWkAG1, (ImageAspectRatio) this.A00, this.A02, this.A03, strDLA, id, null);
                                        if (c4840McXA02 != null) {
                                            arrayListA0z2.add(c4840McXA02);
                                        }
                                    }
                                }
                            } else {
                                arrayListA0z2 = null;
                            }
                            if (interfaceC6928NaJAFz2 != null) {
                                gccBdu4 = interfaceC6928NaJAFz2.Bdu();
                            } else {
                                gccBdu4 = null;
                            }
                            if (gccBdu4 == gcC.A02) {
                                objA05 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz2.getMessage());
                            } else {
                                if (interfaceC6928NaJAFz2 != null) {
                                    gccBdu5 = interfaceC6928NaJAFz2.Bdu();
                                } else {
                                    gccBdu5 = null;
                                }
                                if (gccBdu5 == gcC.A04) {
                                    if (nws != null) {
                                        interfaceC6945NaaDOr = null;
                                    } else {
                                        interfaceC6945NaaDOr = null;
                                    }
                                    String strDQv3 = interfaceC6928NaJAFz2.DQv();
                                    if (interfaceC6945NaaDOr != null) {
                                        strDJW2 = interfaceC6945NaaDOr.DJW();
                                        strB9r2 = interfaceC6945NaaDOr.B9r();
                                        strBBZ2 = interfaceC6945NaaDOr.BBZ();
                                        strBUJ2 = interfaceC6945NaaDOr.BUJ();
                                        jFlB7X2 = interfaceC6945NaaDOr.B7X();
                                        if (jFlB7X2 != null) {
                                            strName = jFlB7X2.name();
                                        }
                                    } else {
                                        strDJW2 = null;
                                        strB9r2 = null;
                                        strBBZ2 = null;
                                        strBUJ2 = null;
                                    }
                                    objA05 = new ImagineError.QuotaExhausted(strDQv3, strDJW2, strB9r2, strBBZ2, strBUJ2, strName);
                                } else {
                                    if (interfaceC6928NaJAFz2 != null) {
                                        gccBdu6 = interfaceC6928NaJAFz2.Bdu();
                                    } else {
                                        gccBdu6 = null;
                                    }
                                    if (gccBdu6 == gcC.A03) {
                                        if (arrayListA0z2 == null) {
                                        }
                                        if (interfaceC6928NaJAFz2 != null) {
                                            objA05 = new ImagineError.Unknown(interfaceC6928NaJAFz2.getMessage(), interfaceC6928NaJAFz2.Ayz());
                                        } else {
                                            objA05 = new ImagineError.Unknown(null, true);
                                        }
                                    } else {
                                        if (nws != null) {
                                            interfaceC6945NaaDOr = null;
                                        } else {
                                            interfaceC6945NaaDOr = null;
                                        }
                                        String strDQv4 = interfaceC6928NaJAFz2.DQv();
                                        if (interfaceC6945NaaDOr != null) {
                                            strDJW2 = interfaceC6945NaaDOr.DJW();
                                            strB9r2 = interfaceC6945NaaDOr.B9r();
                                            strBBZ2 = interfaceC6945NaaDOr.BBZ();
                                            strBUJ2 = interfaceC6945NaaDOr.BUJ();
                                            jFlB7X2 = interfaceC6945NaaDOr.B7X();
                                            if (jFlB7X2 != null) {
                                                strName = jFlB7X2.name();
                                            }
                                        } else {
                                            strDJW2 = null;
                                            strB9r2 = null;
                                            strBBZ2 = null;
                                            strBUJ2 = null;
                                        }
                                        objA05 = new ImagineError.QuotaExhausted(strDQv4, strDJW2, strB9r2, strBBZ2, strBUJ2, strName);
                                    }
                                }
                                objA00 = NGb.A00(r2, nGb3, sen2);
                                if (objA00 == r4) {
                                    return r4;
                                }
                            }
                        }
                        interfaceC6928NaJAFz2 = null;
                        if (nws != null) {
                            interfaceC6927NaIDcp3 = nws.Dcp();
                            if (interfaceC6927NaIDcp3 != null) {
                                strDLA = interfaceC6927NaIDcp3.DLA();
                            } else {
                                strDLA = null;
                                if (nws == null) {
                                }
                                if (immutableListCu6 != null) {
                                    arrayListA0z2 = 001.A0z();
                                    it2 = immutableListCu6.iterator();
                                    while (it2.hasNext()) {
                                        interfaceC6815NWkAG1 = ((InterfaceC6881NYy) it2.next()).AG0();
                                        if (interfaceC6815NWkAG1 != null) {
                                            c4840McXA02 = AbstractC5342Mmm.A00(interfaceC6815NWkAG1, (ImageAspectRatio) this.A00, this.A02, this.A03, strDLA, id, null);
                                            if (c4840McXA02 != null) {
                                                arrayListA0z2.add(c4840McXA02);
                                            }
                                        }
                                    }
                                } else {
                                    arrayListA0z2 = null;
                                }
                                if (interfaceC6928NaJAFz2 != null) {
                                    gccBdu4 = interfaceC6928NaJAFz2.Bdu();
                                } else {
                                    gccBdu4 = null;
                                }
                                if (gccBdu4 == gcC.A02) {
                                    objA05 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz2.getMessage());
                                } else {
                                    if (interfaceC6928NaJAFz2 != null) {
                                        gccBdu5 = interfaceC6928NaJAFz2.Bdu();
                                    } else {
                                        gccBdu5 = null;
                                    }
                                    if (gccBdu5 == gcC.A04) {
                                        if (nws != null) {
                                            interfaceC6945NaaDOr = null;
                                        } else {
                                            interfaceC6945NaaDOr = null;
                                        }
                                        String strDQv5 = interfaceC6928NaJAFz2.DQv();
                                        if (interfaceC6945NaaDOr != null) {
                                            strDJW2 = interfaceC6945NaaDOr.DJW();
                                            strB9r2 = interfaceC6945NaaDOr.B9r();
                                            strBBZ2 = interfaceC6945NaaDOr.BBZ();
                                            strBUJ2 = interfaceC6945NaaDOr.BUJ();
                                            jFlB7X2 = interfaceC6945NaaDOr.B7X();
                                            if (jFlB7X2 != null) {
                                                strName = jFlB7X2.name();
                                            }
                                        } else {
                                            strDJW2 = null;
                                            strB9r2 = null;
                                            strBBZ2 = null;
                                            strBUJ2 = null;
                                        }
                                        objA05 = new ImagineError.QuotaExhausted(strDQv5, strDJW2, strB9r2, strBBZ2, strBUJ2, strName);
                                    } else {
                                        if (interfaceC6928NaJAFz2 != null) {
                                            gccBdu6 = interfaceC6928NaJAFz2.Bdu();
                                        } else {
                                            gccBdu6 = null;
                                        }
                                        if (gccBdu6 == gcC.A03) {
                                            if (arrayListA0z2 == null) {
                                            }
                                            if (interfaceC6928NaJAFz2 != null) {
                                                objA05 = new ImagineError.Unknown(interfaceC6928NaJAFz2.getMessage(), interfaceC6928NaJAFz2.Ayz());
                                            } else {
                                                objA05 = new ImagineError.Unknown(null, true);
                                            }
                                        } else {
                                            if (nws != null) {
                                                interfaceC6945NaaDOr = null;
                                            } else {
                                                interfaceC6945NaaDOr = null;
                                            }
                                            String strDQv6 = interfaceC6928NaJAFz2.DQv();
                                            if (interfaceC6945NaaDOr != null) {
                                                strDJW2 = interfaceC6945NaaDOr.DJW();
                                                strB9r2 = interfaceC6945NaaDOr.B9r();
                                                strBBZ2 = interfaceC6945NaaDOr.BBZ();
                                                strBUJ2 = interfaceC6945NaaDOr.BUJ();
                                                jFlB7X2 = interfaceC6945NaaDOr.B7X();
                                                if (jFlB7X2 != null) {
                                                    strName = jFlB7X2.name();
                                                }
                                            } else {
                                                strDJW2 = null;
                                                strB9r2 = null;
                                                strBBZ2 = null;
                                                strBUJ2 = null;
                                            }
                                            objA05 = new ImagineError.QuotaExhausted(strDQv6, strDJW2, strB9r2, strBBZ2, strBUJ2, strName);
                                        }
                                    }
                                    objA00 = NGb.A00(r2, nGb3, sen2);
                                    if (objA00 == r4) {
                                        return r4;
                                    }
                                }
                            }
                            interfaceC6927NaIDcp2 = nws.Dcp();
                            if (interfaceC6927NaIDcp2 != null) {
                            }
                            if (immutableListCu6 != null) {
                                arrayListA0z2 = 001.A0z();
                                it2 = immutableListCu6.iterator();
                                while (it2.hasNext()) {
                                    interfaceC6815NWkAG1 = ((InterfaceC6881NYy) it2.next()).AG0();
                                    if (interfaceC6815NWkAG1 != null) {
                                        c4840McXA02 = AbstractC5342Mmm.A00(interfaceC6815NWkAG1, (ImageAspectRatio) this.A00, this.A02, this.A03, strDLA, id, null);
                                        if (c4840McXA02 != null) {
                                            arrayListA0z2.add(c4840McXA02);
                                        }
                                    }
                                }
                            } else {
                                arrayListA0z2 = null;
                            }
                            if (interfaceC6928NaJAFz2 != null) {
                                gccBdu4 = interfaceC6928NaJAFz2.Bdu();
                            } else {
                                gccBdu4 = null;
                            }
                            if (gccBdu4 == gcC.A02) {
                                objA05 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz2.getMessage());
                            } else {
                                if (interfaceC6928NaJAFz2 != null) {
                                    gccBdu5 = interfaceC6928NaJAFz2.Bdu();
                                } else {
                                    gccBdu5 = null;
                                }
                                if (gccBdu5 == gcC.A04) {
                                    if (nws != null) {
                                        interfaceC6945NaaDOr = null;
                                    } else {
                                        interfaceC6945NaaDOr = null;
                                    }
                                    String strDQv7 = interfaceC6928NaJAFz2.DQv();
                                    if (interfaceC6945NaaDOr != null) {
                                        strDJW2 = interfaceC6945NaaDOr.DJW();
                                        strB9r2 = interfaceC6945NaaDOr.B9r();
                                        strBBZ2 = interfaceC6945NaaDOr.BBZ();
                                        strBUJ2 = interfaceC6945NaaDOr.BUJ();
                                        jFlB7X2 = interfaceC6945NaaDOr.B7X();
                                        if (jFlB7X2 != null) {
                                            strName = jFlB7X2.name();
                                        }
                                    } else {
                                        strDJW2 = null;
                                        strB9r2 = null;
                                        strBBZ2 = null;
                                        strBUJ2 = null;
                                    }
                                    objA05 = new ImagineError.QuotaExhausted(strDQv7, strDJW2, strB9r2, strBBZ2, strBUJ2, strName);
                                } else {
                                    if (interfaceC6928NaJAFz2 != null) {
                                        gccBdu6 = interfaceC6928NaJAFz2.Bdu();
                                    } else {
                                        gccBdu6 = null;
                                    }
                                    if (gccBdu6 == gcC.A03) {
                                        if (arrayListA0z2 == null) {
                                        }
                                        if (interfaceC6928NaJAFz2 != null) {
                                            objA05 = new ImagineError.Unknown(interfaceC6928NaJAFz2.getMessage(), interfaceC6928NaJAFz2.Ayz());
                                        } else {
                                            objA05 = new ImagineError.Unknown(null, true);
                                        }
                                    } else {
                                        if (nws != null) {
                                            interfaceC6945NaaDOr = null;
                                        } else {
                                            interfaceC6945NaaDOr = null;
                                        }
                                        String strDQv8 = interfaceC6928NaJAFz2.DQv();
                                        if (interfaceC6945NaaDOr != null) {
                                            strDJW2 = interfaceC6945NaaDOr.DJW();
                                            strB9r2 = interfaceC6945NaaDOr.B9r();
                                            strBBZ2 = interfaceC6945NaaDOr.BBZ();
                                            strBUJ2 = interfaceC6945NaaDOr.BUJ();
                                            jFlB7X2 = interfaceC6945NaaDOr.B7X();
                                            if (jFlB7X2 != null) {
                                                strName = jFlB7X2.name();
                                            }
                                        } else {
                                            strDJW2 = null;
                                            strB9r2 = null;
                                            strBBZ2 = null;
                                            strBUJ2 = null;
                                        }
                                        objA05 = new ImagineError.QuotaExhausted(strDQv8, strDJW2, strB9r2, strBBZ2, strBUJ2, strName);
                                    }
                                }
                                objA00 = NGb.A00(r2, nGb3, sen2);
                                if (objA00 == r4) {
                                    return r4;
                                }
                            }
                        } else {
                            strDLA = null;
                            if (nws == null) {
                                interfaceC6927NaIDcp2 = nws.Dcp();
                                if (interfaceC6927NaIDcp2 != null) {
                                }
                            }
                            if (immutableListCu6 != null) {
                                arrayListA0z2 = 001.A0z();
                                it2 = immutableListCu6.iterator();
                                while (it2.hasNext()) {
                                    interfaceC6815NWkAG1 = ((InterfaceC6881NYy) it2.next()).AG0();
                                    if (interfaceC6815NWkAG1 != null) {
                                        c4840McXA02 = AbstractC5342Mmm.A00(interfaceC6815NWkAG1, (ImageAspectRatio) this.A00, this.A02, this.A03, strDLA, id, null);
                                        if (c4840McXA02 != null) {
                                            arrayListA0z2.add(c4840McXA02);
                                        }
                                    }
                                }
                            } else {
                                arrayListA0z2 = null;
                            }
                            if (interfaceC6928NaJAFz2 != null) {
                                gccBdu4 = interfaceC6928NaJAFz2.Bdu();
                            } else {
                                gccBdu4 = null;
                            }
                            if (gccBdu4 == gcC.A02) {
                                objA05 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz2.getMessage());
                            } else {
                                if (interfaceC6928NaJAFz2 != null) {
                                    gccBdu5 = interfaceC6928NaJAFz2.Bdu();
                                } else {
                                    gccBdu5 = null;
                                }
                                if (gccBdu5 == gcC.A04) {
                                    if (nws != null) {
                                        interfaceC6945NaaDOr = null;
                                    } else {
                                        interfaceC6945NaaDOr = null;
                                    }
                                    String strDQv9 = interfaceC6928NaJAFz2.DQv();
                                    if (interfaceC6945NaaDOr != null) {
                                        strDJW2 = interfaceC6945NaaDOr.DJW();
                                        strB9r2 = interfaceC6945NaaDOr.B9r();
                                        strBBZ2 = interfaceC6945NaaDOr.BBZ();
                                        strBUJ2 = interfaceC6945NaaDOr.BUJ();
                                        jFlB7X2 = interfaceC6945NaaDOr.B7X();
                                        if (jFlB7X2 != null) {
                                            strName = jFlB7X2.name();
                                        }
                                    } else {
                                        strDJW2 = null;
                                        strB9r2 = null;
                                        strBBZ2 = null;
                                        strBUJ2 = null;
                                    }
                                    objA05 = new ImagineError.QuotaExhausted(strDQv9, strDJW2, strB9r2, strBBZ2, strBUJ2, strName);
                                } else {
                                    if (interfaceC6928NaJAFz2 != null) {
                                        gccBdu6 = interfaceC6928NaJAFz2.Bdu();
                                    } else {
                                        gccBdu6 = null;
                                    }
                                    if (gccBdu6 == gcC.A03) {
                                        if (arrayListA0z2 == null) {
                                        }
                                        if (interfaceC6928NaJAFz2 != null) {
                                            objA05 = new ImagineError.Unknown(interfaceC6928NaJAFz2.getMessage(), interfaceC6928NaJAFz2.Ayz());
                                        } else {
                                            objA05 = new ImagineError.Unknown(null, true);
                                        }
                                    } else {
                                        if (nws != null) {
                                            interfaceC6945NaaDOr = null;
                                        } else {
                                            interfaceC6945NaaDOr = null;
                                        }
                                        String strDQv10 = interfaceC6928NaJAFz2.DQv();
                                        if (interfaceC6945NaaDOr != null) {
                                            strDJW2 = interfaceC6945NaaDOr.DJW();
                                            strB9r2 = interfaceC6945NaaDOr.B9r();
                                            strBBZ2 = interfaceC6945NaaDOr.BBZ();
                                            strBUJ2 = interfaceC6945NaaDOr.BUJ();
                                            jFlB7X2 = interfaceC6945NaaDOr.B7X();
                                            if (jFlB7X2 != null) {
                                                strName = jFlB7X2.name();
                                            }
                                        } else {
                                            strDJW2 = null;
                                            strB9r2 = null;
                                            strBBZ2 = null;
                                            strBUJ2 = null;
                                        }
                                        objA05 = new ImagineError.QuotaExhausted(strDQv10, strDJW2, strB9r2, strBBZ2, strBUJ2, strName);
                                    }
                                }
                                objA00 = NGb.A00(r2, nGb3, sen2);
                                if (objA00 == r4) {
                                    return r4;
                                }
                            }
                        }
                        id = null;
                        if (immutableListCu6 != null) {
                            arrayListA0z2 = 001.A0z();
                            it2 = immutableListCu6.iterator();
                            while (it2.hasNext()) {
                                interfaceC6815NWkAG1 = ((InterfaceC6881NYy) it2.next()).AG0();
                                if (interfaceC6815NWkAG1 != null) {
                                    c4840McXA02 = AbstractC5342Mmm.A00(interfaceC6815NWkAG1, (ImageAspectRatio) this.A00, this.A02, this.A03, strDLA, id, null);
                                    if (c4840McXA02 != null) {
                                        arrayListA0z2.add(c4840McXA02);
                                    }
                                }
                            }
                        } else {
                            arrayListA0z2 = null;
                        }
                        if (interfaceC6928NaJAFz2 != null) {
                            gccBdu4 = interfaceC6928NaJAFz2.Bdu();
                        } else {
                            gccBdu4 = null;
                        }
                        if (gccBdu4 == gcC.A02) {
                            objA05 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz2.getMessage());
                        } else {
                            if (interfaceC6928NaJAFz2 != null) {
                                gccBdu5 = interfaceC6928NaJAFz2.Bdu();
                            } else {
                                gccBdu5 = null;
                            }
                            if (gccBdu5 == gcC.A04) {
                                if (nws != null) {
                                    interfaceC6945NaaDOr = null;
                                } else {
                                    interfaceC6945NaaDOr = null;
                                }
                                String strDQv11 = interfaceC6928NaJAFz2.DQv();
                                if (interfaceC6945NaaDOr != null) {
                                    strDJW2 = interfaceC6945NaaDOr.DJW();
                                    strB9r2 = interfaceC6945NaaDOr.B9r();
                                    strBBZ2 = interfaceC6945NaaDOr.BBZ();
                                    strBUJ2 = interfaceC6945NaaDOr.BUJ();
                                    jFlB7X2 = interfaceC6945NaaDOr.B7X();
                                    if (jFlB7X2 != null) {
                                        strName = jFlB7X2.name();
                                    }
                                } else {
                                    strDJW2 = null;
                                    strB9r2 = null;
                                    strBBZ2 = null;
                                    strBUJ2 = null;
                                }
                                objA05 = new ImagineError.QuotaExhausted(strDQv11, strDJW2, strB9r2, strBBZ2, strBUJ2, strName);
                            } else {
                                if (interfaceC6928NaJAFz2 != null) {
                                    gccBdu6 = interfaceC6928NaJAFz2.Bdu();
                                } else {
                                    gccBdu6 = null;
                                }
                                if (gccBdu6 == gcC.A03) {
                                    if (arrayListA0z2 == null) {
                                    }
                                    if (interfaceC6928NaJAFz2 != null) {
                                        objA05 = new ImagineError.Unknown(interfaceC6928NaJAFz2.getMessage(), interfaceC6928NaJAFz2.Ayz());
                                    } else {
                                        objA05 = new ImagineError.Unknown(null, true);
                                    }
                                } else {
                                    if (nws != null) {
                                        interfaceC6945NaaDOr = null;
                                    } else {
                                        interfaceC6945NaaDOr = null;
                                    }
                                    String strDQv12 = interfaceC6928NaJAFz2.DQv();
                                    if (interfaceC6945NaaDOr != null) {
                                        strDJW2 = interfaceC6945NaaDOr.DJW();
                                        strB9r2 = interfaceC6945NaaDOr.B9r();
                                        strBBZ2 = interfaceC6945NaaDOr.BBZ();
                                        strBUJ2 = interfaceC6945NaaDOr.BUJ();
                                        jFlB7X2 = interfaceC6945NaaDOr.B7X();
                                        if (jFlB7X2 != null) {
                                            strName = jFlB7X2.name();
                                        }
                                    } else {
                                        strDJW2 = null;
                                        strB9r2 = null;
                                        strBBZ2 = null;
                                        strBUJ2 = null;
                                    }
                                    objA05 = new ImagineError.QuotaExhausted(strDQv12, strDJW2, strB9r2, strBBZ2, strBUJ2, strName);
                                }
                            }
                            objA00 = NGb.A00(r2, nGb3, sen2);
                            if (objA00 == r4) {
                                return r4;
                            }
                        }
                    } else {
                        if (!(afsVar2 instanceof M4F)) {
                            throw 18k.A1A();
                        }
                        objA05 = AbstractC5342Mmm.A04((MJA) ((M4F) afsVar2).A00);
                    }
                    r2 = M4F.A00(objA05);
                    objA00 = NGb.A00(r2, nGb3, sen2);
                    if (objA00 == r4) {
                        return r4;
                    }
                } else {
                    if (i4 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj5);
                }
                return Unit.INSTANCE;
            case 4:
                if (r21 instanceof NGb) {
                    nGb2 = (NGb) r21;
                    if (nGb2.$t == 13) {
                        int i5 = nGb2.A01;
                        if ((i5 & Integer.MIN_VALUE) != 0) {
                            nGb2.A01 = i5 - Integer.MIN_VALUE;
                        } else {
                            nGb2 = new NGb(this, r21, 13);
                        }
                    } else {
                        nGb2 = new NGb(this, r21, 13);
                    }
                } else {
                    nGb2 = new NGb(this, r21, 13);
                }
                obj2 = nGb2.A05;
                r4 = 1HI.A02;
                int i6 = nGb2.A01;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj2);
                    return Unit.INSTANCE;
                }
                04M.A01(obj2);
                Sen sen3 = (Sen) this.A01;
                afs afsVar3 = (afs) obj;
                if (afsVar3 instanceof 8Jm) {
                    NWP nwp = (NWP) HqD.A0n(afsVar3);
                    if (nwp == null || (interfaceC6895NZmDd4 = nwp.Dd4()) == null || (immutableListCu5 = interfaceC6895NZmDd4.Cu4()) == null) {
                        r1 = M4F.A00(new ImagineError.Unknown(null, true));
                    } else {
                        InterfaceC6880NYx interfaceC6880NYx2 = (InterfaceC6880NYx) QJb.A10(immutableListCu5);
                        if (interfaceC6880NYx2 != null) {
                            interfaceC6880NYx2.AFz();
                        }
                        ArrayList arrayListA0z4 = 001.A0z();
                        for (InterfaceC6880NYx interfaceC6880NYx3 : immutableListCu5) {
                            InterfaceC6815NWk interfaceC6815NWkAG4 = interfaceC6880NYx3.AG0();
                            if (interfaceC6815NWkAG4 == null || (interfaceC6987NbGBxD = interfaceC6815NWkAG4.BxD()) == null || (strD5X = interfaceC6987NbGBxD.D5X()) == null) {
                                strD5X = this.A02;
                            }
                            InterfaceC6815NWk interfaceC6815NWkAG5 = interfaceC6880NYx3.AG0();
                            if (interfaceC6815NWkAG5 != null && (c4840McXA01 = AbstractC5342Mmm.A00(interfaceC6815NWkAG5, (ImageAspectRatio) this.A00, strD5X, this.A03, null, null, null)) != null) {
                                arrayListA0z4.add(c4840McXA01);
                            }
                        }
                        r1 = AbstractC1600L6t.A0e(arrayListA0z4);
                    }
                } else {
                    if (!(afsVar3 instanceof M4F)) {
                        throw 18k.A1A();
                    }
                    r1 = M4F.A00(AbstractC5342Mmm.A04((MJA) ((M4F) afsVar3).A00));
                }
                objA00 = NGb.A00(r1, nGb2, sen3);
                if (objA00 == r4) {
                    return r4;
                }
                return Unit.INSTANCE;
            case 5:
                if (r21 instanceof NGb) {
                    nGb = (NGb) r21;
                    if (nGb.$t == 14) {
                        int i7 = nGb.A01;
                        if ((i7 & Integer.MIN_VALUE) != 0) {
                            nGb.A01 = i7 - Integer.MIN_VALUE;
                        } else {
                            nGb = new NGb(this, r21, 14);
                        }
                    } else {
                        nGb = new NGb(this, r21, 14);
                    }
                } else {
                    nGb = new NGb(this, r21, 14);
                }
                obj2 = nGb.A05;
                r4 = 1HI.A02;
                int i8 = nGb.A01;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj2);
                    return Unit.INSTANCE;
                }
                04M.A01(obj2);
                Sen sen4 = (Sen) this.A01;
                afs afsVar4 = (afs) obj;
                if (afsVar4 instanceof 8Jm) {
                    NWW nww = (NWW) HqD.A0n(afsVar4);
                    String strName2 = null;
                    if (nww == null || (nwvDcq2 = nww.Dcq()) == null || (immutableListBZF2 = nwvDcq2.BZF()) == null || (nwu2 = (NWU) QJb.A10(immutableListBZF2)) == null || (nz0CQE2 = nwu2.CQE()) == null) {
                        immutableListCu4 = null;
                    } else {
                        immutableListCu4 = nz0CQE2.Cu4();
                        if (immutableListCu4 != null) {
                            Iterator it4 = immutableListCu4.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    InterfaceC6882NYz interfaceC6882NYz = (InterfaceC6882NYz) it4.next();
                                    if (interfaceC6882NYz == null || (interfaceC6928NaJAFz = interfaceC6882NYz.AFz()) == null) {
                                    }
                                }
                                arrayListA0z = 001.A0z();
                                it = immutableListCu4.iterator();
                                while (it.hasNext()) {
                                    interfaceC6815NWkAG0 = ((InterfaceC6882NYz) it.next()).AG0();
                                    if (interfaceC6815NWkAG0 != null) {
                                        c4840McXA00 = AbstractC5342Mmm.A00(interfaceC6815NWkAG0, (ImageAspectRatio) this.A00, this.A02, this.A03, null, null, null);
                                        if (c4840McXA00 != null) {
                                            arrayListA0z.add(c4840McXA00);
                                        }
                                    }
                                }
                                gccBdu = interfaceC6928NaJAFz != null ? interfaceC6928NaJAFz.Bdu() : null;
                                if (gccBdu == gcC.A02) {
                                    if (interfaceC6928NaJAFz != null) {
                                        gccBdu2 = interfaceC6928NaJAFz.Bdu();
                                    } else {
                                        gccBdu2 = null;
                                    }
                                    if (gccBdu2 == gcC.A04) {
                                        if (nww != null || (nwvDcq = nww.Dcq()) == null || (immutableListBZF = nwvDcq.BZF()) == null || (nwu = (NWU) QJb.A10(immutableListBZF)) == null || (nz0CQE = nwu.CQE()) == null || (nwtCnU = nz0CQE.CnU()) == null) {
                                            interfaceC6946NabDOs = null;
                                        } else {
                                            interfaceC6946NabDOs = nwtCnU.DOs();
                                        }
                                        String strDQv13 = interfaceC6928NaJAFz.DQv();
                                        if (interfaceC6946NabDOs != null) {
                                            strDJW = interfaceC6946NabDOs.DJW();
                                            strB9r = interfaceC6946NabDOs.B9r();
                                            strBBZ = interfaceC6946NabDOs.BBZ();
                                            strBUJ = interfaceC6946NabDOs.BUJ();
                                            jFlB7X = interfaceC6946NabDOs.B7X();
                                            if (jFlB7X != null) {
                                                strName2 = jFlB7X.name();
                                            }
                                        } else {
                                            strDJW = null;
                                            strB9r = null;
                                            strBBZ = null;
                                            strBUJ = null;
                                        }
                                        objA04 = new ImagineError.QuotaExhausted(strDQv13, strDJW, strB9r, strBBZ, strBUJ, strName2);
                                    } else {
                                        if (interfaceC6928NaJAFz != null) {
                                            gccBdu3 = interfaceC6928NaJAFz.Bdu();
                                        } else {
                                            gccBdu3 = null;
                                        }
                                        if (gccBdu3 == gcC.A03) {
                                            if (nww != null) {
                                                interfaceC6946NabDOs = null;
                                            } else {
                                                interfaceC6946NabDOs = null;
                                            }
                                            String strDQv14 = interfaceC6928NaJAFz.DQv();
                                            if (interfaceC6946NabDOs != null) {
                                                strDJW = interfaceC6946NabDOs.DJW();
                                                strB9r = interfaceC6946NabDOs.B9r();
                                                strBBZ = interfaceC6946NabDOs.BBZ();
                                                strBUJ = interfaceC6946NabDOs.BUJ();
                                                jFlB7X = interfaceC6946NabDOs.B7X();
                                                if (jFlB7X != null) {
                                                    strName2 = jFlB7X.name();
                                                }
                                            } else {
                                                strDJW = null;
                                                strB9r = null;
                                                strBBZ = null;
                                                strBUJ = null;
                                            }
                                            objA04 = new ImagineError.QuotaExhausted(strDQv14, strDJW, strB9r, strBBZ, strBUJ, strName2);
                                        } else if (arrayListA0z == null && !arrayListA0z.isEmpty()) {
                                            r0 = AbstractC1600L6t.A0e(arrayListA0z);
                                        } else if (interfaceC6928NaJAFz != null) {
                                            objA04 = new ImagineError.Unknown(interfaceC6928NaJAFz.getMessage(), interfaceC6928NaJAFz.Ayz());
                                        } else {
                                            objA04 = new ImagineError.Unknown(null, true);
                                        }
                                    }
                                    objA00 = NGb.A00(r0, nGb, sen4);
                                    if (objA00 == r4) {
                                        return r4;
                                    }
                                    return Unit.INSTANCE;
                                }
                                objA04 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
                            }
                        }
                        if (gccBdu == gcC.A02) {
                            if (interfaceC6928NaJAFz != null) {
                                gccBdu2 = interfaceC6928NaJAFz.Bdu();
                            } else {
                                gccBdu2 = null;
                            }
                            if (gccBdu2 == gcC.A04) {
                                if (nww != null) {
                                    interfaceC6946NabDOs = null;
                                } else {
                                    interfaceC6946NabDOs = null;
                                }
                                String strDQv15 = interfaceC6928NaJAFz.DQv();
                                if (interfaceC6946NabDOs != null) {
                                    strDJW = interfaceC6946NabDOs.DJW();
                                    strB9r = interfaceC6946NabDOs.B9r();
                                    strBBZ = interfaceC6946NabDOs.BBZ();
                                    strBUJ = interfaceC6946NabDOs.BUJ();
                                    jFlB7X = interfaceC6946NabDOs.B7X();
                                    if (jFlB7X != null) {
                                        strName2 = jFlB7X.name();
                                    }
                                } else {
                                    strDJW = null;
                                    strB9r = null;
                                    strBBZ = null;
                                    strBUJ = null;
                                }
                                objA04 = new ImagineError.QuotaExhausted(strDQv15, strDJW, strB9r, strBBZ, strBUJ, strName2);
                            } else {
                                if (interfaceC6928NaJAFz != null) {
                                    gccBdu3 = interfaceC6928NaJAFz.Bdu();
                                } else {
                                    gccBdu3 = null;
                                }
                                if (gccBdu3 == gcC.A03) {
                                    if (arrayListA0z == null) {
                                    }
                                    if (interfaceC6928NaJAFz != null) {
                                        objA04 = new ImagineError.Unknown(interfaceC6928NaJAFz.getMessage(), interfaceC6928NaJAFz.Ayz());
                                    } else {
                                        objA04 = new ImagineError.Unknown(null, true);
                                    }
                                } else {
                                    if (nww != null) {
                                        interfaceC6946NabDOs = null;
                                    } else {
                                        interfaceC6946NabDOs = null;
                                    }
                                    String strDQv16 = interfaceC6928NaJAFz.DQv();
                                    if (interfaceC6946NabDOs != null) {
                                        strDJW = interfaceC6946NabDOs.DJW();
                                        strB9r = interfaceC6946NabDOs.B9r();
                                        strBBZ = interfaceC6946NabDOs.BBZ();
                                        strBUJ = interfaceC6946NabDOs.BUJ();
                                        jFlB7X = interfaceC6946NabDOs.B7X();
                                        if (jFlB7X != null) {
                                            strName2 = jFlB7X.name();
                                        }
                                    } else {
                                        strDJW = null;
                                        strB9r = null;
                                        strBBZ = null;
                                        strBUJ = null;
                                    }
                                    objA04 = new ImagineError.QuotaExhausted(strDQv16, strDJW, strB9r, strBBZ, strBUJ, strName2);
                                }
                            }
                            objA00 = NGb.A00(r0, nGb, sen4);
                            if (objA00 == r4) {
                                return r4;
                            }
                            return Unit.INSTANCE;
                        }
                        objA04 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
                    }
                    interfaceC6928NaJAFz = null;
                    if (immutableListCu4 == null) {
                        arrayListA0z = null;
                    } else {
                        arrayListA0z = 001.A0z();
                        it = immutableListCu4.iterator();
                        while (it.hasNext()) {
                            interfaceC6815NWkAG0 = ((InterfaceC6882NYz) it.next()).AG0();
                            if (interfaceC6815NWkAG0 != null) {
                                c4840McXA00 = AbstractC5342Mmm.A00(interfaceC6815NWkAG0, (ImageAspectRatio) this.A00, this.A02, this.A03, null, null, null);
                                if (c4840McXA00 != null) {
                                    arrayListA0z.add(c4840McXA00);
                                }
                            }
                        }
                        if (interfaceC6928NaJAFz != null) {
                        }
                        if (gccBdu == gcC.A02) {
                            if (interfaceC6928NaJAFz != null) {
                                gccBdu2 = interfaceC6928NaJAFz.Bdu();
                            } else {
                                gccBdu2 = null;
                            }
                            if (gccBdu2 == gcC.A04) {
                                if (nww != null) {
                                    interfaceC6946NabDOs = null;
                                } else {
                                    interfaceC6946NabDOs = null;
                                }
                                String strDQv17 = interfaceC6928NaJAFz.DQv();
                                if (interfaceC6946NabDOs != null) {
                                    strDJW = interfaceC6946NabDOs.DJW();
                                    strB9r = interfaceC6946NabDOs.B9r();
                                    strBBZ = interfaceC6946NabDOs.BBZ();
                                    strBUJ = interfaceC6946NabDOs.BUJ();
                                    jFlB7X = interfaceC6946NabDOs.B7X();
                                    if (jFlB7X != null) {
                                        strName2 = jFlB7X.name();
                                    }
                                } else {
                                    strDJW = null;
                                    strB9r = null;
                                    strBBZ = null;
                                    strBUJ = null;
                                }
                                objA04 = new ImagineError.QuotaExhausted(strDQv17, strDJW, strB9r, strBBZ, strBUJ, strName2);
                            } else {
                                if (interfaceC6928NaJAFz != null) {
                                    gccBdu3 = interfaceC6928NaJAFz.Bdu();
                                } else {
                                    gccBdu3 = null;
                                }
                                if (gccBdu3 == gcC.A03) {
                                    if (arrayListA0z == null) {
                                    }
                                    if (interfaceC6928NaJAFz != null) {
                                        objA04 = new ImagineError.Unknown(interfaceC6928NaJAFz.getMessage(), interfaceC6928NaJAFz.Ayz());
                                    } else {
                                        objA04 = new ImagineError.Unknown(null, true);
                                    }
                                } else {
                                    if (nww != null) {
                                        interfaceC6946NabDOs = null;
                                    } else {
                                        interfaceC6946NabDOs = null;
                                    }
                                    String strDQv18 = interfaceC6928NaJAFz.DQv();
                                    if (interfaceC6946NabDOs != null) {
                                        strDJW = interfaceC6946NabDOs.DJW();
                                        strB9r = interfaceC6946NabDOs.B9r();
                                        strBBZ = interfaceC6946NabDOs.BBZ();
                                        strBUJ = interfaceC6946NabDOs.BUJ();
                                        jFlB7X = interfaceC6946NabDOs.B7X();
                                        if (jFlB7X != null) {
                                            strName2 = jFlB7X.name();
                                        }
                                    } else {
                                        strDJW = null;
                                        strB9r = null;
                                        strBBZ = null;
                                        strBUJ = null;
                                    }
                                    objA04 = new ImagineError.QuotaExhausted(strDQv18, strDJW, strB9r, strBBZ, strBUJ, strName2);
                                }
                            }
                            objA00 = NGb.A00(r0, nGb, sen4);
                            if (objA00 == r4) {
                                return r4;
                            }
                            return Unit.INSTANCE;
                        }
                        objA04 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
                    }
                    if (gccBdu == gcC.A02) {
                        if (interfaceC6928NaJAFz != null) {
                            gccBdu2 = interfaceC6928NaJAFz.Bdu();
                        } else {
                            gccBdu2 = null;
                        }
                        if (gccBdu2 == gcC.A04) {
                            if (nww != null) {
                                interfaceC6946NabDOs = null;
                            } else {
                                interfaceC6946NabDOs = null;
                            }
                            String strDQv19 = interfaceC6928NaJAFz.DQv();
                            if (interfaceC6946NabDOs != null) {
                                strDJW = interfaceC6946NabDOs.DJW();
                                strB9r = interfaceC6946NabDOs.B9r();
                                strBBZ = interfaceC6946NabDOs.BBZ();
                                strBUJ = interfaceC6946NabDOs.BUJ();
                                jFlB7X = interfaceC6946NabDOs.B7X();
                                if (jFlB7X != null) {
                                    strName2 = jFlB7X.name();
                                }
                            } else {
                                strDJW = null;
                                strB9r = null;
                                strBBZ = null;
                                strBUJ = null;
                            }
                            objA04 = new ImagineError.QuotaExhausted(strDQv19, strDJW, strB9r, strBBZ, strBUJ, strName2);
                        } else {
                            if (interfaceC6928NaJAFz != null) {
                                gccBdu3 = interfaceC6928NaJAFz.Bdu();
                            } else {
                                gccBdu3 = null;
                            }
                            if (gccBdu3 == gcC.A03) {
                                if (arrayListA0z == null) {
                                }
                                if (interfaceC6928NaJAFz != null) {
                                    objA04 = new ImagineError.Unknown(interfaceC6928NaJAFz.getMessage(), interfaceC6928NaJAFz.Ayz());
                                } else {
                                    objA04 = new ImagineError.Unknown(null, true);
                                }
                            } else {
                                if (nww != null) {
                                    interfaceC6946NabDOs = null;
                                } else {
                                    interfaceC6946NabDOs = null;
                                }
                                String strDQv110 = interfaceC6928NaJAFz.DQv();
                                if (interfaceC6946NabDOs != null) {
                                    strDJW = interfaceC6946NabDOs.DJW();
                                    strB9r = interfaceC6946NabDOs.B9r();
                                    strBBZ = interfaceC6946NabDOs.BBZ();
                                    strBUJ = interfaceC6946NabDOs.BUJ();
                                    jFlB7X = interfaceC6946NabDOs.B7X();
                                    if (jFlB7X != null) {
                                        strName2 = jFlB7X.name();
                                    }
                                } else {
                                    strDJW = null;
                                    strB9r = null;
                                    strBBZ = null;
                                    strBUJ = null;
                                }
                                objA04 = new ImagineError.QuotaExhausted(strDQv110, strDJW, strB9r, strBBZ, strBUJ, strName2);
                            }
                        }
                        objA00 = NGb.A00(r0, nGb, sen4);
                        if (objA00 == r4) {
                            return r4;
                        }
                        return Unit.INSTANCE;
                    }
                    objA04 = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz.getMessage());
                } else {
                    if (!(afsVar4 instanceof M4F)) {
                        throw 18k.A1A();
                    }
                    objA04 = AbstractC5342Mmm.A04((MJA) ((M4F) afsVar4).A00);
                }
                r0 = M4F.A00(objA04);
                objA00 = NGb.A00(r0, nGb, sen4);
                if (objA00 == r4) {
                    return r4;
                }
                return Unit.INSTANCE;
            default:
                if (r21 instanceof NGb) {
                    nGb5 = (NGb) r21;
                    if (nGb5.$t == 18) {
                        int i9 = nGb5.A01;
                        if ((i9 & Integer.MIN_VALUE) != 0) {
                            nGb5.A01 = i9 - Integer.MIN_VALUE;
                        } else {
                            nGb5 = new NGb(this, r21, 18);
                        }
                    } else {
                        nGb5 = new NGb(this, r21, 18);
                    }
                } else {
                    nGb5 = new NGb(this, r21, 18);
                }
                obj3 = nGb5.A05;
                r4 = 1HI.A02;
                int i10 = nGb5.A01;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj3);
                    return Unit.INSTANCE;
                }
                04M.A01(obj3);
                Sen sen5 = (Sen) this.A01;
                afs afsVar5 = (afs) obj;
                if (afsVar5 instanceof 8Jm) {
                    NWP nwp2 = (NWP) HqD.A0n(afsVar5);
                    String strDQv20 = null;
                    if (nwp2 == null || (interfaceC6895NZmDd7 = nwp2.Dd4()) == null) {
                        immutableListCu7 = null;
                    } else {
                        immutableListCu7 = interfaceC6895NZmDd7.Cu4();
                        if (immutableListCu7 != null && (interfaceC6880NYx = (InterfaceC6880NYx) QJb.A10(immutableListCu7)) != null) {
                            interfaceC6928NaJAFz3 = interfaceC6880NYx.AFz();
                        }
                        interfaceC6895NZmDd6 = nwp2.Dd4();
                        if (interfaceC6895NZmDd6 != null) {
                            strDLA2 = interfaceC6895NZmDd6.DLA();
                        } else {
                            strDLA2 = null;
                            if (nwp2 == null) {
                                id2 = null;
                            }
                            if (immutableListCu7 != null) {
                                ArrayList arrayListA0z5 = 001.A0z();
                                for (InterfaceC6880NYx interfaceC6880NYx4 : immutableListCu7) {
                                    interfaceC6815NWkAG2 = interfaceC6880NYx4.AG0();
                                    if (interfaceC6815NWkAG2 != null || (interfaceC6987NbGBxD2 = interfaceC6815NWkAG2.BxD()) == null || (strD5X2 = interfaceC6987NbGBxD2.D5X()) == null) {
                                        strD5X2 = this.A02;
                                    }
                                    interfaceC6815NWkAG3 = interfaceC6880NYx4.AG0();
                                    if (interfaceC6815NWkAG3 == null && (imagineGeneratedMediaA05 = AbstractC5342Mmm.A05(null, interfaceC6815NWkAG3, (ImageAspectRatio) this.A00, null, strD5X2, this.A02, strDLA2, id2, this.A03, null)) != null) {
                                        arrayListA0z5.add(imagineGeneratedMediaA05);
                                    }
                                }
                                r3 = AbstractC1600L6t.A0e(arrayListA0z5);
                            } else {
                                if (interfaceC6928NaJAFz3 != null) {
                                    gccBdu7 = interfaceC6928NaJAFz3.Bdu();
                                } else {
                                    gccBdu7 = null;
                                }
                                if (gccBdu7 == gcC.A02) {
                                    unknown = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz3.getMessage());
                                } else {
                                    if (interfaceC6928NaJAFz3 != null) {
                                        strDQv20 = interfaceC6928NaJAFz3.DQv();
                                        zAyz = interfaceC6928NaJAFz3.Ayz();
                                    } else {
                                        zAyz = true;
                                    }
                                    unknown = new ImagineError.Unknown(strDQv20, zAyz);
                                }
                                r3 = M4F.A00(unknown);
                            }
                        }
                        interfaceC6895NZmDd5 = nwp2.Dd4();
                        if (interfaceC6895NZmDd5 != null || (nwoDQM = interfaceC6895NZmDd5.DQM()) == null) {
                            id2 = null;
                        } else {
                            id2 = nwoDQM.getId();
                        }
                        if (immutableListCu7 != null) {
                            ArrayList arrayListA0z6 = 001.A0z();
                            while (r7.hasNext()) {
                                interfaceC6815NWkAG2 = interfaceC6880NYx4.AG0();
                                if (interfaceC6815NWkAG2 != null) {
                                    strD5X2 = this.A02;
                                } else {
                                    strD5X2 = this.A02;
                                }
                                interfaceC6815NWkAG3 = interfaceC6880NYx4.AG0();
                                if (interfaceC6815NWkAG3 == null) {
                                }
                            }
                            r3 = AbstractC1600L6t.A0e(arrayListA0z6);
                        } else {
                            if (interfaceC6928NaJAFz3 != null) {
                                gccBdu7 = interfaceC6928NaJAFz3.Bdu();
                            } else {
                                gccBdu7 = null;
                            }
                            if (gccBdu7 == gcC.A02) {
                                unknown = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz3.getMessage());
                            } else {
                                if (interfaceC6928NaJAFz3 != null) {
                                    strDQv20 = interfaceC6928NaJAFz3.DQv();
                                    zAyz = interfaceC6928NaJAFz3.Ayz();
                                } else {
                                    zAyz = true;
                                }
                                unknown = new ImagineError.Unknown(strDQv20, zAyz);
                            }
                            r3 = M4F.A00(unknown);
                        }
                    }
                    interfaceC6928NaJAFz3 = null;
                    if (nwp2 != null) {
                        interfaceC6895NZmDd6 = nwp2.Dd4();
                        if (interfaceC6895NZmDd6 != null) {
                            strDLA2 = interfaceC6895NZmDd6.DLA();
                        } else {
                            strDLA2 = null;
                            if (nwp2 == null) {
                            }
                            if (immutableListCu7 != null) {
                                ArrayList arrayListA0z7 = 001.A0z();
                                while (r7.hasNext()) {
                                    interfaceC6815NWkAG2 = interfaceC6880NYx4.AG0();
                                    if (interfaceC6815NWkAG2 != null) {
                                        strD5X2 = this.A02;
                                    } else {
                                        strD5X2 = this.A02;
                                    }
                                    interfaceC6815NWkAG3 = interfaceC6880NYx4.AG0();
                                    if (interfaceC6815NWkAG3 == null) {
                                    }
                                }
                                r3 = AbstractC1600L6t.A0e(arrayListA0z7);
                            } else {
                                if (interfaceC6928NaJAFz3 != null) {
                                    gccBdu7 = interfaceC6928NaJAFz3.Bdu();
                                } else {
                                    gccBdu7 = null;
                                }
                                if (gccBdu7 == gcC.A02) {
                                    unknown = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz3.getMessage());
                                } else {
                                    if (interfaceC6928NaJAFz3 != null) {
                                        strDQv20 = interfaceC6928NaJAFz3.DQv();
                                        zAyz = interfaceC6928NaJAFz3.Ayz();
                                    } else {
                                        zAyz = true;
                                    }
                                    unknown = new ImagineError.Unknown(strDQv20, zAyz);
                                }
                                r3 = M4F.A00(unknown);
                            }
                        }
                        interfaceC6895NZmDd5 = nwp2.Dd4();
                        if (interfaceC6895NZmDd5 != null) {
                        }
                        if (immutableListCu7 != null) {
                            ArrayList arrayListA0z8 = 001.A0z();
                            while (r7.hasNext()) {
                                interfaceC6815NWkAG2 = interfaceC6880NYx4.AG0();
                                if (interfaceC6815NWkAG2 != null) {
                                    strD5X2 = this.A02;
                                } else {
                                    strD5X2 = this.A02;
                                }
                                interfaceC6815NWkAG3 = interfaceC6880NYx4.AG0();
                                if (interfaceC6815NWkAG3 == null) {
                                }
                            }
                            r3 = AbstractC1600L6t.A0e(arrayListA0z8);
                        } else {
                            if (interfaceC6928NaJAFz3 != null) {
                                gccBdu7 = interfaceC6928NaJAFz3.Bdu();
                            } else {
                                gccBdu7 = null;
                            }
                            if (gccBdu7 == gcC.A02) {
                                unknown = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz3.getMessage());
                            } else {
                                if (interfaceC6928NaJAFz3 != null) {
                                    strDQv20 = interfaceC6928NaJAFz3.DQv();
                                    zAyz = interfaceC6928NaJAFz3.Ayz();
                                } else {
                                    zAyz = true;
                                }
                                unknown = new ImagineError.Unknown(strDQv20, zAyz);
                            }
                            r3 = M4F.A00(unknown);
                        }
                    } else {
                        strDLA2 = null;
                        if (nwp2 == null) {
                            interfaceC6895NZmDd5 = nwp2.Dd4();
                            if (interfaceC6895NZmDd5 != null) {
                            }
                        }
                        if (immutableListCu7 != null) {
                            ArrayList arrayListA0z9 = 001.A0z();
                            while (r7.hasNext()) {
                                interfaceC6815NWkAG2 = interfaceC6880NYx4.AG0();
                                if (interfaceC6815NWkAG2 != null) {
                                    strD5X2 = this.A02;
                                } else {
                                    strD5X2 = this.A02;
                                }
                                interfaceC6815NWkAG3 = interfaceC6880NYx4.AG0();
                                if (interfaceC6815NWkAG3 == null) {
                                }
                            }
                            r3 = AbstractC1600L6t.A0e(arrayListA0z9);
                        } else {
                            if (interfaceC6928NaJAFz3 != null) {
                                gccBdu7 = interfaceC6928NaJAFz3.Bdu();
                            } else {
                                gccBdu7 = null;
                            }
                            if (gccBdu7 == gcC.A02) {
                                unknown = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz3.getMessage());
                            } else {
                                if (interfaceC6928NaJAFz3 != null) {
                                    strDQv20 = interfaceC6928NaJAFz3.DQv();
                                    zAyz = interfaceC6928NaJAFz3.Ayz();
                                } else {
                                    zAyz = true;
                                }
                                unknown = new ImagineError.Unknown(strDQv20, zAyz);
                            }
                            r3 = M4F.A00(unknown);
                        }
                    }
                    id2 = null;
                    if (immutableListCu7 != null) {
                        ArrayList arrayListA0z10 = 001.A0z();
                        while (r7.hasNext()) {
                            interfaceC6815NWkAG2 = interfaceC6880NYx4.AG0();
                            if (interfaceC6815NWkAG2 != null) {
                                strD5X2 = this.A02;
                            } else {
                                strD5X2 = this.A02;
                            }
                            interfaceC6815NWkAG3 = interfaceC6880NYx4.AG0();
                            if (interfaceC6815NWkAG3 == null) {
                            }
                        }
                        r3 = AbstractC1600L6t.A0e(arrayListA0z10);
                    } else {
                        if (interfaceC6928NaJAFz3 != null) {
                            gccBdu7 = interfaceC6928NaJAFz3.Bdu();
                        } else {
                            gccBdu7 = null;
                        }
                        if (gccBdu7 == gcC.A02) {
                            unknown = new ImagineError.NoMEmuProfile(interfaceC6928NaJAFz3.getMessage());
                        } else {
                            if (interfaceC6928NaJAFz3 != null) {
                                strDQv20 = interfaceC6928NaJAFz3.DQv();
                                zAyz = interfaceC6928NaJAFz3.Ayz();
                            } else {
                                zAyz = true;
                            }
                            unknown = new ImagineError.Unknown(strDQv20, zAyz);
                        }
                        r3 = M4F.A00(unknown);
                    }
                } else {
                    if (!(afsVar5 instanceof M4F)) {
                        throw 18k.A1A();
                    }
                    r3 = M4F.A00(AbstractC5342Mmm.A04((MJA) ((M4F) afsVar5).A00));
                }
                objA00 = NGb.A00(r3, nGb5, sen5);
                if (objA00 == r4) {
                    return r4;
                }
                return Unit.INSTANCE;
        }
    }
}
