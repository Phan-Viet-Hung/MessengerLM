package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.L7a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1607L7a extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final boolean A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1607L7a(65P r2, C3613Lvu c3613Lvu, C4825McH c4825McH, String str, boolean z) {
        super(0);
        this.$t = 5;
        this.A04 = false;
        this.A02 = c3613Lvu;
        this.A05 = z;
        this.A01 = r2;
        this.A00 = c4825McH;
        this.A03 = str;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    public /* bridge */ /* synthetic */ Object invoke() {
        String str;
        PlayerOrigin playerOrigin;
        Aju ajuA0A;
        int i;
        Object obj;
        String str2;
        Object obj2;
        long jA0G;
        long jA0G2;
        switch (this.$t) {
            case 0:
                if (this.A05 && (str = this.A03) != null && (playerOrigin = (PlayerOrigin) this.A01) != null) {
                    if (!this.A04 && (ajuA0A = ((AaG) this.A02).A0A(playerOrigin, str)) != null) {
                        ajuA0A.A1J(7tW.A0j);
                    }
                    RCB rcb = (RCB) this.A00;
                    synchronized (rcb) {
                        if (rcb.A02) {
                            rcb.A02 = false;
                            if (rcb.A01) {
                                RpM rpM = rcb.A00;
                                synchronized (rpM) {
                                    int i2 = rpM.A00 - 1;
                                    if (i2 < 0) {
                                        i2 = 0;
                                    }
                                    rpM.A00 = i2;
                                    RpM.A02(rpM);
                                }
                            }
                        }
                        rcb.A01 = false;
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                RCB rcb2 = (RCB) this.A00;
                synchronized (rcb2) {
                    if (!rcb2.A01) {
                        rcb2.A01 = true;
                        if (rcb2.A02) {
                            RpM rpM2 = rcb2.A00;
                            synchronized (rpM2) {
                                rpM2.A00++;
                                RpM.A02(rpM2);
                            }
                        }
                    }
                }
                return Fv3.A0K(new C1607L7a(rcb2, (PlayerOrigin) this.A01, (AaG) this.A02, this.A03, 0, this.A05, this.A04));
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (!this.A05 || !this.A04 || (str2 = this.A03) == null || (obj2 = this.A00) == null) {
                    i = 75;
                    obj = this.A01;
                } else {
                    S5Q s5q = (S5Q) this.A01;
                    Object obj3 = this.A02;
                    SWw sWw = new SWw(obj2, obj3, str2, 5);
                    SWw sWw2 = new SWw(obj2, obj3, str2, 6);
                    s5q.A09 = sWw;
                    s5q.A0A = sWw2;
                    i = 76;
                    obj = s5q;
                }
                return Fv3.A0K(new SXl(obj, i));
            case 3:
                Function1 function1 = (Function1) this.A01;
                B7j b7j = (B7j) this.A02;
                String str3 = this.A03;
                boolean z = this.A04;
                List list = (List) this.A00;
                ArrayList arrayListA02 = 39B.A02(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayListA02.add(((Bwj) it.next()).A00);
                }
                function1.invoke(b7j.Af0(str3, arrayListA02, z, this.A05));
                break;
            case 4:
                return Fv3.A0K(this.A05 ? new QJN(86) : new Vbj(this.A01, this.A02, this.A00, this.A03, 1, this.A04));
            default:
                long jA09 = 2J6.A09();
                2JS r33 = 2JS.A04;
                20X r3 = 1Rt.A02;
                if (this.A04) {
                    jA0G = 2J6.A0G();
                } else {
                    C5167Mi6 c5167Mi6 = ((C3613Lvu) this.A02).A01;
                    if (c5167Mi6.A02 || !c5167Mi6.A03) {
                        jA0G = jA09;
                    } else {
                        jA0G = 2J6.A0G();
                    }
                }
                if (this.A05) {
                    jA0G2 = 2J6.A0G();
                } else {
                    C5167Mi6 c5167Mi7 = ((C3613Lvu) this.A02).A01;
                    if (c5167Mi7.A02 || !c5167Mi7.A03) {
                        jA0G2 = jA09;
                    } else {
                        jA0G2 = 2J6.A0G();
                    }
                }
                1Rt r28 = 2H1.A0s(r3, AbstractC5346Mmq.A0K((65P) this.A01, MGX.A22), 1S9.A06(jA0G), 1S9.A06(jA0G2));
                1S9 r29 = 1S9.A06(jA09);
                C4825McH c4825McH = (C4825McH) this.A00;
                String str4 = this.A03;
                C3613Lvu c3613Lvu = (C3613Lvu) this.A02;
                ArrayList arrayListA0z = 001.A0z();
                AbstractC1601L6u.A1R(Fv7.A0V(r3), 9uC.A00(c4825McH.A04, c4825McH.A06), null, arrayListA0z);
                C5167Mi6 c5167Mi8 = c3613Lvu.A01;
                MGV mgv = (!c5167Mi8.A02 && c5167Mi8.A03) ? MGV.A1V : MGV.A0f;
                arrayListA0z.add(new C3489Ltt(null, null, null, 1QN.A07, null, 1RT.A03, MGY.A2d, mgv, GqK.A00, str4, null, null, null, null, null, 1, 0, 0, false, false, false, false));
                return new 2JV(r28, r29, (1S9) null, (1S9) null, (2JS) null, r33, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1607L7a(RCB rcb, PlayerOrigin playerOrigin, AaG aaG, String str, int i, boolean z, boolean z2) {
        super(0);
        this.$t = i;
        if (i != 0) {
            this.A00 = rcb;
            this.A05 = z;
            this.A03 = str;
            this.A01 = playerOrigin;
            this.A04 = z2;
            this.A02 = aaG;
        } else {
            this.A05 = z;
            this.A03 = str;
            this.A01 = playerOrigin;
            this.A04 = z2;
            this.A02 = aaG;
            this.A00 = rcb;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C1607L7a(Object obj, Object obj2, Object obj3, String str, int i, boolean z, boolean z2) {
        super(0);
        this.$t = i;
        this.A05 = z;
        this.A04 = z2;
        this.A01 = obj3;
        this.A02 = obj2;
        this.A03 = str;
        this.A00 = obj;
    }
}
