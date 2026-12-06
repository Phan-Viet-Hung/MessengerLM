package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSListCell;
import com.facebook.litho.LithoView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M0K extends Uut {
    public static final MenuItemOnMenuItemClickListenerC5433Mpo A03 = new MenuItemOnMenuItemClickListenerC5433Mpo();
    public MR4 A00;
    public Vln A01;
    public 9Ae A02;

    /* JADX WARN: Code duplicated, block: B:28:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x010c  */
    /* JADX WARN: Code duplicated, block: B:48:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:50:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:53:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:55:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:64:0x0201  */
    /* JADX WARN: Code duplicated, block: B:72:0x0249 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:73:0x024c  */
    /* JADX WARN: Code duplicated, block: B:74:0x024e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0251  */
    /* JADX WARN: Code duplicated, block: B:77:0x0257  */
    /* JADX WARN: Code duplicated, block: B:79:0x0289  */
    /* JADX WARN: Code duplicated, block: B:80:0x028b  */
    /* JADX WARN: Code duplicated, block: B:82:0x029a  */
    /* JADX WARN: Code duplicated, block: B:83:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:87:0x02d4  */
    /* JADX WARN: Type inference failed for: r7v4, types: [X.LG7, X.Uzx, android.view.MenuItem] */
    public void A06(9Ae r43) {
        Integer num;
        ML2 ml2;
        Context context;
        1PS r4;
        Integer num2;
        int iIntValue;
        int dimensionPixelSize;
        Drawable drawable;
        FDSListCell fDSListCellA0e;
        View lithoView;
        String str;
        C5072MgU c5072MgU;
        String str2;
        String str3;
        C5078Mgb c5078MgbA00;
        C5072MgU c5072MgU2;
        C2527LeB c2527LeBA00;
        Drawable drawable2;
        C2527LeB c2527LeBA01;
        Context context2 = r43.A00;
        csz.A0a(context2);
        TGx tGx = new TGx(context2);
        tGx.A01 = context2;
        Integer num3 = 0Rv.A00;
        tGx.A05 = num3;
        tGx.A02 = new V0h(tGx, 18);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Vln vln = this.A01;
        String string = vln.getString(48);
        String string2 = vln.getString(46);
        9Ae r11 = this.A02;
        Context context3 = r11.A00;
        csz.A0a(context3);
        1PS r8 = new 1PS(context3, (1uG) null, (1Pk) null);
        Vln vlnCIu = vln.CIu(40);
        Drawable drawableA00 = C4868Mcz.A00(r8, vln, r11, 44);
        if ((string == null || string.length() == 0) && (string2 == null || string2.length() == 0)) {
            if (vlnCIu != null) {
                TeU teUA04 = TmH.A04(r8);
                teUA04.A24(Uvn.A02(r11, "figBottomsheet", Collections.singletonList(vlnCIu)));
                TmH tmHA23 = teUA04.A23();
                csz.A0a(tmHA23);
                20b r1 = new 20b(r8);
                r1.A04 = tmHA23;
                LithoView lithoViewA03 = 1uA.A03(r8, r1.A00());
                num = tGx.A05;
                if (num == num3 && num != 0Rv.A01) {
                    throw new UnsupportedOperationException("Bottom-sheet has a non-custom title");
                }
                tGx.A05 = 0Rv.A01;
                tGx.A00 = -2.0f;
                tGx.A03 = lithoViewA03;
                AbstractC1603L6w.A16(lithoViewA03, -1, -2);
                lithoViewA03.EL6(1uS.A05);
            }
        } else if (vlnCIu != null) {
            TeU teUA05 = TmH.A04(r8);
            teUA05.A24(Uvn.A02(r11, "figBottomsheet", Collections.singletonList(vlnCIu)));
            TmH tmHA24 = teUA05.A23();
            csz.A0a(tmHA24);
            20b r2 = new 20b(r8);
            r2.A04 = tmHA24;
            LithoView lithoViewA04 = 1uA.A03(r8, r2.A00());
            num = tGx.A05;
            if (num == num3) {
            }
            tGx.A05 = 0Rv.A01;
            tGx.A00 = -2.0f;
            tGx.A03 = lithoViewA04;
            AbstractC1603L6w.A16(lithoViewA04, -1, -2);
            lithoViewA04.EL6(1uS.A05);
        } else if (drawableA00 == null) {
            if (string != null) {
                Integer num4 = 0Rv.A0N;
                ml2 = new ML2();
                ml2.A01 = num4;
                ml2.A03 = string;
                ml2.A02 = string2;
                context = tGx.A01;
                r4 = new 1PS(context, (1uG) null, (1Pk) null);
                num2 = ml2.A01;
                iIntValue = num2.intValue();
                if (iIntValue != 2) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(2132410373);
                    drawable = ml2.A00;
                    if (drawable != null) {
                        fDSListCellA0e = Fv7.A0e(drawable, 2H1.A0W(1Rt.A02, ANT.A0U(dimensionPixelSize)));
                    } else {
                        fDSListCellA0e = Fv7.A0e(8sO.A02(r4, -1), 2H1.A0W(1Rt.A02, ANT.A0U(dimensionPixelSize)));
                    }
                } else if (iIntValue != 5) {
                    Integer num5 = 0Rv.A01;
                    str = ml2.A03;
                    if (str != null) {
                        c5072MgU = new C5072MgU(str, null);
                    } else {
                        c5072MgU = null;
                    }
                    fDSListCellA0e = new FDSListCell(CallerContext.A08, null, EnumC4107MCb.A02, null, null, 1js.A2N, null, c5072MgU, null, null, r4, null, num5, num3, num3, num3, num3, null, null, true);
                } else if (iIntValue != 4 || iIntValue == 3) {
                    str2 = ml2.A03;
                    str3 = ml2.A02;
                    if (str2 != null || str2.length() == 0) {
                        c5078MgbA00 = null;
                    } else {
                        c5078MgbA00 = C5078Mgb.A00(str2, 2, num3);
                    }
                    if (str3 != null || str3.length() == 0) {
                        c5072MgU2 = null;
                    } else {
                        c5072MgU2 = new C5072MgU(str3, 3);
                    }
                    if (num2 == 0Rv.A0Y || (drawable2 = ml2.A00) == null) {
                        c2527LeBA00 = null;
                    } else {
                        MI2 mi2 = MI2.SIZE_60;
                        EnumC4057MAc enumC4057MAc = EnumC4057MAc.NON_ACTOR;
                        if (str2 == null) {
                            str2 = "";
                        }
                        CallerContext callerContext = TGx.A06;
                        MLS mls = new MLS();
                        mls.A05 = "";
                        mls.A02 = mi2;
                        c2527LeBA00 = C2527LeB.A00(drawable2, callerContext, enumC4057MAc, mls, str2);
                    }
                    fDSListCellA0e = new FDSListCell(CallerContext.A08, null, EnumC4107MCb.A02, c2527LeBA00, null, 1js.A2N, null, c5072MgU2, c5078MgbA00, null, r4, null, num3, num3, num3, num3, num3, null, null, true);
                } else {
                    if (iIntValue != 6) {
                        throw new UnsupportedOperationException("Title type not supported");
                    }
                    String str4 = ml2.A03;
                    C5078Mgb c5078MgbA01 = (str4 == null || str4.length() == 0) ? null : C5078Mgb.A00(str4, 2, num3);
                    Drawable drawable3 = ml2.A00;
                    if (drawable3 != null) {
                        MI2 mi3 = MI2.SIZE_40;
                        EnumC4057MAc enumC4057MAc2 = EnumC4057MAc.NON_ACTOR;
                        if (str4 == null) {
                            str4 = "";
                        }
                        CallerContext callerContext2 = TGx.A06;
                        MLS mls2 = new MLS();
                        mls2.A05 = "";
                        mls2.A02 = mi3;
                        c2527LeBA01 = C2527LeB.A00(drawable3, callerContext2, enumC4057MAc2, mls2, str4);
                    } else {
                        c2527LeBA01 = null;
                    }
                    fDSListCellA0e = new FDSListCell(CallerContext.A08, null, EnumC4107MCb.A02, c2527LeBA01, null, 1js.A2N, null, null, c5078MgbA01, null, r4, null, 0Rv.A01, num3, num3, num3, num3, null, null, true);
                }
                20X r19 = 1Rt.A02;
                ArrayList arrayListA0w = 18l.A0w(fDSListCellA0e);
                arrayListA0w.add(new LHT(null, EnumC4112MCh.A02, num3, 1, false));
                2IP r9 = new 2IP(r19, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w, false);
                lithoView = new LithoView(r4, (AttributeSet) null);
                tGx.A00 = -2.0f;
                20b r5 = new 20b(r4);
                r5.A04 = r9;
                r5.A02(false);
                AbstractC1600L6t.A1S(r5, lithoView);
                AbstractC1603L6w.A16(lithoView, -1, (int) tGx.A00);
                if (num2 == 0Rv.A0j) {
                    FrameLayout frameLayout = new FrameLayout(context);
                    frameLayout.addView(lithoView);
                    frameLayout.setOnClickListener(new ViewOnClickListenerC5437Mps(ml2, tGx, 2));
                    tGx.A03 = frameLayout;
                } else {
                    tGx.A03 = lithoView;
                }
                tGx.A05 = num2;
            }
        } else if (string != null && string2 != null) {
            Integer num6 = 0Rv.A0Y;
            ml2 = new ML2();
            ml2.A01 = num6;
            ml2.A03 = string;
            ml2.A02 = string2;
            ml2.A00 = drawableA00;
            context = tGx.A01;
            r4 = new 1PS(context, (1uG) null, (1Pk) null);
            num2 = ml2.A01;
            iIntValue = num2.intValue();
            if (iIntValue != 2) {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(2132410373);
                drawable = ml2.A00;
                if (drawable != null) {
                    fDSListCellA0e = Fv7.A0e(drawable, 2H1.A0W(1Rt.A02, ANT.A0U(dimensionPixelSize)));
                } else {
                    fDSListCellA0e = Fv7.A0e(8sO.A02(r4, -1), 2H1.A0W(1Rt.A02, ANT.A0U(dimensionPixelSize)));
                }
            } else if (iIntValue != 5) {
                Integer num7 = 0Rv.A01;
                str = ml2.A03;
                if (str != null) {
                    c5072MgU = new C5072MgU(str, null);
                } else {
                    c5072MgU = null;
                }
                fDSListCellA0e = new FDSListCell(CallerContext.A08, null, EnumC4107MCb.A02, null, null, 1js.A2N, null, c5072MgU, null, null, r4, null, num7, num3, num3, num3, num3, null, null, true);
            } else if (iIntValue != 4) {
                str2 = ml2.A03;
                str3 = ml2.A02;
                if (str2 != null) {
                    c5078MgbA00 = null;
                } else {
                    c5078MgbA00 = null;
                }
                if (str3 != null) {
                    c5072MgU2 = null;
                } else {
                    c5072MgU2 = null;
                }
                if (num2 == 0Rv.A0Y) {
                    c2527LeBA00 = null;
                } else {
                    c2527LeBA00 = null;
                }
                fDSListCellA0e = new FDSListCell(CallerContext.A08, null, EnumC4107MCb.A02, c2527LeBA00, null, 1js.A2N, null, c5072MgU2, c5078MgbA00, null, r4, null, num3, num3, num3, num3, num3, null, null, true);
            } else {
                str2 = ml2.A03;
                str3 = ml2.A02;
                if (str2 != null) {
                    c5078MgbA00 = null;
                } else {
                    c5078MgbA00 = null;
                }
                if (str3 != null) {
                    c5072MgU2 = null;
                } else {
                    c5072MgU2 = null;
                }
                if (num2 == 0Rv.A0Y) {
                    c2527LeBA00 = null;
                } else {
                    c2527LeBA00 = null;
                }
                fDSListCellA0e = new FDSListCell(CallerContext.A08, null, EnumC4107MCb.A02, c2527LeBA00, null, 1js.A2N, null, c5072MgU2, c5078MgbA00, null, r4, null, num3, num3, num3, num3, num3, null, null, true);
            }
            20X r110 = 1Rt.A02;
            ArrayList arrayListA0w2 = 18l.A0w(fDSListCellA0e);
            arrayListA0w2.add(new LHT(null, EnumC4112MCh.A02, num3, 1, false));
            2IP r10 = new 2IP(r110, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0w2, false);
            lithoView = new LithoView(r4, (AttributeSet) null);
            tGx.A00 = -2.0f;
            20b r6 = new 20b(r4);
            r6.A04 = r10;
            r6.A02(false);
            AbstractC1600L6t.A1S(r6, lithoView);
            AbstractC1603L6w.A16(lithoView, -1, (int) tGx.A00);
            if (num2 == 0Rv.A0j) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(lithoView);
                frameLayout2.setOnClickListener(new ViewOnClickListenerC5437Mps(ml2, tGx, 2));
                tGx.A03 = frameLayout2;
            } else {
                tGx.A03 = lithoView;
            }
            tGx.A05 = num2;
        }
        List<Vln> listBGS = this.A01.BGS(49);
        csz.A0a(listBGS);
        for (Vln vln2 : listBGS) {
            Uut uutA04 = Ssq.A04(vln2, r43, 35);
            1PS r7 = new 1PS(context2, (1uG) null, (1Pk) null);
            ?? lg7 = new LG7(tGx, null, 0, 0);
            lg7.A00 = uutA04;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            csz.A0p(vln2);
            ((Uzx) lg7).A02 = C4868Mcz.A00(r7, vln2, r43, 41);
            Vfw vfw = ((Uzx) lg7).A03;
            Vfw vfw2 = vfw;
            vfw2.Ek7((MenuItem) lg7);
            lg7.A01(vln2.getString(45));
            ((Uzx) lg7).A07 = vln2.getString(36);
            boolean z = vfw instanceof Vfw;
            if (z) {
                vfw2.Ek7((MenuItem) lg7);
            }
            boolean z2 = vln2.getBoolean(40, true);
            if (((Uzx) lg7).A0B != z2) {
                ((Uzx) lg7).A0B = z2;
                if (z) {
                    vfw2.Ek7((MenuItem) lg7);
                }
            }
            ((Uzx) lg7).A04 = A03;
            tGx.A0M((MenuItem) lg7);
        }
        TGp tGp = new TGp(context2, 0);
        TGp.A00(context2, tGp, tGx);
        tGp.show();
    }
}
