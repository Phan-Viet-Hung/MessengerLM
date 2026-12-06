package X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.zero.cms.ZeroCmsUtil;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: X.Lxp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3730Lxp extends 1Nm {
    public static final CallerContext A03 = CallerContext.A0A("AutoFlexNewResExpirationDialogComponentSpec");

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public InterfaceC6673NQt A01;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A02;

    public C3730Lxp() {
        super("AutoFlexNewResExpirationDialogComponent");
    }

    public 1Jx A0w(1PS r12) {
        String strA0M;
        String str;
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A02;
        61U r1 = (61U) 190.A03(81934);
        ZeroCmsUtil zeroCmsUtil = (ZeroCmsUtil) 195.A02(49255);
        2pS r2 = 2pQ.A00(r12, 0);
        String strBF5 = r1.BF5(1SQ.A01);
        5T1 r3 = AbstractC4916Mdl.A00(r12);
        8f2 r4 = 8f0.A05(r12);
        2Qr r5 = new 2Qr(2Qp.A0i);
        r5.A08(2Qt.A01);
        ANS.A1A(r4, r5);
        2JS r6 = 2JS.A07;
        r4.A1X(r6);
        CallerContext callerContext = A03;
        r4.A28(callerContext);
        Fv4.A1B(r4, strBF5, (java.util.Map) null);
        r4.A1Z(2J8.A06, 24.0f);
        2J8 r7 = 2J8.A09;
        r4.A1Z(r7, 24.0f);
        r4.A0B();
        r3.A27(r4.A00);
        r3.A0S(70.0f);
        r2.A26(r3);
        String strA04 = zeroCmsUtil.A04(fbUserSession, "new_res_expiration_notice_title", r12.A0M(2132033102));
        C1826LGs c1826LGsA0I = AbstractC5347Mmr.A0I(r12);
        if (strA04 == null) {
            ((AbstractC5347Mmr) c1826LGsA0I).A00 = true;
        }
        c1826LGsA0I.A06 = strA04;
        c1826LGsA0I.A03 = MEL.HEADLINE3_EMPHASIZED;
        c1826LGsA0I.A0T(true);
        c1826LGsA0I.AAd(r6);
        2J8 r8 = 2J8.A05;
        c1826LGsA0I.A0X(r8, 24.0f);
        c1826LGsA0I.A0X(r7, 16.0f);
        AbstractC5347Mmr.A0O(callerContext, c1826LGsA0I, r2);
        if (z) {
            strA0M = r12.A0M(2132033101);
            str = "new_res_expiration_notice_description";
        } else {
            strA0M = r12.A0M(2132019459);
            str = "interstitial_zero_balance_description";
        }
        String strA05 = zeroCmsUtil.A04(fbUserSession, str, strA0M);
        C1826LGs c1826LGsA0I2 = AbstractC5347Mmr.A0I(r12);
        if (strA05 == null) {
            ((AbstractC5347Mmr) c1826LGsA0I2).A00 = true;
        }
        c1826LGsA0I2.A06 = strA05;
        c1826LGsA0I2.A03 = MEL.HEADLINE4;
        c1826LGsA0I2.A0T(true);
        c1826LGsA0I2.A0X(r8, 24.0f);
        c1826LGsA0I2.A0X(r7, 10.0f);
        AbstractC5347Mmr.A0O(callerContext, c1826LGsA0I2, r2);
        String strA0M2 = z ? r12.A0M(2132019467) : zeroCmsUtil.A04(fbUserSession, "autoflex_new_res_expiration_zb_button", r12.A0M(2132019430));
        LGI lgiA0B = AbstractC5347Mmr.A0B(r12);
        lgiA0B.AAd(2JS.A06);
        AbstractC5347Mmr.A0R(lgiA0B, r12, C3730Lxp.class, "AutoFlexNewResExpirationDialogComponent");
        lgiA0B.A0L(2J8.A0A, 8.0f);
        lgiA0B.A0L(2J8.A07, 12.0f);
        lgiA0B.A0a(strA0M2);
        lgiA0B.A05 = MEC.A02;
        lgiA0B.A04 = MDy.A03;
        AbstractC5347Mmr.A0O(CallerContext.A08, lgiA0B, r2);
        return r2.A22();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.M2D, android.app.Dialog, java.lang.Object] */
    public Object A11(5nA r13, Object obj) {
        int i = r13.A01;
        if (i == -1048037474) {
            7Bs.A1G(r13, obj);
            return null;
        }
        if (i == 826983461) {
            ?? r3 = (M2D) r13.A00.A01.A01;
            PVA pva = (PVA) r3.A02.get();
            FbUserSession fbUserSession = r3.A00;
            L8T l8t = new L8T(r3, 9);
            Bundle bundleA06 = 001.A06();
            String strA00 = 4HV.A00(655);
            1JE.A0G(l8t, 4Nk.A00(4Nh.A00(bundleA06, fbUserSession, CallerContext.A05(PVA.class), (BlueServiceOperationFactory) pva.A01.get(), strA00, -1967478664), true), (Executor) pva.A02.get());
            r3.dismiss();
        }
        return null;
    }

    public final Object[] getProps() {
        return new Object[]{this.A00, Boolean.valueOf(this.A02), this.A01};
    }
}
