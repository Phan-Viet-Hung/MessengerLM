package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.status.creation.location.impl.StatusLocationPickerFragment;
import java.util.Set;

/* JADX INFO: renamed from: X.MrE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5521MrE implements 4FI {
    public final int $t;
    public final Object A00;

    public C5521MrE(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void ET4(View view) throws 0S4 {
        RecyclerView recyclerView;
        5p2 r1;
        int iA02;
        switch (this.$t) {
            case 0:
                csz.A0n(view);
                TextView textViewA0K = AbstractC1600L6t.A0K(view, 2131427547);
                if (textViewA0K != null) {
                    bNr bnr = (bNr) this.A00;
                    if (textViewA0K != bnr.A02) {
                        bnr.A02 = textViewA0K;
                        MigColorScheme migColorScheme = bnr.A0D;
                        if (migColorScheme == null) {
                            csz.A0x("migColorScheme");
                            throw 0S4.createAndThrow();
                        }
                        AbstractC1601L6u.A1L(textViewA0K, migColorScheme);
                        bMU bmu = bnr.A08;
                        if (bmu != null) {
                            bmu.A07(textViewA0K);
                        }
                        String strA0i = bnr.A0L;
                        if (strA0i == null) {
                            strA0i = 18l.A0i(bnr.A0V.getResources(), bnr.A0e.A0I ? 2132030580 : 2132030414);
                        }
                        TextView textView = bnr.A02;
                        if (textView != null) {
                            textView.setText(strA0i);
                            textView.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(view);
                LEP.A00(view);
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                csz.A0n(view);
                StatusLocationPickerFragment.A06(view);
                return;
            default:
                csz.A0n(view);
                RecyclerView parent = view.getParent();
                if (!(parent instanceof RecyclerView) || (recyclerView = parent) == null || (r1 = recyclerView.A0o(view)) == null || (iA02 = r1.A02()) < 0 || iA02 >= 7) {
                    return;
                }
                long j = r1.A07;
                if (j == -1 || !((Set) this.A00).add(Long.valueOf(j))) {
                    return;
                }
                view.setScaleX(0.0f);
                view.setScaleY(0.0f);
                view.animate().scaleX(1.0f).scaleY(1.0f).setStartDelay((((long) iA02) * 80) + 80).setDuration(300L).setInterpolator(GVP.A03).start();
                return;
        }
    }

    public void ET5(View view) {
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(view);
                LEP.A00(view);
                break;
            case 3:
                csz.A0n(view);
                AbstractC1600L6t.A1O(view);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                break;
        }
    }
}
