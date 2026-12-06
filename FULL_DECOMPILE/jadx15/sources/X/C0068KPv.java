package X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.KPv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0068KPv implements InterfaceC0805Kpv {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Intent A01;
    public final /* synthetic */ 0YG A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ 19I A04;
    public final /* synthetic */ 19I A05;
    public final /* synthetic */ 19I A06;
    public final /* synthetic */ 19I A07;

    public C0068KPv(Context context, Intent intent, 0YG r3, FbUserSession fbUserSession, 19I r5, 19I r6, 19I r7, 19I r8) {
        this.A03 = fbUserSession;
        this.A02 = r3;
        this.A00 = context;
        this.A01 = intent;
        this.A07 = r5;
        this.A04 = r6;
        this.A06 = r7;
        this.A05 = r8;
    }

    @Override // X.InterfaceC0805Kpv
    public final void onClick(View view) {
        190.A03(115174);
        K2T.A00(this.A03, "BubblesMeSetting");
        if (!((1rY) 19I.A0F(this.A07)).A04()) {
            19I.A0H(this.A04);
            K24.A01(this.A00, this.A02);
        } else {
            try {
                ((08t) 19I.A0F(this.A06)).A01().A0A(this.A00, this.A01);
            } catch (ActivityNotFoundException e) {
                19I.A05(this.A05).softReport("BubblesSetting", 0SF.A0b("ActivityNotFoundException from intent : ", this.A01.getAction()), e);
            }
        }
    }
}
