package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.os.Handler;
import android.text.Layout;
import android.text.SpannableString;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.marketplace.banner.messagingcommerce.ShippingCarrier;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NOd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6606NOd extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6606NOd(Context context, EnumC4121MCq enumC4121MCq, C5288MlZ c5288MlZ, Function1 function1) {
        super(1);
        this.$t = 15;
        this.A02 = null;
        this.A04 = c5288MlZ;
        this.A01 = enumC4121MCq;
        this.A00 = context;
        this.A03 = function1;
    }

    public static void A00(1Rt r2, 5aO r3, AbstractCollection abstractCollection, int i) {
        String strA0I = 2ZT.A0I(r3, i);
        C2717LhR c2717LhR = new C2717LhR();
        c2717LhR.A01 = strA0I;
        c2717LhR.A00 = r2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractCollection.add(c2717LhR);
    }

    public static void A01(1Rt r1, AbstractCollection abstractCollection, long j) {
        1Rt r0 = 2H1.A0F(r1, new 1S9(j));
        C3214LpS c3214LpS = new C3214LpS();
        c3214LpS.A00 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractCollection.add(c3214LpS);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:62:0x0262  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws 0Up {
        Object value;
        2J8 r8;
        2J8 r7;
        2IP r0;
        ShippingCarrier shippingCarrier;
        String str;
        QkK qkK;
        Paint paintA0E;
        switch (this.$t) {
            case 0:
                String str2 = (String) obj;
                boolean z = false;
                csz.A0q(str2, 0);
                5KX r2 = 2C2.A00((View) this.A04);
                Context context = (Context) this.A01;
                FragmentActivity fragmentActivity = (Activity) this.A00;
                InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A02;
                ThreadKey threadKey = (ThreadKey) this.A03;
                String str3 = null;
                M9G m9g = new M9G(interfaceC6707NSb, null, new C5175MiF(4Sn.A00(threadKey), MCN.THREAD_INFO, new C5164Mi3(0.0f, 2047, false, false), str3, str3, str3, str2, str3, 514687, z, z, threadKey.A1I()));
                N51 n51 = new N51(1);
                csz.A0q(context, 0);
                r2.FtV(1Y8.A09(context, fragmentActivity, m9g, 18j.A00(620), C6612NOj.A03(n51, 89)), "ThreadSettingsAiUpdatesClickHandler");
                break;
            case TonePalette.NEUTRAL /* 1 */:
                if (!AbstractC1602L6v.A1Z(this.A02)) {
                    Fv3.A1W(this.A04);
                    Fv3.A1W(this.A01);
                    4HW.A1R(this.A03);
                    ((Ygh) this.A00).FB1();
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (!AbstractC1602L6v.A1Z(this.A02)) {
                    Fv3.A1W(this.A04);
                    Fv3.A1W(this.A01);
                    4HW.A1R(this.A03);
                    ((Ygh) this.A00).FB1();
                }
                break;
            case 3:
                int iA00 = 001.A00(obj);
                C3461LtR c3461LtR = (C3461LtR) this.A04;
                List list = c3461LtR.A02;
                Number number = (Number) QJb.A13(list, iA00);
                if (number != null) {
                    int iIntValue = number.intValue();
                    C4680MZh c4680MZh = c3461LtR.A01;
                    java.util.Map map = (java.util.Map) c4680MZh.A01.getValue();
                    Taw taw = c3461LtR.A00;
                    Number numberA0m = 18k.A0m(taw, map);
                    2np r9 = (2np) this.A01;
                    Number number2 = (Number) Fv3.A0u(r9);
                    Integer numA01 = numberA0m != null ? AbstractC4920Mdp.A01(list, numberA0m.intValue()) : null;
                    Number number3 = (Number) Fv4.A0k(this.A03);
                    Number number4 = number3 != null ? (Number) QJb.A13(list, number3.intValue()) : null;
                    if (numberA0m != null) {
                        if (numA01 != null) {
                            int iIntValue2 = numberA0m.intValue();
                            if (number4 == null || iIntValue2 != number4.intValue()) {
                                number2 = numA01;
                            } else {
                                number2 = null;
                            }
                        } else {
                            number2 = null;
                        }
                    }
                    r9.A03(number2);
                    Integer numValueOf = Integer.valueOf(iA00);
                    if (number2 == null) {
                        ANR.A1M(this.A00, numValueOf);
                        csz.A0n(taw);
                        C2371Lau c2371Lau = new C2371Lau();
                        c2371Lau.A01 = taw;
                        c2371Lau.A00 = iIntValue;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c4680MZh.A00(c2371Lau);
                    } else if (number2.intValue() == iA00) {
                        r9.A03((Object) null);
                        2np r3 = (2np) this.A02;
                        AbstractC1600L6t.A1T(r3, AbstractC1602L6v.A0C(r3) + 1);
                        ANR.A1M(this.A00, numValueOf);
                        csz.A0n(taw);
                        C2371Lau c2371Lau2 = new C2371Lau();
                        c2371Lau2.A01 = taw;
                        c2371Lau2.A00 = iIntValue;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c4680MZh.A00(c2371Lau2);
                    }
                }
                break;
            case 4:
                C3621Lw2 c3621Lw2 = (C3621Lw2) this.A04;
                C4921Mdq c4921Mdq = C3621Lw2.A0q;
                if (c3621Lw2.A0W) {
                    2np r4 = (2np) this.A00;
                    if (!Fv7.A1a(r4)) {
                        r4.A01();
                        ((Handler) this.A02).post(new NA9((2Gk) this.A03, (1Pz) this.A01));
                    }
                }
                break;
            case 5:
                csz.A0q(obj, 0);
                Set set = (Set) this.A01;
                set.add(obj);
                Set setA1Z = QJb.A1Z(set);
                18l.A1V(false, ((C3191Lp5) this.A04).A0G);
                ((fum) this.A03).invoke(Integer.valueOf(((ML6) this.A00).A00), 1F8.A00((Iterable) this.A02, setA1Z));
                break;
            case 6:
                2J3 r1 = (2J3) obj;
                csz.A0n(r1);
                Fv4.A1E((1Jx) this.A00, r1, "media", r1.A01);
                C4335MLg c4335MLg = (C4335MLg) this.A01;
                if (c4335MLg != null && (qkK = (QkK) this.A02) != null) {
                    C3144LoK c3144LoK = (C3144LoK) this.A04;
                    String str4 = c3144LoK.A08;
                    MigColorScheme migColorScheme = c3144LoK.A06;
                    int i = c3144LoK.A03;
                    boolean z2 = c3144LoK.A0B;
                    Function0 function0 = (Function0) this.A03;
                    Fuk fuk = C3538Luh.A07;
                    csz.A0n(str4);
                    csz.A0f(migColorScheme);
                    csz.A0j(function0);
                    C3538Luh c3538Luh = new C3538Luh();
                    c3538Luh.A04 = str4;
                    c3538Luh.A02 = qkK;
                    c3538Luh.A03 = migColorScheme;
                    c3538Luh.A00 = i;
                    c3538Luh.A01 = c4335MLg;
                    c3538Luh.A06 = z2;
                    c3538Luh.A05 = function0;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r1.A00(c3538Luh, "nux", c3144LoK.A02 + 1);
                }
                break;
            case 7:
                2J3 r5 = (2J3) obj;
                csz.A0q(r5, 0);
                r5.A00((1Jx) this.A00, (String) null, 1);
                1Rt r10 = 20Y.A0B(Fv7.A0W(1Rt.A02));
                OLr oLr = (OLr) this.A04;
                Ocb ocb = (Ocb) this.A01;
                Function0 function1 = (Function0) this.A03;
                Function0 function2 = (Function0) this.A02;
                ArrayList arrayListA0z = 001.A0z();
                MigColorScheme migColorScheme2 = oLr.A03;
                csz.A0q(migColorScheme2, 0);
                7Bs.A17(1, ocb, function1, function2);
                OL4 ol4 = new OL4();
                ol4.A01 = migColorScheme2;
                ol4.A00 = ocb;
                ol4.A03 = function1;
                ol4.A02 = function2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(ol4);
                r5.A00(new 2IP(r10, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false), (String) null, 0);
                break;
            case 8:
                C3075LnD c3075LnD = (C3075LnD) this.A04;
                Object obj2 = this.A02;
                FbUserSession fbUserSession = c3075LnD.A00;
                ImmutableList immutableList = c3075LnD.A05;
                C4606MWf c4606MWf = c3075LnD.A02;
                McomThreadIds mcomThreadIds = c3075LnD.A04;
                boolean z3 = c3075LnD.A07;
                Number number5 = (Number) Fv3.A0w(this.A01);
                String str5 = (String) Fv3.A0w(this.A03);
                2Vu r6 = (2Vu) this.A00;
                Executor executor = (Executor) 195.A02(16417);
                XLX xlx = (XLX) 195.A02(131381);
                19I r27 = 19h.A00(82008);
                ImmutableMap.Builder builder = new ImmutableMap.Builder();
                072 r11 = 7Br.A0K(GraphQlCallInput.A02, mcomThreadIds.A04, 4HV.A00(30));
                072.A00(r11, "MARK_AS_SHIPPED", 7Bq.A00(1324));
                072.A00(r11, Boolean.valueOf(z3), 7Bq.A00(1646));
                072.A00(r11, 7Bq.A00(24), "surface");
                String str6 = mcomThreadIds.A01;
                if (str6 != null) {
                    072.A00(r11, str6, "invoice_id");
                }
                if (number5 != null && (shippingCarrier = (ShippingCarrier) immutableList.get(number5.intValue())) != null && (str = shippingCarrier.A01) != null) {
                    072.A00(r11, str, "shipment_provider");
                    builder.put("shipment_provider", str);
                }
                if (str5 != null && str5.length() != 0) {
                    String strA00 = 7Bq.A00(279);
                    072.A00(r11, str5, strA00);
                    builder.put(strA00, "included");
                }
                GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                GraphQlQueryParamSet.A00(r11, graphQlQueryParamSetA0Q, "input");
                SettableFuture settableFutureA00 = 34p.A00((5tF) 1DJ.A06(fbUserSession, 65620), 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(C2155LTw.class, 7Bq.A00(859), (String) null, "input", "fbandroid", C6476NJb.A00, 1713627915, 384, 1974034426L, 1974034426L, false)));
                xlx.A00(fbUserSession, WtJ.A04, WtI.A04, mcomThreadIds, builder.build(), "mas_update_invoice_with_shipment_details");
                1JE.A0G(new Y7q(2, r27, obj2, xlx, builder, mcomThreadIds, fbUserSession, c4606MWf, r6), settableFutureA00, executor);
                C6608NOf.A02(r6, 102);
                break;
            case 9:
                RecyclerView recyclerView = (RecyclerView) obj;
                if (recyclerView != null) {
                    recyclerView.A1K(new LEL(1, this.A03, this.A02, this.A01, this.A04));
                    ((62i) this.A00).A07(C6608NOf.A01(111));
                }
                break;
            case 10:
                2J3 r12 = (2J3) obj;
                csz.A0q(r12, 0);
                C3438Lt4 c3438Lt4 = (C3438Lt4) this.A04;
                5jK r13 = C3438Lt4.A0C;
                String str7 = c3438Lt4.A04;
                1Rt r14 = 2QR.A06(2QR.A07(20Y.A0T(20Y.A0N(Fv3.A0U(2Jv.A02(2Jv.A07(20Y.A0c(c3438Lt4.A02, true), c3438Lt4.A03))), Fv5.A0m()), (Function1) this.A02), (Function1) this.A01, 0.0f, 0.0f), (Function1) this.A00, 0.0f, 0.0f);
                2Vu r15 = (2Vu) this.A03;
                ArrayList arrayListA0z2 = 001.A0z();
                AtomicLong atomicLong = dOp.A08;
                arrayListA0z2.add(new dOp(2Jv.A01(1Rt.A02), 0Rv.A00, r15.getValue(), "AnimatedContent", L8W.A03(c3438Lt4, 60), C6608NOf.A01(18), (Function1) null, L7H.A02(c3438Lt4, 28)));
                Fv4.A1E(new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), r12, str7, r12.A01);
                break;
            case 11:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                AbstractC1600L6t.A1X(this.A03, bool);
                B3Y.A01(new AccelerateDecelerateInterpolator(), (1PX) this.A02, zBooleanValue ? 1.2f : 1.0f, 150L).start();
                B3Y.A01(new AccelerateDecelerateInterpolator(), (1PX) this.A00, Dhh.A01(zBooleanValue ? 1 : 0), 150L).start();
                B3Y.A01(new AccelerateDecelerateInterpolator(), (1PX) this.A01, AbstractC1602L6v.A01(zBooleanValue ? 1 : 0), 150L).start();
                78v r16 = (78v) Fv4.A0k(this.A04);
                if (zBooleanValue) {
                    if (r16 != null) {
                        r16.FcU(0.0f);
                        r16.FL5();
                    }
                } else if (r16 != null) {
                    r16.stop();
                }
                break;
            case 12:
                65P r17 = (65P) obj;
                2JS r23 = Fv3.A0r(r17, 0);
                2JR r41 = 2JR.A03;
                20X r18 = 1Rt.A02;
                C3407LsZ c3407LsZ = (C3407LsZ) this.A04;
                1Rt r36 = 2QR.A06(2QR.A07(r18, C6611NOi.A03(c3407LsZ, 166), 0.0f, 0.0f), C6611NOi.A03(c3407LsZ, 167), 0.0f, 0.0f);
                Object obj3 = this.A00;
                19I r19 = (19I) this.A03;
                AbstractC1833LGz abstractC1833LGz = (AbstractC1833LGz) this.A01;
                AbstractC1833LGz abstractC1833LGz2 = (AbstractC1833LGz) this.A02;
                ArrayList arrayListA0z3 = 001.A0z();
                Integer num = c3407LsZ.A02;
                Integer num2 = 0Rv.A01;
                1Rt r110 = num == num2 ? Fv6.A0c(r18, Fv6.A0u(28), 2J6.A0H()) : 2H1.A0F(r18, Fv5.A0l());
                ArrayList arrayListA0z4 = 001.A0z();
                FbUserSession fbUserSession2 = c3407LsZ.A00;
                L7G l7gA03 = L7G.A03(obj3, 45);
                Integer num3 = c3407LsZ.A02;
                int i2 = num3 == num2 ? 76 : 60;
                Integer num4 = c3407LsZ.A01;
                csz.A0q(fbUserSession2, 0);
                csz.A0g(num4);
                GWL gwl = new GWL();
                gwl.A01 = fbUserSession2;
                gwl.A03 = l7gA03;
                gwl.A00 = i2;
                gwl.A02 = num4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z4.add(gwl);
                int i3 = num3 == num2 ? -14 : -11;
                C3264LqG c3264LqG = new C3264LqG();
                c3264LqG.A01 = i2;
                c3264LqG.A00 = i3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z4.add(c3264LqG);
                arrayListA0z3.add(new 2JV(r110, (1S9) null, (1S9) null, (1S9) null, r23, r23, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                Integer num5 = 0Rv.A00;
                1PS r20 = r17.BMg();
                csz.A0n(r20);
                C1829LGv c1829LGv = new C1829LGv(r20);
                c1829LGv.A00 = EnumC4090MBk.LEVEL_2;
                c1829LGv.A07 = 2ZT.A0I(r17, 2132026598);
                String strA0I = 2ZT.A0I(r17, 2132026597);
                Object objA0F = 19I.A0F(r19);
                0BZ r21 = Fv6.A0F(r20);
                r21.A01(2132026595);
                c1829LGv.A06 = Fv7.A0D(r21, new T5e(4, objA0F, c3407LsZ, r20), "privacy_notice", strA0I, 33);
                if (num3 == num5) {
                    c1829LGv.A0V(Layout.Alignment.ALIGN_CENTER);
                    r8 = 2J8.A05;
                    c1829LGv.A0L(r8, 20.0f);
                    r7 = 2J8.A09;
                    c1829LGv.A0L(r7, 6.0f);
                    c1829LGv.A0L(2J8.A03, 4.0f);
                } else {
                    C5174MiE c5174MiEA00 = C5174MiE.A00();
                    c5174MiEA00.A02(1js.A1h);
                    c1829LGv.A0Z(c5174MiEA00);
                    c1829LGv.A0V(Layout.Alignment.ALIGN_CENTER);
                    r8 = 2J8.A05;
                    c1829LGv.A0L(r8, 20.0f);
                    r7 = 2J8.A09;
                    c1829LGv.A0L(r7, 6.0f);
                    c1829LGv.A0L(2J8.A03, 4.0f);
                }
                CallerContext callerContext = C3407LsZ.A07;
                LH3.A09(callerContext, c1829LGv, arrayListA0z3);
                if (num3 == num2) {
                    1Rt r25 = AbstractC1603L6w.A0M(2H1.A02(r18), 2J6.A0E(), 2J6.A0G());
                    ArrayList arrayListA0z5 = 001.A0z();
                    EnumC4139MDi enumC4139MDi = EnumC4139MDi.A03;
                    abstractC1833LGz.A06 = enumC4139MDi;
                    abstractC1833LGz.A0L(r8, 16.0f);
                    LH3.A09(callerContext, abstractC1833LGz, arrayListA0z5);
                    abstractC1833LGz2.A06 = enumC4139MDi;
                    abstractC1833LGz2.A0L(r8, 16.0f);
                    abstractC1833LGz2.A0L(r7, 8.0f);
                    LH3.A09(callerContext, abstractC1833LGz2, arrayListA0z5);
                    r0 = new 2IP(r25, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false);
                } else {
                    1Rt r26 = 2H1.A0F(2H1.A02(r18), Fv5.A0m());
                    ArrayList arrayListA0z6 = 001.A0z();
                    LH3.A08(abstractC1833LGz).A0g(0.5f);
                    2J8 r22 = 2J8.A08;
                    abstractC1833LGz.A0L(r22, 12.0f);
                    2J8 r24 = 2J8.A04;
                    abstractC1833LGz.A0L(r24, 4.0f);
                    LH3.A09(callerContext, abstractC1833LGz, arrayListA0z6);
                    LH3.A08(abstractC1833LGz2).A0g(0.5f);
                    abstractC1833LGz2.A0L(r22, 4.0f);
                    abstractC1833LGz2.A0L(r24, 12.0f);
                    LH3.A09(callerContext, abstractC1833LGz2, arrayListA0z6);
                    r0 = new 2JV(r26, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false);
                }
                arrayListA0z3.add(r0);
                return new 2IP(r36, (1S9) null, (1S9) null, r23, r23, r41, (5tT) null, (String) null, arrayListA0z3, false);
            case 13:
                ((Handler) this.A02).post(new DOg((2Vu) this.A03, (CRw) this.A04, (Function0) this.A01, (1xf) this.A00, 001.A1V(obj)));
                break;
            case 14:
                SpannableString spannableString = (SpannableString) obj;
                csz.A0q(spannableString, 0);
                Context contextA06 = Fv3.A06(this.A03);
                C3566Lv9 c3566Lv9 = (C3566Lv9) this.A04;
                int iDFT = c3566Lv9.A05.DFT(contextA06, c3566Lv9.A04);
                CharSequence charSequence = (CharSequence) this.A02;
                String str8 = ((C3984M7h) ((AbstractC4347MLs) this.A01)).A00.A09;
                Bitmap bitmap = (Bitmap) this.A00;
                csz.A0q(contextA06, 0);
                csz.A0f(charSequence);
                String string = charSequence.toString();
                ArrayList arrayListA0z7 = 001.A0z();
                int iA0V = QJX.A0V(string, str8, 0, false);
                while (iA0V >= 0) {
                    Integer numValueOf2 = Integer.valueOf(iA0V);
                    int length = str8.length() + iA0V;
                    18l.A1P(numValueOf2, Integer.valueOf(length), arrayListA0z7);
                    iA0V = QJX.A0V(string, str8, length, false);
                }
                SpannableString spannableStringA0I = AbstractC1600L6t.A0I(charSequence);
                Object[] spans = spannableString.getSpans(0, charSequence.length(), Object.class);
                csz.A0a(spans);
                for (Object obj4 : spans) {
                    int spanStart = spannableString.getSpanStart(obj4);
                    int spanEnd = spannableString.getSpanEnd(obj4);
                    if (!(arrayListA0z7 instanceof Collection) || !arrayListA0z7.isEmpty()) {
                        Iterator it = arrayListA0z7.iterator();
                        while (it.hasNext()) {
                            02y r28 = 18k.A1B(it);
                            int iA0E = AbstractC1602L6v.A0E(r28);
                            int iA0D = AbstractC1602L6v.A0D(r28);
                            if (spanEnd <= iA0E || spanStart >= iA0D) {
                                spannableStringA0I.setSpan(obj4, spanStart, spanEnd, spannableString.getSpanFlags(obj4));
                            }
                            break;
                        }
                    }
                }
                if (bitmap == null) {
                    return spannableStringA0I;
                }
                Bitmap.Config config = bitmap.getConfig();
                if (config == null) {
                    throw 001.A0P();
                }
                Bitmap bitmapCopy = bitmap.copy(config, bitmap.isMutable());
                Iterator it2 = arrayListA0z7.iterator();
                while (it2.hasNext()) {
                    02y r29 = 18k.A1B(it2);
                    int iA0E2 = AbstractC1602L6v.A0E(r29);
                    int iA0D2 = AbstractC1602L6v.A0D(r29);
                    csz.A0p(bitmapCopy);
                    Integer numValueOf3 = Integer.valueOf(iDFT);
                    LB4 lb4 = new LB4(contextA06, bitmapCopy);
                    lb4.A00 = bitmapCopy;
                    ColorFilter colorFilterA00 = iOS.A00(numValueOf3, 1.0f);
                    if (colorFilterA00 != null) {
                        paintA0E = AbstractC1600L6t.A0E();
                        paintA0E.setColorFilter(colorFilterA00);
                    } else {
                        paintA0E = null;
                    }
                    lb4.A01 = paintA0E;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    spannableStringA0I.setSpan(lb4, iA0E2, iA0D2, 33);
                }
                return spannableStringA0I;
            case 15:
                C5288MlZ c5288MlZ = (C5288MlZ) this.A04;
                Object obj5 = this.A00;
                C1664L9f c1664L9fA03 = C1664L9f.A03(obj, this.A03, 106);
                csz.A0o(c5288MlZ);
                0I6 r30 = 3dx.A00().AT6("missing_tap_context", 727203018);
                if (r30 != null) {
                    r30.ABN("component_id", c5288MlZ.A00.A00.componentId);
                    r30.report();
                }
                if (obj5 != null) {
                    190.A01(16561).orNull();
                }
                AbstractC4983Mes.A00(c1664L9fA03);
                break;
            case 16:
                csz.A0q(obj, 0);
                if (Dhh.A1Z((AtomicBoolean) this.A01)) {
                    C1747LDa c1747LDa = (C1747LDa) this.A04;
                    Yoq yoq = c1747LDa.A0O;
                    do {
                        value = yoq.getValue();
                    } while (!yoq.AYl(value, C5333Mmd.A01((C5333Mmd) value, null, null, C6009MzJ.A00, null, null, null, null, null, null, null, 0, 0, 8063)));
                    ((fum) this.A03).invoke((Object) null, obj);
                    AtomicBoolean atomicBoolean = (AtomicBoolean) this.A00;
                    if (atomicBoolean.get() || C1747LDa.A03(c1747LDa).A07 == 0Rv.A00) {
                        C1747LDa.A0G(c1747LDa, (C5333Mmd) this.A02, 0Rv.A0N);
                    }
                    1HD.A00(c1747LDa.A0K, atomicBoolean, (Object) null);
                }
                break;
            case 17:
                C4657MYf c4657MYf = (C4657MYf) this.A00;
                if (c4657MYf != null) {
                    c4657MYf.A00.A01();
                }
                C6236N7p c6236N7p = (C6236N7p) this.A01;
                if (c6236N7p != null) {
                    C5304Mm0 c5304Mm0 = ((C3463LtT) this.A04).A02;
                    if (c5304Mm0 != null) {
                        c5304Mm0.A03(c6236N7p);
                    }
                    Fv3.A1X(this.A02);
                    Fv3.A1X(this.A03);
                }
                break;
            case 18:
                5aO r31 = (5aO) obj;
                20X r32 = Fv3.A0S(r31, 0);
                long jA0G = 2J6.A0G();
                1Rt r39 = 2H1.A0U(r32, 1S9.A06(jA0G));
                C5331Mmb c5331Mmb = (C5331Mmb) this.A03;
                List<C5165Mi4> list2 = (List) this.A00;
                C2809Liv c2809Liv = (C2809Liv) this.A04;
                List<C5165Mi4> list3 = (List) this.A02;
                List<C5165Mi4> list4 = (List) this.A01;
                ArrayList arrayListA0z8 = 001.A0z();
                String strA0I2 = 2ZT.A0I(r31, 2132024091);
                MGV mgv = MGV.A0b;
                MGY mgy = MGY.A2d;
                1Rt r111 = 2QL.A04(AbstractC1603L6w.A0G(r32));
                1QN r210 = 1QN.A07;
                1RT r211 = 1RT.A03;
                GqK gqK = GqK.A00;
                arrayListA0z8.add(new C3489Ltt(null, null, r111, r210, null, r211, mgy, mgv, gqK, strA0I2, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                String strA0I3 = 2ZT.A0I(r31, 2132024087);
                MGV mgv2 = MGV.A05;
                MGY mgy2 = MGY.A2p;
                long jA07 = 2J6.A07();
                arrayListA0z8.add(new C3489Ltt(null, null, 2QL.A04(Fv6.A0c(r32, 1S9.A06(jA07), jA0G)), r210, null, r211, mgy2, mgv2, gqK, strA0I3, null, null, null, null, null, 0, 0, 0, false, false, false, false));
                A00(r32, r31, arrayListA0z8, 2132024085);
                if (c5331Mmb.A0A) {
                    A01(r32, arrayListA0z8, jA07);
                    A01(r32, arrayListA0z8, jA07);
                } else {
                    for (C5165Mi4 c5165Mi4 : list2) {
                        C4377MNe c4377MNeA00 = AbstractC4529MTg.A00(c5165Mi4);
                        C5305Mm2 c5305Mm2 = c2809Liv.A00;
                        C6570NMs c6570NMsA00 = C6570NMs.A00(c5165Mi4, c2809Liv, 149);
                        C3026LmQ c3026LmQ = new C3026LmQ();
                        c3026LmQ.A04 = c5165Mi4;
                        c3026LmQ.A00 = 0;
                        c3026LmQ.A02 = c5305Mm2;
                        c3026LmQ.A03 = c4377MNeA00;
                        c3026LmQ.A05 = c6570NMsA00;
                        c3026LmQ.A01 = r32;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z8.add(c3026LmQ);
                    }
                }
                if (c5331Mmb.A0I) {
                    A00(r32, r31, arrayListA0z8, 2132024086);
                    if (c5331Mmb.A0B && list3.isEmpty()) {
                        A01(r32, arrayListA0z8, jA07);
                    } else {
                        int iA0B = 0;
                        for (C5165Mi4 c5165Mi5 : list3) {
                            C4377MNe c4377MNeA01 = AbstractC4529MTg.A00(c5165Mi5);
                            C5305Mm2 c5305Mm3 = c2809Liv.A00;
                            C6570NMs c6570NMsA01 = C6570NMs.A00(c5165Mi5, c2809Liv, 150);
                            C3026LmQ c3026LmQ2 = new C3026LmQ();
                            c3026LmQ2.A04 = c5165Mi5;
                            c3026LmQ2.A00 = iA0B;
                            c3026LmQ2.A02 = c5305Mm3;
                            c3026LmQ2.A03 = c4377MNeA01;
                            c3026LmQ2.A05 = c6570NMsA01;
                            c3026LmQ2.A01 = r32;
                            iA0B = AbstractC1600L6t.A0B(c3026LmQ2, arrayListA0z8, iA0B + 1);
                        }
                    }
                }
                if (c5331Mmb.A0H) {
                    A00(r32, r31, arrayListA0z8, 2132024084);
                    if (c5331Mmb.A0B && list4.isEmpty()) {
                        A01(r32, arrayListA0z8, jA07);
                        A01(r32, arrayListA0z8, jA07);
                    } else {
                        for (C5165Mi4 c5165Mi6 : list4) {
                            C4377MNe c4377MNeA02 = AbstractC4529MTg.A00(c5165Mi6);
                            C5305Mm2 c5305Mm4 = c2809Liv.A00;
                            C6570NMs c6570NMsA02 = C6570NMs.A00(c5165Mi6, c2809Liv, 151);
                            C3026LmQ c3026LmQ3 = new C3026LmQ();
                            c3026LmQ3.A04 = c5165Mi6;
                            c3026LmQ3.A00 = 0;
                            c3026LmQ3.A02 = c5305Mm4;
                            c3026LmQ3.A03 = c4377MNeA02;
                            c3026LmQ3.A05 = c6570NMsA02;
                            c3026LmQ3.A01 = r32;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0z8.add(c3026LmQ3);
                        }
                    }
                }
                return new 2IP(r39, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false);
            case 19:
                AbstractC1601L6u.A1D((Context) this.A00, (InterfaceC6707NSb) this.A01, C5219Mjx.A00, this.A04, ANR.A0u(obj));
                break;
            case 20:
                AbstractC1601L6u.A1D((Context) this.A00, (InterfaceC6707NSb) this.A01, C5219Mjx.A00, this.A04, ANR.A0u(obj));
                break;
            default:
                CharSequence charSequence2 = (CharSequence) obj;
                csz.A0n(charSequence2);
                return C3614Lvv.A04((2Gk) this.A02, (2Vu) this.A01, (2Vu) this.A00, 1Rt.A02, (C3614Lvv) this.A04, charSequence2, (Hq6) this.A03, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6606NOd(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        super(1);
        this.$t = i;
        this.A04 = obj3;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = obj4;
        this.A03 = obj5;
    }
}
