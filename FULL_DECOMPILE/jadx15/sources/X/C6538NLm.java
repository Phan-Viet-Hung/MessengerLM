package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.NLm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6538NLm extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6538NLm(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        super(0);
        this.$t = i2;
        this.A08 = obj6;
        this.A07 = obj5;
        this.A06 = obj8;
        this.A01 = obj2;
        this.A02 = obj;
        this.A04 = obj4;
        this.A03 = obj3;
        this.A00 = i;
        this.A05 = obj7;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public final Object invoke() throws 0Up {
        Object objG0G;
        if (this.$t == 0) {
            LH3 lh3 = (LH3) this.A08;
            1PS r4 = lh3.A02;
            Resources resourcesA04 = r4.A04();
            1kA r7 = (1kA) this.A07;
            NTL ntl = r7.A00;
            boolean zE2A = ntl.E2A();
            Object obj = this.A01;
            if (zE2A) {
                objG0G = 2KU.A02(resourcesA04, ((InterfaceC6752NTz) obj).At6(r4.A0B, (C5077MgZ) this.A02, (EnumC4248MHx) this.A03, (EnumC4250MHz) this.A04), this.A00);
            } else {
                objG0G = ntl.G0G("fds_icon_base_creation", new C6560NMi(obj, this.A02, lh3, this.A03, this.A04, resourcesA04, this.A00, 1));
            }
            Drawable drawable = (Drawable) objG0G;
            if (drawable == null) {
                return null;
            }
            C2475Lcj c2475LcjA02 = AbstractC1828LGu.A02((MCB) this.A06);
            float f = c2475LcjA02.A00;
            r7.A01("needs_shadow", String.valueOf(002.A0p((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)))));
            int i = Build.VERSION.SDK_INT;
            r7.A01(000.A00(247), String.valueOf(i));
            r7.A01("shadow_blur_radius", String.valueOf(f));
            if (i < 31 || f <= 0.0f) {
                return drawable;
            }
            if (!zE2A) {
                return ntl.G0G("fds_icon_drop_shadow_creation", L7M.A00(drawable, lh3, this.A05, c2475LcjA02, 4));
            }
            return new TGq(drawable, Float.valueOf(c2475LcjA02.A03), Float.valueOf(c2475LcjA02.A01), this.A05, r4.A0E.A03(f), AbstractC1602L6v.A07(c2475LcjA02.A02));
        }
        int iOrdinal = ((MDO) this.A01).ordinal();
        if (iOrdinal == 0) {
            Integer num = ((69K) this.A04).A02;
            InterfaceC7028Nbx interfaceC7028Nbx = (InterfaceC7028Nbx) this.A05;
            if (num != null && interfaceC7028Nbx != null) {
                Fv3.A1Y(this.A07, (Object) null);
                C3634LwG c3634LwG = (C3634LwG) this.A08;
                5lx r0 = C3634LwG.A05;
                if (c3634LwG.A01 != null) {
                    MPU mpu = (MPU) this.A02;
                    int iIntValue = num.intValue();
                    csz.A0q(mpu, 0);
                    mpu.A02.contains(Integer.valueOf(iIntValue));
                }
                int i2 = this.A00;
                int iIntValue2 = num.intValue();
                C6406NEe c6406NEe = (C6406NEe) interfaceC7028Nbx;
                C5280Ml7 c5280Ml7A00 = C6406NEe.A00(c6406NEe);
                AZ7 az7 = c6406NEe.A01.A01;
                csz.A0q(az7, 0);
                C5280Ml7.A02(c5280Ml7A00, az7, new NN3(i2, iIntValue2, 1));
                Gq7 gq7 = c6406NEe.A02;
                2QH r1 = Gq7.A0g;
                gq7.A0H.Ecz(((4w8) az7).A08);
            }
        } else if (iOrdinal == 1) {
            Fv3.A1Y(this.A07, (Object) null);
            InterfaceC7028Nbx interfaceC7028Nbx2 = (InterfaceC7028Nbx) this.A05;
            if (interfaceC7028Nbx2 != null) {
                Object obj2 = this.A04;
                int i3 = this.A00;
                int iA08 = 7Br.A08(this.A03);
                csz.A0q(obj2, 0);
                int i4 = i3 + 1;
                int i5 = iA08 - 1;
                if (i5 < 0) {
                    i5 = 0;
                }
                if (i4 < 0) {
                    i4 = 0;
                } else if (i4 > i5) {
                    i4 = i5;
                }
                interfaceC7028Nbx2.Eyk(Integer.valueOf(i4));
            }
        } else if (iOrdinal == 2) {
            Fv3.A1Y(this.A07, (Object) null);
            4HW.A1R(this.A06);
        } else if (iOrdinal != 3) {
            throw 18k.A1A();
        }
        return Unit.INSTANCE;
    }
}
