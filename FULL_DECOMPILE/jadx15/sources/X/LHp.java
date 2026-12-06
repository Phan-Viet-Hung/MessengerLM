package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.patterns.multiselect.FDSMultiSelectPatternBottomSheetDialogFragment;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.tigon.TigonErrorException;
import com.facebook.tigon.iface.TigonErrorCode;
import java.util.BitSet;
import java.util.Set;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHp extends AbstractC1838LHq {
    public static final CallerContext A0P = CallerContext.A0A("CloseFriendsPickerImplementation");
    public int A00;
    public int A01;
    public Context A02;
    public 3X9 A03;
    public adu A04;
    public FbUserSession A05;
    public C5016MfP A06;
    public Integer A07;
    public Integer A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public Set A0D;
    public 0V3 A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    public static final C4716MaT A00(InterfaceC6918Na9 interfaceC6918Na9) {
        String cachedNullableString;
        String id = interfaceC6918Na9.getId();
        String strValueOf = String.valueOf(interfaceC6918Na9.getName());
        NUI nuiCj7 = interfaceC6918Na9.Cj7();
        if (nuiCj7 == null || (cachedNullableString = nuiCj7.AEC().getCachedNullableString(116076)) == null) {
            cachedNullableString = "";
        }
        Integer num = 0Rv.A00;
        boolean zA0q = 002.A0q(interfaceC6918Na9.E7E() ? 1 : 0, 1);
        C4716MaT c4716MaT = new C4716MaT();
        c4716MaT.A03 = id;
        c4716MaT.A00 = strValueOf;
        c4716MaT.A04 = cachedNullableString;
        c4716MaT.A01 = num;
        c4716MaT.A06 = zA0q;
        c4716MaT.A02 = "";
        c4716MaT.A05 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4716MaT;
    }

    public static final void A01(Context context, 3X9 r19, adu aduVar, FbUserSession fbUserSession, FbFragmentActivity fbFragmentActivity, LHp lHp, String str, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        boolean z7;
        boolean zA1Q = 18m.A1Q(fbUserSession, context);
        lHp.A02 = context;
        lHp.A05 = fbUserSession;
        lHp.A01 = i;
        lHp.A0C = str;
        lHp.A00 = i2;
        lHp.A0I = z;
        lHp.A0H = z2;
        lHp.A03 = r19;
        lHp.A04 = aduVar;
        lHp.A0N = z3;
        lHp.A0O = z4;
        lHp.A0J = z5;
        CallerContext callerContextA0D = CallerContext.A0D("CloseFriendsPickerImplementation", "close_friends_picker", "close_friends");
        JBe jBe = new JBe();
        ((6BS) jBe).A00 = context.getApplicationContext();
        BitSet bitSetA0y = Fv3.A0y(zA1Q ? 1 : 0);
        bitSetA0y.clear();
        jBe.A00 = context.getResources().getDimensionPixelSize(2132410394);
        bitSetA0y.set(0);
        5TY.A01(bitSetA0y, new String[]{"profileImageSize"}, zA1Q ? 1 : 0);
        LHo lHo = new LHo();
        ((MK0) lHo).A00 = !lHp.A0G;
        Boolean boolValueOf = Boolean.valueOf(lHp.A07 == 0Rv.A0C);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        lHo.A01 = boolValueOf.booleanValue();
        lHo.A00 = zA1Q;
        int i3 = AbstractC4586MVl.A00;
        AbstractC4586MVl.A00 = i3 + 1;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (z5 && fbFragmentActivity == null) {
            throw 001.A0O("You must supply an activity to use this pattern as a bottom sheet.");
        }
        ((MQS) lHp).A00 = callerContextA0D;
        ((MQS) lHp).A06 = zA1Q;
        ((MQS) lHp).A03 = lHo;
        AbstractC4586MVl.A01.put(Integer.valueOf(i3), lHp);
        Bundle bundleA06 = 001.A06();
        bundleA06.putBundle(18j.A00(447), jBe.A0D());
        bundleA06.putSerializable(18j.A00(1036), jBe.getClass());
        M2C m2c = new M2C();
        ((6BS) m2c).A00 = context.getApplicationContext();
        BitSet bitSetA0y2 = Fv3.A0y(10);
        bitSetA0y2.clear();
        m2c.A03 = 1DX.A02(fbUserSession);
        bitSetA0y2.set(9);
        m2c.A00 = i3;
        bitSetA0y2.set(6);
        m2c.A02 = bundleA06;
        bitSetA0y2.set(2);
        m2c.A04 = callerContextA0D;
        bitSetA0y2.set(zA1Q ? 1 : 0);
        m2c.A05 = false;
        bitSetA0y2.set(0);
        m2c.A07 = zA1Q;
        bitSetA0y2.set(4);
        m2c.A08 = ((MK0) lHo).A00;
        bitSetA0y2.set(5);
        m2c.A09 = lHo.A01;
        bitSetA0y2.set(8);
        m2c.A06 = z5;
        bitSetA0y2.set(3);
        m2c.A01 = 0;
        bitSetA0y2.set(7);
        3RF.A00(bitSetA0y2, new String[]{"allowSelectAll", "callerContext", "dataFetchProps", "isBottomSheet", "isCancelable", "isSkippable", "requestId", "selectionLimit", "showExplicitSkip", "viewerContext"}, 10);
        4gA r1 = 2DR.A03;
        5FR r6 = new 5FR(context);
        r6.A00 = 0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Intent intentA01 = m2c.A0J(r6).A01(context);
        if (intentA01 == null) {
            throw 001.A0Q("Intent is null. Did you override @OnGetIntent?");
        }
        synchronized (2DR.A04) {
            if (2DR.A0D(m2c)) {
                z6 = false;
            } else {
                2DR.A01.add(m2c);
                z6 = true;
            }
        }
        if (z6) {
            ReqContext reqContextA04 = 02t.A04("props_prepareForNavigation", ReqContextTypeResolver.resolveName("data_fetch"));
            try {
                2DR.A08.F7M(m2c, "prepareForNavigation");
                synchronized (2DR.A05) {
                    0Sp r5 = 2DR.A02;
                    if (r5.contains(m2c)) {
                        z7 = false;
                    } else {
                        r5.add(m2c);
                        z7 = true;
                    }
                }
                if (z7) {
                    2DR.A03.A04.A0A(context, m2c);
                }
                2DR.A06(context, intentA01, m2c);
                if (reqContextA04 != null) {
                    reqContextA04.close();
                }
            } catch (Throwable th) {
                if (reqContextA04 == null) {
                    throw th;
                }
                try {
                    reqContextA04.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
        intentA01.putExtra("request-id", i3);
        String str2 = callerContextA0D.A02;
        if (str2 == null) {
            str2 = "unknown";
        }
        intentA01.putExtra("analytics-tag", str2);
        boolean z8 = context instanceof Activity;
        if (!z8) {
            intentA01.addFlags(268435456);
        }
        if (!z5 || fbFragmentActivity == null) {
            if (i < 0 || !z8) {
                0e7.A09(context, intentA01);
                return;
            } else {
                0e7.A06((Activity) context, intentA01, i);
                return;
            }
        }
        Bundle extras = intentA01.getExtras();
        if (extras == null) {
            throw 001.A0Q("Intent was not built properly");
        }
        FDSMultiSelectPatternBottomSheetDialogFragment fDSMultiSelectPatternBottomSheetDialogFragment = new FDSMultiSelectPatternBottomSheetDialogFragment();
        fDSMultiSelectPatternBottomSheetDialogFragment.setArguments(extras);
        ((MQS) lHp).A01 = fDSMultiSelectPatternBottomSheetDialogFragment;
        if (!((MQS) lHp).A08 && ((MQS) lHp).A00 != null) {
            ((MQS) lHp).A08 = zA1Q;
        }
        fDSMultiSelectPatternBottomSheetDialogFragment.A1f(fbFragmentActivity.DCY(), (String) null, zA1Q);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A02(Context context, MXW mxw, LHp lHp, Throwable th, boolean z) throws 0S4 {
        if (!(th instanceof TigonErrorException) || ((TigonErrorException) th).tigonError.category != TigonErrorCode.TRANSIENT_ERROR) {
            Rmz rmz = (Rmz) 195.A02(82143);
            String str = lHp.A0C;
            if (str == null) {
                csz.A0x("sessionId");
                throw 0S4.createAndThrow();
            }
            0I6 r1 = rmz.A01("cf_mutation_failure", "CloseFriendsPickerImplementation", str, (String) null);
            if (r1 != null) {
                r1.ABO("is_create", z);
                r1.Ffh(th);
                r1.report();
            }
        }
        ANS.A0J().A03(new NA2(context, mxw));
    }

    public static final void A03(LHp lHp) {
        if (lHp.A0F) {
            return;
        }
        lHp.A0F = true;
        FbUserSession fbUserSession = lHp.A05;
        if (fbUserSession == null) {
            18k.A1I();
        } else {
            EnumC4218MGt enumC4218MGt = EnumC4218MGt.CFL_EDIT;
            3X9 r3 = lHp.A03;
            String str = lHp.A0C;
            if (str != null) {
                adu aduVar = lHp.A04;
                8kF.A00(2Or.A02(1Nf.A00(fbUserSession)), new NOT(Integer.valueOf(lHp.A0D.size()), r3, enumC4218MGt, aduVar, str, 1));
                return;
            }
            csz.A0x("sessionId");
        }
        throw 0S4.createAndThrow();
    }

    @Override // X.AbstractC1838LHq, X.MQS
    public C1811LGd A0C(1PS r4) {
        C1811LGd c1811LGdA0C = super.A0C(r4);
        LH3.A08(c1811LGdA0C).A1T(ANR.A0T(C6610NOh.A03(this, 122)));
        return c1811LGdA0C;
    }
}
