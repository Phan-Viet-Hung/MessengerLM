package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.Collections;
import java.util.List;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Mm4 {
    public static final 1cg A0P;
    public int A00;
    public int A01;
    public Context A02;
    public View.OnLayoutChangeListener A03;
    public ViewGroup A04;
    public ViewGroup A05;
    public FbUserSession A06;
    public 19I A07;
    public 19I A08;
    public 19I A09;
    public 4ui A0A;
    public ThreadKey A0B;
    public MailboxThreadSourceKey A0C;
    public ThreadThemeInfo A0D;
    public MNE A0E;
    public Integer A0F;
    public 0V3 A0G;
    public 0V3 A0H;
    public CoroutineExceptionHandler A0I;
    public 5Jf A0J;
    public Yoq A0K;
    public Fuk A0L;
    public boolean A0M;
    public boolean A0N;
    public int[] A0O;

    static {
        1cf r1 = new 1cf();
        r1.A01 = false;
        r1.A00 = true;
        A0P = r1.A00();
    }

    private final int A00(int i) {
        Context context = this.A02;
        return 4al.A03(18l.A0A(context), context.getResources().getDimension(i));
    }

    public static final 4ui A01(Mm4 mm4, 5Ei r6) {
        ThreadThemeInfo threadThemeInfo;
        if (mm4.A0M) {
            190.A03(98460);
            33j r0 = 33i.A00;
            threadThemeInfo = 33j.A00;
        } else {
            threadThemeInfo = mm4.A0D;
            if (threadThemeInfo == null) {
                if (r6 == null) {
                    190.A03(98460);
                    r6 = 66T.A00();
                }
                threadThemeInfo = r6.A00;
            }
        }
        return new 4ui(mm4.A06, 4iH.A02, mm4.A0N ? ((4gT) 195.A02(98534)).A00() : (ThreadViewColorScheme) 190.A03(98975), threadThemeInfo, mm4.A0B.A1b());
    }

    public static final MQA A02(VlO vlO, MEJ mej, MNE mne, Integer num, List list, float f, int i, int i2, int i3, int i4, int i5) {
        if (list.isEmpty()) {
            list = Collections.singletonList(Integer.valueOf(vlO.BAu(4iH.A02, num)));
        }
        int iCQk = vlO.CQk(num);
        MGV mgv = MGV.A0l;
        MQA mqa = new MQA();
        mqa.A0B = list;
        mqa.A06 = iCQk;
        mqa.A08 = mej;
        mqa.A0A = mgv;
        mqa.A03 = i;
        mqa.A07 = i2;
        mqa.A01 = i3;
        mqa.A00 = f;
        mqa.A04 = 2;
        mqa.A05 = i4;
        mqa.A02 = i5;
        mqa.A09 = mne;
        if (list.isEmpty()) {
            throw 001.A0O("backgroundColors must contain at least one color");
        }
        if (i < 0) {
            throw 0SF.A06("horizontalPaddingDp", " must not be negative");
        }
        if (i2 < 0) {
            throw 0SF.A06("verticalPaddingDp", " must not be negative");
        }
        if (i3 < 0) {
            throw 0SF.A06("cornerRadiusDp", " must not be negative");
        }
        if (0.0f > f || f > 100.0f) {
            throw 001.A0O("maxWidthPercent must be between 0 and 100");
        }
        if (i5 < 0) {
            throw 0SF.A06("endInsetDp", " must not be negative");
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mqa;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009c  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public static final void A03(View view, Mm4 mm4) {
        int iA07;
        MNE mne;
        4ui r0;
        if ((view == mm4.A05 || view == mm4.A04) && view.isAttachedToWindow() && view.getHeight() > 0) {
            int i = view.getResources().getConfiguration().orientation;
            Integer num = mm4.A0F;
            if (num != null && num.intValue() != i) {
                mm4.A00 = 0;
                mm4.A01 = 0;
            }
            mm4.A0F = Integer.valueOf(i);
            ViewGroup viewGroup = mm4.A04;
            if (viewGroup != null && viewGroup.isAttachedToWindow() && viewGroup.getHeight() > 0) {
                view = viewGroup;
            }
            if (view == mm4.A04) {
                mm4.A00 = Math.max(mm4.A00, view.getHeight());
            } else {
                mm4.A01 = Math.max(mm4.A01, view.getHeight());
            }
            int[] iArr = mm4.A0O;
            view.getLocationOnScreen(iArr);
            if (!18m.A1a(mm4.A0H)) {
                iA07 = mm4.A00;
                if (iA07 <= 0) {
                    iA07 = mm4.A01;
                }
                int i2 = iArr[1];
                mne = new MNE();
                mne.A01 = i2;
                mne.A00 = iA07;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (mne.equals(mm4.A0E)) {
                }
                mm4.A0E = mne;
                r0 = mm4.A0A;
                if (r0 != null) {
                    mm4.A05(r0);
                }
            }
            iA07 = ((SlB) 19I.A0F(mm4.A09)).A07();
            if (iA07 <= 0) {
                return;
            }
            int i3 = iArr[1];
            mne = new MNE();
            mne.A01 = i3;
            mne.A00 = iA07;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (mne.equals(mm4.A0E)) {
                mm4.A0E = mne;
                r0 = mm4.A0A;
                if (r0 != null) {
                    mm4.A05(r0);
                }
            }
        }
    }

    public final void A04(ViewGroup viewGroup, ViewGroup viewGroup2) {
        4ui r0;
        ViewGroup viewGroup3 = this.A05;
        if (viewGroup == viewGroup3 && viewGroup2 == this.A04) {
            return;
        }
        if (viewGroup3 != null) {
            viewGroup3.removeOnLayoutChangeListener(this.A03);
        }
        ViewGroup viewGroup4 = this.A04;
        if (viewGroup4 != null) {
            viewGroup4.removeOnLayoutChangeListener(this.A03);
        }
        this.A0E = null;
        this.A0F = null;
        this.A00 = 0;
        this.A01 = 0;
        this.A05 = viewGroup;
        this.A04 = viewGroup2;
        if (viewGroup != null) {
            viewGroup.addOnLayoutChangeListener(this.A03);
        }
        if (viewGroup2 != null) {
            viewGroup2.addOnLayoutChangeListener(this.A03);
        }
        if (viewGroup != null) {
            A03(viewGroup, this);
        }
        if (viewGroup2 != null) {
            A03(viewGroup2, this);
        }
        if (this.A0E != null || (r0 = this.A0A) == null) {
            return;
        }
        A05(r0);
    }

    public final void A05(4ui r27) {
        int iA00;
        this.A0A = r27;
        4iI r6 = (4iI) r27.A09.getValue();
        MEJ mej = 001.A1V(r6.A06.A0G.FZH(A0P)) ? MEJ.ForceDarkMode : MEJ.ForceLightMode;
        Yoq yoq = this.A0K;
        Integer num = 0Rv.A00;
        List listA07 = r27.A07(num);
        Integer num2 = 0Rv.A01;
        List listA08 = r27.A07(num2);
        MNE mne = this.A0E;
        int iA01 = A00(2132410395);
        int iA02 = A00(2132410373);
        int iA03 = A00(2132410378);
        int iA04 = 1tf.A01(((1tf) 19I.A0F(this.A08)).A00) ? A00(2132410372) : 0;
        if (18m.A1a(this.A0G)) {
            iA00 = A00(2132410459) - 12;
            if (iA00 < 0) {
                iA00 = 0;
            }
        } else {
            iA00 = iA04 + 16;
        }
        MQA mqaA02 = A02(r6, mej, mne, num, listA07, 70.0f, iA01, iA02, iA03, 72, A00(2132410373) + iA04);
        MQA mqaA03 = A02(r6, mej, mne, num2, listA08, 18m.A1a(this.A0G) ? 100.0f : 70.0f, iA01, iA02, iA03, 12, iA00);
        int iA05 = A00(2132410395) + A00(2132410376);
        C4414MOp c4414MOp = new C4414MOp();
        c4414MOp.A03 = mqaA02;
        c4414MOp.A02 = mqaA03;
        c4414MOp.A00 = 0.4f;
        c4414MOp.A01 = iA05;
        if (iA05 < 0 || iA05 >= 128) {
            throw 001.A0O("bubbleGapDp must be at least 0 and less than 128 dp");
        }
        AbstractC1602L6v.A1P(yoq, c4414MOp);
    }
}
