package X;

import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Ls2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3374Ls2 extends 1NX {
    public MigColorScheme A00;
    public Function1 A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    private final 2IP A03(ady adyVar, 1i4 r14, 1js r15, 5Dq r16, String str, String str2, Function0 function0) {
        1S9 r3;
        8zP c1834LHb;
        if (this.A05) {
            MigColorScheme migColorScheme = this.A00;
            Integer num = 0Rv.A01;
            r3 = null;
            c1834LHb = new 8zP(ImageView.ScaleType.FIT_CENTER, r14, 1zw.A07, Fv4.A0S(1Rt.A02, 2J6.A0P()), r16, migColorScheme, num);
        } else {
            r3 = null;
            c1834LHb = new C1834LHb(adyVar, EnumC4248MHx.SIZE_24, EnumC4250MHz.OUTLINE, r15, null, false);
        }
        2JS r6 = 2JS.A04;
        2JR r7 = 2JR.A03;
        1Rt r2 = C6611NOi.A01(2Jv.A07(2H1.A0E(2H1.A09(1Rt.A02, 2J6.A0Q()), 2J6.A0N()), str), function0, 62);
        if (str2 != null) {
            r2 = 20Y.A0B(20Y.A0S(r2, str2));
        }
        return new 2IP(r2, r3, r3, r3, r6, r7, r3, r3, 18l.A0w(c1834LHb), false);
    }

    public 1Jx render(2Gk r34) {
        csz.A0q(r34, 0);
        2IP r15 = A03(ady.AL7, 1i4.A6y, 1js.A0X, 57F.A03, 2ZT.A0I(r34, 2132038395), "StatusComposerTextButton", C6559NMh.A02(this, 104));
        2IP r9 = A03(ady.AGJ, 1i4.A5N, 1js.A0Y, 2HT.A09, 2ZT.A0I(r34, 2132038391), "StatusComposerLocationButton", C6559NMh.A02(this, 100));
        2IP r8 = A03(ady.A8v, 1i4.A2t, 1js.A0Z, 57F.A0C, 2ZT.A0I(r34, 2132038392), null, C6559NMh.A02(this, 102));
        2IP r6 = A03(ady.AEK, 1i4.A4s, 1js.A0W, 2HT.A07, 2ZT.A0I(r34, 2132038393), "StatusComposerMusicButton", C6559NMh.A02(this, 103));
        2IP r5 = A03(ady.AG0, 1i4.A5H, 1js.A0b, 2HT.A0B, 2ZT.A0I(r34, 2132038394), "StatusComposerPhotoButton", C6559NMh.A02(this, 101));
        2IP r4 = this.A02 ? A03(ady.AB1, 1i4.A3n, 1js.A0V, 2HT.A0A, 2ZT.A0I(r34, 2132038390), "StatusComposerGifButton", C6559NMh.A02(this, 99)) : null;
        2IP r11 = this.A04 ? A03(ady.ADo, 1i4.A4h, 1js.A0a, 2HT.A0C, 2ZT.A0I(r34, 2132038494), "StatusComposerVoiceButton", C6559NMh.A02(this, 105)) : null;
        20X r7 = 1Rt.A02;
        1Rt r3 = 20Y.A0c(r7, true);
        boolean z = this.A05;
        1Rt r13 = 2H1.A0U(r3, Fv7.A0w(z ? 8.0f : 4.0f));
        long jA0Q = 2J6.A0Q();
        1Rt r14 = 2H1.A0A(2H1.A0C(r13, jA0Q), jA0Q);
        9A6 r10 = 9A6.A00();
        r10.setColor(z ? this.A00.BEe() : Fv5.A01(1js.A0M, r34.A0D));
        1PS r16 = r34.A0D;
        r10.setCornerRadius(r16.A0E.A03(24.0f));
        1Rt r17 = AbstractC5181MiQ.A00(4MF.A01(r16), z ? 5eT.A07 : 5eT.A02, r16, 20Y.A02(r10, r14), 24.0f);
        2JS r27 = 2JS.A04;
        2JR r28 = 2JR.A03;
        1Rz r1 = Fv3.A0a();
        1Rz r2 = AbstractC1601L6u.A0a(r15);
        r2.A00(r9);
        r2.A00(r8);
        if (this.A03) {
            r2.A00(r6);
        }
        r2.A00(r5);
        if (r4 != null) {
            r2.A00(r4);
        }
        return new 2IP(r7, (1S9) null, (1S9) null, (2JS) null, r27, r28, (5tT) null, (String) null, Fv3.A10(new 2JV(r17, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(r11, r2), false), r1), false);
    }
}
