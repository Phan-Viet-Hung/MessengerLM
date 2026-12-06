package X;

import android.os.Handler;
import android.view.View;
import android.view.WindowManager;
import app.hushmessenger.extension.TonePalette;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Msu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5624Msu implements NS8 {
    public final int $t;
    public final Object A00;

    public C5624Msu(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    @Override // X.NS8
    public final void EZk() {
        NS8 ns8;
        View view;
        switch (this.$t) {
            case 0:
                C5540MrX c5540MrX = (C5540MrX) this.A00;
                gbW gbw = gbW.A1T;
                FtQ ftQ = c5540MrX.A02;
                if (ftQ != null) {
                    ftQ.EB0(gbw, 0Rv.A01);
                }
                c5540MrX.A04 = null;
                return;
            case TonePalette.NEUTRAL /* 1 */:
                C5541MrY c5541MrY = (C5541MrY) this.A00;
                gbW gbw2 = gbW.A1w;
                FtQ ftQ2 = c5541MrY.A04;
                if (ftQ2 != null) {
                    ftQ2.EB0(gbw2, 0Rv.A01);
                }
                c5541MrY.A06 = null;
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                MMk mMk = (MMk) this.A00;
                ((Handler) mMk.A08.getValue()).removeCallbacks(mMk.A07);
                Function0 function0 = mMk.A09;
                if (function0 != null) {
                    function0.invoke();
                }
                mMk.A09 = null;
                ns8 = mMk.A01;
                if (ns8 == null) {
                    return;
                }
                break;
            default:
                C4839McW c4839McW = (C4839McW) this.A00;
                if (c4839McW.A0D) {
                    WindowManager windowManager = c4839McW.A0F;
                    WeakReference weakReference = c4839McW.A07;
                    if (weakReference != null && (view = (View) weakReference.get()) != null) {
                        c4839McW.A0D = false;
                        if (view.isShown()) {
                            view.setVisibility(8);
                            try {
                                windowManager.removeView(view);
                                break;
                            } catch (IllegalArgumentException unused) {
                            } catch (IllegalStateException e) {
                                String message = e.getMessage();
                                if (message == null || !message.startsWith("Calling with view ") || !QJX.A1K(message, " but the ViewAncestor is attached to ", false) || !18k.A1Y(AbstractC1603L6w.A0S(), 72339528651836401L)) {
                                    throw e;
                                }
                            }
                        }
                    }
                }
                ns8 = c4839McW.A01;
                if (ns8 == null) {
                    return;
                }
                break;
        }
        ns8.EZk();
    }
}
