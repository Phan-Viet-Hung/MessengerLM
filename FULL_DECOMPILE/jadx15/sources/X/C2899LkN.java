package X;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LkN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2899LkN extends 1NX {
    public 1Rt A00;
    public EnumC4101MBv A01;
    public Integer A02;
    public boolean A03;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:41:0x0183  */
    /* JADX WARN: Code duplicated, block: B:44:0x0244  */
    public 1Jx render(2Gk r89) throws 0Up {
        1Rt r45;
        1Rt r56;
        1Rt r67;
        1Rt r34;
        1Rt r6;
        fcn ffI;
        TlD gZk;
        7HS r5;
        1Rt r7;
        1Rt r8;
        csz.A0q(r89, 0);
        r89.A09(1360278404, 0);
        try {
            Float fValueOf = Float.valueOf(0.0f);
            1PX r13 = Fv4.A0K(r89, fValueOf);
            r89.A09(1360278405, 0);
            1PX r9 = Fv4.A0K(r89, fValueOf);
            r89.A09(1360278406, 0);
            1PX r10 = Fv4.A0K(r89, fValueOf);
            r89.A09(1360278407, 0);
            2np r18 = C6564NMm.A00(r89, 169);
            r89.A09(1360278408, 0);
            2np r19 = C6564NMm.A00(r89, 168);
            r89.A09(1360278409, 0);
            2np r22 = C1655L8w.A00(r89, 0);
            r89.A09(1360278410, 0);
            long jA07 = AbstractC1604L6x.A07(r89, C6562NMk.A04(r89, 12), new Object[0]);
            r89.A09(1360278411, 0);
            boolean zA1X = Fv8.A1X(r89, C6562NMk.A04(r89, 11), new Object[0]);
            r89.A09(1360278412, 0);
            EnumC4101MBv enumC4101MBv = this.A01;
            2Vw.A00(r89, new C6533NLh(5, r9, r10, r18, r19, this, r13, r22, zA1X), new Object[]{enumC4101MBv});
            20X r1 = Fv3.A0R(r89);
            1Rt r11 = 2QL.A06(r1);
            2JS r12 = 2JS.A04;
            1Rt r14 = 2QL.A0R(r11, r12);
            int iOrdinal = enumC4101MBv.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        r34 = r14.A00(20Y.A0C(r1, 0.0f));
                        r45 = r14.A00(zA1X ? 5H5.A00(r10, r1) : 20Y.A0C(r1, 0.0f));
                        r7 = zA1X ? 5H5.A00(r9, r1) : 20Y.A0C(r1, 1.0f);
                    } else {
                        if (iOrdinal != 3) {
                            throw 18k.A1A();
                        }
                        r34 = r14.A00(20Y.A0C(r1, 0.0f));
                        r45 = r14.A00(zA1X ? 5H5.A00(r10, r1) : 20Y.A0C(r1, 0.0f));
                        r56 = r14.A00(20Y.A0C(r1, 0.0f));
                        r8 = zA1X ? 5H5.A00(r9, r1) : 20Y.A0C(r1, 1.0f);
                    }
                    r67 = r14.A00(r8);
                } else {
                    r34 = r14.A00(zA1X ? 5H5.A00(r10, r1) : 20Y.A0C(r1, 0.0f));
                    r45 = r14.A00(zA1X ? 5H5.A00(r9, r1) : 20Y.A0C(r1, 1.0f));
                    r7 = 20Y.A0C(r1, 0.0f);
                }
                r56 = r14.A00(r7);
                r8 = 20Y.A0C(r1, 0.0f);
                r67 = r14.A00(r8);
            } else {
                r45 = r14.A00(20Y.A0C(r1, 0.0f));
                r56 = r14.A00(20Y.A0C(r1, 0.0f));
                r67 = r14.A00(20Y.A0C(r1, 0.0f));
                r34 = r14;
            }
            2JR r83 = 2JR.A03;
            1Rt r78 = Fv5.A0W(this.A00, jA07);
            ArrayList arrayListA0z = 001.A0z();
            ArrayList arrayListA0z2 = 001.A0z();
            Integer num = this.A02;
            if (!AbstractC5346Mmq.A0P(r89, MGU.A0R)) {
                int iIntValue = num.intValue();
                if (iIntValue == 1) {
                    float fA04 = AbstractC1602L6v.A04(r89, AbstractC5346Mmq.A08(r89, MGW.A0Y));
                    r6 = 20Y.A0C(AbstractC5346Mmq.A0H(r89, Fv4.A0S(r1, jA07), MGY.A3c, null), 0.5f);
                    ffI = new FfI(r89, fA04, jA07);
                } else {
                    if (iIntValue != 0) {
                        throw 18k.A1A();
                    }
                    gZk = new GZk(AbstractC5346Mmq.A0A(r89, MGY.A2n), (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, (8f6) null, AbstractC5346Mmq.A0G(r89, 7HS.A1q, null), (1Jx) null, 2QL.A0R(Fv4.A0S(r1, jA07), r12), MC9.ICON, (CharSequence) null, (Object) null, "stopped", (Function1) null, 0, true, false, true, false, false);
                }
                arrayListA0z2.add(gZk);
                ArrayList arrayListA10 = Fv5.A10(new 2JV(r34, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), arrayListA0z);
                long jA08 = AbstractC5346Mmq.A08(r89, MGW.A0Y);
                1PW r15 = r89.A0D.A0E;
                AbstractC1604L6x.A0u(5H5.A02(r13, AbstractC5346Mmq.A0H(r89, Fv4.A0S(r1, jA07), MGY.A3c, null)), arrayListA10, new NNH(r89, AbstractC1601L6u.A00(r15, jA08), AbstractC1601L6u.A00(r15, AbstractC5346Mmq.A09(r89, MGX.A0c)), AbstractC5346Mmq.A02(r89, MGW.A0Z), jA07));
                ArrayList arrayListA11 = Fv5.A10(new 2JV(r45, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA10, false), arrayListA0z);
                if (this.A03) {
                    r5 = 7HS.A0t;
                } else {
                    r5 = 7HS.A0u;
                }
                8vz r110 = AbstractC5346Mmq.A0G(r89, r5, null);
                MC9 mc9 = MC9.ICON;
                ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
                MGY mgy = MGY.A2n;
                int iA06 = AbstractC5346Mmq.A06(r89, mgy, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                arrayListA11.add(new GZk(new PorterDuffColorFilter(iA06, mode), (Drawable) null, scaleType, (InterfaceC6733NTb) null, (8f6) null, r110, (1Jx) null, 2QL.A0R(Fv4.A0S(r1, jA07), r12), mc9, (CharSequence) null, (Object) null, "complete", (Function1) null, 0, true, false, true, false, false));
                ArrayList arrayListA12 = Fv5.A10(new 2JV(r56, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA11, false), arrayListA0z);
                Drawable drawableA0E = AbstractC5346Mmq.A0E(r89, 7HS.A1f, null);
                csz.A0n(drawableA0E);
                arrayListA12.add(new GZk(new PorterDuffColorFilter(AbstractC5346Mmq.A06(r89, mgy, null), mode), (Drawable) null, scaleType, (InterfaceC6733NTb) null, (8f6) null, new 8vz(drawableA0E), (1Jx) null, 2QL.A0R(Fv4.A0S(r1, jA07), r12), mc9, (CharSequence) null, (Object) null, "stopped", (Function1) null, 0, true, false, true, false, false));
                arrayListA0z.add(new 2JV(r67, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA12, false));
                return new 2IP(r78, (1S9) null, (1S9) null, (2JS) null, r12, r83, (5tT) null, (String) null, arrayListA0z, false);
            }
            r6 = AbstractC5346Mmq.A0H(r89, Fv4.A0S(r1, jA07), MGY.A3c, null);
            ffI = new fcn(r89, 14);
            gZk = new TlD(r6, ffI);
            arrayListA0z2.add(gZk);
            ArrayList arrayListA13 = Fv5.A10(new 2JV(r34, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false), arrayListA0z);
            long jA09 = AbstractC5346Mmq.A08(r89, MGW.A0Y);
            1PW r16 = r89.A0D.A0E;
            AbstractC1604L6x.A0u(5H5.A02(r13, AbstractC5346Mmq.A0H(r89, Fv4.A0S(r1, jA07), MGY.A3c, null)), arrayListA13, new NNH(r89, AbstractC1601L6u.A00(r16, jA09), AbstractC1601L6u.A00(r16, AbstractC5346Mmq.A09(r89, MGX.A0c)), AbstractC5346Mmq.A02(r89, MGW.A0Z), jA07));
            ArrayList arrayListA14 = Fv5.A10(new 2JV(r45, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA13, false), arrayListA0z);
            if (this.A03) {
                r5 = 7HS.A0t;
            } else {
                r5 = 7HS.A0u;
            }
            8vz r111 = AbstractC5346Mmq.A0G(r89, r5, null);
            MC9 mc10 = MC9.ICON;
            ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER_CROP;
            MGY mgy2 = MGY.A2n;
            int iA07 = AbstractC5346Mmq.A06(r89, mgy2, null);
            PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
            arrayListA14.add(new GZk(new PorterDuffColorFilter(iA07, mode2), (Drawable) null, scaleType2, (InterfaceC6733NTb) null, (8f6) null, r111, (1Jx) null, 2QL.A0R(Fv4.A0S(r1, jA07), r12), mc10, (CharSequence) null, (Object) null, "complete", (Function1) null, 0, true, false, true, false, false));
            ArrayList arrayListA15 = Fv5.A10(new 2JV(r56, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA14, false), arrayListA0z);
            Drawable drawableA0E2 = AbstractC5346Mmq.A0E(r89, 7HS.A1f, null);
            csz.A0n(drawableA0E2);
            arrayListA15.add(new GZk(new PorterDuffColorFilter(AbstractC5346Mmq.A06(r89, mgy2, null), mode2), (Drawable) null, scaleType2, (InterfaceC6733NTb) null, (8f6) null, new 8vz(drawableA0E2), (1Jx) null, 2QL.A0R(Fv4.A0S(r1, jA07), r12), mc10, (CharSequence) null, (Object) null, "stopped", (Function1) null, 0, true, false, true, false, false));
            arrayListA0z.add(new 2JV(r67, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA15, false));
            return new 2IP(r78, (1S9) null, (1S9) null, (2JS) null, r12, r83, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r89.A07();
            throw th;
        }
    }
}
