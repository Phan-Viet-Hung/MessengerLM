package X;

import android.graphics.drawable.Drawable;
import android.widget.TextView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ltu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3490Ltu extends 1NX {
    public final L9P A00;
    public final int A01;
    public final TextView.OnEditorActionListener A02;
    public final 1Rt A03;
    public final T1F A04;
    public final MGY A05;
    public final MGY A06;
    public final MGY A07;
    public final MGY A08;
    public final MGT A09;
    public final MGW A0A;
    public final C6046Mzu A0B;
    public final C6046Mzu A0C;
    public final AbstractC4298MJv A0D;
    public final C5031Mfi A0E;
    public final CharSequence A0F;
    public final CharSequence A0G;
    public final CharSequence A0H;
    public final Function0 A0I;
    public final Function0 A0J;
    public final Function0 A0K;
    public final boolean A0L;

    public C3490Ltu(TextView.OnEditorActionListener onEditorActionListener, 1Rt r5, L9P l9p, T1F t1f, MGY mgy, MGY mgy2, MGY mgy3, MGY mgy4, MGT mgt, MGW mgw, C6046Mzu c6046Mzu, C6046Mzu c6046Mzu2, AbstractC4298MJv abstractC4298MJv, C5031Mfi c5031Mfi, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Function0 function0, Function0 function1, Function0 function2, int i, boolean z) {
        18m.A1A(charSequence, l9p, charSequence2);
        csz.A0q(mgw, 18);
        this.A0H = charSequence;
        this.A00 = l9p;
        this.A0G = charSequence2;
        this.A01 = i;
        this.A0L = z;
        this.A0K = function0;
        this.A0I = function1;
        this.A0J = function2;
        this.A04 = t1f;
        this.A02 = onEditorActionListener;
        this.A0E = c5031Mfi;
        this.A0D = abstractC4298MJv;
        this.A03 = r5;
        this.A06 = mgy;
        this.A05 = mgy2;
        this.A09 = mgt;
        this.A0A = mgw;
        this.A0C = c6046Mzu;
        this.A0B = c6046Mzu2;
        this.A07 = mgy3;
        this.A08 = mgy4;
        this.A0F = charSequence3;
    }

    public 1Jx render(2Gk r30) {
        C6048Mzw c6048Mzw;
        Integer num;
        csz.A0q(r30, 0);
        NS1 ns1A00 = AbstractC5253Mkf.A00(r30);
        boolean z = ns1A00.DwR();
        InterfaceC7005Nba interfaceC7005NbaA00 = C5205Mjh.A00(ns1A00);
        boolean z2 = this.A0L;
        C6049Mzx c6049Mzx = null;
        C6562NMk c6562NMkA04 = !z2 ? null : C6562NMk.A04(this, 158);
        C5031Mfi c5031Mfi = this.A0E;
        if (c5031Mfi != null) {
            Drawable drawable = c5031Mfi.A00;
            boolean z3 = c5031Mfi.A02;
            Function0 function0 = c5031Mfi.A01;
            Integer num2 = 0Rv.A01;
            csz.A0q(drawable, 0);
            csz.A0g(function0);
            c6048Mzw = new C6048Mzw();
            c6048Mzw.A00 = drawable;
            c6048Mzw.A01 = num2;
            c6048Mzw.A03 = z3;
            c6048Mzw.A02 = function0;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c6048Mzw = null;
        }
        AbstractC4298MJv abstractC4298MJv = this.A0D;
        if (abstractC4298MJv != null && interfaceC7005NbaA00.Aqe(abstractC4298MJv.A00)) {
            C4036M9h c4036M9h = (C4036M9h) abstractC4298MJv;
            7HS r13 = c4036M9h.A00;
            int iAYS = interfaceC7005NbaA00.AYS(c4036M9h.A02, z);
            int iAYS2 = interfaceC7005NbaA00.AYS(c4036M9h.A01, z);
            int iAal = (int) interfaceC7005NbaA00.Aal(c4036M9h.A03);
            Function0 function1 = c4036M9h.A07;
            String str = c4036M9h.A06;
            1Rt r7 = C4036M9h.A00(interfaceC7005NbaA00, c4036M9h);
            Integer num3 = c4036M9h.A05;
            boolean z4 = c4036M9h.A08;
            Integer numValueOf = Integer.valueOf(iAYS2);
            7Bs.A17(0, r13, function1, str);
            csz.A0j(num3);
            c6049Mzx = new C6049Mzx();
            c6049Mzx.A03 = r13;
            c6049Mzx.A00 = iAal;
            c6049Mzx.A07 = function1;
            c6049Mzx.A06 = str;
            c6049Mzx.A04 = numValueOf;
            c6049Mzx.A01 = iAYS;
            c6049Mzx.A05 = num3;
            c6049Mzx.A02 = r7;
            c6049Mzx.A08 = z4;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        int iMax = Math.max(this.A01, 1);
        CharSequence charSequence = this.A0G;
        CharSequence charSequence2 = this.A0H;
        MC3 mc3 = MC3.CapSentences;
        MGY mgy = this.A06;
        MGY mgy2 = this.A05;
        if (mgy2 == null) {
            mgy2 = MGY.A3W;
        }
        MGX mgx = c5031Mfi != null ? MGX.A2J : C6050Mzy.A0F;
        MGT mgt = this.A09;
        MGW mgw = this.A0A;
        MGX mgx2 = abstractC4298MJv != null ? MGX.A2J : C6050Mzy.A0F;
        if (abstractC4298MJv == null || (num = ((C4036M9h) abstractC4298MJv).A04) == null) {
            num = C6050Mzy.A0I;
        }
        C6046Mzu c6046Mzu = this.A0C;
        C6046Mzu c6046Mzu2 = this.A0B;
        MGY mgy3 = this.A07;
        if (mgy3 == null) {
            mgy3 = MGY.A3W;
        }
        MGY mgy4 = this.A08;
        if (mgy4 == null) {
            mgy4 = MGY.A3W;
        }
        csz.A0f(mgy);
        4HX.A1T(num, mgt, mgw, c6046Mzu, c6046Mzu2);
        C6050Mzy c6050Mzy = new C6050Mzy();
        c6050Mzy.A00 = iMax;
        c6050Mzy.A04 = mgy;
        c6050Mzy.A03 = mgy2;
        c6050Mzy.A02 = c6048Mzw;
        c6050Mzy.A0A = mgx;
        c6050Mzy.A01 = c6049Mzx;
        c6050Mzy.A09 = mgx2;
        c6050Mzy.A0D = num;
        c6050Mzy.A07 = mgt;
        c6050Mzy.A08 = mgw;
        c6050Mzy.A0C = c6046Mzu;
        c6050Mzy.A0B = c6046Mzu2;
        c6050Mzy.A05 = mgy3;
        c6050Mzy.A06 = mgy4;
        c6050Mzy.A0E = false;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        L9P l9p = this.A00;
        Function0 function2 = this.A0K;
        Function0 function3 = this.A0I;
        Function0 function4 = this.A0J;
        CharSequence charSequence3 = this.A0F;
        T1F t1f = this.A04;
        TextView.OnEditorActionListener onEditorActionListener = this.A02;
        20X r4 = this.A03;
        if (r4 == null) {
            r4 = 1Rt.A02;
        }
        csz.A0q(l9p, 1);
        csz.A0g(charSequence);
        C3474Lte c3474Lte = new C3474Lte();
        c3474Lte.A08 = charSequence2;
        c3474Lte.A02 = l9p;
        c3474Lte.A04 = c6050Mzy;
        c3474Lte.A07 = charSequence;
        c3474Lte.A05 = mc3;
        c3474Lte.A03 = t1f;
        c3474Lte.A00 = onEditorActionListener;
        c3474Lte.A0D = z2;
        c3474Lte.A0C = function2;
        c3474Lte.A0A = function3;
        c3474Lte.A0B = function4;
        c3474Lte.A09 = c6562NMkA04;
        c3474Lte.A06 = charSequence3;
        c3474Lte.A01 = r4;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (abstractC4298MJv == null || interfaceC7005NbaA00.Aqe(abstractC4298MJv.A00)) {
            return c3474Lte;
        }
        2JS r14 = 2JS.A04;
        20X r9 = 1Rt.A02;
        ArrayList arrayListA0w = 18l.A0w(c3474Lte);
        C4036M9h c4036M9h2 = (C4036M9h) abstractC4298MJv;
        arrayListA0w.add(new Gad(C4036M9h.A00(interfaceC7005NbaA00, c4036M9h2), c4036M9h2.A00, Integer.valueOf(interfaceC7005NbaA00.AYS(c4036M9h2.A01, z)), Integer.valueOf(interfaceC7005NbaA00.AYS(c4036M9h2.A02, z)), c4036M9h2.A06, C6609NOg.A01(c4036M9h2, 46), (int) interfaceC7005NbaA00.Aal(c4036M9h2.A03), 1, true));
        return new 2JV(r9, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r14, (2JR) null, (5tT) null, (String) null, arrayListA0w, false);
    }
}
