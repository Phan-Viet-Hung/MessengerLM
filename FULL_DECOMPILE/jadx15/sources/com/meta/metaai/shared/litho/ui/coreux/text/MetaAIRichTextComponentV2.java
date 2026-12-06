package com.meta.metaai.shared.litho.ui.coreux.text;

import X.001;
import X.04M;
import X.0Rv;
import X.0YG;
import X.18k;
import X.18m;
import X.19I;
import X.1DJ;
import X.1HI;
import X.1Jx;
import X.1NX;
import X.1OA;
import X.1PS;
import X.1QN;
import X.1RT;
import X.1Rt;
import X.1S9;
import X.1VG;
import X.20T;
import X.2Gk;
import X.2Gp;
import X.2IP;
import X.2JR;
import X.2JS;
import X.2QL;
import X.2QR;
import X.2Vu;
import X.2Vw;
import X.2np;
import X.5Bx;
import X.5tT;
import X.5wd;
import X.65P;
import X.7HR;
import X.ANR;
import X.AbstractC5253Mkf;
import X.AbstractC5256Mki;
import X.AbstractC5273Mkz;
import X.AbstractC5346Mmq;
import X.AoL;
import X.AoM;
import X.C1655L8w;
import X.C2820Lj6;
import X.C3128Lo4;
import X.C3379Ls7;
import X.C3489Ltt;
import X.C3921M4l;
import X.C3922M4m;
import X.C3923M4n;
import X.C3924M4o;
import X.C3984M7h;
import X.C4658MYg;
import X.C4713MaP;
import X.C4830McM;
import X.C5267Mkt;
import X.C5285MlC;
import X.C5309Mm7;
import X.C5962MyN;
import X.C6079N1c;
import X.C6403NEb;
import X.C6434NGc;
import X.C6524NKy;
import X.C6555NMd;
import X.C6562NMk;
import X.C6568NMq;
import X.C6605NOc;
import X.C6631NPc;
import X.Fv3;
import X.Fv4;
import X.Fv5;
import X.GqK;
import X.InterfaceC6707NSb;
import X.InterfaceC7025Nbu;
import X.InterfaceC7029Nby;
import X.L7C;
import X.L8U;
import X.L95;
import X.LB5;
import X.MGN;
import X.MGV;
import X.MGX;
import X.MGY;
import X.MU9;
import X.N1T;
import X.N1U;
import X.N1V;
import X.N1X;
import X.N1Y;
import X.N6M;
import X.NI9;
import X.NKU;
import X.NMJ;
import X.NT5;
import X.csz;
import android.content.Context;
import android.text.Spanned;
import android.text.SpannedString;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseCitationInlineEntitySpanHandler;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseInlineEntityManagerImpl;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseLatexInlineEntitySpanHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAIRichTextComponentV2 extends 1NX {
    public static final Integer A09 = 0Rv.A05;
    public final float A00;
    public final InterfaceC6707NSb A01;
    public final C6403NEb A02;
    public final MGY A03;
    public final MGV A04;
    public final String A05;
    public final List A06;
    public final C5309Mm7 A07;
    public final boolean A08;

    public MetaAIRichTextComponentV2(InterfaceC6707NSb interfaceC6707NSb, C6403NEb c6403NEb, MGY mgy, MGV mgv, String str, List list, C5309Mm7 c5309Mm7) {
        csz.A0n(str);
        csz.A0f(c6403NEb);
        this.A05 = str;
        this.A06 = list;
        this.A02 = c6403NEb;
        this.A01 = interfaceC6707NSb;
        this.A07 = c5309Mm7;
        this.A04 = mgv;
        this.A03 = mgy;
        this.A08 = true;
        this.A00 = 1.0f;
    }

    public static final 1NX A03(2Vu r21, 1Rt r22, MetaAIRichTextComponentV2 metaAIRichTextComponentV2, CharSequence charSequence, boolean z) {
        MGN mgn;
        if (z) {
            C6403NEb c6403NEb = metaAIRichTextComponentV2.A02;
            if (!c6403NEb.A1R && (mgn = c6403NEb.A0j) == MGN.A0A && (charSequence instanceof Spanned)) {
                Object[] spans = ((Spanned) charSequence).getSpans(0, charSequence.length(), LB5.class);
                csz.A0a(spans);
                if (spans.length != 0) {
                    C6631NPc c6631NPc = new C6631NPc(7, metaAIRichTextComponentV2, r21, r22);
                    C2820Lj6 c2820Lj6 = new C2820Lj6();
                    c2820Lj6.A00 = charSequence;
                    c2820Lj6.A02 = mgn;
                    c2820Lj6.A01 = c6631NPc;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c2820Lj6;
                }
            }
        }
        boolean zA00 = C5267Mkt.A00();
        C6403NEb c6403NEb2 = metaAIRichTextComponentV2.A02;
        csz.A0n(c6403NEb2);
        MGV mgv = zA00 ? MGV.A0F : metaAIRichTextComponentV2.A04;
        MGY mgy = metaAIRichTextComponentV2.A03;
        if (mgy == null) {
            mgy = zA00 ? MGY.A0H : MGY.A2d;
        }
        return new C3489Ltt(null, null, r22, 1QN.A07, metaAIRichTextComponentV2.A08 ? new C5962MyN() : null, 1RT.A03, mgy, mgv, GqK.A00, charSequence, null, 0, null, null, c6403NEb2.A0S, 0, 0, 0, false, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x02f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x02f5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v52, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.meta.metaai.coreux.richresponse.inlineentity.RichResponseInlineEntityManagerImpl] */
    public static final Object A04(65P r51, C4658MYg c4658MYg, MetaAIRichTextComponentV2 metaAIRichTextComponentV2, CharSequence charSequence, 5Bx r55, Function3 function3) {
        C6434NGc c6434NGc;
        NT5 richResponseCitationInlineEntitySpanHandler;
        CharSequence charSequenceA00;
        Object objACB = charSequence;
        Function3 function4 = function3;
        65P r3 = r51;
        if (r55 instanceof C6434NGc) {
            c6434NGc = (C6434NGc) r55;
            if (c6434NGc.$t == 3) {
                int i = c6434NGc.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6434NGc.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6434NGc = new C6434NGc(metaAIRichTextComponentV2, r55, 3);
                }
            } else {
                c6434NGc = new C6434NGc(metaAIRichTextComponentV2, r55, 3);
            }
        } else {
            c6434NGc = new C6434NGc(metaAIRichTextComponentV2, r55, 3);
        }
        Object obj = c6434NGc.A06;
        1HI r24 = 1HI.A02;
        int i2 = c6434NGc.A00;
        if (i2 != 0) {
            if (i2 == 1) {
                function4 = (Function3) c6434NGc.A04;
                r3 = (65P) c6434NGc.A01;
                04M.A01(obj);
            } else {
                if (i2 != 2) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
            }
            return Unit.INSTANCE;
        }
        04M.A01(obj);
        C6403NEb c6403NEb = metaAIRichTextComponentV2.A02;
        if (!c6403NEb.A14) {
            objACB = C5285MlC.A04.A02(AbstractC5273Mkz.A01(r3, metaAIRichTextComponentV2.A01, metaAIRichTextComponentV2.A04, metaAIRichTextComponentV2.A05, c6403NEb.A0j, metaAIRichTextComponentV2.A00, c6403NEb.A1H));
        }
        List list = metaAIRichTextComponentV2.A06;
        if (list != null && !list.isEmpty()) {
            InterfaceC6707NSb interfaceC6707NSb = metaAIRichTextComponentV2.A01;
            MGV mgv = metaAIRichTextComponentV2.A04;
            boolean z = metaAIRichTextComponentV2.A08;
            C5309Mm7 c5309Mm7 = metaAIRichTextComponentV2.A07;
            C4713MaP c4713MaPA00 = AbstractC5256Mki.A00(r3);
            NI9 ni9 = c4658MYg != null ? new NI9(r3, function4, metaAIRichTextComponentV2, (5Bx) null, 31) : null;
            c6434NGc.A01 = r3;
            c6434NGc.A02 = null;
            c6434NGc.A03 = null;
            c6434NGc.A04 = function4;
            c6434NGc.A05 = null;
            c6434NGc.A00 = 1;
            Integer num = AbstractC5273Mkz.A00;
            if (!list.isEmpty()) {
                csz.A0n(c5309Mm7);
                N1T n1t = new N1T();
                n1t.A00 = c5309Mm7;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                RichResponseLatexInlineEntitySpanHandler richResponseLatexInlineEntitySpanHandlerA00 = AbstractC5273Mkz.A00(r3, c4658MYg, c6403NEb, mgv);
                if (z) {
                    C5309Mm7 c5309Mm8 = new C5309Mm7(c5309Mm7.A01);
                    Map map = c5309Mm8.A00;
                    map.putAll(c5309Mm7.A00);
                    String strA00 = C5309Mm7.A00(InterfaceC7029Nby.class, c5309Mm8);
                    Iterator itA17 = 001.A17(map);
                    while (true) {
                        if (!itA17.hasNext()) {
                            break;
                        }
                        Map.Entry entryA1A = 001.A1A(itA17);
                        5wd r0 = Fv3.A15(entryA1A);
                        Object value = entryA1A.getValue();
                        if (Fv4.A1b(InterfaceC7029Nby.class, r0)) {
                            if (!(value instanceof InterfaceC7029Nby)) {
                                value = null;
                            }
                            InterfaceC7029Nby interfaceC7029Nby = (InterfaceC7029Nby) value;
                            if (interfaceC7029Nby == null) {
                                break;
                            }
                            C5309Mm7.A03(InterfaceC7029Nby.class, map, c5309Mm8);
                            C6079N1c.A00(interfaceC7029Nby, AoL.A00(AbstractC5273Mkz.A00), c4713MaPA00, c5309Mm8);
                            break;
                        }
                    }
                    MGY mgy = MGY.A0S;
                    String str = c6403NEb.A0S;
                    int iA06 = AbstractC5346Mmq.A06(r3, mgy, str);
                    int iA07 = AbstractC5346Mmq.A06(r3, MGY.A0U, str);
                    AbstractC5346Mmq.A06(r3, MGY.A2b, str);
                    int iA08 = AbstractC5346Mmq.A06(r3, MGY.A2p, str);
                    float fA03 = AbstractC5346Mmq.A03(r3, MGX.A0F);
                    1PS r10 = r3.BMg();
                    Context context = r10.A0B;
                    csz.A0o(context);
                    int iA01 = 20T.A01(fA03 * 18m.A00(context));
                    Object objA0L = r10.A0L(7HR.class);
                    if (objA0L == null) {
                        throw 001.A0P();
                    }
                    7HR r1 = (7HR) objA0L;
                    Iterator itA01 = C5309Mm7.A01(InterfaceC7025Nbu.class, strA00, map, c5309Mm8);
                    while (itA01.hasNext()) {
                        Map.Entry entryA1A2 = 001.A1A(itA01);
                        5wd r12 = Fv3.A15(entryA1A2);
                        Object value2 = entryA1A2.getValue();
                        if (Fv4.A1b(InterfaceC7025Nbu.class, r12)) {
                            InterfaceC7025Nbu interfaceC7025Nbu = (InterfaceC7025Nbu) (value2 instanceof InterfaceC7025Nbu ? value2 : null);
                            if (interfaceC7025Nbu == null) {
                                break;
                            }
                            C5309Mm7.A03(InterfaceC7025Nbu.class, map, c5309Mm8);
                            AoM aoMA00 = AoL.A00(AbstractC5273Mkz.A00);
                            aoMA00.A05(c4713MaPA00);
                            N6M n6m = new N6M();
                            n6m.A01 = interfaceC7025Nbu;
                            n6m.A00 = aoMA00;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c5309Mm8.A04(n6m);
                            break;
                        }
                    }
                    richResponseCitationInlineEntitySpanHandler = new RichResponseCitationInlineEntitySpanHandler(context, (0YG) r10.A0L(0YG.class), interfaceC6707NSb, null, r1.A01, c6403NEb.A0V, c6403NEb.A0h, c5309Mm8, c6403NEb.A0j, iA06, iA07, iA08, iA01, c6403NEb.A1W);
                } else {
                    richResponseCitationInlineEntitySpanHandler = new N1X(0);
                }
                MGY mgy2 = MGY.A1x;
                int iA09 = AbstractC5346Mmq.A06(r3, mgy2, c6403NEb.A0S);
                Context contextA05 = Fv3.A05(r3);
                csz.A0n(contextA05);
                csz.A0o(interfaceC6707NSb);
                N1Y n1y = new N1Y();
                n1y.A01 = contextA05;
                n1y.A02 = interfaceC6707NSb;
                n1y.A00 = iA09;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                String str2 = c6403NEb.A0S;
                int iA010 = AbstractC5346Mmq.A06(r3, mgy2, str2);
                MGY mgy3 = MGY.A2d;
                int iA011 = AbstractC5346Mmq.A06(r3, mgy3, str2);
                Context contextA06 = Fv3.A05(r3);
                csz.A0n(contextA06);
                csz.A0o(interfaceC6707NSb);
                C3921M4l c3921M4l = new C3921M4l(iA010, iA011);
                c3921M4l.A00 = contextA06;
                c3921M4l.A01 = interfaceC6707NSb;
                c3921M4l.A02 = c5309Mm7;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                String str3 = c6403NEb.A0S;
                int iA012 = AbstractC5346Mmq.A06(r3, mgy3, str3);
                int iA013 = AbstractC5346Mmq.A06(r3, mgy2, str3);
                Context contextA07 = Fv3.A05(r3);
                boolean z2 = c6403NEb.A1R;
                csz.A0n(contextA07);
                C3923M4n c3923M4n = new C3923M4n(iA013, iA012);
                c3923M4n.A00 = interfaceC6707NSb;
                c3923M4n.A02 = c5309Mm7;
                c3923M4n.A03 = z2;
                c3923M4n.A01 = c4713MaPA00;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                String str4 = c6403NEb.A0S;
                int iA014 = AbstractC5346Mmq.A06(r3, mgy3, str4);
                int iA015 = AbstractC5346Mmq.A06(r3, mgy2, str4);
                Context contextA08 = Fv3.A05(r3);
                NKU nku = NKU.A00;
                L7C l7c = new L7C(9);
                csz.A0n(contextA08);
                C3924M4o c3924M4o = new C3924M4o(iA015, iA014);
                c3924M4o.A00 = interfaceC6707NSb;
                c3924M4o.A04 = c5309Mm7;
                c3924M4o.A01 = c4713MaPA00;
                c3924M4o.A02 = nku;
                c3924M4o.A03 = l7c;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                int iA016 = AbstractC5346Mmq.A06(r3, mgy2, c6403NEb.A0S);
                N1U n1u = new N1U();
                n1u.A00 = iA016;
                n1u.A01 = c5309Mm7;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                int iA017 = AbstractC5346Mmq.A06(r3, mgy2, c6403NEb.A0S);
                N1V n1v = new N1V();
                n1v.A00 = iA017;
                n1v.A01 = c5309Mm7;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                String str5 = c6403NEb.A0S;
                int iA018 = AbstractC5346Mmq.A06(r3, mgy3, str5);
                int iA019 = AbstractC5346Mmq.A06(r3, mgy2, str5);
                csz.A0n(Fv3.A05(r3));
                C3922M4m c3922M4m = new C3922M4m(iA019, iA018);
                c3922M4m.A00 = interfaceC6707NSb;
                c3922M4m.A02 = c5309Mm7;
                c3922M4m.A01 = c4713MaPA00;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                ?? richResponseInlineEntityManagerImpl = new RichResponseInlineEntityManagerImpl(n1t, richResponseLatexInlineEntitySpanHandlerA00, richResponseCitationInlineEntitySpanHandler, n1y, c3921M4l, c3923M4n, c3924M4o, n1u, n1v, c3922M4m, 4114);
                Context contextA09 = Fv3.A05(r3);
                objACB = richResponseInlineEntityManagerImpl.ACB(contextA09, richResponseInlineEntityManagerImpl.ACC(contextA09, objACB, list), list, c6434NGc, ni9);
            }
            Object obj2 = objACB;
            if (obj2 == r24) {
                return r24;
            }
            obj = obj2;
        }
        charSequenceA00 = MU9.A00(r3, metaAIRichTextComponentV2.A01, metaAIRichTextComponentV2.A02, objACB, metaAIRichTextComponentV2.A06);
        C6434NGc.A01(c6434NGc, 2);
        if (function4.invoke(r3, charSequenceA00, c6434NGc) == r24) {
            return r24;
        }
        return Unit.INSTANCE;
        objACB = (CharSequence) obj;
        charSequenceA00 = MU9.A00(r3, metaAIRichTextComponentV2.A01, metaAIRichTextComponentV2.A02, objACB, metaAIRichTextComponentV2.A06);
        C6434NGc.A01(c6434NGc, 2);
        if (function4.invoke(r3, charSequenceA00, c6434NGc) == r24) {
            return r24;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    public static final Object A05(65P r10, C4658MYg c4658MYg, MetaAIRichTextComponentV2 metaAIRichTextComponentV2, CharSequence charSequence, 5Bx r14, Function3 function3) {
        boolean z;
        C6434NGc c6434NGc;
        Object objInvoke;
        if (r14 instanceof C6434NGc) {
            z = ((C6434NGc) r14).$t == 4;
        }
        if (z) {
            c6434NGc = (C6434NGc) r14;
            int i = c6434NGc.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6434NGc.A00 = i - Integer.MIN_VALUE;
            } else {
                c6434NGc = new C6434NGc(metaAIRichTextComponentV2, r14, 4);
            }
        } else {
            c6434NGc = new C6434NGc(metaAIRichTextComponentV2, r14, 4);
        }
        Object obj = c6434NGc.A06;
        1HI r3 = 1HI.A02;
        int i2 = c6434NGc.A00;
        try {
            if (i2 == 0) {
                04M.A01(obj);
                c6434NGc.A01 = r10;
                c6434NGc.A02 = null;
                c6434NGc.A03 = null;
                c6434NGc.A04 = function3;
                c6434NGc.A00 = 1;
                objInvoke = A04(r10, c4658MYg, metaAIRichTextComponentV2, charSequence, c6434NGc, function3);
                if (objInvoke == r3) {
                    return r3;
                }
            } else if (i2 == 1) {
                Object obj2 = c6434NGc.A01;
                04M.A01(obj);
            } else {
                if (i2 != 2) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            String str = metaAIRichTextComponentV2.A05;
            C6434NGc.A01(c6434NGc, 2);
            objInvoke = function3.invoke(r10, str, c6434NGc);
        }
        return Unit.INSTANCE;
    }

    public 1Jx render(2Gk r47) {
        Object objA03;
        boolean z;
        csz.A0q(r47, 0);
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        csz.A0q(interfaceC6707NSb, 1);
        19I r4 = 1DJ.A01(interfaceC6707NSb, 131211);
        r47.A09(-541499297, 0);
        try {
            C6403NEb c6403NEb = this.A02;
            Map map = c6403NEb.A0V;
            boolean z2 = c6403NEb.A14;
            Boolean boolValueOf = Boolean.valueOf(z2);
            C4658MYg c4658MYg = (C4658MYg) 2Gp.A00(r47, C6568NMq.A01(r4, this, 46), new Object[]{interfaceC6707NSb, map, boolValueOf});
            r47.A07();
            r47.A09(-541499296, 0);
            2Vw.A00(r47, C6562NMk.A04(c4658MYg, 44), new Object[]{c4658MYg});
            r47.A07();
            MGY mgy = MGY.A2d;
            String str = c6403NEb.A0S;
            int iA06 = AbstractC5346Mmq.A06(r47, mgy, str);
            float f = c6403NEb.A02;
            float f2 = c6403NEb.A01;
            if (AbstractC5253Mkf.A03(r47)) {
                f = f2;
            }
            r47.A09(-541499295, 0);
            Object obj = this.A05;
            List list = this.A06;
            MGV mgv = this.A04;
            MGN mgn = c6403NEb.A0j;
            Boolean boolValueOf2 = Boolean.valueOf(c6403NEb.A1H);
            Integer numValueOf = Integer.valueOf(iA06);
            Float fValueOf = Float.valueOf(f);
            Float fValueOf2 = Float.valueOf(this.A00);
            SpannedString spannedString = (SpannedString) 2Gp.A00(r47, new NMJ(4, r47, this, c4658MYg), new Object[]{obj, list, mgv, interfaceC6707NSb, false, mgn, boolValueOf2, boolValueOf, str, map, numValueOf, fValueOf, false, fValueOf2, c4658MYg});
            r47.A07();
            r47.A09(-541499294, 0);
            C6562NMk c6562NMkA04 = C6562NMk.A04(spannedString, 48);
            Object[] objArr = 1OA.A00;
            2Vu r10 = Fv5.A0I(r47, c6562NMkA04, objArr);
            r47.A09(-541499293, 0);
            2Vu r17 = ANR.A0U(r47, C1655L8w.A01(17), objArr);
            r47.A09(-541499292, 0);
            2Vu r11 = ANR.A0U(r47, C1655L8w.A01(16), objArr);
            r47.A09(-541499291, 0);
            2np r22 = Fv3.A0Q(r47, C6562NMk.A04(this, 47));
            r47.A09(-541499290, 0);
            2np r24 = Fv3.A0Q(r47, C6562NMk.A04(c4658MYg, 46));
            r47.A09(-541499289, 0);
            if (z2) {
                obj = spannedString;
            }
            Boolean boolValueOf3 = Boolean.valueOf(this.A08);
            Boolean boolValueOf4 = Boolean.valueOf(c6403NEb.A1T);
            if (!z2) {
                boolValueOf4 = null;
            }
            2Vw.A00(r47, new C6555NMd(7, r22, r10, r24, spannedString, c4658MYg, this, r47), new Object[]{obj, list, mgv, null, boolValueOf3, false, fValueOf2, boolValueOf, boolValueOf4, z2 ? Boolean.valueOf(c6403NEb.A1U) : null, c4658MYg, numValueOf, fValueOf});
            SpannedString spannedString2 = (SpannedString) Fv4.A0i(r47, r10);
            boolean zA00 = 1VG.A00(r47.A0D.A0B);
            r47.A09(-541499288, 0);
            SpannedString spannedString3 = (SpannedString) 2Gp.A00(r47, new C6524NKy(28, spannedString2, this, zA00), new Object[]{spannedString2, mgn, Boolean.valueOf(zA00)});
            1Rt r19 = 2QR.A07(2QL.A0Q(Fv3.A0R(r47), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null), L8U.A00(r10, r11, this, r47, 54), 0.0f, 0.0f);
            ArrayList arrayListA0z = 001.A0z();
            csz.A0p(spannedString3);
            C4830McM c4830McM = c6403NEb.A0i;
            if (c4830McM.A08) {
                boolean z3 = c6403NEb.A1R;
                long j = c4830McM.A02;
                boolean z4 = c4830McM.A09;
                long j2 = c4830McM.A01;
                if (c4830McM.A07 || c6403NEb.A14) {
                    z = true;
                } else {
                    if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (it.next() instanceof C3984M7h) {
                                    z = true;
                                }
                            }
                        }
                    }
                    z = false;
                }
                int i = c4830McM.A05;
                MGY mgy2 = this.A03;
                if (mgy2 == null) {
                    mgy2 = mgy;
                }
                int iA07 = AbstractC5346Mmq.A06(r47, mgy2, c6403NEb.A0S);
                int i2 = c4830McM.A00;
                L95 l95 = new L95(31, r17, r47, this);
                C3128Lo4 c3128Lo4 = new C3128Lo4();
                c3128Lo4.A05 = spannedString3;
                c3128Lo4.A07 = z3;
                c3128Lo4.A04 = j;
                c3128Lo4.A09 = z4;
                c3128Lo4.A03 = j2;
                c3128Lo4.A08 = z;
                c3128Lo4.A01 = i;
                c3128Lo4.A02 = iA07;
                c3128Lo4.A00 = i2;
                c3128Lo4.A06 = l95;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                objA03 = c3128Lo4;
            } else if (c6403NEb.A1R) {
                MGY mgy3 = this.A03;
                if (mgy3 == null) {
                    mgy3 = mgy;
                }
                objA03 = new C3379Ls7(spannedString3, interfaceC6707NSb, new C6605NOc(29, r17, this, r47), AbstractC5346Mmq.A06(r47, mgy3, c6403NEb.A0S), 24, 0L);
            } else {
                objA03 = A03(r17, null, this, spannedString3, true);
            }
            arrayListA0z.add(objA03);
            return new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r47.A07();
            throw th;
        }
    }
}
