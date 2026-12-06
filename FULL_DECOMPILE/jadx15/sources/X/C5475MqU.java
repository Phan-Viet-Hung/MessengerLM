package X;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: X.MqU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5475MqU implements 0Vk {
    public static final C5475MqU A00 = new C5475MqU();

    public final 0OP EO7(View view, 0OP r5) {
        csz.A0n(view);
        csz.A0o(r5);
        0DO r2 = r5.A00.A0E(519);
        csz.A0a(r2);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw 001.A0U(4HV.A00(0));
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = r2.A03;
        marginLayoutParams.bottomMargin = r2.A00;
        view.setLayoutParams(marginLayoutParams);
        return r5;
    }
}
