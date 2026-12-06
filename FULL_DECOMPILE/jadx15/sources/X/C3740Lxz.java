package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSButtonGroup;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.factory.GraphQLServiceFactory;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lxz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3740Lxz extends 1Nm {
    public static final CallerContext A09 = CallerContext.A0A("MarketplaceBannerLabelChatBottomSheetComponentSpec");

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 0YG A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 37K A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public AHc A04;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C4653MYb A05;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public ME1 A06;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public ThreadSummary A07;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public String A08;

    public C3740Lxz() {
        super("MarketplaceBannerLabelChatBottomSheetComponent");
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0050  */
    /* JADX WARN: Code duplicated, block: B:17:0x0060 A[LOOP:3: B:15:0x005a->B:17:0x0060, LOOP_END] */
    public 1Jx A0w(1PS r26) {
        ArrayList arrayListA0z;
        String cachedNullableString;
        C3801Lyy c3801Lyy = (C3801Lyy) Fv5.A0J(r26);
        3EZ r2 = this.A04;
        ME1 me1 = c3801Lyy.A02;
        ArrayList arrayListA0z2 = 001.A0z();
        if (r2 == null || (cachedNullableString = r2.getCachedNullableString(1296072073)) == null) {
            EnumEntries<ME1> enumEntries = ME1.A01;
            arrayListA0z = 001.A0z();
            for (ME1 me2 : enumEntries) {
                Dhi.A1B(me2.labelCategory, me2, "Default", arrayListA0z);
            }
        } else {
            String str = "Vehicles";
            if (!cachedNullableString.equals("Vehicles")) {
                str = "Rentals";
                if (!cachedNullableString.equals("Rentals")) {
                    EnumEntries<ME1> enumEntries2 = ME1.A01;
                    arrayListA0z = 001.A0z();
                    while (r3.hasNext()) {
                        Dhi.A1B(me2.labelCategory, me2, "Default", arrayListA0z);
                    }
                }
            }
            EnumEntries<ME1> enumEntries3 = ME1.A01;
            arrayListA0z = 001.A0z();
            for (ME1 me3 : enumEntries3) {
                Dhi.A1B(me3.labelCategory, me3, str, arrayListA0z);
            }
        }
        Iterator it = arrayListA0z.iterator();
        csz.A0a(it);
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            ME1 me4 = (ME1) 18l.A0d(it);
            int i = me4.statusLabelId;
            String string = r26.A0B.getString(i);
            LH0 lh0 = new LH0(r26);
            lh0.A04 = true;
            if (me1 == null || me1 != me4) {
                z = false;
            }
            lh0.A03 = z;
            lh0.A00 = iIP.A03;
            lh0.A0P(string);
            LGM lgm = new LGM(r26);
            lgm.A0V(i);
            lh0.A01 = lgm;
            lh0.A02 = r26.A0C(C3740Lxz.class, "MarketplaceBannerLabelChatBottomSheetComponent", new Object[]{me4}, -1264488601);
            arrayListA0z2.add(lh0.A0D(A09));
        }
        2JS r19 = 2JS.A04;
        20X r3 = 1Rt.A02;
        2QH r12 = 2QH.A03;
        1S9 r4 = 1S9.A07(r12);
        2QH r11 = 2QH.A04;
        1Rt r14 = 2H1.A0f(r3, r4, 1S9.A07(r11));
        ArrayList arrayListA0z3 = 001.A0z();
        0V3 r0 = AbstractC5011MfK.A04;
        C1843LHw c1843LHw = new C1843LHw(r26);
        c1843LHw.A0X(ady.AGv);
        c1843LHw.A0V();
        c1843LHw.A0Y(EnumC4248MHx.SIZE_16);
        ((AbstractC1828LGu) c1843LHw).A00 = Fv5.A01(1js.A29, r26);
        CallerContext callerContext = A09;
        LH3.A09(callerContext, c1843LHw, arrayListA0z3);
        C1826LGs c1826LGs = new C1826LGs(r26);
        String strA0M = AbstractC5347Mmr.A0M(c1826LGs, 2132027861);
        if (strA0M != null) {
            c1826LGs.A06 = strA0M;
        }
        AbstractC5347Mmr.A0W(1js.A2T, c1826LGs, AbstractC5347Mmr.A0K(c1826LGs, MEL.META3));
        c1826LGs.A0X(2J8.A06, ANR.A01(2QH.A07));
        LH3.A09(callerContext, c1826LGs, arrayListA0z3);
        arrayListA0z2.add(new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r19, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        5nA r5 = r26.A0B(C3740Lxz.class, "MarketplaceBannerLabelChatBottomSheetComponent", -1232159686);
        5nA r9 = r26.A0B(C3740Lxz.class, "MarketplaceBannerLabelChatBottomSheetComponent", -1786875001);
        1PW r6 = r26.A0E;
        String strA0A = r6.A0A(2132027860);
        if (strA0A == null) {
            strA0A = "";
        }
        Integer num = 0Rv.A00;
        C4691MZy c4691MZy = new C4691MZy(num, strA0A, C6614NOl.A03(r5, 134), true, true);
        C2497Ld8 c2497Ld8 = new C2497Ld8();
        c2497Ld8.A00 = c4691MZy;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA0A2 = r6.A0A(2132027859);
        if (strA0A2 == null) {
            strA0A2 = "";
        }
        ArrayList arrayListA10 = Fv5.A10(new FDSButtonGroup(c2497Ld8, C2497Ld8.A00(0Rv.A0Y, strA0A2, C6614NOl.A03(r9, 135), me1 != null, true), (C1836LHj) AbstractC1610L7d.A0B(C1836LHj.A00, 1S9.A07(r11), 1S9.A07(r12), 1S9.A07(2QH.A06)), 0Rv.A0C, num, num), arrayListA0z2);
        Iterator itA0p = Fv4.A0p(arrayListA0z2);
        while (itA0p.hasNext()) {
            Fv7.A1Y(arrayListA10, itA0p);
        }
        return new 2IP(r3, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA10, false);
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3801Lyy();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public Object A11(5nA r42, Object obj) {
        String strA00;
        3EZ cachedNullableTree;
        37K r11;
        switch (r42.A01) {
            case -1786875001:
                1K1 r1 = r42.A00;
                C3740Lxz c3740Lxz = r1.A01;
                1PS r7 = r1.A00;
                C3740Lxz c3740Lxz2 = c3740Lxz;
                FbUserSession fbUserSession = c3740Lxz2.A02;
                3EZ r5 = c3740Lxz2.A04;
                boolean zA1Y = ANS.A1Y(r7, fbUserSession);
                190.A03(99374);
                if (r7.A01 != null) {
                    r7.A0R(Fv6.A0I((Object) null, zA1Y ? 1 : 0), C3740Lxz.class, "updateState:MarketplaceBannerLabelChatBottomSheetComponent.onUpdateSelectedStatusLabel");
                }
                7ip.A00(fbUserSession, 0Rv.A0O, r5 != null ? r5.A0V() : null);
                return null;
            case -1264488601:
                1PS r4 = r42.A00.A00;
                Object obj2 = r42.A03[0];
                csz.A0q(r4, 0);
                csz.A0q(obj2, 1);
                if (r4.A01 != null) {
                    r4.A0R(Fv6.A0I(obj2, 0), C3740Lxz.class, "updateState:MarketplaceBannerLabelChatBottomSheetComponent.onUpdateSelectedStatusLabel");
                    return null;
                }
                return null;
            case -1232159686:
                1K1 r0 = r42.A00;
                C3740Lxz c3740Lxz3 = r0.A01;
                1PS r2 = r0.A00;
                View view = ((1R7) obj).A00;
                C3740Lxz c3740Lxz4 = c3740Lxz3;
                C3801Lyy c3801Lyy = (C3801Lyy) Fv5.A0J(r2);
                FbUserSession fbUserSession2 = c3740Lxz4.A02;
                View.OnClickListener onClickListener = c3740Lxz4.A00;
                C4653MYb c4653MYb = c3740Lxz4.A05;
                3EZ r6 = c3740Lxz4.A04;
                37K r3 = c3740Lxz4.A03;
                ThreadSummary threadSummary = c3740Lxz4.A07;
                0YG r8 = c3740Lxz4.A01;
                String str = c3740Lxz4.A08;
                MYA mya = c3801Lyy.A00;
                MYB myb = c3801Lyy.A01;
                ME1 me1 = c3801Lyy.A02;
                18m.A1C(fbUserSession2, onClickListener, c4653MYb);
                csz.A0i(r3);
                AbstractC1602L6v.A1R(view, mya, myb);
                190.A03(99374);
                onClickListener.onClick(view);
                7jD r9 = c4653MYb.A02;
                FbUserSession fbUserSession3 = c4653MYb.A00;
                1PS r10 = c4653MYb.A01;
                String str2 = c4653MYb.A03;
                String str3 = c4653MYb.A04;
                String strA04 = K5v.A04(r9.A02);
                if (strA04 != null && str2 != null) {
                    ArrayList arrayListA0z = 001.A0z();
                    ImmutableList.Builder builder = ImmutableList.builder();
                    if (me1 != null) {
                        String string = r10.A0B.getString(me1.statusLabelId);
                        arrayListA0z.add(new 1bk(string, me1.labelType, (String) null, (DefaultConstructorMarker) null, 4, 57));
                        int i = 5u5.OBJECT_TYPE_HASH_CODE;
                        4zJ r12 = 4W1.A01("fbandroid").newTreeBuilder("MarketplaceThreadLabel", 4zJ.class, -624998696);
                        r12.setString(7Bq.A00(491), string);
                        r12.A0A(me1.labelType, 7Bq.A00(492));
                        builder.add(r12.getResult(37K.class, -624998696));
                    }
                    QZ5 qz5 = new QZ5(strA04, (String) null, (String) null, (String) null, (String) null, arrayListA0z, (DefaultConstructorMarker) null, 60, 31);
                    qz5.A0F("surface", 7Bq.A00(24));
                    qz5.A0F(7Bq.A00(37), "MESSENGER_THREAD_VIEW");
                    GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                    graphQlQueryParamSetA0Q.A01(qz5, "input");
                    GraphQLServiceFactory graphQLServiceFactoryA01 = 4W1.A01("fbandroid");
                    TreeBuilderJNI treeBuilderJNINewTreeBuilder = graphQLServiceFactoryA01.newTreeBuilder(18j.A00(593), TreeBuilderJNI.class, 1754829694);
                    TreeBuilderJNI treeBuilderJNINewTreeBuilder2 = graphQLServiceFactoryA01.newTreeBuilder("MarketplaceThreadAddLabelsResponsePayload", TreeBuilderJNI.class, 2071384936);
                    int i2 = 5u5.OBJECT_TYPE_HASH_CODE;
                    TreeBuilderJNI treeBuilderJNINewTreeBuilder3 = 4W1.A01("fbandroid").newTreeBuilder(7Bq.A00(81), 4zJ.class, 277029264);
                    treeBuilderJNINewTreeBuilder3.setString("id", str2);
                    TreeBuilderJNI treeBuilderJNINewTreeBuilder4 = 4W1.A01("fbandroid").newTreeBuilder("MarketplaceThreadData", 4zJ.class, -1954663034);
                    treeBuilderJNINewTreeBuilder4.setTreeList(7Bq.A00(1626), builder.build());
                    treeBuilderJNINewTreeBuilder3.setTree(18j.A00(876), treeBuilderJNINewTreeBuilder4.getResult(37K.class, -1954663034));
                    Tree result = treeBuilderJNINewTreeBuilder.setTree("marketplace_thread_add_labels", treeBuilderJNINewTreeBuilder2.setTree("message_thread", treeBuilderJNINewTreeBuilder3.getResult(37K.class, 277029264)).getResult(C2153LTu.class, 2071384936)).getResult(C2154LTv.class, 1754829694);
                    5tF r13 = (5tF) 1DJ.A06(fbUserSession3, 65620);
                    1dx r14 = 1cj.A00(graphQlQueryParamSetA0Q, new 1cl(C2154LTv.class, "MarketplaceBannerLabelChatMutation", (String) null, "input", "fbandroid", C6475NJa.A00, 1754829694, 384, 1016017862L, 1016017862L, false));
                    r14.A0B(result);
                    19I.A0I(r9.A06, new KYE(r10, fbUserSession3, r9, str3, 3), 34p.A00(r13, r14));
                }
                String strA0V = r6 != null ? r6.A0V() : null;
                7ip.A00(fbUserSession2, 0Rv.A0P, strA0V);
                if (me1 != null) {
                    String strA0V2 = r3.A0V();
                    String strA05 = K5v.A04(threadSummary);
                    String strA03 = K5v.A03(threadSummary);
                    if (strA0V != null && strA0V2 != null && strA05 != null && strA03 != null) {
                        if (me1 == ME1.A03 && (r11 = r3.A0d()) != null && r11.getCachedNullableTree(-1416854638, 37K.class, 739436124) == null) {
                            View.OnClickListener onClickListener2 = mya.A01;
                            csz.A0f(onClickListener2);
                            1Jx c3381Ls9 = new C3381Ls9();
                            c3381Ls9.A02 = strA03;
                            c3381Ls9.A01 = fbUserSession2;
                            c3381Ls9.A00 = onClickListener2;
                            c3381Ls9.A05 = strA0V;
                            c3381Ls9.A03 = strA0V2;
                            c3381Ls9.A04 = strA05;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            Context context = r2.A0B;
                            csz.A0n(context);
                            C4685MZo c4685MZo = new C4685MZo();
                            c4685MZo.A00 = context;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            mya.A00 = c4685MZo;
                            c4685MZo.A00(c3381Ls9, 2132027868);
                            19I.A0H(mya.A02);
                            strA00 = 7Bq.A00(1426);
                        } else if (me1 == ME1.A04 && K5v.A05(r3) && 18k.A1Y(1B2.A09(), 36310834640521267L)) {
                            String strA01 = K5v.A01(r3);
                            String strA02 = K5v.A02(r3);
                            37K r15 = r3.A0d();
                            String strA0V3 = (r15 == null || (cachedNullableTree = r15.getCachedNullableTree(-1416854638, 37K.class, 739436124)) == null) ? null : cachedNullableTree.A0V();
                            if (strA01 != null && strA02 != null && r8 != null && str != null) {
                                View.OnClickListener onClickListener3 = myb.A01;
                                csz.A0f(onClickListener3);
                                1Jx c3456LtM = new C3456LtM();
                                c3456LtM.A05 = strA03;
                                c3456LtM.A02 = fbUserSession2;
                                c3456LtM.A00 = onClickListener3;
                                c3456LtM.A09 = strA0V;
                                c3456LtM.A03 = r3;
                                c3456LtM.A08 = strA05;
                                c3456LtM.A06 = strA01;
                                c3456LtM.A07 = strA02;
                                c3456LtM.A04 = strA0V3;
                                c3456LtM.A01 = r8;
                                c3456LtM.A0A = str;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                Context context2 = r2.A0B;
                                csz.A0n(context2);
                                C4685MZo c4685MZo2 = new C4685MZo();
                                c4685MZo2.A00 = context2;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                myb.A00 = c4685MZo2;
                                c4685MZo2.A00(c3456LtM, 2132027877);
                                19I.A0H(myb.A02);
                                strA00 = 7Bq.A00(1428);
                            }
                        }
                        7ip.A02(fbUserSession2, strA00, strA0V);
                        return null;
                    }
                }
                return null;
            case -1048037474:
                7Bs.A1G(r42, obj);
                return null;
            default:
                return null;
        }
    }

    public void A14(1PS r4, 2vS r5) {
        C3801Lyy c3801Lyy = (C3801Lyy) r5;
        ME1 me1 = this.A06;
        Object objA03 = 190.A03(116196);
        Object objA04 = 190.A03(116197);
        c3801Lyy.A02 = me1;
        c3801Lyy.A00 = (MYA) objA03;
        c3801Lyy.A01 = (MYB) objA04;
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A05, this.A00, this.A02, this.A04, this.A01, this.A06, this.A03, this.A08, this.A07};
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }
}
