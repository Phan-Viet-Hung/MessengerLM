package X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AlignmentSpan;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPF extends Vuw implements fum {
    public final /* synthetic */ 2Vu $inViewHintWidthState;
    public final /* synthetic */ 2Vu $inViewTextWidthState;
    public final /* synthetic */ String $inputText;
    public final /* synthetic */ 2Vu $inputTextState;
    public final /* synthetic */ 2np $lastReportedHintWidth;
    public final /* synthetic */ 2np $lastReportedTextWidth;
    public final /* synthetic */ String $placeholderText;
    public final /* synthetic */ boolean $showEmojiRow;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ C3617Lvy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPF(2Gk r2, 2np r3, 2np r4, 2Vu r5, 2Vu r6, 2Vu r7, C3617Lvy c3617Lvy, String str, String str2, boolean z) {
        super(2);
        this.this$0 = c3617Lvy;
        this.$this_render = r2;
        this.$inputText = str;
        this.$showEmojiRow = z;
        this.$placeholderText = str2;
        this.$lastReportedHintWidth = r3;
        this.$inViewHintWidthState = r5;
        this.$lastReportedTextWidth = r4;
        this.$inViewTextWidthState = r6;
        this.$inputTextState = r7;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        CharSequence charSequence;
        int iA00 = 001.A00(obj);
        Integer num = (Integer) obj2;
        C3617Lvy c3617Lvy = this.this$0;
        2Gk r1 = this.$this_render;
        1Pz r0 = c3617Lvy.A02;
        C5421Mpc c5421Mpc = c3617Lvy.A03;
        String str = this.$inputText;
        boolean z = this.$showEmojiRow;
        String str2 = this.$placeholderText;
        C6616NOn c6616NOnA02 = C6616NOn.A02(this.$inViewHintWidthState, this.$lastReportedHintWidth, 149);
        C6616NOn c6616NOnA03 = C6616NOn.A02(this.$inViewTextWidthState, this.$lastReportedTextWidth, 150);
        C6611NOi c6611NOiA03 = C6611NOi.A03(this.$inputTextState, 16);
        4MF r12 = 4MF.A00((4sq) null);
        1PS r4 = r1.A0D;
        Typeface typefaceA04 = 6jp.A04(r4.A0B, r12, MEL.HEADLINE4);
        if (typefaceA04 == null) {
            typefaceA04 = Typeface.DEFAULT;
        }
        int iA01 = Fv5.A01(1js.A1h, r4);
        if (z || str.length() > 0) {
            charSequence = "";
        } else {
            SpannableString spannableStringA0I = AbstractC1600L6t.A0I(str2);
            spannableStringA0I.setSpan(new AlignmentSpan.Standard(Layout.Alignment.ALIGN_CENTER), 0, spannableStringA0I.length(), 18);
            charSequence = spannableStringA0I;
        }
        int iA02 = c3617Lvy.A04.A0A ? Fv5.A01(1js.A1M, r4) : -1081700711;
        int i = str.length() == 0 ? 8388627 : 17;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        C5412MpT c5412MpT = new C5412MpT(r4, r0, c3617Lvy.A00);
        csz.A0p(typefaceA04);
        return CvR.A00(typefaceA04, (Drawable) null, c5412MpT, truncateAt, c5421Mpc, r0, r1, 3FT.A01(2QR.A04(20Y.A0S(2QL.A04(Fv8.A0R(1Rt.A02, iA00)), "StatusBubbleActivityTextInput"), new L89(r0, (65P) r1, c3617Lvy, 56)), new C5926Mxn(num, c6616NOnA02, c6616NOnA03), new Object[]{num}), str, charSequence, (List) null, C6616NOn.A02(c6611NOiA03, c3617Lvy, 148), new NOZ(str, c3617Lvy, 13), C6611NOi.A03(c3617Lvy, 14), (Function1) null, new Bxm(c3617Lvy, 36), new L89(r0, (65P) r1, c3617Lvy, 57), iA01, iA02, i, 1, 3, 1, 524289, 6, 2J6.A05(), true, true, true);
    }
}
