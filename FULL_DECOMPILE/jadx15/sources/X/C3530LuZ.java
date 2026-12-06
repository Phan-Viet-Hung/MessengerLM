package X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.presence.status.data.model.StatusAudioAssetStatus;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LuZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3530LuZ extends 1NX {
    public static final CallerContext A06 = CallerContext.A0A("StatusBubbleAudioElementComponent");
    public final StatusElementModel$StatusAudioElementModel A00;
    public final Function0 A01;
    public final float A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    public C3530LuZ(StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel, Function0 function0, float f, boolean z, boolean z2, boolean z3) {
        csz.A0n(statusElementModel$StatusAudioElementModel);
        this.A00 = statusElementModel$StatusAudioElementModel;
        this.A02 = f;
        this.A05 = z;
        this.A04 = z2;
        this.A03 = z3;
        this.A01 = function0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r35) throws 0Up {
        int i;
        C1834LHb c1834LHb;
        csz.A0q(r35, 0);
        boolean z = this.A03;
        ME8 me8 = z ? ME8.COMPACT : ME8.BUBBLE;
        r35.A09(142940697, 0);
        try {
            StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel = this.A00;
            List listA15 = Fv6.A15(r35, C6559NMh.A02(this, 50), new Object[]{statusElementModel$StatusAudioElementModel.A05});
            boolean z2 = this.A05;
            ady adyVar = z2 ? ady.AFg : ady.AGT;
            EnumC4148MDr enumC4148MDr = AbstractC1600L6t.A0y() == 0ry.A09 ? EnumC4148MDr.A03 : EnumC4148MDr.A02;
            StatusAudioAssetStatus statusAudioAssetStatus = statusElementModel$StatusAudioElementModel.A00;
            MS0 ms0 = MS0.$redex_init_class;
            int iOrdinal = statusAudioAssetStatus.ordinal();
            if (iOrdinal == 3) {
                i = 2132038516;
            } else if (iOrdinal == 1) {
                i = 2132038510;
            } else {
                if (iOrdinal != 0 && iOrdinal != 2) {
                    throw 18k.A1A();
                }
                i = 2132038493;
            }
            String strA0I = 2ZT.A0I(r35, i);
            2JS r11 = 2JS.A04;
            1S9 r14 = Fv5.A0r();
            20X r5 = 1Rt.A02;
            1Rt r7 = 20Y.A0S(r5, "StatusBubbleAudioElement");
            if (z) {
                strA0I = 2ZT.A0I(r35, 2132038493);
            } else if (this.A01 != null) {
                strA0I = null;
            }
            1Rt r13 = 2Jv.A07(r7, strA0I);
            ArrayList arrayListA0z = 001.A0z();
            if (z) {
                c1834LHb = new C1834LHb(ady.ADo, EnumC4248MHx.SIZE_12, EnumC4250MHz.FILLED, 1js.A1e, null, false);
            } else if (this.A01 != null) {
                2JR r21 = 2JR.A03;
                ArrayList arrayListA0z2 = 001.A0z();
                arrayListA0z2.add(new LHe(adyVar, EnumC4250MHz.FILLED, enumC4148MDr, EnumC4125MCu.A02, (C1836LHj) C1836LHj.A00.A0F(null, 20Y.A0O(r5, Fv7.A0w(AbstractC1600L6t.A00(48.0f, enumC4148MDr.pressedStateSize)))), C6611NOi.A00(this, 2ZT.A0I(r35, z2 ? 2132038505 : 2132038506), 17), 0Rv.A00, false));
                if (this.A04) {
                    C1821LGn c1821LGnA0G = AbstractC5347Mmr.A0G(r35.A0D);
                    c1821LGnA0G.A01 = EnumC4155MDz.A03;
                    c1821LGnA0G.A02 = false;
                    c1821LGnA0G.A0O(2ZX.A02);
                    c1821LGnA0G.AAd(r11);
                    LH3.A09(A06, c1821LGnA0G, arrayListA0z2);
                }
                c1834LHb = new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, r11, r21, (5tT) null, (String) null, arrayListA0z2, false);
            } else {
                c1834LHb = new C1834LHb(adyVar, enumC4148MDr.iconSize, EnumC4250MHz.FILLED, 1js.A0f, null, false);
            }
            arrayListA0z.add(c1834LHb);
            1js r29 = 1js.A1e;
            arrayListA0z.add(new C3587LvU(r29, z ? r29 : 1js.A0l, me8, listA15, this.A02));
            return new 2JV(r13, r14, (1S9) null, (1S9) null, (2JS) null, r11, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r35.A07();
            throw th;
        }
    }
}
