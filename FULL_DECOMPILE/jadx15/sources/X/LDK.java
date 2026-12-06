package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.models.AiThreadIdentifier;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LDK extends ViewModel {
    public LifecycleOwner A00;
    public SavedStateHandle A01;
    public 7HZ A02;
    public FbUserSession A03;
    public 19I A04;
    public 19I A05;
    public 19I A06;
    public AiThreadIdentifier A07;
    public 1y8 A08;
    public 7HF A09;
    public LDY A0A;
    public 4PK A0B;
    public Scg A0C;
    public Yoq A0D;
    public Yoq A0E;
    public Fuk A0F;

    public static C2495Ld6 A00(LDK ldk) {
        return ((Lc4) ldk.A0D.getValue()).A01;
    }

    public void onCleared() {
        LDY.A04(this.A0A);
    }
}
