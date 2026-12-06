package X;

import android.content.Context;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import java.util.Collections;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Ma3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4696Ma3 {
    public final Context A00;
    public final ImagineMEmuParams A01;
    public final C5341Mml A02;
    public final Function1 A03;
    public final Yoq A04;
    public final Fuk A05;

    public C4696Ma3(Context context, ImagineMEmuParams imagineMEmuParams, Function1 function1) {
        csz.A0q(context, 0);
        this.A00 = context;
        this.A01 = imagineMEmuParams;
        this.A03 = function1;
        String string = context.getString(2132029398);
        QJa qJa = QJa.A00;
        MEJ mej = imagineMEmuParams.A0G ? MEJ.ForceDarkMode : MEJ.Default;
        boolean z = imagineMEmuParams.A0O;
        boolean z2 = imagineMEmuParams.A0N;
        C5341Mml c5341Mml = new C5341Mml(null, null, null, null, mej, null, new C5161Mi0(7HS.A11, MGY.A2b, MGY.A2j, null, null, MGV.A02, null, 0Rv.A00, C6613NOk.A04(this, 141), 2132029188), M9I.A00, null, MGY.A2d, null, MGV.A0E, string, null, null, qJa, null, null, null, 2J6.A06(), false, z2, false, false, true, false, false, false, z, false);
        this.A02 = c5341Mml;
        3Bf r1 = Dhg.A11(c5341Mml);
        this.A04 = r1;
        this.A05 = Dhg.A10((5Jf) null, r1);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:47:0x0109 A[PHI: r7
      0x0109: PHI (r7v1 X.Mml) = (r7v0 X.Mml), (r7v2 X.Mml) binds: [B:41:0x00b6, B:46:0x0107] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    public final void A00(NRR nrr, boolean z) {
        C5341Mml c5341Mml;
        C5341Mml c5341MmlA00;
        C4838McU c4838McUA00;
        csz.A0q(nrr, 0);
        ImagineMEmuParams imagineMEmuParams = this.A01;
        Integer num = imagineMEmuParams.A04;
        Integer num2 = 0Rv.A01;
        boolean zA1W = 001.A1W(num, num2);
        if ((nrr instanceof C6141N3p) || (nrr instanceof C6142N3q)) {
            c5341Mml = this.A02;
            if (zA1W) {
                c5341MmlA00 = C5341Mml.A00(null, null, null, null, c5341Mml, null, null, null, "", null, null, null, 1065353198, 0L, false, false, false, false, false, false, false);
            } else {
                c5341MmlA00 = c5341Mml;
            }
        } else if (nrr instanceof C6143N3r) {
            if (zA1W) {
                c5341MmlA00 = C5341Mml.A00(null, null, null, null, this.A02, C6613NOk.A01(7HS.A0v, this, 143), null, null, this.A00.getString(2132026284), null, null, null, 1073741486, 0L, false, false, true, false, false, false, false);
            } else {
                c5341MmlA00 = C5341Mml.A00(null, null, null, null, this.A02, null, null, null, null, null, null, null, 1073741567, 0L, false, false, true, false, false, false, false);
            }
        } else if (!(nrr instanceof C6144N3s)) {
            if (nrr instanceof C6148N3w) {
                if (zA1W) {
                    c5341MmlA00 = C5341Mml.A00(null, null, null, null, this.A02, C6613NOk.A01(7HS.A0v, this, 143), null, null, this.A00.getString(2132026284), null, null, null, 1073741486, 0L, false, false, true, false, false, false, false);
                }
            } else if ((nrr instanceof C6150N3y) && !z) {
                c5341MmlA00 = C5341Mml.A00(null, null, null, null, this.A02, null, null, null, null, null, null, null, 1073741567, 0L, false, false, true, false, false, false, false);
            } else if (nrr instanceof C6149N3x) {
                Context context = this.A00;
                String string = context.getString(2132028358);
                MGY mgy = MGY.A2j;
                c5341Mml = null;
                c5341MmlA00 = C5341Mml.A00(null, null, null, null, this.A02, null, null, null, null, null, Collections.singletonList(new C4838McU(null, MGY.A2b, MGY.A2d, mgy, MGT.A0G, MGX.A1J, null, MGV.A0Y, string, num2, context.getString(2132028358), L7H.A02(this, 105), true)), null, 1073741439, 0L, false, false, true, false, false, false, false);
                if (imagineMEmuParams.A05 == 0Rv.A0j) {
                    c5341MmlA00 = c5341Mml;
                }
            }
            c5341MmlA00 = this.A02;
        } else if (zA1W) {
            c5341MmlA00 = C5341Mml.A00(null, null, null, null, this.A02, C6613NOk.A01(7HS.A0v, this, 143), null, null, this.A00.getString(2132026283), null, null, null, 1073741486, 0L, false, false, true, false, false, false, false);
        } else if (z) {
            c5341MmlA00 = this.A02;
        } else {
            if (imagineMEmuParams.A0K) {
                c4838McUA00 = null;
            } else {
                Context context2 = this.A00;
                c4838McUA00 = L7H.A00(context2.getString(2132028358), num2, this, context2.getString(2132028358), 104);
            }
            c5341MmlA00 = C5341Mml.A00(null, null, null, null, this.A02, C6613NOk.A01(7HS.A0v, this, 142), null, null, null, null, c4838McUA00 != null ? Collections.singletonList(c4838McUA00) : QJa.A00, null, 1073741375, 0L, false, false, true, false, false, false, false);
        }
        Yoq yoq = this.A04;
        do {
        } while (!yoq.AYl(yoq.getValue(), c5341MmlA00 == null ? this.A02 : c5341MmlA00));
    }
}
