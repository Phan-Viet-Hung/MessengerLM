package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMN extends Vuw implements Function0 {
    public final int $t;
    public final float A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMN(C2720LhU c2720LhU, InterfaceC7005Nba interfaceC7005Nba, float f, int i, boolean z) {
        super(0);
        this.$t = i;
        this.A02 = c2720LhU;
        this.A00 = f;
        this.A01 = interfaceC7005Nba;
        this.A03 = z;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        float f;
        NTY nty;
        MGY mgy;
        switch (this.$t) {
            case 0:
                if (!this.A03) {
                    return null;
                }
                Qqj qqj = (Qqj) this.A02;
                FbUserSession fbUserSession = qqj.A01;
                csz.A0n(fbUserSession);
                if (MJP.A00) {
                    return null;
                }
                19H.A02(164811);
                if (!18k.A1Y(1B2.A06(), 2378184449058087590L) || !18k.A1Y(1B2.A06(), 72341439839347352L)) {
                    return null;
                }
                int iA09 = 18k.A09(1B2.A06(), 72622914820048327L);
                if (iA09 > 0) {
                    long jC7Z = 18m.A0K().C7Z(((1RK) 1DJ.A06(fbUserSession, 164793)).A00("quicksnap_wink_last_shown_timestamp"), 0L);
                    if (jC7Z != 0) {
                        if (ANS.A0K().now() - jC7Z < TimeUnit.HOURS.toMillis(iA09)) {
                            return null;
                        }
                    }
                }
                Handler handlerA07 = 001.A07();
                1G5 r3 = 7Br.A1D();
                RunnableC6327NBc runnableC6327NBc = new RunnableC6327NBc((Context) this.A01, qqj, r3, this.A00);
                handlerA07.postDelayed(runnableC6327NBc, 5000L);
                return Fv3.A0K(C6571NMt.A02(runnableC6327NBc, r3, handlerA07, 47));
            case TonePalette.NEUTRAL /* 1 */:
                f = this.A00;
                nty = (NTY) this.A01;
                mgy = MGY.A2j;
                break;
            default:
                f = this.A00;
                nty = (NTY) this.A01;
                mgy = MGY.A3K;
                break;
        }
        int iAYS = nty.AYS(mgy, this.A03);
        float[] fArr = new float[8];
        int i = 0;
        do {
            fArr[i] = f;
            i++;
        } while (i < 8);
        GradientDrawable gradientDrawableA09 = Fv3.A09();
        gradientDrawableA09.setCornerRadii(fArr);
        gradientDrawableA09.setShape(0);
        gradientDrawableA09.setColor(iAYS);
        return gradientDrawableA09;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMN(Context context, Qqj qqj, boolean z) {
        super(0);
        this.$t = 0;
        this.A03 = z;
        this.A02 = qqj;
        this.A01 = context;
        this.A00 = 0.65f;
    }
}
