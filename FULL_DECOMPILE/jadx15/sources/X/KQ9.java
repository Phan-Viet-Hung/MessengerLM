package X;

import android.view.View;
import app.hushmessenger.extension.TonePalette;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQ9 implements InterfaceC0805Kpv, 5Vb {
    public final int $t;
    public final Object A00;

    public KQ9(Function1 function1, int i) {
        this.$t = i;
        switch (i) {
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                break;
            case 3:
                csz.A0n(function1);
                break;
            default:
                csz.A0n(function1);
                break;
        }
        this.A00 = function1;
    }

    public final boolean equals(Object obj) {
        Object functionDelegate;
        boolean z = obj instanceof InterfaceC0805Kpv;
        switch (this.$t) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
                if (!z || !(obj instanceof 5Vb)) {
                    return false;
                }
                functionDelegate = getFunctionDelegate();
                break;
                break;
            default:
                if (!z || !(obj instanceof 5Vb)) {
                    return false;
                }
                functionDelegate = this.A00;
                break;
                break;
        }
        return 5Vb.A00(obj, functionDelegate);
    }

    public final 0V4 getFunctionDelegate() {
        switch (this.$t) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
                return new ct3(1, this.A00, Jsw.class, "launchAvatarPreferences", "launchAvatarPreferences(Landroid/view/View;)V", 0);
            default:
                return (0V4) this.A00;
        }
    }

    public final int hashCode() {
        Object functionDelegate;
        switch (this.$t) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
                functionDelegate = getFunctionDelegate();
                break;
            default:
                functionDelegate = this.A00;
                break;
        }
        return functionDelegate.hashCode();
    }

    @Override // X.InterfaceC0805Kpv
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                csz.A0n(view);
                19I.A0H(((Jsw) this.A00).A05);
                2C2.A00(view).FWU(new OQp(), Nc0.A00(111));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(view);
                19I.A0H(((Jsw) this.A00).A05);
                2C2.A00(view).FWU(new OQp(), Nc0.A00(111));
                break;
            default:
                ANR.A1M(this.A00, view);
                break;
        }
    }

    public KQ9(Jsw jsw, int i) {
        this.$t = i;
        this.A00 = jsw;
    }
}
