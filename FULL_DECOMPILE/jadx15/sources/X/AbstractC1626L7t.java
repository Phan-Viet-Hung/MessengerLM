package X;

import android.view.animation.PathInterpolator;
import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.L7t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1626L7t {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final PathInterpolator A00(Integer num) throws 0Up {
        Integer num2;
        switch (num.intValue()) {
            case 0:
                num2 = 0Rv.A0u;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                num2 = 0Rv.A15;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                num2 = 0Rv.A01;
                break;
            case 3:
                num2 = 0Rv.A0C;
                break;
            case 4:
                num2 = 0Rv.A0N;
                break;
            case 5:
                num2 = 0Rv.A0Y;
                break;
            case 6:
                num2 = 0Rv.A00;
                break;
            case 7:
                num2 = 0Rv.A0j;
                break;
            default:
                throw 18k.A1A();
        }
        1hW r0 = (1hW) 1hN.A01.getValue();
        csz.A0q(r0, 0);
        C1627L7u c1627L7uAB2 = 1hP.A01(r0).AB2(num2);
        return new PathInterpolator(c1627L7uAB2.A00, c1627L7uAB2.A01, c1627L7uAB2.A02, 1.0f);
    }
}
