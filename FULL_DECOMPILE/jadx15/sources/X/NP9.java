package X;

import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.homebase.HomebaseNuxLauncher;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.rsys.videorender.gen.VideoRenderApi;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NP9 extends Vuw implements fum {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NP9(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        super(2);
        this.$t = i;
        this.A05 = obj5;
        this.A00 = obj;
        this.A02 = obj4;
        this.A03 = obj2;
        this.A04 = obj6;
        this.A01 = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x033a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0382  */
    /* JADX WARN: Code duplicated, block: B:112:0x0395  */
    /* JADX WARN: Code duplicated, block: B:113:0x039b  */
    /* JADX WARN: Code duplicated, block: B:114:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:115:0x03be  */
    /* JADX WARN: Code duplicated, block: B:116:0x03c2 A[PHI: r20
      0x03c2: PHI (r20v3 boolean) = (r20v1 boolean), (r20v4 boolean) binds: [B:44:0x0166, B:42:0x0162] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:133:0x035e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0138  */
    /* JADX WARN: Code duplicated, block: B:35:0x0150  */
    /* JADX WARN: Code duplicated, block: B:43:0x0164  */
    /* JADX WARN: Code duplicated, block: B:45:0x0168  */
    /* JADX WARN: Code duplicated, block: B:51:0x018a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0192  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x01db  */
    /* JADX WARN: Code duplicated, block: B:77:0x024a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x024c  */
    /* JADX WARN: Code duplicated, block: B:81:0x029a  */
    /* JADX WARN: Code duplicated, block: B:84:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:86:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:89:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:92:0x02be  */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x02a4, please report this as an issue */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        boolean z;
        List<OId> listA11;
        boolean z2;
        int size;
        boolean z3;
        Number numberA0m;
        fum fumVar;
        fum fumVar2;
        fum fumVar3;
        fum fumVar4;
        1Rt r26;
        2sW r30;
        1Jx tjb;
        20X r9;
        long jA0T;
        GvJ gvJ;
        Function1 function1;
        java.util.Map map;
        ArrayList arrayListA0z;
        String str;
        Number numberA0m2;
        String str2;
        StringBuilder sbA0w;
        fum fumVar5;
        fum fumVar6;
        FbUserSession fbUserSession;
        1Jx tjb2;
        1Jx r11;
        1NX c3579LvM;
        switch (this.$t) {
            case 0:
                8em r6 = (8em) obj;
                OId oId = (OId) obj2;
                boolean zA1U = 18m.A1U(r6, oId);
                String str3 = oId.A08;
                OMV omv = (OMV) this.A05;
                String str4 = omv.A09;
                if (str4 != null) {
                    z = str4.equals(str3);
                }
                if (str3 != null) {
                    listA11 = ANR.A11(str3, omv.A0C);
                    z2 = true;
                    if (!omv.A0D.contains(str3)) {
                    }
                    if (listA11 != null) {
                        size = listA11.size();
                    } else {
                        size = oId.A00;
                    }
                    if (omv.A0O || str3 == null || oId.A07 == null) {
                        z3 = false;
                        if (str3 == null) {
                            numberA0m = null;
                        } else {
                            numberA0m = 18k.A0m(str3, (java.util.Map) this.A00);
                        }
                    } else {
                        z3 = true;
                        if (oId.A0C) {
                            numberA0m = 18k.A0m(str3, (java.util.Map) this.A00);
                        } else {
                            z3 = false;
                            if (str3 == null) {
                                numberA0m = null;
                            } else {
                                numberA0m = 18k.A0m(str3, (java.util.Map) this.A00);
                            }
                        }
                    }
                    MigColorScheme migColorScheme = omv.A07;
                    FbUserSession fbUserSession2 = omv.A02;
                    Vfr vfr = omv.A03;
                    Function0 function0 = omv.A0E;
                    Function1 function2 = omv.A0G;
                    fumVar = (fum) this.A02;
                    if (omv.A0J != null || str3 == null) {
                        fumVar2 = null;
                    } else {
                        fumVar2 = fumVar;
                        if (!Fv5.A1b(fbUserSession2, oId.A03)) {
                            fumVar2 = null;
                        }
                    }
                    Function1 function3 = omv.A0H;
                    OId oId2 = z3 ? oId : null;
                    fumVar3 = (fum) this.A03;
                    Vll vllA00 = Vll.A00(oId, omv.A0B);
                    boolean z4 = omv.A0R;
                    if (omv.A0M || str3 == null || oId.A07 == null || !oId.A0D) {
                        fumVar4 = null;
                    } else {
                        fumVar4 = omv.A0K;
                    }
                    if (z) {
                        r26 = PDK.A00;
                    } else {
                        r26 = 1Rt.A02;
                    }
                    r30 = 2sV.A08;
                    tjb = new Tjb(fbUserSession2, vfr, r26, oId, oId2, vllA00, r30, migColorScheme, (Float) null, function0, (Function0) null, function2, function3, (fum) null, fumVar2, fumVar3, fumVar4, z4, zA1U);
                    if (numberA0m != null) {
                        tjb = UuK.A01(omv.A02, tjb, r6.A00, omv.A05, omv.A06, 0Rv.A0C, str3, omv.A08, numberA0m.intValue());
                    }
                    long jA0W = 2J6.A0W();
                    1S9 r45 = 1S9.A06(jA0W);
                    r9 = 1Rt.A02;
                    1S9 r3 = 1S9.A06(jA0W);
                    jA0T = 2J6.A0T();
                    1Rt r44 = Fv6.A0e(r9, r3, jA0T);
                    gvJ = (GvJ) this.A01;
                    function1 = (Function1) this.A04;
                    map = (java.util.Map) this.A00;
                    arrayListA0z = 001.A0z();
                    if (z && gvJ != null) {
                        MigColorScheme migColorScheme2 = omv.A07;
                        Handler handler = GVR.A03;
                        csz.A0o(migColorScheme2);
                        1Jx gvr = new GVR();
                        ((GVR) gvr).A00 = tjb;
                        ((GVR) gvr).A02 = migColorScheme2;
                        ((GVR) gvr).A01 = gvJ;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        tjb = gvr;
                    }
                    arrayListA0z.add(tjb);
                    if (omv.A0N && str3 != null && size > 0) {
                        if (!z2) {
                            MigColorScheme migColorScheme3 = omv.A07;
                            csz.A0f(migColorScheme3);
                            csz.A0h(function1);
                            C2921Lkj c2921Lkj = new C2921Lkj();
                            c2921Lkj.A04 = z2;
                            c2921Lkj.A00 = size;
                            c2921Lkj.A02 = migColorScheme3;
                            c2921Lkj.A01 = oId;
                            c2921Lkj.A03 = function1;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c2921Lkj);
                        } else if (listA11 == null) {
                            1Rt r8 = 2H1.A0g(r9, 1S9.A06(jA0T), 1S9.A06(2J6.A0c(46.0f)));
                            ArrayList arrayListA0z2 = 001.A0z();
                            arrayListA0z2.add(new GVc((1Rt) null, 2HT.A02, omv.A07, (Float) null));
                            arrayListA0z.add(new 2IP(r8, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, zA1U));
                        } else {
                            for (OId oId3 : listA11) {
                                OId oId4 = z3 ? oId : null;
                                str = oId3.A08;
                                if (str != null) {
                                    numberA0m2 = 18k.A0m(str, map);
                                    str2 = str;
                                } else {
                                    numberA0m2 = null;
                                    str2 = oId3.A06;
                                }
                                if (str2 != null) {
                                    sbA0w = 001.A0w("cf_reply_", str2);
                                } else {
                                    String str5 = oId3.A03;
                                    Long l = oId3.A02;
                                    sbA0w = 001.A0w("cf_reply_", str5);
                                    sbA0w.append("_");
                                    sbA0w.append(l);
                                }
                                String string = sbA0w.toString();
                                fumVar5 = null;
                                fumVar6 = null;
                                1Rt r47 = 2H1.A0T(r9, 1S9.A05(46.0f));
                                ArrayList arrayListA0z3 = 001.A0z();
                                MigColorScheme migColorScheme4 = omv.A07;
                                fbUserSession = omv.A02;
                                Vfr vfr2 = omv.A03;
                                Function0 function4 = omv.A0E;
                                Function1 function5 = omv.A0G;
                                if (omv.A0J != null && str != null && Fv5.A1b(fbUserSession, oId3.A03)) {
                                    fumVar6 = fumVar;
                                }
                                Function1 function6 = omv.A0H;
                                Vll vllA01 = Vll.A00(oId3, omv.A0B);
                                boolean z5 = omv.A0R;
                                if (omv.A0M && str != null && oId3.A07 != null && oId3.A0D) {
                                    fumVar5 = omv.A0K;
                                }
                                tjb2 = new Tjb(fbUserSession, vfr2, r9, oId3, oId4, vllA01, r30, migColorScheme4, (Float) null, function4, (Function0) null, function5, function6, (fum) null, fumVar6, fumVar3, fumVar5, z5, zA1U);
                                if (numberA0m2 != null) {
                                    tjb2 = UuK.A01(fbUserSession, tjb2, r6.A00, omv.A05, omv.A06, 0Rv.A0C, str, omv.A08, numberA0m2.intValue());
                                }
                                arrayListA0z3.add(tjb2);
                                2IP r4 = new 2IP(r47, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, zA1U);
                                AjZ.A00(r4, string);
                                arrayListA0z.add(r4);
                            }
                            MigColorScheme migColorScheme5 = omv.A07;
                            csz.A0f(migColorScheme5);
                            csz.A0h(function1);
                            C2921Lkj c2921Lkj2 = new C2921Lkj();
                            c2921Lkj2.A04 = z2;
                            c2921Lkj2.A00 = size;
                            c2921Lkj2.A02 = migColorScheme5;
                            c2921Lkj2.A01 = oId;
                            c2921Lkj2.A03 = function1;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z.add(c2921Lkj2);
                        }
                    }
                    return new 2IP(r44, r45, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, zA1U);
                }
                listA11 = null;
                z2 = false;
                if (listA11 != null) {
                    size = listA11.size();
                } else {
                    size = oId.A00;
                }
                if (omv.A0O) {
                    z3 = false;
                    if (str3 == null) {
                        numberA0m = null;
                    } else {
                        numberA0m = 18k.A0m(str3, (java.util.Map) this.A00);
                    }
                } else {
                    z3 = false;
                    if (str3 == null) {
                        numberA0m = null;
                    } else {
                        numberA0m = 18k.A0m(str3, (java.util.Map) this.A00);
                    }
                }
                MigColorScheme migColorScheme6 = omv.A07;
                FbUserSession fbUserSession3 = omv.A02;
                Vfr vfr3 = omv.A03;
                Function0 function7 = omv.A0E;
                Function1 function8 = omv.A0G;
                fumVar = (fum) this.A02;
                if (omv.A0J != null) {
                    fumVar2 = null;
                } else {
                    fumVar2 = null;
                }
                Function1 function9 = omv.A0H;
                if (z3) {
                }
                fumVar3 = (fum) this.A03;
                Vll vllA02 = Vll.A00(oId, omv.A0B);
                boolean z6 = omv.A0R;
                if (omv.A0M) {
                    fumVar4 = null;
                } else {
                    fumVar4 = null;
                }
                if (z) {
                    r26 = PDK.A00;
                } else {
                    r26 = 1Rt.A02;
                }
                r30 = 2sV.A08;
                tjb = new Tjb(fbUserSession3, vfr3, r26, oId, oId2, vllA02, r30, migColorScheme6, (Float) null, function7, (Function0) null, function8, function9, (fum) null, fumVar2, fumVar3, fumVar4, z6, zA1U);
                if (numberA0m != null) {
                    tjb = UuK.A01(omv.A02, tjb, r6.A00, omv.A05, omv.A06, 0Rv.A0C, str3, omv.A08, numberA0m.intValue());
                }
                long jA0W2 = 2J6.A0W();
                1S9 r46 = 1S9.A06(jA0W2);
                r9 = 1Rt.A02;
                1S9 r5 = 1S9.A06(jA0W2);
                jA0T = 2J6.A0T();
                1Rt r48 = Fv6.A0e(r9, r5, jA0T);
                gvJ = (GvJ) this.A01;
                function1 = (Function1) this.A04;
                map = (java.util.Map) this.A00;
                arrayListA0z = 001.A0z();
                if (z) {
                    MigColorScheme migColorScheme7 = omv.A07;
                    Handler handler2 = GVR.A03;
                    csz.A0o(migColorScheme7);
                    1Jx gvr2 = new GVR();
                    ((GVR) gvr2).A00 = tjb;
                    ((GVR) gvr2).A02 = migColorScheme7;
                    ((GVR) gvr2).A01 = gvJ;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    tjb = gvr2;
                }
                arrayListA0z.add(tjb);
                if (omv.A0N) {
                    if (!z2) {
                        MigColorScheme migColorScheme8 = omv.A07;
                        csz.A0f(migColorScheme8);
                        csz.A0h(function1);
                        C2921Lkj c2921Lkj3 = new C2921Lkj();
                        c2921Lkj3.A04 = z2;
                        c2921Lkj3.A00 = size;
                        c2921Lkj3.A02 = migColorScheme8;
                        c2921Lkj3.A01 = oId;
                        c2921Lkj3.A03 = function1;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c2921Lkj3);
                    } else if (listA11 == null) {
                        1Rt r10 = 2H1.A0g(r9, 1S9.A06(jA0T), 1S9.A06(2J6.A0c(46.0f)));
                        ArrayList arrayListA0z4 = 001.A0z();
                        arrayListA0z4.add(new GVc((1Rt) null, 2HT.A02, omv.A07, (Float) null));
                        arrayListA0z.add(new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, zA1U));
                    } else {
                        while (r17.hasNext()) {
                            if (z3) {
                            }
                            str = oId3.A08;
                            if (str != null) {
                                numberA0m2 = 18k.A0m(str, map);
                                str2 = str;
                            } else {
                                numberA0m2 = null;
                                str2 = oId3.A06;
                            }
                            if (str2 != null) {
                                sbA0w = 001.A0w("cf_reply_", str2);
                            } else {
                                String str6 = oId3.A03;
                                Long l2 = oId3.A02;
                                sbA0w = 001.A0w("cf_reply_", str6);
                                sbA0w.append("_");
                                sbA0w.append(l2);
                            }
                            String string2 = sbA0w.toString();
                            fumVar5 = null;
                            fumVar6 = null;
                            1Rt r49 = 2H1.A0T(r9, 1S9.A05(46.0f));
                            ArrayList arrayListA0z5 = 001.A0z();
                            MigColorScheme migColorScheme9 = omv.A07;
                            fbUserSession = omv.A02;
                            Vfr vfr4 = omv.A03;
                            Function0 function10 = omv.A0E;
                            Function1 function11 = omv.A0G;
                            if (omv.A0J != null) {
                                fumVar6 = fumVar;
                            }
                            Function1 function12 = omv.A0H;
                            Vll vllA03 = Vll.A00(oId3, omv.A0B);
                            boolean z7 = omv.A0R;
                            if (omv.A0M) {
                                fumVar5 = omv.A0K;
                            }
                            tjb2 = new Tjb(fbUserSession, vfr4, r9, oId3, oId4, vllA03, r30, migColorScheme9, (Float) null, function10, (Function0) null, function11, function12, (fum) null, fumVar6, fumVar3, fumVar5, z7, zA1U);
                            if (numberA0m2 != null) {
                                tjb2 = UuK.A01(fbUserSession, tjb2, r6.A00, omv.A05, omv.A06, 0Rv.A0C, str, omv.A08, numberA0m2.intValue());
                            }
                            arrayListA0z5.add(tjb2);
                            2IP r7 = new 2IP(r49, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, zA1U);
                            AjZ.A00(r7, string2);
                            arrayListA0z.add(r7);
                        }
                        MigColorScheme migColorScheme10 = omv.A07;
                        csz.A0f(migColorScheme10);
                        csz.A0h(function1);
                        C2921Lkj c2921Lkj4 = new C2921Lkj();
                        c2921Lkj4.A04 = z2;
                        c2921Lkj4.A00 = size;
                        c2921Lkj4.A02 = migColorScheme10;
                        c2921Lkj4.A01 = oId;
                        c2921Lkj4.A03 = function1;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z.add(c2921Lkj4);
                    }
                }
                return new 2IP(r48, r46, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, zA1U);
            case TonePalette.NEUTRAL /* 1 */:
                String strA0u = ANR.A0u(obj);
                csz.A0o(obj2);
                ((PM1) this.A03).A09(Fv3.A06(this.A05), (FbUserSession) this.A01, (U8U) this.A04, ((C2439Lc0) this.A00).A02, strA0u, new SpF(obj2, this.A02, 59));
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                View view = (View) obj;
                Function0 function13 = (Function0) obj2;
                csz.A0n(view);
                csz.A0o(function13);
                Tjs tjs = (Tjs) this.A05;
                Fuk fuk = Tjs.A0g;
                Xfy.A05(view, tjs.A0C, (CharSequence) this.A02, function13, new Vca(4, this.A03, this.A04, tjs, this.A00, this.A01), tjs.A0e, tjs.A0a);
                Function0 function14 = tjs.A0K;
                if (function14 != null) {
                    function14.invoke();
                }
                break;
            case 3:
                String str7 = (String) obj;
                Function0 function15 = (Function0) obj2;
                csz.A0o(function15);
                5LF r12 = (5LF) 19I.A0F(((HomebaseNuxLauncher) this.A05).A00);
                Object obj3 = this.A00;
                FbUserSession fbUserSession4 = (FbUserSession) this.A02;
                0YG r13 = (0YG) this.A03;
                KlR klR = new KlR(function15, fbUserSession4, str7, 5);
                ThreadKey threadKey = (ThreadKey) this.A04;
                Hqg hqg = new Hqg(14, obj3, threadKey, fbUserSession4);
                7HZ r14 = (7HZ) this.A01;
                B5K b5k = threadKey == null ? B5K.A07 : B5K.A08;
                Fv6.A1X(obj3, fbUserSession4, r13);
                csz.A0k(r14);
                5LF.A0J(r13, r14, fbUserSession4, r12, threadKey, b5k, (Integer) null, str7, function15, hqg, klR, false);
                break;
            case 4:
                C5166Mi5.A00((MMV) this.A02, (C5166Mi5) this.A05, (Db7) this.A00, (VideoRenderApi) this.A04, (Integer) this.A03, (Integer) this.A01);
                break;
            default:
                8em r15 = (8em) obj;
                1xS r2 = (1xS) obj2;
                csz.A0n(r15);
                csz.A0o(r2);
                M7D m7d = (M7D) r2.A01;
                int i = r2.A00;
                int iA08 = 7Br.A08(this.A01);
                Object obj4 = this.A00;
                Object obj5 = this.A02;
                Object obj6 = this.A04;
                Object obj7 = this.A03;
                long j = C3516LuL.A04;
                long j2 = (i == 0 || i == iA08 + (-1)) ? AbstractC4598MVx.A00 : AbstractC4598MVx.A01;
                Y8J y8j = new Y8J(0Rv.A01, 0Rv.A00, 0Rv.A0C);
                2JS r35 = 2JS.A04;
                2JR r36 = 2JR.A06;
                20X r16 = 1Rt.A02;
                ArrayList arrayListA0z6 = 001.A0z();
                if (m7d.A06) {
                    String str8 = m7d.A05;
                    r11 = null;
                    boolean z8 = true;
                    boolean z9 = false;
                    c3579LvM = new C3478Lti(r11, C6615NOm.A01(2QR.A01(2QR.A04(C3516LuL.A03(m7d, iA08), C6615NOm.A04(m7d, obj6, 94)), C6615NOm.A04(obj4, obj7, 95)), m7d, obj5, 96), str8, str8, r11, r11, r11, 11636, 0L, j2, z8, z9, z9, z8);
                } else {
                    r11 = null;
                    Fqo fqoA04 = 8f3.A04(m7d.A05, (java.util.Map) null);
                    ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
                    long j3 = i == 0 ? AbstractC4598MVx.A00 : AbstractC4598MVx.A01;
                    long j4 = i == iA08 + (-1) ? AbstractC4598MVx.A00 : AbstractC4598MVx.A01;
                    c3579LvM = new C3579LvM(scaleType, fqoA04, null, 2QR.A01(C3516LuL.A03(m7d, iA08), C6615NOm.A04(obj4, obj7, 97)), C6206N6k.A00, new G2i(r15.Fzs(j3), r15.Fzs(j4), r15.Fzs(j3), r15.Fzs(j4), false), null, null, null, C6570NMs.A00(m7d, obj5, 140), null, C6570NMs.A00(m7d, obj6, 141), null, 150, 2J6.A0J(), true, false, true);
                }
                arrayListA0z6.add(c3579LvM);
                return AbstractC1600L6t.A0c(new 2IP(r16, r11, r11, r11, r35, r36, r11, r11, arrayListA0z6, false), r16, y8j, C6607NOe.A02(16), r11);
        }
        return Unit.INSTANCE;
    }
}
