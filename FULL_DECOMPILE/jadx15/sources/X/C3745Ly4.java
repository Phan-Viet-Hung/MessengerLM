package X;

import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.Ly4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3745Ly4 extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C4439MPo A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public NQS A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public EnumC4141MDk A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public iRE A03;
    public 5nA A04;

    @Comparable(type = 16)
    @Prop(resType = iHq.A0A)
    public CharSequence A05;

    @Comparable(type = 16)
    @Prop(resType = iHq.A0A)
    public CharSequence A06;

    @Comparable(type = 16)
    @Prop(resType = iHq.A0A)
    public CharSequence A07;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Object A08;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A09;

    public C3745Ly4() {
        super("FDSTextInputImpl");
    }

    public static final C1661L9c A04(C4439MPo c4439MPo, NQS nqs, boolean z, boolean z2) {
        5LO r0;
        4MF r1 = c4439MPo.A04;
        if (nqs == MI3.A03 && z2) {
            r0 = 5LO.A0A;
        } else {
            r0 = z ? 5LO.A08 : 5LO.A0C;
        }
        return r1.A0A(r0);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0376  */
    /* JADX WARN: Code duplicated, block: B:103:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:106:0x03dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x03de  */
    /* JADX WARN: Code duplicated, block: B:109:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:112:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:114:0x0463  */
    /* JADX WARN: Code duplicated, block: B:116:0x0469  */
    /* JADX WARN: Code duplicated, block: B:120:0x0492  */
    /* JADX WARN: Code duplicated, block: B:123:0x049c  */
    /* JADX WARN: Code duplicated, block: B:126:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:129:0x052a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0545  */
    /* JADX WARN: Code duplicated, block: B:133:0x0549  */
    /* JADX WARN: Code duplicated, block: B:137:0x0553  */
    /* JADX WARN: Code duplicated, block: B:138:0x0557  */
    /* JADX WARN: Code duplicated, block: B:139:0x055b  */
    /* JADX WARN: Code duplicated, block: B:140:0x0563 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x0565  */
    /* JADX WARN: Code duplicated, block: B:142:0x0569  */
    /* JADX WARN: Code duplicated, block: B:143:0x056d  */
    /* JADX WARN: Code duplicated, block: B:144:0x0570 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x0572  */
    /* JADX WARN: Code duplicated, block: B:146:0x0576  */
    /* JADX WARN: Code duplicated, block: B:147:0x057a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x057c  */
    /* JADX WARN: Code duplicated, block: B:150:0x0580  */
    /* JADX WARN: Code duplicated, block: B:153:0x0584  */
    /* JADX WARN: Code duplicated, block: B:156:0x059a  */
    /* JADX WARN: Code duplicated, block: B:158:0x059d  */
    /* JADX WARN: Code duplicated, block: B:160:0x05a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:163:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:165:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:166:0x05ca A[PHI: r2 r15
      0x05ca: PHI (r2v2 X.LHz) = (r2v1 X.LHz), (r2v6 X.LHz) binds: [B:165:0x05bc, B:152:0x0582] A[DONT_GENERATE, DONT_INLINE]
      0x05ca: PHI (r15v5 X.3DF) = (r15v4 X.3DF), (r15v8 X.3DF) binds: [B:165:0x05bc, B:152:0x0582] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:167:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:19:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:21:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:24:0x0135  */
    /* JADX WARN: Code duplicated, block: B:29:0x0149  */
    /* JADX WARN: Code duplicated, block: B:32:0x0172  */
    /* JADX WARN: Code duplicated, block: B:34:0x0179  */
    /* JADX WARN: Code duplicated, block: B:37:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:40:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:44:0x0207  */
    /* JADX WARN: Code duplicated, block: B:45:0x020b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x020d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0211  */
    /* JADX WARN: Code duplicated, block: B:59:0x0252  */
    /* JADX WARN: Code duplicated, block: B:61:0x0258  */
    /* JADX WARN: Code duplicated, block: B:64:0x0276  */
    /* JADX WARN: Code duplicated, block: B:67:0x0282  */
    /* JADX WARN: Code duplicated, block: B:74:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:76:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:83:0x0313  */
    /* JADX WARN: Code duplicated, block: B:85:0x0319  */
    /* JADX WARN: Code duplicated, block: B:87:0x0325  */
    /* JADX WARN: Code duplicated, block: B:89:0x032c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0344  */
    /* JADX WARN: Code duplicated, block: B:94:0x034a  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x020d, code lost:
    
        if (r1 != null) goto L47;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x00ef, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x0172, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.1Jx A0w(X.1PS r50) {
        /*
            Method dump skipped, instruction units count: 1490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C3745Ly4.A0w(X.1PS):X.1Jx");
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3798Lyv();
    }

    public 1QY A0z(1PS r9) {
        boolean z = ((C3798Lyv) Fv5.A0J(r9)).A02;
        2mH r7 = 1QY.A04;
        2mN r5 = 1QY.A05(r7, "FloatingLabelTransitionKey");
        61W r3 = 2ae.A0A;
        61W r2 = 2ae.A09;
        61W r1 = 2ae.A08;
        61W r4 = 2ae.A01;
        r5.A07(new 61W[]{r3, r2, r1, r4, 2ae.A05});
        Fv3.A1F((z ? 7YF.A08 : 7YF.A09).value, r5, 100);
        2mN r6 = 1QY.A05(r7, "TextInputTransitionKey");
        r6.A04(2ae.A00);
        AbstractC1601L6u.A1S(r6, 100);
        1Qa r8 = new 1Qa(r6, 100);
        2mN r10 = AbstractC1603L6w.A0P(r7, r4, "ContainerTransitionKey");
        AbstractC1601L6u.A1S(r10, AbstractC4469MQu.A00(z ? 0Rv.A0N : 0Rv.A0Y));
        return 1QY.A01(new 1QY[]{r5, r8, r10});
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x005f  */
    public Object A11(5nA r10, Object obj) {
        boolean z;
        5nA r1;
        switch (r10.A01) {
            case -1974694341:
                1PS r3 = r10.A00.A00;
                boolean z2 = ((1R5) obj).A01;
                csz.A0q(r3, 0);
                if (r3.A01 != null) {
                    r3.A0R(Fv6.A0I(Boolean.valueOf(z2), 1), C3745Ly4.class, "updateState:FDSTextInputImpl.toggleFocus");
                    return null;
                }
                return null;
            case -1351902487:
                1PS r4 = r10.A00.A00;
                Object[] objArr = r10.A03;
                1Pz r2 = (1Pz) objArr[0];
                Object obj2 = objArr[1];
                csz.A0q(r4, 0);
                csz.A0g(obj2);
                if (obj2 != EnumC4141MDk.A02) {
                    APp.A09(r4, r2);
                    return null;
                }
                return null;
            case -1048037474:
                7Bs.A1G(r10, obj);
                return null;
            case -402357605:
                C5115MhF c5115MhF = (C5115MhF) obj;
                Object[] objArr2 = r10.A03;
                CharSequence charSequence = (CharSequence) objArr2[0];
                CharSequence charSequence2 = (CharSequence) objArr2[1];
                View view = c5115MhF.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c5115MhF.A02;
                0JY r0 = c5115MhF.A01;
                csz.A0g(view);
                csz.A0h(accessibilityNodeInfoCompat);
                csz.A0i(r0);
                r0.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.A02;
                accessibilityNodeInfo.setHintText(charSequence);
                accessibilityNodeInfo.setTooltipText(charSequence2);
                return null;
            case -58611833:
                csz.A0q(r10.A00.A00, 0);
                return null;
            case 378110312:
                Uic uic = (Uic) obj;
                1PS r7 = r10.A00.A00;
                EditText editText = uic.A00;
                String str = uic.A01;
                boolean z3 = ((C3798Lyv) Fv5.A0J(r7)).A01;
                if (str != null) {
                    z = str.length() == 0;
                }
                if (z3 != z) {
                    boolean z4 = str == null || str.length() == 0;
                    if (r7.A01 != null) {
                        r7.A0R(Fv6.A0I(Boolean.valueOf(z4), 0), C3745Ly4.class, "updateState:FDSTextInputImpl.toggleEmptyState");
                    }
                }
                C3745Ly4 c3745Ly4 = r7.A01;
                if (c3745Ly4 != null && (r1 = c3745Ly4.A04) != null) {
                    Uic uic2 = new Uic();
                    uic2.A00 = editText;
                    uic2.A01 = str;
                    r1.A00(uic2);
                    return null;
                }
                return null;
            case 2093013601:
                1PO r11 = (1PO) obj;
                View view2 = r11.A01;
                MotionEvent motionEvent = r11.A00;
                5nA r5 = (5nA) r10.A03[0];
                7Bs.A17(1, view2, motionEvent, r5);
                1PO r6 = new 1PO();
                r6.A01 = view2;
                r6.A00 = motionEvent;
                r5.A00(r6);
                return false;
            default:
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    public void A14(1PS r3, 2vS r4) {
        boolean z;
        C3798Lyv c3798Lyv = (C3798Lyv) r4;
        CharSequence charSequence = this.A05;
        if (charSequence != null) {
            z = charSequence.equals("");
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        1Pz r1 = new 1Pz();
        c3798Lyv.A01 = boolValueOf.booleanValue();
        c3798Lyv.A00 = r1;
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{null, this.A00, null, Boolean.valueOf(this.A09), null, this.A05, null, this.A06, this.A07, null, null, this.A01, null, null, this.A03, null, this.A02, this.A08};
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }
}
