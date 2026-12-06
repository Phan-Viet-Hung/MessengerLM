package X;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LxL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3701LxL extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public iIP A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public AbstractC1830LGw A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C4439MPo A02;
    public 5nA A03;

    @Comparable(type = 16)
    @Prop(resType = iHq.A09)
    public CharSequence A04;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A06;

    public C3701LxL() {
        super("FDSToggleListCellImplComponent");
        this.A06 = true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx A0w(1PS r10) throws 0Up {
        Class<C3701LxL> cls;
        String str;
        InterfaceC6740NTi interfaceC6740NTi;
        AbstractC1830LGw abstractC1830LGw = this.A01;
        iIP iip = this.A00;
        C4439MPo c4439MPo = this.A02;
        boolean z = this.A05;
        boolean z2 = this.A06;
        18n.A1B(r10, abstractC1830LGw, iip, c4439MPo);
        int iOrdinal = iip.ordinal();
        if (iOrdinal == 0) {
            LGV lgv = new LGV(r10);
            lgv.A03 = true;
            lgv.A02 = true;
            lgv.A01 = z;
            lgv.A03 = z2;
            lgv.A02 = false;
            lgv.A0U(false);
            AbstractC5347Mmr.A0T(lgv, 2);
            cls = C3701LxL.class;
            str = "FDSToggleListCellImplComponent";
            lgv.A00 = r10.A0B(cls, "FDSToggleListCellImplComponent", -1131858126);
            interfaceC6740NTi = lgv;
        } else if (iOrdinal == 1) {
            LGX lgx = new LGX(r10);
            lgx.A03 = true;
            lgx.A02 = true;
            lgx.A01 = z;
            lgx.A03 = z2;
            lgx.A02 = false;
            lgx.A0U(false);
            AbstractC5347Mmr.A0T(lgx, 2);
            cls = C3701LxL.class;
            str = "FDSToggleListCellImplComponent";
            lgx.A00 = r10.A0B(cls, "FDSToggleListCellImplComponent", -1131858126);
            interfaceC6740NTi = lgx;
        } else {
            if (iOrdinal != 2) {
                throw 18k.A1A();
            }
            LGW lgw = new LGW(r10);
            lgw.A03 = true;
            lgw.A02 = true;
            lgw.A01 = z;
            lgw.A03 = z2;
            lgw.A02 = false;
            lgw.A0U(false);
            AbstractC5347Mmr.A0T(lgw, 2);
            cls = C3701LxL.class;
            str = "FDSToggleListCellImplComponent";
            lgw.A00 = r10.A0B(cls, "FDSToggleListCellImplComponent", -1131858126);
            interfaceC6740NTi = lgw;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractC1830LGw.A03 = MWL.A00(interfaceC6740NTi);
        abstractC1830LGw.A0B = z2 ? r10.A0A(cls, str) : null;
        LH3.A08(abstractC1830LGw).A1P(r10.A0B(cls, str, 466811311));
        abstractC1830LGw.A0E = iip.accessibilityRole;
        3DF r0 = abstractC1830LGw.ASx(c4439MPo);
        if (r0 != null) {
            return r0.A22();
        }
        return null;
    }

    public Object A11(5nA r8, Object obj) {
        1PS r2;
        5nA r1;
        switch (r8.A01) {
            case -1351902487:
                1K1 r3 = r8.A00;
                C3701LxL c3701LxL = r3.A01;
                r2 = r3.A00;
                C3701LxL c3701LxL2 = c3701LxL;
                iIP iip = c3701LxL2.A00;
                boolean z = c3701LxL2.A05;
                csz.A0n(r2);
                csz.A0o(iip);
                if (z && iip == iIP.A03) {
                    return null;
                }
                break;
            case -1131858126:
                r2 = r8.A00.A00;
                csz.A0n(r2);
                break;
            case -1048037474:
                7Bs.A1G(r8, obj);
                return null;
            case 466811311:
                C5115MhF c5115MhF = (C5115MhF) obj;
                C3701LxL c3701LxL3 = r8.A00.A01;
                View view = c5115MhF.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c5115MhF.A02;
                0JY r0 = c5115MhF.A01;
                C3701LxL c3701LxL4 = c3701LxL3;
                CharSequence charSequence = c3701LxL4.A04;
                boolean z2 = c3701LxL4.A05;
                boolean z3 = c3701LxL4.A06;
                4HX.A1N(view, accessibilityNodeInfoCompat, r0);
                r0.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.A0N(true);
                accessibilityNodeInfoCompat.A0O(z2);
                accessibilityNodeInfoCompat.A02.setEnabled(z3);
                accessibilityNodeInfoCompat.A0H(charSequence);
                return null;
            default:
                return null;
        }
        C3701LxL c3701LxL5 = r2.A01;
        if (c3701LxL5 != null && (r1 = c3701LxL5.A03) != null) {
            r1.A00(new iNa());
            return null;
        }
        return null;
    }

    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A05), this.A04, Boolean.valueOf(this.A06), this.A02, this.A01, 001.A0L(), null, null, this.A00};
    }
}
