package X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: X.Ly5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3746Ly5 extends 1Nm {
    public static final CallerContext A03 = CallerContext.A0A("NTTypeaheadInputComponentSpec");
    public 1QV A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Vln A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 9Ae A02;

    public C3746Ly5() {
        super("NTTypeaheadInputComponent");
    }

    public 1Jx A0w(1PS r18) {
        1Jx r0;
        C3802Lyz c3802Lyz = (C3802Lyz) Fv5.A0J(r18);
        Vln vln = this.A01;
        9Ae r11 = this.A02;
        String str = c3802Lyz.A01;
        boolean z = c3802Lyz.A02;
        Vln vlnCIu = vln.CIu(65);
        Vln vlnCIu2 = vln.CIu(63);
        String strD9y = vln.D9y(81, "NEVER");
        C3764LyN c3764LyN = new C3764LyN();
        C2596LfT c2596LfT = new C2596LfT(c3764LyN, r18, 0);
        c2596LfT.A01 = c3764LyN;
        c2596LfT.A00 = r18;
        c2596LfT.A1p("edit_text_key");
        c2596LfT.A01.A0U = str;
        c2596LfT.A01.A0T = vln.D9y(66, "");
        c2596LfT.A01.A0G = ((3DF) c2596LfT).A03.A04((int) vln.BlD(54, 13.0f));
        c2596LfT.A01.A0L = AbstractC5207Mjj.A01(vln.D9y(56, "START"));
        c2596LfT.A01.A0K = AbstractC5207Mjj.A00(vln, 55);
        c2596LfT.A1n(vln.getString(33));
        c2596LfT.A01.A0B = vln.getInt(61, Integer.MAX_VALUE);
        c2596LfT.A01.A0A = vln.getInt(59, Integer.MAX_VALUE);
        c2596LfT.A01.A0Z = 18m.A1G(vln.getInt(61, Integer.MAX_VALUE));
        c2596LfT.A01.A0P = r18.A0C(C3746Ly5.class, "NTTypeaheadInputComponent", new Object[]{strD9y}, 378110312);
        String string = vln.getString(82);
        int i = 0;
        if (string != null) {
            try {
                int iCharAt = (string.charAt(0) * 31) + string.charAt(string.length() - 1);
                if (iCharAt == 2177) {
                    i = 6;
                } else if (iCharAt == 2280) {
                    i = 2;
                } else if (iCharAt == 2487) {
                    i = 1;
                } else if (iCharAt == 2502) {
                    i = 5;
                } else if (iCharAt == 2563) {
                    i = 7;
                } else if (iCharAt == 2641) {
                    i = 4;
                } else if (iCharAt == 2645) {
                    i = 3;
                }
            } catch (Exception unused) {
            }
        }
        c2596LfT.A01.A07 = i;
        Context context = r11.A00;
        1js r1 = 1js.A1M;
        1k9 r2 = 1k7.A02;
        c2596LfT.A01.A06 = vln.BI7(r11, 67, 80, r2.A04(context, r1));
        c2596LfT.A01.A0F = vln.BI7(r11, 50, 79, r2.A04(context, 1js.A1h));
        if (vln.getBoolean(74, false)) {
            c2596LfT.A0v(0);
        }
        c2596LfT.A1J(r18.A0C(C3746Ly5.class, "NTTypeaheadInputComponent", new Object[]{strD9y, r11, vlnCIu, vlnCIu2}, -1974694341));
        if ("NEVER".equals(strD9y)) {
            C2596LfT.A02(c2596LfT);
            c2596LfT.A0B();
            return c2596LfT.A01;
        }
        5T1 r3 = new 5T1(r18, (String) null);
        c2596LfT.A0H();
        c2596LfT.A01.A0V = 0Rv.A0N;
        C2596LfT.A02(c2596LfT);
        c2596LfT.A0B();
        r3.A27(c2596LfT.A01);
        if (z) {
            C1839LHr c1839LHrA00 = AbstractC4471MQw.A00(r18);
            C1843LHw c1843LHwA0F = AbstractC5347Mmr.A0F(r18);
            c1843LHwA0F.A0X(ady.A76);
            c1843LHwA0F.A0V();
            c1843LHwA0F.A0Y(EnumC4248MHx.SIZE_16);
            c1843LHwA0F.A0a(1js.A29);
            c1843LHwA0F.AAd(2JS.A04);
            c1843LHwA0F.A0H(24.0f);
            c1843LHwA0F.A0G(24.0f);
            AbstractC1820LGm abstractC1820LGmA0V = c1839LHrA00.A0V(c1843LHwA0F.A0D(A03));
            abstractC1820LGmA0V.A06 = r18.A0B(C3746Ly5.class, "NTTypeaheadInputComponent", 542582362);
            abstractC1820LGmA0V.A0A = r18.A0M(2132017930);
            LGO lgoA0E = AbstractC5347Mmr.A0E(r18);
            lgoA0E.A01 = EnumC4056MAb.CIRCULAR;
            abstractC1820LGmA0V.A0X(lgoA0E);
            AbstractC5347Mmr.A0Z(abstractC1820LGmA0V);
            abstractC1820LGmA0V.A0D = "android.widget.Button";
            r0 = abstractC1820LGmA0V.A0D(CallerContext.A08);
        } else {
            r0 = null;
        }
        r3.A27(r0);
        return r3.A22();
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3802Lyz();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:40:0x00e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f3 A[ADDED_TO_REGION] */
    public Object A11(5nA r12, Object obj) {
        Boolean boolValueOf;
        Uut uutA03;
        switch (r12.A01) {
            case -1974694341:
                1PS r6 = r12.A00.A00;
                Object[] objArr = r12.A03;
                Object obj2 = objArr[0];
                9Ae r7 = (9Ae) objArr[1];
                Vln vln = (Vln) objArr[2];
                Vln vln2 = (Vln) objArr[3];
                boolean z = ((1R5) obj).A01;
                r6.A0F();
                if (!"WHILE-EDITING".equals(obj2)) {
                    if (!"UNLESS-EDITING".equals(obj2)) {
                        if (vln2 == null && !z) {
                            uutA03 = Ssq.A03(vln2, r7);
                        } else if (vln != null && z) {
                            uutA03 = Ssq.A03(vln, r7);
                        }
                        uutA03.A05();
                        return null;
                    }
                    boolValueOf = null;
                    return null;
                }
                boolValueOf = Boolean.valueOf(z);
                if (!"UNLESS-EDITING".equals(obj2)) {
                    if (boolValueOf != null) {
                    }
                    if (vln2 == null) {
                    }
                    if (vln != null) {
                        uutA03 = Ssq.A03(vln, r7);
                        uutA03.A05();
                        return null;
                    }
                    return null;
                }
                boolValueOf = Fv3.A0t(z);
                boolean zBooleanValue = boolValueOf.booleanValue();
                if (r6.A01 != null) {
                    r6.A0R(Fv6.A0I(Boolean.valueOf(zBooleanValue), 0), C3746Ly5.class, "updateState:NTTypeaheadInputComponent.updateIsClearTextButtonVisible");
                }
                if (vln2 == null) {
                }
                if (vln != null) {
                    uutA03 = Ssq.A03(vln, r7);
                    uutA03.A05();
                    return null;
                }
                return null;
            case -1048037474:
                7Bs.A1G(r12, obj);
                return null;
            case 378110312:
                1PS r3 = r12.A00.A00;
                Object obj3 = r12.A03[0];
                String str = ((Uic) obj).A01;
                C3802Lyz c3802Lyz = (C3802Lyz) Fv5.A0J(r3);
                Uuo uuo = c3802Lyz.A00;
                boolean z2 = c3802Lyz.A02;
                if (r3.A01 != null) {
                    r3.A0Q(AbstractC1602L6v.A0Y(str), C3746Ly5.class);
                }
                uuo.A03(str);
                if ("ALWAYS".equals(obj3)) {
                    if (TextUtils.isEmpty(str) && z2) {
                        if (r3.A01 != null) {
                            r3.A0R(Fv6.A0I(false, 0), C3746Ly5.class, "updateState:NTTypeaheadInputComponent.updateIsClearTextButtonVisible");
                            return null;
                        }
                    } else if (!TextUtils.isEmpty(str) && !z2 && r3.A01 != null) {
                        r3.A0S(Fv6.A0I(true, 0), C3746Ly5.class, "updateState:NTTypeaheadInputComponent.updateIsClearTextButtonVisible");
                        return null;
                    }
                }
                return null;
            case 542582362:
                1PS r2 = r12.A00.A00;
                r2.A0F();
                1QV eventTrigger = 1Jx.getEventTrigger(r2, 638451776, "edit_text_key");
                if (eventTrigger != null) {
                    B53 b53 = new B53();
                    b53.A00 = "";
                    eventTrigger.A00(b53, new Object[0]);
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    public Object A12(1QV r6, Object obj, Object[] objArr) {
        if (r6.A02 == -1738163875) {
            1PS r2 = r6.A00;
            CharSequence charSequence = ((B53) obj).A00;
            1QV eventTrigger = 1Jx.getEventTrigger(r2, 638451776, "edit_text_key");
            if (eventTrigger != null) {
                B53 b53 = new B53();
                b53.A00 = charSequence;
                eventTrigger.A00(b53, new Object[0]);
            }
        }
        return null;
    }

    public void A13(1PS r2, 1Pd r3) {
        1QV r0 = this.A00;
        if (r0 != null) {
            Fv4.A1F(r2, r0, this, r3);
        }
    }

    public void A14(1PS r13, 2vS r14) {
        C3802Lyz c3802Lyz = (C3802Lyz) r14;
        Vln vln = this.A01;
        9Ae r3 = this.A02;
        Skj skj = (Skj) 190.A03(538);
        Vln vlnCIu = vln.CIu(69);
        vlnCIu.getClass();
        Uuo uuoA0C = skj.A0C(URp.A00(r3, Nc0.A00(235)), vlnCIu.getString(35), vlnCIu.getString(36), vln.getString(70), USz.A00(vlnCIu, 41), USz.A00(vlnCIu, 40), vln.getBoolean(84, false));
        boolean zEquals = vln.D9y(81, "NEVER").equals("UNLESS-EDITING");
        String str = uuoA0C.A07;
        if (1S7.A08(str)) {
            0sS.A0F("NTTypeaheadSource", "Received null or empty mBootstrapQuery");
        } else {
            1JE.A0G(new VME(uuoA0C, 34), Uuo.A00(UNq.A00(uuoA0C.A05), uuoA0C, str, ""), (Executor) uuoA0C.A04.get());
        }
        c3802Lyz.A00 = uuoA0C;
        c3802Lyz.A01 = "";
        c3802Lyz.A02 = zEquals;
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{this.A02, this.A01};
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }
}
