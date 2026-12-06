package X;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Ljv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2871Ljv extends 1NX {
    public 1Rt A00;
    public C6035Mzj A01;
    public NR2 A02;
    public Function0 A03;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:45:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0149  */
    /* JADX WARN: Code duplicated, block: B:48:0x0198  */
    /* JADX WARN: Code duplicated, block: B:63:0x01de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x01df  */
    public 1Jx render(2Gk r35) throws 0Up {
        1Rt r14;
        1Rt r11;
        double d;
        float fA01;
        1Rt r0;
        Fqo fqoA03;
        1Rt r12;
        csz.A0q(r35, 0);
        NS1 ns1A00 = AbstractC5253Mkf.A00(r35);
        r35.A09(-1225201388, 0);
        try {
            C6035Mzj c6035Mzj = this.A01;
            C4441MPq c4441MPq = (C4441MPq) AbstractC5253Mkf.A02(r35, c6035Mzj);
            r35.A07();
            AbstractC4255MIe abstractC4255MIe = c4441MPq.A04;
            String str = c4441MPq.A06;
            int i = c4441MPq.A00;
            AbstractC4254MId abstractC4254MId = c4441MPq.A03;
            AbstractC4256MIf abstractC4256MIf = c4441MPq.A05;
            r35.A09(-1225201387, 0);
            Drawable drawableA07 = Fv6.A07(r35, L7M.A00(null, this, r35, abstractC4255MIe, 32), new Object[]{null, abstractC4255MIe});
            if (drawableA07 == null) {
                r11 = 1Rt.A02;
                r14 = r11;
            } else {
                r14 = 1Rt.A02;
                r11 = 20Y.A02(drawableA07, r14);
            }
            8f6 r24 = null;
            if (csz.areEqual(abstractC4254MId, M3T.A00)) {
                r0 = null;
            } else {
                if (!(abstractC4254MId instanceof M3S)) {
                    throw 18k.A1A();
                }
                M3S m3s = (M3S) abstractC4254MId;
                C5073MgV c5073MgV = new C5073MgV(Fv7.A0w(m3s.A00), Integer.valueOf(m3s.A01));
                if (csz.areEqual(abstractC4255MIe, M3V.A00)) {
                    fA01 = AbstractC1600L6t.A01(i);
                } else {
                    if (abstractC4255MIe instanceof M3U) {
                        fA01 = ((M3U) abstractC4255MIe).A00;
                    } else {
                        if (!csz.areEqual(abstractC4255MIe, M3W.A00)) {
                            throw 18k.A1A();
                        }
                        d = 0.0d;
                    }
                    r0 = Fv6.A0X(2QL.A00(MR9.A00(r35, c5073MgV, 4HX.A0R(d)), r14), 9221401712017801217L);
                }
                d = fA01;
                r0 = Fv6.A0X(2QL.A00(MR9.A00(r35, c5073MgV, 4HX.A0R(d)), r14), 9221401712017801217L);
            }
            1Rt r1 = r11.A00(r0);
            long jA04 = Fv3.A04(i);
            1Rt r13 = r1.A00(Fv4.A0S(r14, jA04));
            r35.A09(-1225201386, 0);
            Drawable drawableA02 = AbstractC5189MiZ.A02(r35, L7G.A03(c4441MPq, 132), new Object[]{c6035Mzj, ns1A00});
            r35.A07();
            csz.A0q(abstractC4255MIe, 1);
            if (abstractC4255MIe instanceof M3V) {
                r24 = 8f6.A06;
            } else if (abstractC4255MIe instanceof M3U) {
                r24 = 8f6.A00(AbstractC1602L6v.A03(r35, ((M3U) abstractC4255MIe).A00));
            } else if (!(abstractC4255MIe instanceof M3W)) {
                throw 18k.A1A();
            }
            boolean z = abstractC4256MIf instanceof M3X;
            Function0 function0 = this.A03;
            1Rt r2 = function0 == null ? this.A00 : r14;
            if (!z) {
                r13 = r13.A00(r2);
            }
            NR2 nr2 = this.A02;
            if (nr2 instanceof N03) {
                fqoA03 = 8f3.A03(((N03) nr2).A00, (java.util.Map) null);
            } else {
                if (!(nr2 instanceof N02)) {
                    throw 18k.A1A();
                }
                Bitmap bitmap = ((N02) nr2).A00;
                8f4 r9 = 8f3.A04;
                csz.A0q(bitmap, 0);
                fqoA03 = new 8vy(bitmap);
            }
            2JV tlG = new TlG((ColorFilter) null, (Drawable) null, drawableA02, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, r24, fqoA03, (5Tr) null, r13, str, 0, false, true, false, false);
            boolean z2 = abstractC4254MId instanceof M3S;
            if (function0 == null || !z2) {
                if (function0 == null) {
                    r12 = this.A00;
                }
                csz.A0q(abstractC4256MIf, 2);
                csz.A0h(r12);
                if (!abstractC4256MIf.equals(M3Y.A00)) {
                    if (z) {
                        throw 18k.A1A();
                    }
                    M3X m3x = (M3X) abstractC4256MIf;
                    long jA06 = Fv5.A06(r35.Fzs(jA04) + (m3x.A00 * 2));
                    2JS r15 = 2JS.A04;
                    2JR r17 = 2JR.A03;
                    1Rt r16 = 2QL.A0Q(20Y.A02(m3x.A01, Fv4.A0S(r12, jA06)), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
                    ArrayList arrayListA0z = 001.A0z();
                    arrayListA0z.add(Fv7.A0c(tlG, 2QL.A06(r14), 2IW.A00(r35.A0D)));
                    tlG = new 2JV(r16, (1S9) null, (1S9) null, (1S9) null, r15, r15, r17, (5tT) null, (String) null, arrayListA0z, false);
                }
                if (function0 != null) {
                    return AbstractC1600L6t.A0c(tlG, this.A00, c4441MPq.A02, C1612L7f.A03(this, 53), null);
                }
                return tlG;
            }
            tlG = new 2JV(r14, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(tlG), false);
            r12 = r14;
            csz.A0q(abstractC4256MIf, 2);
            csz.A0h(r12);
            if (!abstractC4256MIf.equals(M3Y.A00)) {
                if (z) {
                    throw 18k.A1A();
                }
                M3X m3x2 = (M3X) abstractC4256MIf;
                long jA07 = Fv5.A06(r35.Fzs(jA04) + (m3x2.A00 * 2));
                2JS r18 = 2JS.A04;
                2JR r19 = 2JR.A03;
                1Rt r110 = 2QL.A0Q(20Y.A02(m3x2.A01, Fv4.A0S(r12, jA07)), (1S9) null, (Float) null, ANR.A0i(), (Float) null);
                ArrayList arrayListA0z2 = 001.A0z();
                arrayListA0z2.add(Fv7.A0c(tlG, 2QL.A06(r14), 2IW.A00(r35.A0D)));
                tlG = new 2JV(r110, (1S9) null, (1S9) null, (1S9) null, r18, r18, r19, (5tT) null, (String) null, arrayListA0z2, false);
            }
            if (function0 != null) {
                return AbstractC1600L6t.A0c(tlG, this.A00, c4441MPq.A02, C1612L7f.A03(this, 53), null);
            }
            return tlG;
        } catch (Throwable th) {
            r35.A07();
            throw th;
        }
    }
}
