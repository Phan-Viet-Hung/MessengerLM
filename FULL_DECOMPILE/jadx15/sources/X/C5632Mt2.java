package X;

import android.graphics.drawable.Drawable;
import app.hushmessenger.extension.TonePalette;
import com.facebook.widget.CustomFrameLayout;

/* JADX INFO: renamed from: X.Mt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5632Mt2 implements InterfaceC6733NTb {
    public final int $t;
    public final Object A00;

    public C5632Mt2(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // X.InterfaceC6733NTb
    public void Edm(Drawable drawable, Throwable th, long j) {
        switch (this.$t) {
            case 0:
                V4S v4s = (V4S) this.A00;
                2WH r0 = V4S.A0F;
                v4s.A01.setVisibility(0);
                CustomFrameLayout customFrameLayout = v4s.A0C;
                customFrameLayout.setLongClickable(false);
                customFrameLayout.setClickable(false);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                DkU dkU = (DkU) this.A00;
                dkU.A0D = false;
                DkU.A01(dkU);
                InterfaceC6733NTb interfaceC6733NTb = dkU.A0B;
                if (interfaceC6733NTb != null) {
                    interfaceC6733NTb.Edm(drawable, th, j);
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                AbstractC5256Mki.A03(AoL.A03(C3409Lsb.A09, 0Rv.A0N, th), this.A00);
                break;
            default:
                ((2Vu) this.A00).A04(new VcE(11));
                break;
        }
    }

    @Override // X.InterfaceC6733NTb
    public void Eej(Drawable drawable, 5Md r8, int i, long j) {
        switch (this.$t) {
            case 0:
                V4S v4s = (V4S) this.A00;
                2WH r0 = V4S.A0F;
                v4s.A01.setVisibility(8);
                CustomFrameLayout customFrameLayout = v4s.A0C;
                customFrameLayout.setLongClickable(true);
                customFrameLayout.setClickable(true);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                DkU dkU = (DkU) this.A00;
                dkU.A0D = true;
                DkU.A00(r8, dkU);
                DkU.A01(dkU);
                InterfaceC6733NTb interfaceC6733NTb = dkU.A0B;
                if (interfaceC6733NTb != null) {
                    interfaceC6733NTb.Eej(drawable, r8, i, j);
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                AbstractC5256Mki.A03(AoL.A03(C3409Lsb.A09, 0Rv.A0C, (Throwable) null), this.A00);
                break;
        }
    }

    @Override // X.InterfaceC6733NTb
    public void Ejg(long j, Throwable th) {
        if (1 - this.$t == 0) {
            DkU dkU = (DkU) this.A00;
            0V3 r0 = DkU.A0G;
            InterfaceC6733NTb interfaceC6733NTb = dkU.A0B;
            if (interfaceC6733NTb != null) {
                interfaceC6733NTb.Ejg(j, th);
            }
        }
    }

    @Override // X.InterfaceC6733NTb
    public void Ejk(5Md r2, long j) {
        if (1 - this.$t == 0) {
            DkU dkU = (DkU) this.A00;
            DkU.A00(r2, dkU);
            DkU.A01(dkU);
            InterfaceC6733NTb interfaceC6733NTb = dkU.A0B;
            if (interfaceC6733NTb != null) {
                interfaceC6733NTb.Ejk(r2, j);
            }
        }
    }

    @Override // X.InterfaceC6733NTb
    public void EvI(Drawable drawable, long j) {
        if (1 - this.$t == 0) {
            if (drawable != null && !drawable.equals(8vM.A00)) {
                DkU.A01((DkU) this.A00);
            }
            DkU dkU = (DkU) this.A00;
            0V3 r0 = DkU.A0G;
            InterfaceC6733NTb interfaceC6733NTb = dkU.A0B;
            if (interfaceC6733NTb != null) {
                interfaceC6733NTb.EvI(drawable, j);
            }
        }
    }

    @Override // X.InterfaceC6733NTb
    public void F04(long j) {
        if (1 - this.$t == 0) {
            DkU dkU = (DkU) this.A00;
            DkU.A01(dkU);
            InterfaceC6733NTb interfaceC6733NTb = dkU.A0B;
            if (interfaceC6733NTb != null) {
                interfaceC6733NTb.F04(j);
            }
        }
    }

    @Override // X.InterfaceC6733NTb
    public void F8t(long j, Object obj) {
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                DkU dkU = (DkU) this.A00;
                0V3 r0 = DkU.A0G;
                dkU.A0E = false;
                InterfaceC6733NTb interfaceC6733NTb = dkU.A0B;
                if (interfaceC6733NTb != null) {
                    interfaceC6733NTb.F8t(j, obj);
                }
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                AbstractC5256Mki.A03(AoL.A03(C3409Lsb.A09, 0Rv.A01, (Throwable) null), this.A00);
                break;
        }
    }
}
