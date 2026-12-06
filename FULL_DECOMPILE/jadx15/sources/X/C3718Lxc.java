package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.widget.Button;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.payments.checkout.errors.dialog.PaymentsErrorActionDialog;
import java.util.ArrayList;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lxc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3718Lxc extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C4616MWq A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public String A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public String A03;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A04;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A05;

    public C3718Lxc() {
        super("ContactUsComponent");
    }

    public 1Jx A0w(1PS r15) {
        1Jx r0;
        C3782Lyf c3782Lyf = (C3782Lyf) Fv5.A0J(r15);
        FbUserSession fbUserSession = this.A00;
        String str = this.A03;
        boolean z = this.A05;
        String str2 = this.A02;
        boolean z2 = this.A04;
        Integer num = c3782Lyf.A00;
        2pS r5 = 2pQ.A00(r15, 0);
        2pS r4 = 2pQ.A00(r15, 0);
        C2598LfV c2598LfVA04 = C3757LyG.A04(r15);
        c2598LfVA04.A24(fbUserSession);
        c2598LfVA04.A00.A06 = ((3DF) c2598LfVA04).A03.A0A(2132022042);
        c2598LfVA04.A23(130);
        r4.A27(C2598LfV.A02(c2598LfVA04));
        C1813LGf c1813LGfA00 = MR3.A00(r15);
        c1813LGfA00.A00 = MI3.A02;
        c1813LGfA00.A06 = r15.A0E.A0A(2132022039);
        c1813LGfA00.A04 = str;
        1Jx r3 = null;
        ArrayList arrayListA0z = 001.A0z();
        iRE ire = new iRE();
        ire.A00 = 1;
        ire.A06 = z2;
        ire.A01 = Integer.MAX_VALUE;
        ire.A02 = 1;
        ire.A04 = null;
        ire.A03 = null;
        ire.A05 = arrayListA0z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1813LGfA00.A02 = ire;
        c1813LGfA00.A03 = r15.A0B(C3718Lxc.class, "ContactUsComponent", 1840947730);
        AbstractC5347Mmr.A0O(CallerContext.A08, c1813LGfA00, r4);
        C2598LfV c2598LfVA05 = C3757LyG.A04(r15);
        c2598LfVA05.A24(fbUserSession);
        String strA0b = 0SF.A0b(num.toString(), "/200");
        C3757LyG c3757LyG = c2598LfVA05.A00;
        c3757LyG.A06 = strA0b;
        c2598LfVA05.A23(205);
        c3757LyG.A03 = Layout.Alignment.ALIGN_OPPOSITE;
        c2598LfVA05.A1g(2J8.A07, 2132410395);
        r4.A26(c2598LfVA05);
        if (z) {
            5T1 r2 = new 5T1(r15, (String) null);
            2KG r11 = 2KB.A04(r15);
            r11.A25(2132476312);
            r11.A23(1k7.A02.A03(r15.A0B));
            r11.A0D();
            r2.A26(r11);
            C2598LfV c2598LfVA06 = C3757LyG.A04(r15);
            c2598LfVA06.A24(fbUserSession);
            c2598LfVA06.A23(183);
            c2598LfVA06.A1g(2J8.A06, 2132410395);
            c2598LfVA06.A00.A06 = str2;
            r2.A27(C2598LfV.A02(c2598LfVA06));
            r2.A1B(2132410395);
            r0 = r2.A22();
        } else {
            r0 = null;
        }
        r4.A27(r0);
        r4.A1Z(2J8.A02, 8.0f);
        r4.A0v(1k7.A02.A02(r15.A0B));
        r5.A26(r4);
        if (z2) {
            2ZX r1 = 2ZX.A02;
            20X r7 = 1Rt.A02;
            7sT r6 = new 7sT();
            r6.A00 = r7;
            1Rt r8 = 2QL.A0U(r7, r1);
            r6.A00 = r8;
            r6.A00 = 2QL.A0R(r8, 2JS.A04);
            r6.A00(0.0f);
            r3 = new 98C((Drawable) null, Fv7.A0X(r7, 24.0d).A00(r6.A00), 0, 2132870704);
        }
        r5.A27(r3);
        ((2Ik) r5).A02 = 2JS.A0C;
        ((2Ik) r5).A04 = 2JR.A03;
        return r5.A22();
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3782Lyf();
    }

    public 1Pk A10(1PS r2, 1Pk r3) {
        return Fv8.A0Z(r3);
    }

    public Object A11(5nA r8, Object obj) {
        Context context;
        1js r0;
        int i = r8.A01;
        if (i == -1048037474) {
            7Bs.A1G(r8, obj);
            return null;
        }
        if (i == 1840947730) {
            1K1 r1 = r8.A00;
            C3718Lxc c3718Lxc = r1.A01;
            1PS r3 = r1.A00;
            String str = ((Uic) obj).A01;
            C4616MWq c4616MWq = c3718Lxc.A01;
            if (c4616MWq != null) {
                PaymentsErrorActionDialog paymentsErrorActionDialog = c4616MWq.A00;
                paymentsErrorActionDialog.A07 = str;
                boolean zA08 = 1S7.A08(str);
                Button button = paymentsErrorActionDialog.A01.A00.A0H;
                if (zA08) {
                    button.setEnabled(false);
                    context = paymentsErrorActionDialog.A00;
                    r0 = 1js.A0e;
                } else {
                    button.setEnabled(true);
                    context = paymentsErrorActionDialog.A00;
                    r0 = 1js.A01;
                }
                button.setTextColor(Fv3.A01(context, r0));
            }
            if (r3.A01 != null) {
                r3.A0R(Fv6.A0I(str, 0), C3718Lxc.class, "updateState:ContactUsComponent.updateCurrentMessageSize");
            }
        }
        return null;
    }

    public void A14(1PS r2, 2vS r3) {
        ((C3782Lyf) r3).A00 = 18l.A0X();
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, this.A00, this.A03, Boolean.valueOf(this.A04), Boolean.valueOf(this.A05)};
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }
}
