package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.suggestasyoutype.disclosure.SAYTDisclosureBanner;
import com.facebook.messaging.business.plugins.suggestedreply.disclosure.SuggestedReplyDisclosureBanner;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;

/* JADX INFO: renamed from: X.KVa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0202KVa implements 5yh, 5iC {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C0202KVa(int i, Object obj, Object obj2, Object obj3) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj3;
        this.A02 = obj2;
    }

    public final void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, 1Dh r26) {
        if (this.$t == 0) {
            boolean zA1Q = 18m.A1Q(fbSharedPreferences, r26);
            if (fbSharedPreferences.BA7(r26, false)) {
                Context context = (Context) this.A00;
                String string = context.getString(2132038774);
                String string2 = context.getString(2132038773);
                String string3 = context.getString(2132038775);
                InterfaceC0807Kpx interfaceC0807Kpx = (InterfaceC0807Kpx) this.A01;
                SAYTDisclosureBanner sAYTDisclosureBanner = (SAYTDisclosureBanner) this.A02;
                interfaceC0807Kpx.FLs(new 7lC((View.OnClickListener) null, (View.OnClickListener) null, (1Jx) null, (HCN) null, HCN.A00(KAx.A01(context, sAYTDisclosureBanner, interfaceC0807Kpx, 3), string3), HCN.A00(KAv.A00(interfaceC0807Kpx, sAYTDisclosureBanner, 13), context.getString(2132038776)), (ImmutableList) null, "ls://circleicon?icon=message-dots&iconColor=staticwhite&circleColor=blue", string2, string, (Class) null, (Integer) null, 0, false, false, false));
                1Dh r0 = SAYTDisclosureBanner.A06;
                18l.A1M(19I.A0B(((K0G) 19I.A0F(sAYTDisclosureBanner.A03)).A00).putBoolean(K0G.A01, zA1Q), K0G.A02, false);
                ((JuF) 19I.A0F(sAYTDisclosureBanner.A04)).A03(sAYTDisclosureBanner.A01);
                return;
            }
            return;
        }
        boolean zA1Q2 = 18m.A1Q(fbSharedPreferences, r26);
        if (fbSharedPreferences.BA7(r26, false)) {
            Context context2 = (Context) this.A00;
            String string4 = context2.getString(2132038839);
            String string5 = context2.getString(2132038838);
            String string6 = context2.getString(2132038840);
            InterfaceC0807Kpx interfaceC0807Kpx2 = (InterfaceC0807Kpx) this.A01;
            SuggestedReplyDisclosureBanner suggestedReplyDisclosureBanner = (SuggestedReplyDisclosureBanner) this.A02;
            interfaceC0807Kpx2.FLs(new 7lC((View.OnClickListener) null, (View.OnClickListener) null, (1Jx) null, (HCN) null, HCN.A00(KAx.A01(context2, suggestedReplyDisclosureBanner, interfaceC0807Kpx2, 4), string6), HCN.A00(KAv.A00(interfaceC0807Kpx2, suggestedReplyDisclosureBanner, 15), context2.getString(2132038841)), (ImmutableList) null, "ls://circleicon?icon=message-dots&iconColor=staticwhite&circleColor=blue", string5, string4, (Class) null, (Integer) null, 0, false, false, false));
            Jyu jyu = (Jyu) 19I.A0F(suggestedReplyDisclosureBanner.A03);
            FbUserSession fbUserSession = suggestedReplyDisclosureBanner.A01;
            0MK r3 = jyu.A00.A00;
            18l.A1M(18n.A0D(r3), Jyu.A02, zA1Q2);
            18l.A1M(18n.A0D(r3), Jyu.A01, false);
            ((JuF) 19I.A0F(suggestedReplyDisclosureBanner.A04)).A03(fbUserSession);
        }
    }
}
