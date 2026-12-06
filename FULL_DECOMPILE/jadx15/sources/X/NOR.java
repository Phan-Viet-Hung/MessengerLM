package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.PopupWindow;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NOR extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOR(int i, Object obj, Object obj2, Object obj3, boolean z, boolean z2) {
        super(1);
        this.$t = i;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A03 = z;
        this.A04 = z2;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:10:0x004d  */
    /* JADX WARN: Code duplicated, block: B:12:0x005a  */
    /* JADX WARN: Instruction removed from duplicated block: B:10:0x004d, please report this as an issue */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0Up {
        FbUserSession fbUserSession;
        2sW r9;
        VuZ vuZ;
        20X r4;
        2sa c3452LtI;
        List list;
        switch (this.$t) {
            case 0:
                1R7 r2 = (1R7) obj;
                csz.A0q(r2, 0);
                2np r3 = (2np) this.A01;
                PopupWindow popupWindow = (PopupWindow) Fv3.A0u(r3);
                if (popupWindow != null) {
                    popupWindow.dismiss();
                }
                View viewA00 = r2.A00();
                C3073LnB c3073LnB = (C3073LnB) this.A02;
                MigColorScheme migColorScheme = c3073LnB.A02;
                boolean z = this.A03;
                Boolean boolValueOf = c3073LnB.A07 ? Boolean.valueOf(this.A04) : null;
                Function1 function1 = c3073LnB.A05;
                2Vu r6 = (2Vu) this.A00;
                C6569NMr c6569NMr = new C6569NMr(r3, r6, 66);
                csz.A0q(migColorScheme, 1);
                csz.A0h(function1);
                Context context = viewA00.getContext();
                float fA00 = 18m.A00(context);
                PopupWindow popupWindow2 = new PopupWindow(context);
                popupWindow2.setWidth(-2);
                popupWindow2.setHeight(-2);
                C6616NOn c6616NOnA02 = C6616NOn.A02(function1, popupWindow2, 47);
                C3311Lr1 c3311Lr1 = new C3311Lr1();
                c3311Lr1.A00 = migColorScheme;
                c3311Lr1.A03 = z;
                c3311Lr1.A01 = boolValueOf;
                c3311Lr1.A02 = c6616NOnA02;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                popupWindow2.setContentView(1uA.A00(context, c3311Lr1));
                popupWindow2.setOutsideTouchable(true);
                popupWindow2.setFocusable(true);
                popupWindow2.setElevation(8.0f * fA00);
                GradientDrawable gradientDrawableA09 = Fv3.A09();
                gradientDrawableA09.setColor(migColorScheme.BZv());
                gradientDrawableA09.setCornerRadius(12.0f * fA00);
                popupWindow2.setBackgroundDrawable(gradientDrawableA09);
                popupWindow2.setOnDismissListener(new V1U(3, c6569NMr));
                popupWindow2.showAsDropDown(viewA00, 0, (int) (fA00 * 4.0f));
                r3.A03(popupWindow2);
                r6.A00();
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(obj);
                if (this.A04 && 18m.A1b((Function0) this.A01)) {
                    if (this.A03) {
                        C6614NOl.A04((2Vu) this.A00, obj, 54);
                    }
                    Function1 function2 = (Function1) this.A02;
                    if (function2 != null) {
                        function2.invoke(obj);
                    }
                }
                break;
            default:
                2J3 r5 = (2J3) obj;
                csz.A0q(r5, 0);
                C3481Ltl c3481Ltl = (C3481Ltl) this.A02;
                QIw qIw = (InterfaceC6655NQa) this.A01;
                List list2 = C3481Ltl.A0H;
                if (csz.areEqual(qIw, C5769MvF.A00)) {
                    fbUserSession = c3481Ltl.A00;
                    r9 = 2sV.A00;
                    vuZ = c3481Ltl.A05;
                } else {
                    if (!csz.areEqual(qIw, C5768MvE.A00)) {
                        if (qIw instanceof C2540LeO) {
                            C2403LbQ c2403LbQ = (C2403LbQ) QJb.A13(eY0.A00, ((C2540LeO) qIw).A00);
                            if (c2403LbQ != null) {
                                20V r7 = 20V.A06;
                                MigColorScheme migColorScheme2 = c3481Ltl.A03;
                                r4 = 1Rt.A02;
                                c3452LtI = new C3452LtI(2QL.A04(r4), r7, c2403LbQ, migColorScheme2, null, 100, 100, 0, 0, 7, false);
                            }
                        } else {
                            if (!(qIw instanceof QIw)) {
                                throw 18k.A1A();
                            }
                            2sW r8 = 2sV.A00;
                            MigColorScheme migColorScheme3 = c3481Ltl.A03;
                            List listSingletonList = Collections.singletonList(qIw.CBW().A0H);
                            r4 = 1Rt.A02;
                            1Rt r10 = 2QL.A04(r4);
                            2qm r11 = 2qm.A09;
                            2sZ r12 = 2sZ.A02;
                            c3452LtI = new 3OH(r10, r8, r12, r12, r11, r11, migColorScheme3, "HomebaseChatEditorContentComponent", listSingletonList);
                        }
                        list = r5.A01;
                        Fv4.A1E(c3452LtI, r5, (String) null, list);
                        if (this.A03) {
                            1iX r13 = 1iX.A0p;
                            4Ib r14 = 4Ib.A03;
                            MigColorScheme migColorScheme4 = c3481Ltl.A03;
                            String strA0I = 2ZT.A0I(r5, this.A04 ? 2132025850 : 2132025848);
                            5nA r15 = (5nA) this.A00;
                            4eH r16 = 4eH.A04;
                            2HT r17 = 2HT.A0J;
                            Fv4.A1E(new 37A(r13, r14, r15, (5nA) null, 2QL.A0I(2QL.A06(Fv4.A0S(r4, 2J6.A0D())), Fv6.A0u(-12), Fv6.A0u(-16)), r17, (5Dq) null, (5Dq) null, r17, r16, (BGy) null, migColorScheme4, strA0I, true), r5, (String) null, list);
                        }
                    }
                    fbUserSession = c3481Ltl.A00;
                    r9 = 2sV.A00;
                    vuZ = c3481Ltl.A04;
                }
                MigColorScheme migColorScheme5 = c3481Ltl.A03;
                r4 = 1Rt.A02;
                1Rt r18 = 2QL.A04(r4);
                2sY r19 = 2sY.A05;
                2sZ r110 = 2sZ.A02;
                c3452LtI = new 2sa(fbUserSession, (5nA) null, r18, r9, r110, r110, r19, migColorScheme5, vuZ, (ImmutableList) null, (CharSequence) null, (String) null, "HomebaseChatEditorContentComponent", false);
                list = r5.A01;
                Fv4.A1E(c3452LtI, r5, (String) null, list);
                if (this.A03) {
                    1iX r111 = 1iX.A0p;
                    4Ib r112 = 4Ib.A03;
                    MigColorScheme migColorScheme6 = c3481Ltl.A03;
                    String strA0I2 = 2ZT.A0I(r5, this.A04 ? 2132025850 : 2132025848);
                    5nA r113 = (5nA) this.A00;
                    4eH r114 = 4eH.A04;
                    2HT r115 = 2HT.A0J;
                    Fv4.A1E(new 37A(r111, r112, r113, (5nA) null, 2QL.A0I(2QL.A06(Fv4.A0S(r4, 2J6.A0D())), Fv6.A0u(-12), Fv6.A0u(-16)), r115, (5Dq) null, (5Dq) null, r115, r114, (BGy) null, migColorScheme6, strA0I2, true), r5, (String) null, list);
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NOR(2Vu r3, Function0 function0, boolean z) {
        super(1);
        this.$t = 1;
        this.A04 = z;
        this.A01 = function0;
        this.A03 = true;
        this.A00 = r3;
        this.A02 = null;
    }
}
