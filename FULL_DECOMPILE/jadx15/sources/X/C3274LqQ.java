package X;

import android.graphics.drawable.Drawable;
import app.hushmessenger.extension.TonePalette;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.LqQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3274LqQ extends 1NX {
    public final C4826McI A00;
    public final Integer A01;
    public final /* synthetic */ C6002MzC A02;

    public C3274LqQ(C6002MzC c6002MzC, C4826McI c4826McI, Integer num) {
        this.A02 = c6002MzC;
        this.A00 = c4826McI;
        this.A01 = num;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public 1Jx render(2Gk r28) throws 0Up {
        csz.A0q(r28, 0);
        1i4 r12 = null;
        2LP r13 = new 2LP((1PS) null, (Function0) null, C6614NOl.A03(this, 169));
        C4826McI c4826McI = this.A00;
        long j = c4826McI.A00;
        float fA00 = Fv3.A00(r28, j);
        C6002MzC c6002MzC = this.A02;
        MigColorScheme migColorScheme = c6002MzC.A01;
        int iFZ9 = migColorScheme.FZ9(1gz.A0H);
        int iFZ10 = migColorScheme.FZ9(1gz.A0A);
        int iA01 = Fv4.A01(r28, 1);
        r28.A09(-1348467728, 0);
        try {
            MBP mbp = c4826McI.A02;
            Drawable drawableA07 = Fv6.A07(r28, new NL7(this, c6002MzC, fA00, iFZ9, iA01, iFZ10), new Object[]{migColorScheme, mbp, Float.valueOf(fA00), Integer.valueOf(iFZ9), Integer.valueOf(iFZ10), Integer.valueOf(iA01)});
            r28.A09(-1348467727, 0);
            AU3 au3 = (AU3) C1629L7w.A01(r28, this, new Object[]{1S9.A06(j)}, 155);
            r28.A07();
            int iIntValue = this.A01.intValue();
            if (iIntValue == 0) {
                return new GZB(c6002MzC.A00, (1i4) null, r13, 20Y.A0L(c4826McI.A01, au3), 9A8.A03, c4826McI.A08 ? 8fq.A03 : 8fq.A02, migColorScheme, c4826McI.A05, (CharSequence) null, c4826McI.A07);
            }
            if (iIntValue != 1) {
                if (iIntValue == 2) {
                    return new IyK(r13, c4826McI.A01, 8fq.A02, migColorScheme, c4826McI.A05, (CharSequence) null, c4826McI.A07);
                }
                throw 18k.A1A();
            }
            String str = c4826McI.A05;
            String str2 = c4826McI.A04;
            Integer num = c4826McI.A03;
            if (num != null) {
                switch (num.intValue()) {
                    case 0:
                        r12 = 1i4.A1t;
                        break;
                    case TonePalette.NEUTRAL /* 1 */:
                        r12 = 1i4.A2g;
                        break;
                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                        r12 = 1i4.A4D;
                        break;
                    case 3:
                        r12 = 1i4.A0w;
                        break;
                    case 4:
                        r12 = 1i4.A1o;
                        break;
                    case 5:
                        r12 = 1i4.A1p;
                        break;
                    case 6:
                        r12 = 1i4.A1y;
                        break;
                    default:
                        throw 18k.A1A();
                }
            }
            boolean z = c4826McI.A07;
            MBP mbp2 = MBP.DEFAULT;
            1Rt r0 = c4826McI.A01;
            if (mbp != mbp2) {
                r0 = 20Y.A02(drawableA07, r0);
            }
            return new CRx(r12, r13, 20Y.A0L(r0, au3), 9A8.A03, 8fq.A02, migColorScheme, str, str2, z);
        } catch (Throwable th) {
            r28.A07();
            throw th;
        }
    }
}
