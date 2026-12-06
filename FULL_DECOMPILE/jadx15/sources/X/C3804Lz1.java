package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.litho.annotations.Comparable;

/* JADX INFO: renamed from: X.Lz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3804Lz1 extends 2vS {

    @Comparable(type = 13)
    public C5172MiB A00;

    @Comparable(type = 13)
    public C4280MJd A01;

    @Comparable(type = 13)
    public RrW A02;

    @Comparable(type = 13)
    public 1Pz A03;

    @Comparable(type = 13)
    public 58N A04;

    @Comparable(type = 13)
    public String A05;

    @Comparable(type = 13)
    public String A06;

    @Comparable(type = 3)
    public boolean A07;

    @Comparable(type = 3)
    public boolean A08;

    public void A01(2of r5) {
        RrW rrW;
        Object[] objArr = r5.A01;
        switch (r5.A00) {
            case 0:
                C5172MiB c5172MiB = (C5172MiB) objArr[0];
                MQS mqs = (MQS) objArr[1];
                csz.A0q(c5172MiB, 1);
                csz.A0f(mqs);
                mqs.A0D(c5172MiB);
                this.A00 = c5172MiB;
                return;
            case TonePalette.NEUTRAL /* 1 */:
                rrW = (RrW) objArr[0];
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                this.A05 = (String) objArr[0];
                return;
            case 3:
                this.A06 = (String) objArr[0];
                return;
            case 4:
                String str = (String) objArr[0];
                rrW = (RrW) objArr[1];
                csz.A0f(str);
                this.A05 = str;
                break;
            case 5:
                this.A08 = 18o.A0i(objArr, 0);
                return;
            case 6:
                this.A07 = 18o.A0i(objArr, 0);
                return;
            default:
                return;
        }
        this.A02 = rrW;
    }
}
