package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.messaging.quicksnap.consumption.viewer.composer.gif.msys.MsgrInstantsGIFReplySheet;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Mqc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5483Mqc implements DefaultLifecycleObserver {
    public Fragment A00;
    public LifecycleOwner A01;
    public 19I A02;
    public 19I A03;
    public MsgrQuicksnapViewerFragment A04;
    public C4665MYn A05;
    public InterfaceC6707NSb A06;
    public Function0 A07;
    public 5zU A08;
    public 5Jf A09;
    public Yoq A0A;
    public Fuk A0B;
    public boolean A0C;

    public static final void A00(C4665MYn c4665MYn, C5483Mqc c5483Mqc) {
        if (c5483Mqc.A05 == c4665MYn) {
            c5483Mqc.A05 = null;
            5Jf r0 = c5483Mqc.A09;
            if (r0 != null) {
                r0.AUe((CancellationException) null);
            }
            c5483Mqc.A09 = null;
            Dhg.A1K(c5483Mqc.A0A, (Object) null, R3y.A02);
            c5483Mqc.A04.A1y();
        }
    }

    public final void A01() {
        C4665MYn c4665MYn = this.A05;
        if (c4665MYn != null && c4665MYn.A01 && !c4665MYn.A02) {
            c4665MYn.A03.A00(R6v.A0L);
        }
        C4665MYn c4665MYn2 = this.A05;
        if (c4665MYn2 != null) {
            MsgrInstantsGIFReplySheet msgrInstantsGIFReplySheet = c4665MYn2.A00;
            A00(c4665MYn2, this);
            if (msgrInstantsGIFReplySheet != null) {
                msgrInstantsGIFReplySheet.A1O();
            }
            Dhg.A1J(c4665MYn2.A05, Unit.INSTANCE);
        }
    }

    public final void A02() {
        if (this.A0C) {
            return;
        }
        this.A0C = true;
        A01();
        this.A01.getLifecycle().removeObserver(this);
    }

    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
    }

    public void onDestroy(LifecycleOwner lifecycleOwner) {
        A02();
    }

    public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
    }

    public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
    }

    public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
    }

    public void onStop(LifecycleOwner lifecycleOwner) {
        A01();
    }
}
