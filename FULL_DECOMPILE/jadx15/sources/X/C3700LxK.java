package X;

import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* JADX INFO: renamed from: X.LxK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3700LxK extends 1Nm {

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public MWK A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public C4439MPo A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public LI4 A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public LI5 A04;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public Runnable A05;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public boolean A06;

    public C3700LxK() {
        super("FDSActionCellImplComponent");
    }

    public 1Jx A0w(1PS r10) {
        CharSequence charSequence;
        C4439MPo c4439MPo = this.A02;
        LI5 li5 = this.A04;
        boolean z = this.A06;
        LI4 li4 = this.A03;
        MWK mwk = this.A01;
        boolean zA1a = ANT.A1a(r10, c4439MPo, li5);
        StringBuilder sbA0q = 001.A0q();
        CharSequence charSequence2 = li5.A02;
        if (charSequence2 != null) {
            2Jt.A08(charSequence2, sbA0q, false);
        }
        if (li4 != null && (charSequence = li4.A02) != null) {
            2Jt.A08(charSequence, sbA0q, zA1a);
        }
        LGM lgm = new LGM(r10);
        lgm.A09 = new LI8(li5);
        lgm.A07 = EnumC4090MBk.LEVEL_3;
        lgm.A0W(li4);
        ((AbstractC1830LGw) lgm).A01 = mwk;
        lgm.A0F = z;
        lgm.A0B = r10.A0A(C3700LxK.class, "FDSActionCellImplComponent");
        lgm.A0P(sbA0q.toString());
        lgm.A0E = "android.widget.Button";
        3DF r0 = lgm.ASx(c4439MPo);
        if (r0 != null) {
            return r0.A22();
        }
        return null;
    }

    public Object A11(5nA r5, Object obj) {
        int i = r5.A01;
        if (i == -1351902487) {
            C3700LxK c3700LxK = r5.A00.A01;
            View view = ((1R7) obj).A00;
            C3700LxK c3700LxK2 = c3700LxK;
            View.OnClickListener onClickListener = c3700LxK2.A00;
            Runnable runnable = c3700LxK2.A05;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            if (runnable != null) {
                runnable.run();
                return null;
            }
        } else if (i == -1048037474) {
            7Bs.A1G(r5, obj);
        }
        return null;
    }

    public final Object[] getProps() {
        return new Object[]{this.A03, this.A02, this.A04, this.A05, Boolean.valueOf(this.A06), this.A01, this.A00};
    }
}
