package X;

import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lvq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3609Lvq extends 1NX {
    public static final long A05;
    public static final long A06;
    public static final long A07;
    public static final long A08;
    public static final long A09;
    public static final long A0A;
    public static final long A0B;
    public static final long A0C;
    public static final long A0D;
    public static final long A0E;
    public C6403NEb A00;
    public N6L A01;
    public String A02;
    public Function0 A03;
    public Function1 A04;

    static {
        long jA0E = 2J6.A0E();
        A05 = jA0E;
        A07 = jA0E;
        A09 = 2J6.A0H();
        A08 = 2J6.A0L();
        long jA09 = 2J6.A09();
        A06 = jA09;
        A0D = jA09;
        A0E = jA0E;
        A0B = 2J6.A0G();
        A0A = 2J6.A0d(240);
        A0C = 2J6.A0d(250);
    }

    public static final 2JV A03(PorterDuffColorFilter porterDuffColorFilter, Drawable drawable, Drawable drawable2, 1Rt r50, C3609Lvq c3609Lvq, MGY mgy, float f, boolean z) {
        2JS r45 = 2JS.A04;
        2JR r46 = 2JR.A06;
        ArrayList arrayListA0z = 001.A0z();
        20X r2 = 1Rt.A02;
        1Rt r0 = Fv7.A0X(r2, f);
        Float fA0i = ANR.A0i();
        1Rt r33 = 2QL.A0Q(r0, (1S9) null, (Float) null, fA0i, (Float) null);
        N6L n6l = c3609Lvq.A01;
        Fqo fqoA04 = 8f3.A04(n6l.A0H, (java.util.Map) null);
        MC9 mc9 = MC9.PROFILE_PIC;
        8f6 r30 = 8f6.A05;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        String str = c3609Lvq.A02;
        arrayListA0z.add(new GZk((ColorFilter) null, drawable, scaleType, (InterfaceC6733NTb) null, r30, fqoA04, (1Jx) null, r33, mc9, (CharSequence) null, (Object) null, str, (Function1) null, 0, z, false, true, false, false));
        String str2 = n6l.A0O;
        arrayListA0z.add(new C3489Ltt(TextUtils.TruncateAt.END, null, 2QL.A0Q(Fv6.A0V(r2, A0D), (1S9) null, (Float) null, 7Bs.A0d(), (Float) null), 1QN.A07, null, 1RT.A03, mgy, MGV.A09, GqK.A00, str2, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        if (drawable2 != null) {
            arrayListA0z.add(new GZk(porterDuffColorFilter, (Drawable) null, ImageView.ScaleType.CENTER_CROP, (InterfaceC6733NTb) null, (8f6) null, new 8vz(drawable2), (1Jx) null, 2QL.A0Q(2H1.A0I(Fv4.A0S(r2, A0E), Fv6.A0u(3)), (1S9) null, (Float) null, fA0i, (Float) null), MC9.ICON, (CharSequence) null, (Object) null, str, (Function1) null, 0, z, false, true, false, false));
        }
        return new 2JV(r50, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r45, r46, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final 2JV A04(PorterDuffColorFilter porterDuffColorFilter, Drawable drawable, C3609Lvq c3609Lvq, String str, boolean z) {
        2JS r49 = 2JS.A04;
        20X r5 = 1Rt.A02;
        long jA06 = 2J6.A06();
        1Rt r44 = 2H1.A0N(r5, 1S9.A06(jA06));
        ArrayList arrayListA0z = 001.A0z();
        1Rt r32 = Fv4.A0S(r5, A0B);
        8f4 r2 = 8f3.A04;
        csz.A0n(drawable);
        arrayListA0z.add(new GZk(porterDuffColorFilter, (Drawable) null, ImageView.ScaleType.FIT_CENTER, (InterfaceC6733NTb) null, (8f6) null, new 8vz(drawable), (1Jx) null, r32, MC9.ICON, (CharSequence) null, (Object) null, c3609Lvq.A02, (Function1) null, 0, z, false, true, false, false));
        MGV mgv = MGV.A05;
        arrayListA0z.add(new C3489Ltt(null, null, Fv6.A0V(r5, jA06), 1QN.A07, null, 1RT.A03, MGY.A2p, mgv, GqK.A00, str, null, null, null, null, null, 1, 0, 0, false, false, false, false));
        return new 2JV(r44, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r49, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public static final C3489Ltt A05(2Gk r22, C3609Lvq c3609Lvq) {
        String strA01;
        ArrayList arrayListA0z = 001.A0z();
        N6L n6l = c3609Lvq.A01;
        int i = n6l.A01;
        if (i > 0) {
            arrayListA0z.add(Fv4.A0o(r22, i, 2132029711));
        }
        int i2 = n6l.A00;
        if (i2 > 0) {
            arrayListA0z.add(Fv4.A0o(r22, i2, 2132029706));
        }
        if (arrayListA0z.isEmpty() || (strA01 = 39B.A01(" · ", arrayListA0z)) == null) {
            strA01 = "";
        }
        return new C3489Ltt(null, null, 2H1.A0N(1Rt.A02, Fv5.A0q()), 1QN.A07, null, 1RT.A03, MGY.A2p, MGV.A05, GqK.A00, strA01, null, null, null, null, null, 1, 0, 0, false, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b8  */
    public 1Jx render(2Gk r37) {
        boolean z;
        long j;
        String strA0I;
        int i;
        csz.A0q(r37, 0);
        float fA00 = AbstractC5346Mmq.A00(r37, MGT.A0S);
        float fA02 = AbstractC5346Mmq.A02(r37, MGW.A1F);
        boolean zA0P = AbstractC5346Mmq.A0P(r37, MGU.A0X);
        N6L n6l = this.A01;
        String str = n6l.A0K;
        if (str.length() > 0) {
            z = true;
            j = A0A;
        } else {
            z = false;
            j = A0C;
        }
        long jA08 = AbstractC5346Mmq.A08(r37, MGW.A1c);
        r37.A09(-2020569090, 0);
        try {
            Unit unit = Unit.INSTANCE;
            Drawable drawableA00 = AbstractC5189MiZ.A00(r37, new C6568NMq(r37, this, 32), new Object[]{unit});
            r37.A09(-2020569089, 0);
            Drawable drawableA02 = AbstractC5189MiZ.A02(r37, new C6568NMq(r37, this, 35), new Object[]{n6l});
            r37.A07();
            r37.A09(-2020569088, 0);
            EnumC4084MBe enumC4084MBe = n6l.A06;
            Drawable drawableA01 = AbstractC5189MiZ.A00(r37, new C6568NMq(r37, this, 31), new Object[]{enumC4084MBe});
            r37.A09(-2020569087, 0);
            PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) 2Gp.A00(r37, new C6568NMq(r37, this, 30), new Object[]{unit});
            r37.A07();
            if (enumC4084MBe == null) {
                strA0I = "";
            } else {
                int iOrdinal = enumC4084MBe.ordinal();
                if (iOrdinal == 0) {
                    i = 2132029708;
                } else if (iOrdinal == 1) {
                    i = 2132029709;
                } else if (iOrdinal == 2) {
                    i = 2132029710;
                } else {
                    strA0I = "";
                }
                strA0I = 2ZT.A0I(r37, i);
            }
            r37.A09(-2020569086, 0);
            Fqo fqoA0U = AbstractC1602L6v.A0U(r37, new C6568NMq(r37, this, 33), new Object[]{str});
            r37.A09(-2020569085, 0);
            Drawable drawableA03 = AbstractC5189MiZ.A00(r37, new C6568NMq(r37, this, 34), new Object[]{unit});
            r37.A09(-2020569084, 0);
            8f6 r22 = (8f6) 2Gp.A00(r37, new NMA(fA00, 12), new Object[]{Float.valueOf(fA00)});
            r37.A07();
            int iA06 = AbstractC5346Mmq.A06(r37, MGY.A2T, null);
            r37.A09(-2020569083, 0);
            int[] iArr = (int[]) NMB.A00(r37, new Object[]{Integer.valueOf(iA06)}, iA06, 23);
            r37.A07();
            r37.A09(-2020569082, 0);
            float[] fArr = (float[]) 2Gp.A00(r37, C1655L8w.A01(3), new Object[]{unit});
            r37.A07();
            r37.A09(-2020569081, 0);
            PorterDuffColorFilter porterDuffColorFilter2 = (PorterDuffColorFilter) 2Gp.A00(r37, C6562NMk.A04(r37, 17), new Object[]{unit});
            r37.A07();
            r37.A09(1786867729, 0);
            PorterDuffColorFilter porterDuffColorFilter3 = (PorterDuffColorFilter) 2Gp.A00(r37, C6562NMk.A04(r37, 16), new Object[]{unit});
            return new C3322LrC(20Y.A0d(AbstractC5346Mmq.A0H(r37, 2H1.A09(2H1.A0E(1Rt.A02, j), jA08), MGY.A2R, null), true), null, new NM5(porterDuffColorFilter2, porterDuffColorFilter, porterDuffColorFilter3, drawableA03, drawableA00, drawableA02, drawableA01, r22, fqoA0U, r37, this, strA0I, fArr, iArr, fA02, j, jA08, z, zA0P), Fv3.A03(fA00));
        } finally {
            r37.A07();
        }
    }
}
