package X;

import android.content.Context;
import android.text.TextPaint;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.L7c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1609L7c extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A05)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A02)
    public int A01;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public 1PX A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public NSQ A03;
    public 1PX[] A04;

    public C1609L7c() {
        super("DynamicTimeComponent");
        this.A01 = 0;
    }

    public void A0Z(int i, Object obj) {
        if (i == 0) {
            LCL lcl = (LCL) obj;
            1PX r0 = this.A02;
            String strArg = lcl.A02.Arg(001.A04(r0 != null ? r0.A00 : null));
            lcl.setText(strArg);
            if (strArg == null || strArg.length() == 0) {
                return;
            }
            TextPaint textPaint = lcl.A01;
            textPaint.setTextSize(lcl.A00);
            float fMeasureText = textPaint.measureText(strArg);
            int i2 = lcl.A00;
            float f = i2;
            float maxWidth = (i2 * lcl.getMaxWidth()) / fMeasureText;
            if (f > maxWidth) {
                f = maxWidth;
            }
            lcl.setTextSize(0, f);
        }
    }

    public 1PX[] A0h() {
        return this.A04;
    }

    public /* bridge */ /* synthetic */ 1Oh A0i() {
        return new C5722MuU();
    }

    public void A0l(1PS r4, 1OT r5, 1Oh r6) {
        csz.A0o(r5);
        3cQ r2 = ((2aI) r5).A01;
        Integer numValueOf = Integer.valueOf(r2.A0B());
        Integer numValueOf2 = Integer.valueOf(r2.A05());
        C5722MuU c5722MuU = (C5722MuU) r6;
        c5722MuU.A01 = numValueOf;
        c5722MuU.A00 = numValueOf2;
    }

    public void A0m(1Oh r2, 1Oh r3) {
        C5722MuU c5722MuU = (C5722MuU) r2;
        C5722MuU c5722MuU2 = (C5722MuU) r3;
        c5722MuU.A00 = c5722MuU2.A00;
        c5722MuU.A01 = c5722MuU2.A01;
    }

    public boolean A0o() {
        return true;
    }

    public void A0s(1PS r7, 1Oh r8, Object obj) {
        LCL lcl = (LCL) obj;
        int i = this.A00;
        int i2 = this.A01;
        NSQ nsq = this.A03;
        C5722MuU c5722MuU = (C5722MuU) r8;
        int iIntValue = c5722MuU.A01.intValue();
        int iIntValue2 = c5722MuU.A00.intValue();
        csz.A0q(lcl, 1);
        if (nsq != null) {
            lcl.A02 = nsq;
        }
        lcl.setHeight(iIntValue2);
        lcl.setWidth(iIntValue);
        lcl.A00 = i;
        lcl.setTextColor(i2);
        lcl.setMaxLines(1);
        lcl.setSingleLine();
        lcl.setGravity(17);
    }

    public 2Gc getMountType() {
        return 2Gc.A04;
    }

    public boolean isEquivalentProps(1Jx r5) {
        if (this != r5) {
            if (r5 != null && getClass() == r5.getClass()) {
                C1609L7c c1609L7c = (C1609L7c) r5;
                if (this.A00 == c1609L7c.A00) {
                    1PX r1 = this.A02;
                    1PX r0 = c1609L7c.A02;
                    if (r1 != null) {
                        if (r1.equals(r0)) {
                        }
                    } else if (r0 != null) {
                        return false;
                    }
                    if (this.A01 == c1609L7c.A01) {
                        NSQ nsq = this.A03;
                        NSQ nsq2 = c1609L7c.A03;
                        if (nsq != null) {
                            if (!nsq.equals(nsq2)) {
                                return false;
                            }
                        } else if (nsq2 != null) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public boolean isPureRender() {
        return true;
    }

    public /* bridge */ /* synthetic */ 1Jx makeShallowCopy() {
        return super/*X.1Jx*/.makeShallowCopy();
    }

    public Object onCreateMountContent(Context context) {
        csz.A0n(context);
        LCL lcl = new LCL(context);
        lcl.A00 = context.getResources().getDimensionPixelSize(2132410415);
        lcl.A01 = new TextPaint();
        lcl.A02 = new C5983Myk();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lcl;
    }
}
