package X;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: X.Mt8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5638Mt8 implements InterfaceC6733NTb {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;
    public final boolean A07;

    public C5638Mt8(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, int i, int i2, boolean z) {
        this.$t = i2;
        this.A00 = i;
        this.A04 = obj;
        this.A05 = obj4;
        this.A07 = z;
        this.A06 = str;
        this.A03 = obj5;
        this.A02 = obj2;
        this.A01 = obj3;
    }

    public static AoM A00(C5638Mt8 c5638Mt8, Integer num, Integer num2, Throwable th) {
        AoM aoMA03 = AoL.A03(num, num2, th);
        AbstractC4953MeN.A01(aoMA03, "place_card");
        AbstractC4953MeN.A00(aoMA03, c5638Mt8.A00);
        AbstractC5256Mki.A01((65P) c5638Mt8.A04, aoMA03);
        return aoMA03;
    }

    @Override // X.InterfaceC6733NTb
    public void Edm(Drawable drawable, Throwable th, long j) {
        String str;
        2Vu r1;
        int i;
        if (this.$t != 0) {
            AoM aoMA00 = A00(this, C3606Lvn.A0M, 0Rv.A0N, th);
            aoMA00.A05(((C3606Lvn) this.A05).A00);
            aoMA00.A03();
            if (this.A07 || (str = this.A06) == null || 7Br.A08(this.A03) <= 1) {
                str = this.A06;
                if (str == null) {
                    return;
                }
                r1 = (2Vu) this.A01;
                i = 24;
            } else {
                r1 = (2Vu) this.A02;
                i = 23;
            }
        } else {
            A00(this, C3446LtC.A0A, 0Rv.A0N, th).A03();
            if (this.A07 || (str = this.A06) == null || 7Br.A08(this.A03) <= 1) {
                str = this.A06;
                if (str == null) {
                    return;
                }
                r1 = (2Vu) this.A01;
                i = 22;
            } else {
                r1 = (2Vu) this.A02;
                i = 21;
            }
        }
        NOJ.A00(r1, str, i);
    }

    @Override // X.InterfaceC6733NTb
    public void Eej(Drawable drawable, 5Md r5, int i, long j) {
        AoM aoMA00;
        if (this.$t != 0) {
            aoMA00 = A00(this, C3606Lvn.A0M, 0Rv.A0C, null);
            aoMA00.A05(((C3606Lvn) this.A05).A00);
        } else {
            aoMA00 = A00(this, C3446LtC.A0A, 0Rv.A0C, null);
        }
        aoMA00.A03();
    }

    @Override // X.InterfaceC6733NTb
    public /* synthetic */ void Ejg(long j, Throwable th) {
    }

    @Override // X.InterfaceC6733NTb
    public /* synthetic */ void Ejk(5Md r1, long j) {
    }

    @Override // X.InterfaceC6733NTb
    public /* synthetic */ void EvI(Drawable drawable, long j) {
    }

    @Override // X.InterfaceC6733NTb
    public /* synthetic */ void F04(long j) {
    }

    @Override // X.InterfaceC6733NTb
    public void F8t(long j, Object obj) {
        AoM aoMA00;
        if (this.$t != 0) {
            aoMA00 = A00(this, C3606Lvn.A0M, 0Rv.A01, null);
            aoMA00.A05(((C3606Lvn) this.A05).A00);
        } else {
            aoMA00 = A00(this, C3446LtC.A0A, 0Rv.A01, null);
        }
        aoMA00.A03();
    }
}
