package X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LyL, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3762LyL extends 1Nm {

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A00;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A01;

    @Comparable(type = 3)
    @Prop(resType = iHq.A09)
    public int A02;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public EnumC4090MBk A03;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public ANb A04;

    @Comparable(type = 13)
    @Prop(resType = iHq.A09)
    public MAN A05;
    public 1QV A06;
    public static final Random A09 = new Random(3735928559L);
    public static final MAN A08 = MAN.DEFAULT;
    public static final ANb A07 = ANb.A00(0);

    public C3762LyL() {
        super("FDSTextPairingGlimmerImplComponent");
        this.A04 = A07;
        this.A05 = A08;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    public static 2IP A04(1PS r15, 5gB r16) throws 0Up {
        ANb aNb;
        float f;
        C3762LyL c3762LyL = (C3762LyL) r16;
        EnumC4090MBk enumC4090MBk = c3762LyL.A03;
        ANb aNb2 = c3762LyL.A04;
        MAN man = c3762LyL.A05;
        List list = ((C3776LyZ) Fv5.A0J(r15)).A00;
        18m.A1C(enumC4090MBk, aNb2, man);
        csz.A0h(list);
        ArrayList arrayListA0z = 001.A0z();
        int size = list.size();
        int i = 0;
        while (i < size) {
            int iOrdinal = man.ordinal();
            if (iOrdinal == 0) {
                aNb = aNb2;
            } else {
                if (iOrdinal != 1) {
                    throw 18k.A1A();
                }
                aNb = new ANb(ANc.A03, 0Rv.A00, aNb2.A00 + i, 200);
            }
            ANe aNe = ANe.A04;
            int iA03 = r15.A0E.A03(4MF.A01(r15).A08(4MH.A0D));
            1Rt r4 = 2H1.A0N(1Rt.A02, Fv7.A0w(i == 0 ? 0.0f : 10.0f));
            int iIntValue = ((MK3) list.get(i)).A01.intValue();
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                    int iOrdinal2 = enumC4090MBk.ordinal();
                    if (iOrdinal2 == 0) {
                        f = 14.0f;
                    } else if (iOrdinal2 == 1) {
                        f = 12.0f;
                    } else if (iOrdinal2 == 2) {
                        f = 10.0f;
                    } else if (iOrdinal2 != 3) {
                        throw 18k.A1A();
                    }
                } else {
                    if (iIntValue != 2) {
                        throw 18k.A1A();
                    }
                    int iOrdinal3 = enumC4090MBk.ordinal();
                    if (iOrdinal3 != 0 && iOrdinal3 != 1 && iOrdinal3 != 2) {
                        if (iOrdinal3 != 3) {
                            throw 18k.A1A();
                        }
                        f = 8.5f;
                    }
                }
                f = 9.0f;
            } else {
                int iOrdinal4 = enumC4090MBk.ordinal();
                if (iOrdinal4 == 0) {
                    f = 17.0f;
                } else if (iOrdinal4 == 1) {
                    f = 14.0f;
                } else if (iOrdinal4 != 2) {
                    if (iOrdinal4 != 3) {
                        throw 18k.A1A();
                    }
                    f = 10.0f;
                } else {
                    f = 12.0f;
                }
            }
            Fv5.A1F(aNb, aNe, 2H1.A08(Fv6.A0J(r4, f), ((MK3) list.get(i)).A00), arrayListA0z, iA03);
            i++;
        }
        20X r3 = 1Rt.A02;
        ArrayList arrayListA0z2 = 001.A0z();
        Iterator itA0p = Fv4.A0p(arrayListA0z);
        while (itA0p.hasNext()) {
            Fv7.A1Y(arrayListA0z2, itA0p);
        }
        return Fv5.A0d(r3, arrayListA0z2, false);
    }

    public 1Jx A0w(1PS r2) {
        csz.A0n(r2);
        return A04(r2, r2.A01);
    }

    public /* bridge */ /* synthetic */ 2vS A0y() {
        return new C3776LyZ();
    }

    public Object A12(1QV r3, Object obj, Object[] objArr) {
        if (r3.A02 != -1308625836) {
            return null;
        }
        return A04(r3.A00, r3.A01);
    }

    public void A13(1PS r2, 1Pd r3) {
        1QV r0 = this.A06;
        if (r0 != null) {
            Fv4.A1F(r2, r0, this, r3);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public void A14(1PS r11, 2vS r12) throws 0Up {
        float f;
        float f2;
        int i;
        C3776LyZ c3776LyZ = (C3776LyZ) r12;
        MAN man = this.A05;
        int i2 = this.A00;
        int i3 = this.A02;
        int i4 = this.A01;
        r11.A0K(MIF.class);
        csz.A0f(man);
        ArrayList arrayListA0z = 001.A0z();
        Integer num = 0Rv.A00;
        int iOrdinal = man.ordinal();
        if (iOrdinal == 0) {
            f = (i4 - i3) / 4.0f;
            f2 = f;
            i = i3;
        } else {
            if (iOrdinal != 1) {
                throw 18k.A1A();
            }
            f = 1.0f;
            i = 40;
            i3 = 96;
            f2 = 5.0f;
        }
        int i5 = 0;
        while (i5 < i2) {
            i5++;
            float fNextInt = A09.nextInt(5);
            int iRound = i5 == i2 ? Math.round(fNextInt * f2) + i : Math.round(fNextInt * f) + i3;
            MK3 mk3 = new MK3();
            mk3.A01 = num;
            mk3.A00 = iRound;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(mk3);
        }
        c3776LyZ.A00 = arrayListA0z;
    }

    public boolean A15() {
        return true;
    }

    public final Object[] getProps() {
        return new Object[]{0, this.A04, false, Integer.valueOf(this.A00), this.A05, this.A03, Integer.valueOf(this.A01), Integer.valueOf(this.A02)};
    }
}
