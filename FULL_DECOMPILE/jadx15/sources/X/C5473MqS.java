package X;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.MqS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5473MqS implements 0Vk {
    public final /* synthetic */ View A00;
    public final /* synthetic */ 2Vu A01;
    public final /* synthetic */ 2Vu A02;
    public final /* synthetic */ 2Vu A03;
    public final /* synthetic */ Function0 A04;
    public final /* synthetic */ boolean A05;

    public C5473MqS(View view, 2Vu r2, 2Vu r3, 2Vu r4, Function0 function0, boolean z) {
        this.A02 = r2;
        this.A05 = z;
        this.A01 = r3;
        this.A04 = function0;
        this.A03 = r4;
        this.A00 = view;
    }

    public final 0OP EO7(View view, 0OP r5) {
        csz.A0o(r5);
        0WY r0 = r5.A00;
        boolean zA0V = r0.A0V(8);
        int i = r0.A0E(8).A00;
        Fv4.A1H(this.A02, zA0V);
        if (!this.A05) {
            AbstractC1600L6t.A1U(this.A03, i / AbstractC1602L6v.A02(this.A00));
            return r5;
        }
        Fv4.A1H(this.A01, 002.A0p((i > 16.0f ? 1 : (i == 16.0f ? 0 : -1))));
        this.A04.invoke();
        return r5;
    }
}
