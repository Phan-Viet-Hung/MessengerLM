package X;

import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.payments.checkout.errors.dialog.PaymentsErrorActionDialog;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L8T implements 655 {
    public final int $t;
    public final Object A00;

    public L8T(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public void Edf(Throwable th) {
        switch (this.$t) {
            case 0:
                1PS r3 = ((C4280MJd) this.A00).A00;
                if (r3.A01 != null) {
                    r3.A0R(Fv6.A0I((Object) null, 1), C3763LyM.class, "updateState:FDSMultiSelectPatternRootComponent.updateSearchResults");
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(th);
                0sS.A0H("CloseFriendsListSizeFetcher", "Failed to fetch close friends list size", th);
                C1790LFh c1790LFh = ((C4624MWy) this.A00).A00;
                if (c1790LFh.isAdded() && ((Fragment) c1790LFh).mView != null) {
                    c1790LFh.A0O = null;
                    c1790LFh.A0P = true;
                    c1790LFh.A1j();
                    break;
                }
                break;
            case 5:
                NTC ntc = ((NlR) this.A00).A00;
                if (ntc != null) {
                    ntc.Ez6();
                }
                break;
            case 6:
                PaymentsErrorActionDialog paymentsErrorActionDialog = (PaymentsErrorActionDialog) this.A00;
                paymentsErrorActionDialog.A04.A07(paymentsErrorActionDialog.A05, paymentsErrorActionDialog.A03.A08, "error_flow_step");
                paymentsErrorActionDialog.A04.A05(PaymentsFlowStep.A06, paymentsErrorActionDialog.A05, th);
                PaymentsErrorActionDialog.A06(paymentsErrorActionDialog, 0Rv.A0N, null);
                break;
            case 7:
                MYC myc = (MYC) this.A00;
                myc.A00.removeCallbacks(myc.A01);
                myc.A02.invoke();
                break;
            case 8:
                C4660MYi c4660MYi = (C4660MYi) this.A00;
                c4660MYi.A05.invoke();
                2Vu r0 = c4660MYi.A01;
                Boolean boolA0L = 001.A0L();
                r0.A02(boolA0L);
                FbUserSession fbUserSession = c4660MYi.A02.A00;
                String str = c4660MYi.A03.A04;
                csz.A0a(str);
                XWI.A01(fbUserSession, boolA0L, str, -1L);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:126:0x024c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0266 A[LOOP:1: B:127:0x0260->B:129:0x0266, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:138:0x0298  */
    /* JADX WARN: Code duplicated, block: B:141:0x02b2 A[LOOP:2: B:139:0x02ac->B:141:0x02b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x02dc A[PHI: r6 r7 r8 r9 r12
      0x02dc: PHI (r6v1 X.Lcf) = (r6v0 X.Lcf), (r6v5 X.Lcf) binds: [B:135:0x0290, B:137:0x0296] A[DONT_GENERATE, DONT_INLINE]
      0x02dc: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v6 java.lang.String) binds: [B:135:0x0290, B:137:0x0296] A[DONT_GENERATE, DONT_INLINE]
      0x02dc: PHI (r8v3 java.lang.String) = (r8v2 java.lang.String), (r8v7 java.lang.String) binds: [B:135:0x0290, B:137:0x0296] A[DONT_GENERATE, DONT_INLINE]
      0x02dc: PHI (r9v3 java.lang.String) = (r9v2 java.lang.String), (r9v7 java.lang.String) binds: [B:135:0x0290, B:137:0x0296] A[DONT_GENERATE, DONT_INLINE]
      0x02dc: PHI (r12v3 java.lang.String) = (r12v2 java.lang.String), (r12v8 java.lang.String) binds: [B:135:0x0290, B:137:0x0296] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:146:0x02df A[PHI: r5 r6 r7 r8 r9 r12
      0x02df: PHI (r5v5 X.Lcf) = (r5v2 X.Lcf), (r5v7 X.Lcf) binds: [B:145:0x02dd, B:143:0x02d6] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r6v4 X.Lcf) = (r6v1 X.Lcf), (r6v5 X.Lcf) binds: [B:145:0x02dd, B:143:0x02d6] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r7v5 java.lang.String) = (r7v2 java.lang.String), (r7v6 java.lang.String) binds: [B:145:0x02dd, B:143:0x02d6] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r8v6 java.lang.String) = (r8v3 java.lang.String), (r8v7 java.lang.String) binds: [B:145:0x02dd, B:143:0x02d6] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r9v6 java.lang.String) = (r9v3 java.lang.String), (r9v7 java.lang.String) binds: [B:145:0x02dd, B:143:0x02d6] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r12v7 java.lang.String) = (r12v3 java.lang.String), (r12v8 java.lang.String) binds: [B:145:0x02dd, B:143:0x02d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:148:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:151:0x02ff A[LOOP:3: B:149:0x02f9->B:151:0x02ff, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:153:0x0323 A[PHI: r5 r6 r7 r8 r9 r12
      0x0323: PHI (r5v3 X.Lcf) = (r5v2 X.Lcf), (r5v5 X.Lcf) binds: [B:145:0x02dd, B:147:0x02e3] A[DONT_GENERATE, DONT_INLINE]
      0x0323: PHI (r6v2 X.Lcf) = (r6v1 X.Lcf), (r6v4 X.Lcf) binds: [B:145:0x02dd, B:147:0x02e3] A[DONT_GENERATE, DONT_INLINE]
      0x0323: PHI (r7v3 java.lang.String) = (r7v2 java.lang.String), (r7v5 java.lang.String) binds: [B:145:0x02dd, B:147:0x02e3] A[DONT_GENERATE, DONT_INLINE]
      0x0323: PHI (r8v4 java.lang.String) = (r8v3 java.lang.String), (r8v6 java.lang.String) binds: [B:145:0x02dd, B:147:0x02e3] A[DONT_GENERATE, DONT_INLINE]
      0x0323: PHI (r9v4 java.lang.String) = (r9v3 java.lang.String), (r9v6 java.lang.String) binds: [B:145:0x02dd, B:147:0x02e3] A[DONT_GENERATE, DONT_INLINE]
      0x0323: PHI (r12v4 java.lang.String) = (r12v3 java.lang.String), (r12v7 java.lang.String) binds: [B:145:0x02dd, B:147:0x02e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:156:0x032a  */
    /* JADX WARN: Code duplicated, block: B:162:0x039b  */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C4660MYi c4660MYi;
        NVR nvr;
        InterfaceC6941NaW interfaceC6941NaWCiR;
        String strDJW;
        String strBBb;
        String strDBP;
        String strCvP;
        String strCvQ;
        String strCQd;
        C2471Lcf c2471Lcf;
        C2471Lcf c2471Lcf2;
        C2471Lcf c2471Lcf3;
        EnumC4156MEa enumC4156MEaAty;
        String string;
        InterfaceC6886NZd interfaceC6886NZdCeL;
        ArrayList arrayListA02;
        InterfaceC6887NZe interfaceC6887NZeDF8;
        ArrayList arrayListA03;
        InterfaceC6885NZc interfaceC6885NZcBAS;
        ArrayList arrayListA04;
        NVT nvt;
        NVS nvsDe9;
        NUN nun;
        NUM numDUA;
        NUL nulAw9;
        NUK nukAJR;
        NYR nyrBhg;
        NTC ntc;
        C4604MWd c4604MWd;
        C2436Lbx c2436Lbx;
        boolean zDvW;
        NUS nus;
        NUR nurDUB;
        NUQ nuqAwA;
        NUP nupAJS;
        NYS nysBhh;
        switch (this.$t) {
            case 0:
                63B r5 = (63B) obj;
                C4280MJd c4280MJd = (C4280MJd) this.A00;
                PaginableList paginableListCno = (r5 == null || (nun = (NUN) r5.Cue()) == null || (numDUA = nun.DUA()) == null || (nulAw9 = numDUA.Aw9()) == null || (nukAJR = nulAw9.AJR()) == null || (nyrBhg = nukAJR.Bhg()) == null) ? null : nyrBhg.Cno();
                1PS r3 = c4280MJd.A00;
                if (r3.A01 != null) {
                    r3.A0R(Fv6.A0I(paginableListCno, 1), C3763LyM.class, "updateState:FDSMultiSelectPatternRootComponent.updateSearchResults");
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                5BA r6 = (5BA) obj;
                Integer numValueOf = null;
                if (r6 == null || (nus = (NUS) r6.A03) == null || (nurDUB = nus.DUB()) == null || (nuqAwA = nurDUB.AwA()) == null || (nupAJS = nuqAwA.AJS()) == null || (nysBhh = nupAJS.Bhh()) == null) {
                    zDvW = false;
                } else {
                    NUO nuoB2r = nysBhh.B2r();
                    numValueOf = nuoB2r != null ? Integer.valueOf(nuoB2r.CC3()) : null;
                    zDvW = nysBhh.DvW();
                }
                C1790LFh c1790LFh = ((C4624MWy) this.A00).A00;
                if (!c1790LFh.isAdded() || ((Fragment) c1790LFh).mView == null) {
                    return;
                }
                c1790LFh.A0N = numValueOf;
                c1790LFh.A0O = numValueOf;
                c1790LFh.A0Q = zDvW;
                c1790LFh.A0P = true;
                c1790LFh.A1j();
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                C1796LFo c1796LFo = (C1796LFo) this.A00;
                if (c1796LFo.isAdded()) {
                    C1796LFo.A03(c1796LFo, threadSummary);
                    return;
                }
                return;
            case 3:
                InterfaceC6753NUa interfaceC6753NUa = (InterfaceC6753NUa) HqB.A0X((63B) obj);
                List listA1L = null;
                if (interfaceC6753NUa != null) {
                    ImmutableList immutableListBnf = interfaceC6753NUa.Bnf();
                    ArrayList arrayListA05 = 39B.A02(immutableListBnf);
                    Iterator it = immutableListBnf.iterator();
                    while (it.hasNext()) {
                        InterfaceC6964Nat interfaceC6964NatAGO = ((NUZ) it.next()).AGO();
                        if (interfaceC6964NatAGO.getName() == null || interfaceC6964NatAGO.Bww() == null || interfaceC6964NatAGO.Btp() == null || interfaceC6964NatAGO.Bto() == null) {
                            c2436Lbx = null;
                        } else {
                            String name = interfaceC6964NatAGO.getName();
                            if (name == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            String strBww = interfaceC6964NatAGO.Bww();
                            if (strBww == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            String strBtp = interfaceC6964NatAGO.Btp();
                            if (strBtp == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            int iC3y = interfaceC6964NatAGO.C3y();
                            int iCRt = interfaceC6964NatAGO.CRt();
                            String strBto = interfaceC6964NatAGO.Bto();
                            if (strBto == null) {
                                throw 001.A0Q("Required value was null.");
                            }
                            String strBtn = interfaceC6964NatAGO.Btn();
                            c2436Lbx = new C2436Lbx();
                            c2436Lbx.A06 = name;
                            c2436Lbx.A05 = strBww;
                            c2436Lbx.A04 = strBtp;
                            c2436Lbx.A00 = iC3y;
                            c2436Lbx.A01 = iCRt;
                            c2436Lbx.A03 = strBto;
                            c2436Lbx.A02 = strBtn;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        arrayListA05.add(c2436Lbx);
                    }
                    listA1L = QJb.A1L(arrayListA05);
                }
                ML7 ml7 = ((C4603MWc) this.A00).A00;
                ml7.A03.set(listA1L);
                if (listA1L == null || (c4604MWd = ml7.A02) == null) {
                    return;
                }
                MLT mlt = c4604MWd.A00;
                C3831LzT c3831LzT = new C3831LzT();
                c3831LzT.A00 = listA1L;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                Fv6.A0E(mlt.A03).A00(mlt.A01, c3831LzT);
                return;
            case 4:
                List list = (List) obj;
                ntc = ((NlR) this.A00).A00;
                if (ntc == null) {
                    return;
                }
                if (list != null) {
                    ntc.Ez7(list);
                    return;
                }
                break;
            case 5:
                List list2 = (List) obj;
                ntc = ((NlR) this.A00).A00;
                if (ntc == null) {
                    return;
                }
                if (list2 != null) {
                    ntc.Ez8(list2);
                    return;
                }
                break;
            case 6:
                NV8 nv8 = (NV8) obj;
                PaymentsErrorActionDialog paymentsErrorActionDialog = (PaymentsErrorActionDialog) this.A00;
                paymentsErrorActionDialog.A04.A07(paymentsErrorActionDialog.A05, paymentsErrorActionDialog.A03.A08, "error_flow_step");
                paymentsErrorActionDialog.A04.A04(PaymentsFlowStep.A06, paymentsErrorActionDialog.A05, 7Bq.A00(540));
                PaymentsErrorActionDialog.A06(paymentsErrorActionDialog, 0Rv.A0Y, (nv8.BOO() == null || nv8.BOO().BKs() == null) ? null : nv8.BOO().BKs().BVl());
                return;
            case 7:
                63B r7 = (63B) obj;
                if (r7 != null && (nvt = (NVT) r7.Cue()) != null && (nvsDe9 = nvt.De9()) != null) {
                    nvsDe9.DBe();
                }
                MYC myc = (MYC) this.A00;
                myc.A00.removeCallbacks(myc.A01);
                myc.A02.invoke();
                return;
            case 8:
                63B r8 = (63B) obj;
                if (r8 == null || (nvr = (NVR) r8.Cue()) == null) {
                    c4660MYi = (C4660MYi) this.A00;
                } else {
                    InterfaceC6888NZf interfaceC6888NZfDe8 = nvr.De8();
                    C2441Lc8 c2441Lc8 = null;
                    String string2 = null;
                    c2441Lc8 = null;
                    if (interfaceC6888NZfDe8 != null && (interfaceC6941NaWCiR = interfaceC6888NZfDe8.CiR()) != null) {
                        InterfaceC6965Nau interfaceC6965NauDF2 = interfaceC6888NZfDe8.DF2();
                        InterfaceC6884NZb interfaceC6884NZbBya = interfaceC6888NZfDe8.Bya();
                        if (interfaceC6884NZbBya != null) {
                            strDJW = interfaceC6884NZbBya.DJW();
                            strBBb = interfaceC6884NZbBya.BBb();
                            strDBP = interfaceC6884NZbBya.DBP();
                        } else {
                            strDJW = null;
                            strBBb = null;
                            strDBP = null;
                        }
                        if (interfaceC6965NauDF2 != null) {
                            strCvP = interfaceC6965NauDF2.CvP();
                            strCvQ = interfaceC6965NauDF2.CvQ();
                            JFW jfwDRX = interfaceC6965NauDF2.DRX();
                            string2 = jfwDRX != null ? jfwDRX.toString() : null;
                            strCQd = interfaceC6965NauDF2.CQd();
                            interfaceC6885NZcBAS = interfaceC6965NauDF2.BAS();
                            if (interfaceC6885NZcBAS != null) {
                                String strDJW2 = interfaceC6885NZcBAS.DJW();
                                String strDBP2 = interfaceC6885NZcBAS.DBP();
                                ImmutableList<InterfaceC6858NYb> immutableListC18 = interfaceC6885NZcBAS.C18();
                                arrayListA04 = 39B.A02(immutableListC18);
                                for (InterfaceC6858NYb interfaceC6858NYb : immutableListC18) {
                                    String strDJW3 = interfaceC6858NYb.DJW();
                                    String strBti = interfaceC6858NYb.Bti();
                                    C2388LbB c2388LbB = new C2388LbB();
                                    c2388LbB.A01 = strDJW3;
                                    c2388LbB.A00 = strBti;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA04.add(c2388LbB);
                                }
                                c2471Lcf = new C2471Lcf(strDJW2, strDBP2, arrayListA04);
                            } else {
                                c2471Lcf = null;
                                if (interfaceC6965NauDF2 == null) {
                                    c2471Lcf2 = null;
                                    if (interfaceC6965NauDF2 != null) {
                                        interfaceC6886NZdCeL = interfaceC6965NauDF2.CeL();
                                        if (interfaceC6886NZdCeL != null) {
                                            String strDJW4 = interfaceC6886NZdCeL.DJW();
                                            String strDBP3 = interfaceC6886NZdCeL.DBP();
                                            ImmutableList<InterfaceC6859NYc> immutableListC19 = interfaceC6886NZdCeL.C18();
                                            arrayListA02 = 39B.A02(immutableListC19);
                                            for (InterfaceC6859NYc interfaceC6859NYc : immutableListC19) {
                                                String strDJW5 = interfaceC6859NYc.DJW();
                                                String strBti2 = interfaceC6859NYc.Bti();
                                                C2388LbB c2388LbB2 = new C2388LbB();
                                                c2388LbB2.A01 = strDJW5;
                                                c2388LbB2.A00 = strBti2;
                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                arrayListA02.add(c2388LbB2);
                                            }
                                            c2471Lcf3 = new C2471Lcf(strDJW4, strDBP3, arrayListA02);
                                        }
                                    }
                                    enumC4156MEaAty = interfaceC6941NaWCiR.Aty();
                                    if (enumC4156MEaAty != null) {
                                        string = enumC4156MEaAty.toString();
                                    } else {
                                        string = null;
                                    }
                                    String strDNE = interfaceC6941NaWCiR.DNE();
                                    String strDQx = interfaceC6941NaWCiR.DQx();
                                    String strBXV = interfaceC6941NaWCiR.BXV();
                                    String strCkj = interfaceC6941NaWCiR.Ckj();
                                    C2431Lbs c2431Lbs = new C2431Lbs();
                                    c2431Lbs.A00 = string;
                                    c2431Lbs.A03 = strDNE;
                                    c2431Lbs.A04 = strDQx;
                                    c2431Lbs.A01 = strBXV;
                                    c2431Lbs.A02 = strCkj;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    C2441Lc8 c2441Lc9 = new C2441Lc8();
                                    c2441Lc9.A06 = strDJW;
                                    c2441Lc9.A05 = strBBb;
                                    c2441Lc9.A04 = strDBP;
                                    c2441Lc9.A08 = strCvP;
                                    c2441Lc9.A09 = strCvQ;
                                    c2441Lc9.A0A = string2;
                                    c2441Lc9.A07 = strCQd;
                                    c2441Lc9.A00 = c2471Lcf;
                                    c2441Lc9.A02 = c2471Lcf2;
                                    c2441Lc9.A01 = c2471Lcf3;
                                    c2441Lc9.A03 = c2431Lbs;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c2441Lc8 = c2441Lc9;
                                }
                                c2471Lcf3 = null;
                                enumC4156MEaAty = interfaceC6941NaWCiR.Aty();
                                if (enumC4156MEaAty != null) {
                                    string = enumC4156MEaAty.toString();
                                } else {
                                    string = null;
                                }
                                String strDNE2 = interfaceC6941NaWCiR.DNE();
                                String strDQx2 = interfaceC6941NaWCiR.DQx();
                                String strBXV2 = interfaceC6941NaWCiR.BXV();
                                String strCkj2 = interfaceC6941NaWCiR.Ckj();
                                C2431Lbs c2431Lbs2 = new C2431Lbs();
                                c2431Lbs2.A00 = string;
                                c2431Lbs2.A03 = strDNE2;
                                c2431Lbs2.A04 = strDQx2;
                                c2431Lbs2.A01 = strBXV2;
                                c2431Lbs2.A02 = strCkj2;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C2441Lc8 c2441Lc10 = new C2441Lc8();
                                c2441Lc10.A06 = strDJW;
                                c2441Lc10.A05 = strBBb;
                                c2441Lc10.A04 = strDBP;
                                c2441Lc10.A08 = strCvP;
                                c2441Lc10.A09 = strCvQ;
                                c2441Lc10.A0A = string2;
                                c2441Lc10.A07 = strCQd;
                                c2441Lc10.A00 = c2471Lcf;
                                c2441Lc10.A02 = c2471Lcf2;
                                c2441Lc10.A01 = c2471Lcf3;
                                c2441Lc10.A03 = c2431Lbs2;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c2441Lc8 = c2441Lc10;
                            }
                            interfaceC6887NZeDF8 = interfaceC6965NauDF2.DF8();
                            if (interfaceC6887NZeDF8 != null) {
                                String strDJW6 = interfaceC6887NZeDF8.DJW();
                                String strDBP4 = interfaceC6887NZeDF8.DBP();
                                ImmutableList<InterfaceC6860NYd> immutableListC110 = interfaceC6887NZeDF8.C18();
                                arrayListA03 = 39B.A02(immutableListC110);
                                for (InterfaceC6860NYd interfaceC6860NYd : immutableListC110) {
                                    String strDJW7 = interfaceC6860NYd.DJW();
                                    String strBti3 = interfaceC6860NYd.Bti();
                                    C2388LbB c2388LbB3 = new C2388LbB();
                                    c2388LbB3.A01 = strDJW7;
                                    c2388LbB3.A00 = strBti3;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA03.add(c2388LbB3);
                                }
                                c2471Lcf2 = new C2471Lcf(strDJW6, strDBP4, arrayListA03);
                            } else {
                                c2471Lcf2 = null;
                                if (interfaceC6965NauDF2 != null) {
                                    c2471Lcf3 = null;
                                }
                                enumC4156MEaAty = interfaceC6941NaWCiR.Aty();
                                if (enumC4156MEaAty != null) {
                                    string = enumC4156MEaAty.toString();
                                } else {
                                    string = null;
                                }
                                String strDNE3 = interfaceC6941NaWCiR.DNE();
                                String strDQx3 = interfaceC6941NaWCiR.DQx();
                                String strBXV3 = interfaceC6941NaWCiR.BXV();
                                String strCkj3 = interfaceC6941NaWCiR.Ckj();
                                C2431Lbs c2431Lbs3 = new C2431Lbs();
                                c2431Lbs3.A00 = string;
                                c2431Lbs3.A03 = strDNE3;
                                c2431Lbs3.A04 = strDQx3;
                                c2431Lbs3.A01 = strBXV3;
                                c2431Lbs3.A02 = strCkj3;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C2441Lc8 c2441Lc11 = new C2441Lc8();
                                c2441Lc11.A06 = strDJW;
                                c2441Lc11.A05 = strBBb;
                                c2441Lc11.A04 = strDBP;
                                c2441Lc11.A08 = strCvP;
                                c2441Lc11.A09 = strCvQ;
                                c2441Lc11.A0A = string2;
                                c2441Lc11.A07 = strCQd;
                                c2441Lc11.A00 = c2471Lcf;
                                c2441Lc11.A02 = c2471Lcf2;
                                c2441Lc11.A01 = c2471Lcf3;
                                c2441Lc11.A03 = c2431Lbs3;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c2441Lc8 = c2441Lc11;
                            }
                            interfaceC6886NZdCeL = interfaceC6965NauDF2.CeL();
                            if (interfaceC6886NZdCeL != null) {
                                String strDJW8 = interfaceC6886NZdCeL.DJW();
                                String strDBP5 = interfaceC6886NZdCeL.DBP();
                                ImmutableList<InterfaceC6859NYc> immutableListC111 = interfaceC6886NZdCeL.C18();
                                arrayListA02 = 39B.A02(immutableListC111);
                                while (r15.hasNext()) {
                                    String strDJW9 = interfaceC6859NYc.DJW();
                                    String strBti4 = interfaceC6859NYc.Bti();
                                    C2388LbB c2388LbB4 = new C2388LbB();
                                    c2388LbB4.A01 = strDJW9;
                                    c2388LbB4.A00 = strBti4;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA02.add(c2388LbB4);
                                }
                                c2471Lcf3 = new C2471Lcf(strDJW8, strDBP5, arrayListA02);
                            } else {
                                c2471Lcf3 = null;
                            }
                            enumC4156MEaAty = interfaceC6941NaWCiR.Aty();
                            if (enumC4156MEaAty != null) {
                                string = enumC4156MEaAty.toString();
                            } else {
                                string = null;
                            }
                            String strDNE4 = interfaceC6941NaWCiR.DNE();
                            String strDQx4 = interfaceC6941NaWCiR.DQx();
                            String strBXV4 = interfaceC6941NaWCiR.BXV();
                            String strCkj4 = interfaceC6941NaWCiR.Ckj();
                            C2431Lbs c2431Lbs4 = new C2431Lbs();
                            c2431Lbs4.A00 = string;
                            c2431Lbs4.A03 = strDNE4;
                            c2431Lbs4.A04 = strDQx4;
                            c2431Lbs4.A01 = strBXV4;
                            c2431Lbs4.A02 = strCkj4;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C2441Lc8 c2441Lc12 = new C2441Lc8();
                            c2441Lc12.A06 = strDJW;
                            c2441Lc12.A05 = strBBb;
                            c2441Lc12.A04 = strDBP;
                            c2441Lc12.A08 = strCvP;
                            c2441Lc12.A09 = strCvQ;
                            c2441Lc12.A0A = string2;
                            c2441Lc12.A07 = strCQd;
                            c2441Lc12.A00 = c2471Lcf;
                            c2441Lc12.A02 = c2471Lcf2;
                            c2441Lc12.A01 = c2471Lcf3;
                            c2441Lc12.A03 = c2431Lbs4;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c2441Lc8 = c2441Lc12;
                        } else {
                            strCvP = null;
                            strCvQ = null;
                        }
                        if (interfaceC6965NauDF2 == null) {
                            strCQd = null;
                        } else {
                            strCQd = interfaceC6965NauDF2.CQd();
                            interfaceC6885NZcBAS = interfaceC6965NauDF2.BAS();
                            if (interfaceC6885NZcBAS != null) {
                                String strDJW10 = interfaceC6885NZcBAS.DJW();
                                String strDBP6 = interfaceC6885NZcBAS.DBP();
                                ImmutableList<InterfaceC6858NYb> immutableListC112 = interfaceC6885NZcBAS.C18();
                                arrayListA04 = 39B.A02(immutableListC112);
                                while (r6.hasNext()) {
                                    String strDJW11 = interfaceC6858NYb.DJW();
                                    String strBti5 = interfaceC6858NYb.Bti();
                                    C2388LbB c2388LbB5 = new C2388LbB();
                                    c2388LbB5.A01 = strDJW11;
                                    c2388LbB5.A00 = strBti5;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA04.add(c2388LbB5);
                                }
                                c2471Lcf = new C2471Lcf(strDJW10, strDBP6, arrayListA04);
                            }
                            interfaceC6887NZeDF8 = interfaceC6965NauDF2.DF8();
                            if (interfaceC6887NZeDF8 != null) {
                                String strDJW12 = interfaceC6887NZeDF8.DJW();
                                String strDBP7 = interfaceC6887NZeDF8.DBP();
                                ImmutableList<InterfaceC6860NYd> immutableListC113 = interfaceC6887NZeDF8.C18();
                                arrayListA03 = 39B.A02(immutableListC113);
                                while (r5.hasNext()) {
                                    String strDJW13 = interfaceC6860NYd.DJW();
                                    String strBti6 = interfaceC6860NYd.Bti();
                                    C2388LbB c2388LbB6 = new C2388LbB();
                                    c2388LbB6.A01 = strDJW13;
                                    c2388LbB6.A00 = strBti6;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA03.add(c2388LbB6);
                                }
                                c2471Lcf2 = new C2471Lcf(strDJW12, strDBP7, arrayListA03);
                            } else {
                                c2471Lcf2 = null;
                                if (interfaceC6965NauDF2 != null) {
                                    c2471Lcf3 = null;
                                }
                                enumC4156MEaAty = interfaceC6941NaWCiR.Aty();
                                if (enumC4156MEaAty != null) {
                                    string = enumC4156MEaAty.toString();
                                } else {
                                    string = null;
                                }
                                String strDNE5 = interfaceC6941NaWCiR.DNE();
                                String strDQx5 = interfaceC6941NaWCiR.DQx();
                                String strBXV5 = interfaceC6941NaWCiR.BXV();
                                String strCkj5 = interfaceC6941NaWCiR.Ckj();
                                C2431Lbs c2431Lbs5 = new C2431Lbs();
                                c2431Lbs5.A00 = string;
                                c2431Lbs5.A03 = strDNE5;
                                c2431Lbs5.A04 = strDQx5;
                                c2431Lbs5.A01 = strBXV5;
                                c2431Lbs5.A02 = strCkj5;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C2441Lc8 c2441Lc13 = new C2441Lc8();
                                c2441Lc13.A06 = strDJW;
                                c2441Lc13.A05 = strBBb;
                                c2441Lc13.A04 = strDBP;
                                c2441Lc13.A08 = strCvP;
                                c2441Lc13.A09 = strCvQ;
                                c2441Lc13.A0A = string2;
                                c2441Lc13.A07 = strCQd;
                                c2441Lc13.A00 = c2471Lcf;
                                c2441Lc13.A02 = c2471Lcf2;
                                c2441Lc13.A01 = c2471Lcf3;
                                c2441Lc13.A03 = c2431Lbs5;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c2441Lc8 = c2441Lc13;
                            }
                            interfaceC6886NZdCeL = interfaceC6965NauDF2.CeL();
                            if (interfaceC6886NZdCeL != null) {
                                String strDJW14 = interfaceC6886NZdCeL.DJW();
                                String strDBP8 = interfaceC6886NZdCeL.DBP();
                                ImmutableList<InterfaceC6859NYc> immutableListC114 = interfaceC6886NZdCeL.C18();
                                arrayListA02 = 39B.A02(immutableListC114);
                                while (r15.hasNext()) {
                                    String strDJW15 = interfaceC6859NYc.DJW();
                                    String strBti7 = interfaceC6859NYc.Bti();
                                    C2388LbB c2388LbB7 = new C2388LbB();
                                    c2388LbB7.A01 = strDJW15;
                                    c2388LbB7.A00 = strBti7;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA02.add(c2388LbB7);
                                }
                                c2471Lcf3 = new C2471Lcf(strDJW14, strDBP8, arrayListA02);
                            } else {
                                c2471Lcf3 = null;
                            }
                            enumC4156MEaAty = interfaceC6941NaWCiR.Aty();
                            if (enumC4156MEaAty != null) {
                                string = enumC4156MEaAty.toString();
                            } else {
                                string = null;
                            }
                            String strDNE6 = interfaceC6941NaWCiR.DNE();
                            String strDQx6 = interfaceC6941NaWCiR.DQx();
                            String strBXV6 = interfaceC6941NaWCiR.BXV();
                            String strCkj6 = interfaceC6941NaWCiR.Ckj();
                            C2431Lbs c2431Lbs6 = new C2431Lbs();
                            c2431Lbs6.A00 = string;
                            c2431Lbs6.A03 = strDNE6;
                            c2431Lbs6.A04 = strDQx6;
                            c2431Lbs6.A01 = strBXV6;
                            c2431Lbs6.A02 = strCkj6;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C2441Lc8 c2441Lc14 = new C2441Lc8();
                            c2441Lc14.A06 = strDJW;
                            c2441Lc14.A05 = strBBb;
                            c2441Lc14.A04 = strDBP;
                            c2441Lc14.A08 = strCvP;
                            c2441Lc14.A09 = strCvQ;
                            c2441Lc14.A0A = string2;
                            c2441Lc14.A07 = strCQd;
                            c2441Lc14.A00 = c2471Lcf;
                            c2441Lc14.A02 = c2471Lcf2;
                            c2441Lc14.A01 = c2471Lcf3;
                            c2441Lc14.A03 = c2431Lbs6;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c2441Lc8 = c2441Lc14;
                        }
                        c2471Lcf = null;
                        if (interfaceC6965NauDF2 == null) {
                            interfaceC6887NZeDF8 = interfaceC6965NauDF2.DF8();
                            if (interfaceC6887NZeDF8 != null) {
                                String strDJW16 = interfaceC6887NZeDF8.DJW();
                                String strDBP9 = interfaceC6887NZeDF8.DBP();
                                ImmutableList<InterfaceC6860NYd> immutableListC115 = interfaceC6887NZeDF8.C18();
                                arrayListA03 = 39B.A02(immutableListC115);
                                while (r5.hasNext()) {
                                    String strDJW17 = interfaceC6860NYd.DJW();
                                    String strBti8 = interfaceC6860NYd.Bti();
                                    C2388LbB c2388LbB8 = new C2388LbB();
                                    c2388LbB8.A01 = strDJW17;
                                    c2388LbB8.A00 = strBti8;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA03.add(c2388LbB8);
                                }
                                c2471Lcf2 = new C2471Lcf(strDJW16, strDBP9, arrayListA03);
                            } else {
                                c2471Lcf2 = null;
                                if (interfaceC6965NauDF2 != null) {
                                }
                                enumC4156MEaAty = interfaceC6941NaWCiR.Aty();
                                if (enumC4156MEaAty != null) {
                                    string = enumC4156MEaAty.toString();
                                } else {
                                    string = null;
                                }
                                String strDNE7 = interfaceC6941NaWCiR.DNE();
                                String strDQx7 = interfaceC6941NaWCiR.DQx();
                                String strBXV7 = interfaceC6941NaWCiR.BXV();
                                String strCkj7 = interfaceC6941NaWCiR.Ckj();
                                C2431Lbs c2431Lbs7 = new C2431Lbs();
                                c2431Lbs7.A00 = string;
                                c2431Lbs7.A03 = strDNE7;
                                c2431Lbs7.A04 = strDQx7;
                                c2431Lbs7.A01 = strBXV7;
                                c2431Lbs7.A02 = strCkj7;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C2441Lc8 c2441Lc15 = new C2441Lc8();
                                c2441Lc15.A06 = strDJW;
                                c2441Lc15.A05 = strBBb;
                                c2441Lc15.A04 = strDBP;
                                c2441Lc15.A08 = strCvP;
                                c2441Lc15.A09 = strCvQ;
                                c2441Lc15.A0A = string2;
                                c2441Lc15.A07 = strCQd;
                                c2441Lc15.A00 = c2471Lcf;
                                c2441Lc15.A02 = c2471Lcf2;
                                c2441Lc15.A01 = c2471Lcf3;
                                c2441Lc15.A03 = c2431Lbs7;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c2441Lc8 = c2441Lc15;
                            }
                            interfaceC6886NZdCeL = interfaceC6965NauDF2.CeL();
                            if (interfaceC6886NZdCeL != null) {
                                String strDJW18 = interfaceC6886NZdCeL.DJW();
                                String strDBP10 = interfaceC6886NZdCeL.DBP();
                                ImmutableList<InterfaceC6859NYc> immutableListC116 = interfaceC6886NZdCeL.C18();
                                arrayListA02 = 39B.A02(immutableListC116);
                                while (r15.hasNext()) {
                                    String strDJW19 = interfaceC6859NYc.DJW();
                                    String strBti9 = interfaceC6859NYc.Bti();
                                    C2388LbB c2388LbB9 = new C2388LbB();
                                    c2388LbB9.A01 = strDJW19;
                                    c2388LbB9.A00 = strBti9;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA02.add(c2388LbB9);
                                }
                                c2471Lcf3 = new C2471Lcf(strDJW18, strDBP10, arrayListA02);
                            }
                            enumC4156MEaAty = interfaceC6941NaWCiR.Aty();
                            if (enumC4156MEaAty != null) {
                                string = enumC4156MEaAty.toString();
                            } else {
                                string = null;
                            }
                            String strDNE8 = interfaceC6941NaWCiR.DNE();
                            String strDQx8 = interfaceC6941NaWCiR.DQx();
                            String strBXV8 = interfaceC6941NaWCiR.BXV();
                            String strCkj8 = interfaceC6941NaWCiR.Ckj();
                            C2431Lbs c2431Lbs8 = new C2431Lbs();
                            c2431Lbs8.A00 = string;
                            c2431Lbs8.A03 = strDNE8;
                            c2431Lbs8.A04 = strDQx8;
                            c2431Lbs8.A01 = strBXV8;
                            c2431Lbs8.A02 = strCkj8;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C2441Lc8 c2441Lc16 = new C2441Lc8();
                            c2441Lc16.A06 = strDJW;
                            c2441Lc16.A05 = strBBb;
                            c2441Lc16.A04 = strDBP;
                            c2441Lc16.A08 = strCvP;
                            c2441Lc16.A09 = strCvQ;
                            c2441Lc16.A0A = string2;
                            c2441Lc16.A07 = strCQd;
                            c2441Lc16.A00 = c2471Lcf;
                            c2441Lc16.A02 = c2471Lcf2;
                            c2441Lc16.A01 = c2471Lcf3;
                            c2441Lc16.A03 = c2431Lbs8;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c2441Lc8 = c2441Lc16;
                        } else {
                            c2471Lcf2 = null;
                            if (interfaceC6965NauDF2 != null) {
                                interfaceC6886NZdCeL = interfaceC6965NauDF2.CeL();
                                if (interfaceC6886NZdCeL != null) {
                                    String strDJW110 = interfaceC6886NZdCeL.DJW();
                                    String strDBP11 = interfaceC6886NZdCeL.DBP();
                                    ImmutableList<InterfaceC6859NYc> immutableListC117 = interfaceC6886NZdCeL.C18();
                                    arrayListA02 = 39B.A02(immutableListC117);
                                    while (r15.hasNext()) {
                                        String strDJW111 = interfaceC6859NYc.DJW();
                                        String strBti10 = interfaceC6859NYc.Bti();
                                        C2388LbB c2388LbB10 = new C2388LbB();
                                        c2388LbB10.A01 = strDJW111;
                                        c2388LbB10.A00 = strBti10;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA02.add(c2388LbB10);
                                    }
                                    c2471Lcf3 = new C2471Lcf(strDJW110, strDBP11, arrayListA02);
                                }
                            }
                            enumC4156MEaAty = interfaceC6941NaWCiR.Aty();
                            if (enumC4156MEaAty != null) {
                                string = enumC4156MEaAty.toString();
                            } else {
                                string = null;
                            }
                            String strDNE9 = interfaceC6941NaWCiR.DNE();
                            String strDQx9 = interfaceC6941NaWCiR.DQx();
                            String strBXV9 = interfaceC6941NaWCiR.BXV();
                            String strCkj9 = interfaceC6941NaWCiR.Ckj();
                            C2431Lbs c2431Lbs9 = new C2431Lbs();
                            c2431Lbs9.A00 = string;
                            c2431Lbs9.A03 = strDNE9;
                            c2431Lbs9.A04 = strDQx9;
                            c2431Lbs9.A01 = strBXV9;
                            c2431Lbs9.A02 = strCkj9;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C2441Lc8 c2441Lc17 = new C2441Lc8();
                            c2441Lc17.A06 = strDJW;
                            c2441Lc17.A05 = strBBb;
                            c2441Lc17.A04 = strDBP;
                            c2441Lc17.A08 = strCvP;
                            c2441Lc17.A09 = strCvQ;
                            c2441Lc17.A0A = string2;
                            c2441Lc17.A07 = strCQd;
                            c2441Lc17.A00 = c2471Lcf;
                            c2441Lc17.A02 = c2471Lcf2;
                            c2441Lc17.A01 = c2471Lcf3;
                            c2441Lc17.A03 = c2431Lbs9;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c2441Lc8 = c2441Lc17;
                        }
                        c2471Lcf3 = null;
                        enumC4156MEaAty = interfaceC6941NaWCiR.Aty();
                        if (enumC4156MEaAty != null) {
                            string = enumC4156MEaAty.toString();
                        } else {
                            string = null;
                        }
                        String strDNE10 = interfaceC6941NaWCiR.DNE();
                        String strDQx10 = interfaceC6941NaWCiR.DQx();
                        String strBXV10 = interfaceC6941NaWCiR.BXV();
                        String strCkj10 = interfaceC6941NaWCiR.Ckj();
                        C2431Lbs c2431Lbs10 = new C2431Lbs();
                        c2431Lbs10.A00 = string;
                        c2431Lbs10.A03 = strDNE10;
                        c2431Lbs10.A04 = strDQx10;
                        c2431Lbs10.A01 = strBXV10;
                        c2431Lbs10.A02 = strCkj10;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C2441Lc8 c2441Lc18 = new C2441Lc8();
                        c2441Lc18.A06 = strDJW;
                        c2441Lc18.A05 = strBBb;
                        c2441Lc18.A04 = strDBP;
                        c2441Lc18.A08 = strCvP;
                        c2441Lc18.A09 = strCvQ;
                        c2441Lc18.A0A = string2;
                        c2441Lc18.A07 = strCQd;
                        c2441Lc18.A00 = c2471Lcf;
                        c2441Lc18.A02 = c2471Lcf2;
                        c2441Lc18.A01 = c2471Lcf3;
                        c2441Lc18.A03 = c2431Lbs10;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c2441Lc8 = c2441Lc18;
                    }
                    c4660MYi = (C4660MYi) this.A00;
                    if (c2441Lc8 != null) {
                        c4660MYi.A05.invoke();
                        c4660MYi.A00.A02(c2441Lc8);
                        c4660MYi.A01.A01();
                        FbUserSession fbUserSession = c4660MYi.A02.A00;
                        String str = c4660MYi.A03.A04;
                        csz.A0a(str);
                        XWI.A01(fbUserSession, 001.A0M(), str, -1L);
                        return;
                    }
                }
                c4660MYi.A05.invoke();
                2Vu r0 = c4660MYi.A01;
                Boolean boolA0L = 001.A0L();
                r0.A02(boolA0L);
                FbUserSession fbUserSession2 = c4660MYi.A02.A00;
                String str2 = c4660MYi.A03.A04;
                csz.A0a(str2);
                XWI.A01(fbUserSession2, boolA0L, str2, -1L);
                return;
            default:
                M2D m2d = (M2D) this.A00;
                ((1mW) m2d.A01.get()).A0O(m2d.A00, "new_res_expiration_ack_action");
                return;
        }
        ntc.Ez6();
    }
}
