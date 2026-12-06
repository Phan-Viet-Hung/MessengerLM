package X;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mt9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5639Mt9 implements InterfaceC6733NTb {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    public C5639Mt9(int i, int i2, Object obj, Object obj2) {
        this.$t = i2;
        this.A02 = obj2;
        this.A00 = i;
        this.A01 = obj;
    }

    public static AoM A00(C5639Mt9 c5639Mt9, C3613Lvu c3613Lvu, Integer num, Integer num2, Throwable th) {
        AoM aoMA03 = AoL.A03(num, num2, th);
        aoMA03.A05(c3613Lvu.A00);
        AbstractC5256Mki.A01((65P) c5639Mt9.A01, aoMA03);
        AbstractC4953MeN.A00(aoMA03, c5639Mt9.A00);
        return aoMA03;
    }

    public static void A01(C5639Mt9 c5639Mt9, AoM aoM) {
        AbstractC4953MeN.A00(aoM, c5639Mt9.A00);
        AbstractC5256Mki.A01((65P) c5639Mt9.A01, aoM);
    }

    @Override // X.InterfaceC6733NTb
    public void Edm(Drawable drawable, Throwable th, long j) {
        AoM aoMA03;
        switch (this.$t) {
            case 0:
                int i = this.A00;
                Qx9 qx9 = (Qx9) this.A02;
                int i2 = Qx9.A0u;
                if (i == qx9.A05) {
                    qx9.A0M(false);
                    if (this.A01 != null) {
                        19I.A0G(qx9.A0S).execute(new SIA(qx9, i));
                    }
                    Qx9.A0G(qx9, qx9.A0B, qx9.A0h);
                    qx9.A0X = 0Rv.A0N;
                    Function0 function0 = qx9.A0Y;
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                aoMA03 = AoL.A03(C3637LwJ.A07, 0Rv.A0N, th);
                AbstractC4953MeN.A01(aoMA03, "gallery");
                A01(this, aoMA03);
                aoMA03.A05(((C3637LwJ) this.A02).A00);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                aoMA03 = AoL.A03(C3568LvB.A0B, 0Rv.A0N, th);
                aoMA03.A08("search_summary");
                A01(this, aoMA03);
                break;
            default:
                C3613Lvu c3613Lvu = (C3613Lvu) this.A02;
                aoMA03 = A00(this, c3613Lvu, c3613Lvu.A02, 0Rv.A0N, th);
                break;
        }
        aoMA03.A03();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    @Override // X.InterfaceC6733NTb
    public void Eej(Drawable drawable, 5Md r7, int i, long j) {
        AoM aoMA03;
        boolean z;
        switch (this.$t) {
            case 0:
                int i2 = this.A00;
                Qx9 qx9 = (Qx9) this.A02;
                int i3 = Qx9.A0u;
                if (i2 == qx9.A05) {
                    if (!qx9.A0i) {
                        qx9.A0M(false);
                    }
                    if (qx9.A0h) {
                        z = i == 6;
                    }
                    Qx9.A0G(qx9, 0, z);
                    if (drawable instanceof QQP) {
                        Bitmap bitmap = ((QQP) drawable).A00;
                        if (!bitmap.isRecycled()) {
                            try {
                                bitmap.prepareToDraw();
                                break;
                            } catch (IllegalStateException unused) {
                            }
                        }
                        19I.A0G(qx9.A0S).execute(new NBD(drawable, qx9, i2));
                    }
                    qx9.invalidate();
                    if (this.A01 != null) {
                        19I.A0G(qx9.A0S).execute(i == 6 ? new SIA(qx9, i2) : new SI9(qx9, i2));
                    }
                    qx9.A0X = 0Rv.A0C;
                    Function1 function1 = qx9.A0a;
                    if (function1 != null) {
                        Fv3.A1Z(function1, i);
                        return;
                    }
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                aoMA03 = AoL.A03(C3637LwJ.A07, 0Rv.A0C, (Throwable) null);
                AbstractC4953MeN.A01(aoMA03, "gallery");
                A01(this, aoMA03);
                aoMA03.A05(((C3637LwJ) this.A02).A00);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                aoMA03 = AoL.A03(C3568LvB.A0B, 0Rv.A0C, (Throwable) null);
                aoMA03.A08("search_summary");
                A01(this, aoMA03);
                break;
            default:
                C3613Lvu c3613Lvu = (C3613Lvu) this.A02;
                aoMA03 = A00(this, c3613Lvu, c3613Lvu.A02, 0Rv.A0C, null);
                break;
        }
        aoMA03.A03();
    }

    @Override // X.InterfaceC6733NTb
    public /* synthetic */ void Ejg(long j, Throwable th) {
    }

    @Override // X.InterfaceC6733NTb
    public void Ejk(5Md r1, long j) {
    }

    @Override // X.InterfaceC6733NTb
    public void EvI(Drawable drawable, long j) {
        if (this.$t == 0) {
            Qx9 qx9 = (Qx9) this.A02;
            int i = this.A00;
            int i2 = Qx9.A0u;
            if (qx9.A0g) {
                19I.A0G(qx9.A0S).execute(new SIB(qx9, i));
            }
        }
    }

    @Override // X.InterfaceC6733NTb
    public void F04(long j) {
        if (this.$t == 0) {
            Qx9 qx9 = (Qx9) this.A02;
            if (Qx9.A0H(qx9)) {
                19I.A0G(qx9.A0S).execute(new NAR(qx9, this.A00));
            }
            int i = this.A00;
            if (qx9.A0g) {
                19I.A0G(qx9.A0S).execute(new SIB(qx9, i));
            }
        }
    }

    @Override // X.InterfaceC6733NTb
    public /* synthetic */ void F8t(long j, Object obj) {
        AoM aoMA03;
        switch (this.$t) {
            case 0:
                return;
            case TonePalette.NEUTRAL /* 1 */:
                aoMA03 = AoL.A03(C3637LwJ.A07, 0Rv.A01, (Throwable) null);
                AbstractC4953MeN.A01(aoMA03, "gallery");
                A01(this, aoMA03);
                aoMA03.A05(((C3637LwJ) this.A02).A00);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                aoMA03 = AoL.A03(C3568LvB.A0B, 0Rv.A01, (Throwable) null);
                aoMA03.A08("search_summary");
                A01(this, aoMA03);
                break;
            default:
                C3613Lvu c3613Lvu = (C3613Lvu) this.A02;
                aoMA03 = A00(this, c3613Lvu, c3613Lvu.A02, 0Rv.A01, null);
                break;
        }
        aoMA03.A03();
    }
}
