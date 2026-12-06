package X;

import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LGy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1832LGy extends LH3 implements NU0 {
    public C5077MgZ A00;
    public C5033Mfk A01;
    public MDy A02;
    public MEC A03;
    public EnumC4139MDi A04;
    public EnumC4137MDg A05;
    public 5nA A06;
    public CharSequence A07;
    public CharSequence A08;
    public String A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        csz.A0q(c4439MPo, 0);
        1PS r5 = super.A02;
        C3702LxM c3702LxM = new C3702LxM();
        C2588LfL c2588LfL = new C2588LfL(c3702LxM, r5, 0);
        c2588LfL.A03 = new String[]{"context", "enabled", "fdsOverrides", "invertStyles", "isActive", "size", "style", "widthMode"};
        BitSet bitSetA0y = Fv3.A0y(8);
        c2588LfL.A02 = bitSetA0y;
        c2588LfL.A00 = c3702LxM;
        c2588LfL.A01 = r5;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3702LxM.A05 = c4439MPo;
        bitSetA0y.set(0);
        c3702LxM.A00 = this.A00;
        boolean z = this.A0D;
        c3702LxM.A09 = z ? this.A09 : this.A0A;
        c3702LxM.A0C = z;
        bitSetA0y.set(4);
        c3702LxM.A04 = this.A05;
        bitSetA0y.set(6);
        c3702LxM.A03 = this.A04;
        bitSetA0y.set(7);
        c3702LxM.A02 = this.A02;
        bitSetA0y.set(5);
        c3702LxM.A0A = this.A0B;
        bitSetA0y.set(1);
        c3702LxM.A06 = this.A06;
        c3702LxM.A0B = this.A0C;
        bitSetA0y.set(3);
        c3702LxM.A01 = this.A01;
        bitSetA0y.set(2);
        CharSequence charSequence = this.A07;
        if (charSequence == null) {
            charSequence = this.A09;
        }
        c3702LxM.A07 = charSequence;
        CharSequence charSequence2 = this.A08;
        if (charSequence2 == null) {
            charSequence2 = this.A0A;
        }
        c3702LxM.A08 = charSequence2;
        return c2588LfL;
    }

    @Override // X.NU0
    public MEC DAZ() {
        return this.A03;
    }

    @Override // X.NU0
    public EnumC4139MDi DYn() {
        return this.A04;
    }
}
