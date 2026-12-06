package X;

import app.hushmessenger.extension.TonePalette;
import java.util.BitSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LGi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1816LGi extends LH3 {
    public C5077MgZ A00;
    public EnumC4149MDs A01;
    public C4564MUp A02;
    public 5nA A03;
    public CharSequence A04;
    public CharSequence A05;
    public Integer A06;
    public Integer A07;
    public boolean A08;
    public boolean A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:29:0x00ce  */
    @Override // X.LH3
    public 3DF A0C(C4439MPo c4439MPo) throws 0Up {
        EnumC4150MDt enumC4150MDt;
        MCB mcb;
        boolean z;
        csz.A0q(c4439MPo, 0);
        1PS r4 = super.A02;
        C3703LxN c3703LxN = new C3703LxN();
        C2592LfP c2592LfP = new C2592LfP(c3703LxN, r4, 0);
        c2592LfP.A03 = new String[]{"checkable", "context", "enabled", "iconName", "iconSize", "isActive", "marginBottomPx", "marginEndPx", "marginStartPx", "marginTopPx", "overrides", "parentContentType", "type"};
        BitSet bitSetA0y = Fv3.A0y(13);
        c2592LfP.A02 = bitSetA0y;
        c2592LfP.A00 = c3703LxN;
        c2592LfP.A01 = r4;
        bitSetA0y.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3703LxN.A08 = c4439MPo;
        bitSetA0y.set(1);
        Integer num = this.A06;
        if (num == null) {
            throw 001.A0Q("Required value was null.");
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                enumC4150MDt = this.A09 ? EnumC4150MDt.A06 : EnumC4150MDt.A09;
            } else {
                if (iIntValue != 2) {
                    throw 18k.A1A();
                }
                enumC4150MDt = this.A09 ? EnumC4150MDt.A05 : EnumC4150MDt.A08;
            }
        } else if (this.A09) {
            enumC4150MDt = this.A07 == 0Rv.A01 ? EnumC4150MDt.A03 : EnumC4150MDt.A02;
        } else {
            enumC4150MDt = EnumC4150MDt.A07;
        }
        c2592LfP.A00.A06 = enumC4150MDt;
        c2592LfP.A02.set(12);
        int iIntValue2 = num.intValue();
        if (iIntValue2 == 0) {
            mcb = MCB.ON_SURFACE;
        } else if (iIntValue2 == 1) {
            mcb = MCB.ON_MEDIA;
        } else {
            if (iIntValue2 != 2) {
                throw 18k.A1A();
            }
            mcb = MCB.ON_COLOR;
        }
        C3703LxN c3703LxN2 = c2592LfP.A00;
        c3703LxN2.A09 = mcb;
        BitSet bitSet = c2592LfP.A02;
        bitSet.set(11);
        C5077MgZ c5077MgZ = this.A00;
        if (c5077MgZ == null) {
            throw 001.A0Q("Required value was null.");
        }
        c3703LxN2.A04 = c5077MgZ;
        bitSet.set(3);
        EnumC4149MDs enumC4149MDs = this.A01;
        if (enumC4149MDs == null) {
            throw 001.A0Q("Required value was null.");
        }
        c3703LxN2.A05 = enumC4149MDs;
        bitSet.set(4);
        boolean z2 = this.A09;
        c3703LxN2.A0E = z2;
        bitSet.set(5);
        c3703LxN2.A0A = this.A03;
        c3703LxN2.A07 = this.A02;
        bitSet.set(10);
        c3703LxN2.A0B = z2 ? this.A04 : this.A05;
        CharSequence charSequence = this.A04;
        if (charSequence != null) {
            z = charSequence.equals(this.A05);
        }
        C3703LxN c3703LxN3 = c2592LfP.A00;
        c3703LxN3.A0C = z;
        BitSet bitSet2 = c2592LfP.A02;
        bitSet2.set(0);
        c3703LxN3.A03 = this.A0D;
        bitSet2.set(9);
        c3703LxN3.A00 = this.A0A;
        bitSet2.set(6);
        c3703LxN3.A02 = this.A0C;
        bitSet2.set(8);
        c3703LxN3.A01 = this.A0B;
        bitSet2.set(7);
        c3703LxN3.A0D = this.A08;
        bitSet2.set(2);
        return c2592LfP;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // X.LH3
    public void A0M(2J8 r2, int i) {
        switch (4HW.A03(r2)) {
            case TonePalette.NEUTRAL /* 1 */:
                this.A0D = i;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            default:
                super.A0M(r2, i);
                break;
            case 3:
                this.A0A = i;
                break;
            case 4:
                this.A0C = i;
                break;
            case 5:
                this.A0B = i;
                break;
            case 6:
                this.A0C = i;
                this.A0B = i;
                break;
            case 7:
                this.A0D = i;
                this.A0A = i;
                break;
            case 8:
                this.A0D = i;
                this.A0A = i;
                this.A0C = i;
                this.A0B = i;
                break;
        }
    }
}
