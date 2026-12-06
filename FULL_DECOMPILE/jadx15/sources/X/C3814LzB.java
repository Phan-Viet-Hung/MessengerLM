package X;

import android.content.Context;
import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fds.FDSListCell;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: renamed from: X.LzB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3814LzB extends 3DI {

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public InterfaceC6955Nak A03;

    @Comparable(type = 5)
    @Prop(resType = iHq.A09)
    public List A04;

    public C3814LzB() {
        super("DogfoodingAssistantVariantSection");
    }

    public static final 2CY A00(2Ae r40, @Prop FbUserSession fbUserSession, @Prop(optional = true) InterfaceC6955Nak interfaceC6955Nak, @Prop List list) {
        boolean zA1Q = 18m.A1Q(r40, fbUserSession);
        csz.A0g(list);
        2CY r0 = new 2CY();
        if (interfaceC6955Nak != null) {
            ImmutableList immutableListCA7 = interfaceC6955Nak.CA7();
            if (immutableListCA7 != null && (!immutableListCA7.isEmpty()) == zA1Q) {
                2kX r4 = new 2kX();
                Integer num = 0Rv.A00;
                r4.A00 = new FDSListCell(CallerContext.A08, null, EnumC4107MCb.A02, null, null, 1js.A2N, null, null, C5078Mgb.A00(000.A00(432), null, num), null, null, null, num, num, num, num, num, null, null, zA1Q).makeShallowCopy();
                List list2 = r0.A00;
                list2.add(r4);
                ImmutableList immutableListCA8 = interfaceC6955Nak.CA7();
                LinkedHashMap linkedHashMapA13 = 18k.A13();
                for (Object obj : immutableListCA8) {
                    ((List) 7Bt.A0q(String.valueOf(((NU8) obj).AEY().CxK()), linkedHashMapA13)).add(obj);
                }
                Iterator itA15 = 001.A15(linkedHashMapA13);
                while (itA15.hasNext()) {
                    java.util.Map.Entry entryA1A = 001.A1A(itA15);
                    String strA0p = 001.A0p(entryA1A);
                    List<NU8> list3 = (List) entryA1A.getValue();
                    2kX r5 = new 2kX();
                    Integer num2 = 0Rv.A0C;
                    r5.A00 = new LHX(Layout.Alignment.ALIGN_NORMAL, null, null, null, L78.A02(L78.A00, Fv5.A0l(), null, null, null, null, 1S9.A06(2J6.A09())), new C5072MgU(strA0p, null), null, null, MBF.ON_SURFACE, null, null, null, num2, num, false, zA1Q).makeShallowCopy();
                    list2.add(r5);
                    for (NU8 nu8 : list3) {
                        2kX r13 = new 2kX();
                        String strValueOf = String.valueOf(nu8.AEY().CxK());
                        String strValueOf2 = String.valueOf(nu8.AEY().CYJ());
                        String strValueOf3 = String.valueOf(nu8.AEY().getValue());
                        String strBVl = nu8.AEY().BVl();
                        if (strBVl == null) {
                            strBVl = "";
                        }
                        Context context = ((1PS) r40).A0B;
                        csz.A0i(context);
                        C3068Ln6 c3068Ln6 = new C3068Ln6();
                        c3068Ln6.A01 = fbUserSession;
                        c3068Ln6.A05 = strValueOf;
                        c3068Ln6.A04 = strValueOf2;
                        c3068Ln6.A06 = strValueOf3;
                        c3068Ln6.A03 = strBVl;
                        c3068Ln6.A00 = context;
                        c3068Ln6.A07 = list;
                        c3068Ln6.A02 = 1EB.A00(context, 131365);
                        AbstractC1604L6x.A0t(c3068Ln6, r13, list2);
                    }
                }
            }
            ImmutableList immutableListBor = interfaceC6955Nak.Bor();
            if (immutableListBor != null && (!immutableListBor.isEmpty()) == zA1Q) {
                2kX r7 = new 2kX();
                Integer num3 = 0Rv.A00;
                r7.A00 = new FDSListCell(CallerContext.A08, null, EnumC4107MCb.A02, null, null, 1js.A2N, null, null, C5078Mgb.A00("GateKeeper", null, num3), null, null, null, num3, num3, num3, num3, num3, null, null, zA1Q).makeShallowCopy();
                List list4 = r0.A00;
                list4.add(r7);
                for (NU7 nu7 : interfaceC6955Nak.Bor()) {
                    2kX r9 = new 2kX();
                    String strValueOf4 = String.valueOf(nu7.AEX().Boq());
                    String strValueOf5 = String.valueOf(nu7.AEX().DRB());
                    String strBVl2 = nu7.AEX().BVl();
                    if (strBVl2 == null) {
                        strBVl2 = "";
                    }
                    Context context2 = ((1PS) r40).A0B;
                    csz.A0h(context2);
                    C2987Lln c2987Lln = new C2987Lln();
                    c2987Lln.A01 = fbUserSession;
                    c2987Lln.A04 = strValueOf4;
                    c2987Lln.A05 = strValueOf5;
                    c2987Lln.A03 = strBVl2;
                    c2987Lln.A00 = context2;
                    c2987Lln.A02 = 1EB.A00(context2, 131365);
                    AbstractC1604L6x.A0t(c2987Lln, r9, list4);
                }
            }
            ImmutableList immutableListCmW = interfaceC6955Nak.CmW();
            if (immutableListCmW != null && (!immutableListCmW.isEmpty()) == zA1Q) {
                2kX r8 = new 2kX();
                Integer num4 = 0Rv.A00;
                r8.A00 = new FDSListCell(CallerContext.A08, null, EnumC4107MCb.A02, null, null, 1js.A2N, null, null, C5078Mgb.A00("Quick Experiment", null, num4), null, null, null, num4, num4, num4, num4, num4, null, null, zA1Q).makeShallowCopy();
                List list5 = r0.A00;
                list5.add(r8);
                for (NU9 nu9 : interfaceC6955Nak.CmW()) {
                    2kX r10 = new 2kX();
                    String strValueOf6 = String.valueOf(nu9.AEZ().DO5());
                    String strValueOf7 = String.valueOf(nu9.AEZ().Bf8());
                    String strValueOf8 = String.valueOf(nu9.AEZ().BKE());
                    String strBVl3 = nu9.AEZ().BVl();
                    if (strBVl3 == null) {
                        strBVl3 = "";
                    }
                    Context context3 = ((1PS) r40).A0B;
                    csz.A0i(context3);
                    C3069Ln7 c3069Ln7 = new C3069Ln7();
                    c3069Ln7.A01 = fbUserSession;
                    c3069Ln7.A06 = strValueOf6;
                    c3069Ln7.A04 = strValueOf7;
                    c3069Ln7.A07 = strValueOf8;
                    c3069Ln7.A03 = strBVl3;
                    c3069Ln7.A00 = context3;
                    c3069Ln7.A02 = 1EB.A00(context3, 131365);
                    c3069Ln7.A05 = 0SF.A0o("Dogfooding_Assistant_QE_", strValueOf6, strValueOf7);
                    AbstractC1604L6x.A0t(c3069Ln7, r10, list5);
                }
            }
            ImmutableList immutableListBUN = interfaceC6955Nak.BUN();
            if (immutableListBUN != null && (!immutableListBUN.isEmpty()) == zA1Q) {
                2kX r11 = new 2kX();
                Integer num5 = 0Rv.A00;
                r11.A00 = new FDSListCell(CallerContext.A08, null, EnumC4107MCb.A02, null, null, 1js.A2N, null, null, C5078Mgb.A00("Deeplink", null, num5), null, null, null, num5, num5, num5, num5, num5, null, null, zA1Q).makeShallowCopy();
                List list6 = r0.A00;
                list6.add(r11);
                for (NU6 nu6 : interfaceC6955Nak.BUN()) {
                    2kX r12 = new 2kX();
                    String strValueOf9 = String.valueOf(nu6.AEV().getName());
                    String strValueOf10 = String.valueOf(nu6.AEV().getValue());
                    Context context4 = ((1PS) r40).A0B;
                    csz.A0g(context4);
                    C2919Lkh c2919Lkh = new C2919Lkh();
                    c2919Lkh.A01 = fbUserSession;
                    c2919Lkh.A03 = strValueOf9;
                    c2919Lkh.A04 = strValueOf10;
                    c2919Lkh.A00 = context4;
                    c2919Lkh.A02 = 1EB.A00(context4, 131365);
                    AbstractC1604L6x.A0t(c2919Lkh, r12, list6);
                }
            }
        }
        return r0;
    }

    public 2CY A0H(2Ae r6) {
        int i = this.A00;
        FbUserSession fbUserSession = this.A02;
        InterfaceC6955Nak interfaceC6955Nak = this.A03;
        List list = this.A04;
        int i2 = this.A01;
        4HX.A1P(r6, fbUserSession, list);
        return i != i2 ? new 2CY() : A00(r6, fbUserSession, interfaceC6955Nak, list);
    }

    public Object A0I(5nA r5, Object obj) {
        if (r5.A01 != 1935729872) {
            return null;
        }
        1K1 r1 = r5.A00;
        C3814LzB c3814LzB = r1.A01;
        return A00(r1.A00, c3814LzB.A02, c3814LzB.A03, c3814LzB.A04);
    }

    public boolean A0f(3DI r5) {
        if (this != r5) {
            if (r5 != null && getClass() == r5.getClass()) {
                C3814LzB c3814LzB = (C3814LzB) r5;
                FbUserSession fbUserSession = this.A02;
                FbUserSession fbUserSession2 = c3814LzB.A02;
                if (fbUserSession != null) {
                    if (fbUserSession.equals(fbUserSession2)) {
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A00 == c3814LzB.A00) {
                    List list = this.A04;
                    List list2 = c3814LzB.A04;
                    if (list != null) {
                        if (!list.equals(list2)) {
                            return false;
                        }
                    } else if (list2 != null) {
                        return false;
                    }
                    InterfaceC6955Nak interfaceC6955Nak = this.A03;
                    InterfaceC6955Nak interfaceC6955Nak2 = c3814LzB.A03;
                    if (interfaceC6955Nak != null) {
                        if (!interfaceC6955Nak.equals(interfaceC6955Nak2)) {
                            return false;
                        }
                    } else if (interfaceC6955Nak2 != null) {
                        return false;
                    }
                    if (this.A01 != c3814LzB.A01) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}
