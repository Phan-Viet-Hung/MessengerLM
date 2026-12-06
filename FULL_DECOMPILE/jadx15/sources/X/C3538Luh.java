package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Path;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Luh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3538Luh extends 1NX {
    public static final Fuk A07 = Dhh.A0z(true);
    public int A00;
    public C4335MLg A01;
    public QkK A02;
    public MigColorScheme A03;
    public String A04;
    public Function0 A05;
    public boolean A06;

    public static final void A03(2Gk r17, 1PX r18, 1PX r19, 1PX r20, 1PX r21, 1PX r22, 1PX r23, 1PX r24, 1PX r25, 1PX r26, 2np r27, MC0 mc0, C3538Luh c3538Luh, int i, int i2, boolean z) {
        Animator animatorA07 = AbstractC1601L6u.A07(r27);
        if (animatorA07 == null || !animatorA07.isRunning()) {
            c3538Luh.A05.invoke();
            if (z) {
                c3538Luh.A01.A04.invoke(mc0);
                return;
            }
            RDn rDnA00 = RJy.A00(AbstractC1603L6w.A04(r17), i2, i % 2 == 0);
            float fA05 = AbstractC1602L6v.A05(r18);
            float fA06 = AbstractC1602L6v.A05(r19);
            float fA07 = AbstractC1602L6v.A05(r20);
            float fA08 = AbstractC1602L6v.A05(r21);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(rDnA00.A04);
            AbstractC1601L6u.A1B(valueAnimatorOfFloat);
            valueAnimatorOfFloat.addUpdateListener(new RsU(r22, r23, r24, r25, r26, r18, r19, r20, r21, rDnA00, fA05, fA06, fA07, fA08));
            valueAnimatorOfFloat.addListener(new C1675L9r(c3538Luh, mc0, 4));
            0Hq.A00(valueAnimatorOfFloat);
            r27.A03(valueAnimatorOfFloat);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r56) throws 0Up {
        int i;
        csz.A0q(r56, 0);
        3su r39 = 3su.A00;
        C4335MLg c4335MLg = this.A01;
        MC0 mc0 = c4335MLg.A00;
        int iA07 = 7Br.A07(mc0, 0);
        if (iA07 == 0) {
            i = 0;
        } else if (iA07 == 1 || iA07 == 2 || iA07 == 3) {
            i = 1;
        } else {
            if (iA07 != 4) {
                throw 18k.A1A();
            }
            i = 2;
        }
        r56.A09(-1658231026, 0);
        try {
            Fuk fuk = c4335MLg.A05;
            if (fuk == null) {
                fuk = A07;
            }
            Boolean bool = (Boolean) 4a9.A01(r56, fuk);
            boolean zBooleanValue = bool.booleanValue();
            r56.A07();
            r56.A09(-1658231025, 0);
            C4664MYm c4664MYm = (C4664MYm) L75.A02(r56, new Object[0], 7);
            r56.A07();
            r56.A09(-1658231024, 0);
            Function0 function0A11 = Fv3.A11(r56, C6569NMr.A03(c4664MYm, this, 80));
            r56.A09(-1658231023, 0);
            Function0 function0A12 = Fv3.A11(r56, C6569NMr.A03(function0A11, this, 83));
            r56.A09(-1658231022, 0);
            Function0 function0A13 = Fv3.A11(r56, C1629L7w.A03(this, 91));
            r56.A09(-1658231021, 0);
            Function1 function1A0r = Fv4.A0r(r56, L89.A00(c4664MYm, function0A13, function0A12, 34));
            r56.A09(-1658231020, 0);
            2Vw.A00(r56, new C1643L8k(4, c4664MYm, this, mc0, zBooleanValue), new Object[]{bool, Boolean.valueOf(c4335MLg.A07), mc0});
            r56.A07();
            r56.A09(-1658231019, 0);
            int i2 = this.A00;
            Integer numValueOf = Integer.valueOf(i2);
            int iA03 = Fv8.A03(r56, C6569NMr.A03(r56, this, 84), new Object[]{numValueOf});
            r56.A09(-1658231018, 0);
            Integer numValueOf2 = Integer.valueOf(iA03);
            Path path = (Path) NMB.A00(r56, new Object[]{numValueOf2}, iA03, 7);
            r56.A07();
            r56.A09(-1658231017, 0);
            QkK qkK = this.A02;
            MigColorScheme migColorScheme = this.A03;
            1Jx r17 = Fv9.A0L(r56, new NMI(iA03, 10, r56, this), new Object[]{qkK, numValueOf2, migColorScheme});
            r56.A09(134445825, 0);
            1Jx r18 = Fv9.A0L(r56, new NMI(iA03, 9, r56, this), new Object[]{qkK, numValueOf2, migColorScheme});
            r56.A09(134445826, 0);
            boolean zA1X = Fv8.A1X(r56, C1629L7w.A03(r56, 90), new Object[0]);
            r56.A09(134445827, 0);
            Integer numValueOf3 = Integer.valueOf(i);
            1PX r20 = (1PX) L75.A02(r56, new Object[]{numValueOf3}, 13);
            r56.A07();
            r56.A09(134445828, 0);
            1PX r21 = (1PX) L75.A02(r56, new Object[]{numValueOf3}, 14);
            r56.A07();
            r56.A09(134445829, 0);
            1PX r22 = (1PX) L75.A02(r56, new Object[]{numValueOf3}, 11);
            r56.A07();
            r56.A09(134445830, 0);
            1PX r23 = (1PX) L75.A02(r56, new Object[]{numValueOf3}, 12);
            r56.A07();
            r56.A09(134445831, 0);
            1PX r24 = (1PX) L75.A02(r56, new Object[]{numValueOf3}, 6);
            r56.A07();
            r56.A09(134445832, 0);
            1PX r29 = (1PX) L75.A02(r56, new Object[0], 9);
            r56.A07();
            boolean z = this.A06;
            MLO mloA00 = AbstractC5014MfN.A00(1, i2, z, true);
            r56.A09(134445833, 0);
            1PX r25 = (1PX) C1629L7w.A01(r56, mloA00, new Object[]{numValueOf3}, 88);
            r56.A07();
            r56.A09(134445834, 0);
            1PX r26 = (1PX) C1629L7w.A01(r56, mloA00, new Object[]{numValueOf3}, 89);
            r56.A07();
            r56.A09(134445856, 0);
            1PX r27 = (1PX) 2Gp.A00(r56, C6569NMr.A03(mloA00, r56, 81), new Object[]{numValueOf3});
            r56.A07();
            r56.A09(134445857, 0);
            1PX r28 = (1PX) 2Gp.A00(r56, C6569NMr.A03(mloA00, r56, 82), new Object[]{numValueOf3});
            r56.A07();
            r56.A09(134445858, 0);
            2np r7 = L75.A00(r56, 10);
            r56.A09(134445859, 0);
            2np r51 = L75.A00(r56, 8);
            r56.A09(134445860, 0);
            2Vw.A00(r56, new NM1(r39, r56, r20, r21, r22, r23, r24, r29, r25, r26, r27, r28, r51, mc0, mloA00, zA1X), new Object[]{mc0, Boolean.valueOf(z), numValueOf});
            r56.A07();
            r56.A09(134445861, 0);
            C1629L7w.A04(r56, r7, new Object[]{mc0}, 87);
            1Rt r4 = Fv7.A0X(Fv3.A0R(r56), i2);
            return new 2IM(2QR.A03(20Y.A0c(r4, false), function1A0r), (2JS) null, (2JR) null, new NOD(path, r17, r18, r56, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r7, r4, mc0, this, function0A11, i, iA03, zA1X));
        } catch (Throwable th) {
            r56.A07();
            throw th;
        }
    }
}
