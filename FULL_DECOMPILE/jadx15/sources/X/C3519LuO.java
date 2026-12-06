package X;

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.InputFilter;
import android.text.Layout;
import android.text.TextUtils;
import android.text.TextWatcher;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LuO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3519LuO extends 1NX {
    public static final long A04;
    public static final long A05;
    public static final long A06;
    public static final long A07;
    public static final Rect A08;
    public static final RectF A09;
    public static final long A0A;
    public static final long A0B;
    public FbUserSession A00;
    public MWD A01;
    public String A02;
    public String A03;
    public static final long A0E = 2J6.A04();
    public static final long A0C = 2J6.A0G();
    public static final long A0D = 2J6.A0M();

    static {
        long jA0E = 2J6.A0E();
        A0B = jA0E;
        long jA07 = 2J6.A07();
        A0A = jA07;
        long jA09 = 2J6.A09();
        A04 = jA09;
        A09 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        A08 = new Rect(0, 0, 0, 0);
        A06 = jA0E;
        A07 = jA09;
        A05 = jA07;
    }

    private final 2JV A03(TextWatcher textWatcher, 65P r48, String str, int i) {
        20X r4 = 1Rt.A02;
        float[] fArr = new float[8];
        Arrays.fill(fArr, 0, 8, r48.Fzs(A04));
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, A09, null));
        shapeDrawable.setPadding(A08);
        shapeDrawable.mutate();
        AbstractC1600L6t.A1M(shapeDrawable, Fv5.A01(1js.A2Y, r48.BMg()));
        1Rt r35 = Fv6.A0a(Fv6.A0e(20Y.A02(shapeDrawable, r4), 1S9.A06(A0C), A0D), 1S9.A06(A0B), A0A);
        ArrayList arrayListA0z = 001.A0z();
        String strA0I = 2ZT.A0I(r48, i);
        long j = A0E;
        1PS r3 = r48.BMg();
        int iA01 = Fv5.A01(1js.A1h, r3);
        int iA02 = Fv5.A01(1js.A1M, r3);
        1Rt r12 = 2QL.A0Q(r4, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null);
        Typeface typeface = Typeface.DEFAULT;
        csz.A0b(typeface);
        arrayListA0z.add(CvR.A00(typeface, (Drawable) null, (InputFilter) null, (TextUtils.TruncateAt) null, textWatcher, (1Pz) null, r48, r12, str, strA0I, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, iA01, iA02, 8388611, 3, Integer.MAX_VALUE, 16384, 0, 0, j, true, true, false));
        return new 2JV(r35, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
    }

    public 1Jx render(2Gk r39) {
        csz.A0q(r39, 0);
        r39.A09(-2144706683, 0);
        try {
            2Vu r8 = Fv5.A0H(r39, C6557NMf.A02(this, 56));
            int iA09 = 18k.A09(1B2.A09(), 36597510818762496L);
            20X r6 = 1Rt.A02;
            1Rz r2 = Fv3.A0a();
            r2.A00(A03(new HF9(r8, this, 0), r39, this.A03, 2132028931));
            boolean zA1Y = 18k.A1Y(1B2.A09(), 36316035841927291L);
            1Rt r27 = 2QL.A02(2QL.A0Q(r6, (1S9) null, 7Bs.A0d(), (Float) null, (Float) null));
            ArrayList arrayListA0z = 001.A0z();
            if (zA1Y) {
                Integer num = 0Rv.A0N;
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%d/%d", r8.getValue(), Integer.valueOf(iA09));
                csz.A0a(strLocaleSafe);
                C5072MgU c5072MgU = new C5072MgU(strLocaleSafe, null);
                arrayListA0z.add(new LHX(Layout.Alignment.ALIGN_NORMAL, null, 1js.A2C, null, L78.A03((L78) AbstractC1610L7d.A0E(L78.A00.A0L(2JS.A07), null, Fv5.A0o(), Fv5.A0r(), null, null, null, null, null, null), null, ANR.A0i()), c5072MgU, null, null, MBF.ON_SURFACE, null, null, null, num, 0Rv.A00, false, true));
            }
            r2.A00(new 2JV(r27, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
            1PS r4 = r39.A0D;
            int iA01 = Fv5.A01(1js.A1h, r4);
            long jA04 = 2J6.A04();
            long j = A06;
            long j2 = A07;
            Integer num2 = 0Rv.A0C;
            r2.A00(8hY.A07(1ms.A00(r4.A0B, num2), r39, 2H1.A0q(r6, 1S9.A06(j), 1S9.A06(j2), 1S9.A06(A05)), 2ZT.A0I(r39, 2132028932), iA01, jA04));
            return new 2IP(r6, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, Fv3.A10(A03(new C5413MpU(this, 0), r39, this.A02, 2132028933), r2), false);
        } catch (Throwable th) {
            r39.A07();
            throw th;
        }
    }
}
