package X;

import android.content.Context;
import com.facebook.messaging.closefriendsfeed.components.CloseFriendsFeedGalleryCounterVisibilityState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LtR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3461LtR extends 1NX {
    public final Taw A00;
    public final C4680MZh A01;
    public final List A02;
    public final List A03;
    public final Function0 A04;
    public final boolean A05;
    public final float A06;
    public final float A07;
    public final MigColorScheme A08;
    public final Function1 A09;
    public final boolean A0A;
    public final boolean A0B;

    public C3461LtR(Taw taw, C4680MZh c4680MZh, MigColorScheme migColorScheme, List list, List list2, Function0 function0, Function1 function1, float f, float f2, boolean z, boolean z2, boolean z3) {
        csz.A0g(migColorScheme);
        csz.A0l(c4680MZh);
        this.A03 = list;
        this.A02 = list2;
        this.A07 = f;
        this.A08 = migColorScheme;
        this.A0A = z;
        this.A0B = z2;
        this.A09 = function1;
        this.A05 = z3;
        this.A01 = c4680MZh;
        this.A00 = taw;
        this.A06 = f2;
        this.A04 = function0;
        if (list.size() != list2.size()) {
            throw 001.A0N();
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0018  */
    public 1Jx render(2Gk r67) {
        boolean z;
        csz.A0q(r67, 0);
        List list = this.A03;
        int size = list.size();
        if (size > 1) {
            z = this.A0A;
        }
        r67.A09(-1271195561, 0);
        try {
            62i r31 = AbstractC1601L6u.A0b(r67);
            r67.A09(-1271195560, 0);
            1PS r2 = r67.A0D;
            Context context = r2.A0B;
            HG8 hg8 = (HG8) 2Gp.A00(r67, new Hib(r67, 114), new Object[]{context});
            r67.A07();
            r67.A09(-1271195559, 0);
            C4680MZh c4680MZh = this.A01;
            Taw taw = this.A00;
            r67.A09(-949813138, 0);
            try {
                Integer num = (Integer) 2nN.A00(r67, C6569NMr.A03(taw, c4680MZh, 55), new NIC(taw, (5Bx) null, c4680MZh, 16), new Object[]{c4680MZh, taw});
                r67.A07();
                r67.A07();
                Integer numA01 = num != null ? AbstractC4920Mdp.A01(this.A02, num.intValue()) : null;
                r67.A09(-1271195558, 0);
                2Vu r20 = Fv5.A0H(r67, C1629L7w.A03(numA01, 40));
                r67.A09(-1271195557, 0);
                C4282MJf c4282MJf = (C4282MJf) C1629L7w.A01(r67, r20, new Object[]{taw, r20.getValue()}, 43);
                r67.A07();
                r67.A09(-1271195556, 0);
                CloseFriendsFeedGalleryCounterVisibilityState closeFriendsFeedGalleryCounterVisibilityState = (CloseFriendsFeedGalleryCounterVisibilityState) C6566NMo.A05(r67, new Object[]{taw}, 141);
                r67.A07();
                r67.A09(-1271195555, 0);
                2nS.A00(r67, L8I.A0R(closeFriendsFeedGalleryCounterVisibilityState, null, 42), new Object[]{closeFriendsFeedGalleryCounterVisibilityState});
                r67.A07();
                r67.A09(-1271195554, 0);
                C6565NMn.A01(r67, closeFriendsFeedGalleryCounterVisibilityState, new Object[]{closeFriendsFeedGalleryCounterVisibilityState, Boolean.valueOf(z)}, 9, z);
                r67.A07();
                r67.A09(-1271195553, 0);
                2np r19 = Fv3.A0Q(r67, C1629L7w.A03(this, 41));
                r67.A09(-1271195552, 0);
                2np r36 = C6566NMo.A02(r67, 140);
                r67.A09(-752356648, 0);
                2np r34 = Fv3.A0Q(r67, C1629L7w.A03(numA01, 42));
                r67.A09(-752356647, 0);
                2np r18 = C6566NMo.A02(r67, 143);
                r67.A09(-752356646, 0);
                2np r38 = C6566NMo.A02(r67, 142);
                r67.A09(-752356645, 0);
                List list2 = this.A02;
                C6569NMr.A04(r67, r19, this, new Object[]{list2}, 53);
                r67.A07();
                r67.A09(-752356644, 0);
                Function1 function1A01 = C6616NOn.A01(r67, c4282MJf, this, 45);
                r67.A09(-752356643, 0);
                Function1 function1A0r = Fv4.A0r(r67, new L7L(2, this, closeFriendsFeedGalleryCounterVisibilityState, z));
                r67.A09(-752356642, 0);
                Function1 function1A0r2 = Fv4.A0r(r67, L8U.A00(function1A01, r20, this, r18, 13));
                r67.A09(-752356641, 0);
                Function1 function1A0r3 = Fv4.A0r(r67, new C6606NOd(3, function1A0r2, r34, this, r38, r18));
                r67.A09(-752356640, 0);
                Function1 function1A0r4 = Fv4.A0r(r67, new NNX(6, r36, function1A0r3, r38, this, r31, r34));
                csz.A0q(context, 1);
                PB6 pb6 = (PB6) 1FV.A01(context, 148410);
                r67.A09(-752356639, 0);
                2Vw.A00(r67, new L7R(0, r34, r19, r36, function1A01, r38, function1A0r3, r31, function1A0r4, r18, function1A0r, pb6, this), new Object[]{r31, pb6, taw, c4680MZh, function1A01, function1A0r, function1A0r3, function1A0r4});
                r67.A07();
                int iA04 = Fv7.A04(r20);
                int i = size - 1;
                if (iA04 > i) {
                    iA04 = i;
                }
                r67.A09(-752356617, 0);
                2Vw.A00(r67, new L7M(r18, r34, this, function1A0r4, 13), new Object[]{num, list2, taw, c4680MZh, function1A0r4});
                r67.A07();
                02y r3 = (02y) QJb.A13(list, iA04);
                String str = r3 != null ? (String) r3.first : null;
                20X r4 = 1Rt.A02;
                1Rt r56 = 2H1.A02(r4);
                ArrayList arrayListA0z = 001.A0z();
                Function1 function1 = this.A09;
                1Rt r110 = 2H1.A02(r4);
                ArrayList arrayListA0z2 = 001.A0z();
                1Rt r5 = 2QL.A07(2H1.A02(r4), this.A07);
                AU4 au4 = AU3.A00;
                1Rt r26 = Fv6.A0U(r5, Fv3.A03(this.A06));
                feg fegVar = new feg(0, r36, r31, this, function1A0r3);
                L7M l7m = new L7M(r36, r34, this, function1A0r4, 14);
                long jA07 = ANS.A07();
                04s r6 = r2.A03.A01;
                XTE xte = r6.A06;
                boolean z2 = r6.A0O;
                boolean z3 = r6.A0g;
                Integer num2 = 0Rv.A00;
                8ek r8 = Fv3.A0b(r2);
                8ek.A03(r8, (NSF) null, C4970Mee.A00, list, C6608NOf.A01(58), new NPU(str, this, 2));
                arrayListA0z2.add(new 8er((6C6) null, (6CF) null, hg8, (9S6) null, (2Cj) null, r26, (2rI) null, (5pK) null, 9Pv.A05(r2, xte, 0, -1, AbstractC1601L6u.A03(r2, 1, jA07), z2, z3), r8.A01, r31, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num2, (List) null, (Function0) null, l7m, fegVar, (1X4) null, true, true, true, true, false));
                if (z) {
                    MigColorScheme migColorScheme = this.A08;
                    csz.A0q(c4282MJf, 0);
                    csz.A0q(closeFriendsFeedGalleryCounterVisibilityState, 1);
                    csz.A0q(migColorScheme, 3);
                    GL0 gl0 = new GL0();
                    gl0.A01 = c4282MJf;
                    gl0.A02 = closeFriendsFeedGalleryCounterVisibilityState;
                    gl0.A00 = size;
                    gl0.A03 = migColorScheme;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z2.add(gl0);
                }
                if (size > 1 && this.A0B) {
                    csz.A0q(c4282MJf, 0);
                    C2668Lge c2668Lge = new C2668Lge();
                    c2668Lge.A01 = c4282MJf;
                    c2668Lge.A00 = size;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z2.add(c2668Lge);
                }
                Object objInvoke = function1.invoke(new 2IP(r110, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                if (objInvoke != null) {
                    arrayListA0z.add(objInvoke);
                }
                return new 2IP(r56, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            } catch (Throwable th) {
                r67.A07();
                throw th;
            }
        } catch (Throwable th2) {
            r67.A07();
            throw th2;
        }
    }
}
